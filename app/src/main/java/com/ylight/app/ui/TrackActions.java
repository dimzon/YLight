package com.ylight.app.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.cache.CacheManager;
import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;
import com.ylight.app.library.LibraryActions;
import com.ylight.app.player.CoverArt;
import com.ylight.app.player.DownloadService;
import com.ylight.app.player.PublicDownloads;
import com.ylight.app.remux.DownloadFormat;
import com.ylight.app.remux.RemuxMetadata;
import com.ylight.app.remux.TaggedCopy;

import androidx.core.content.FileProvider;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Long-press actions for a track row: like, dislike, playlists, download. */
public final class TrackActions {

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();

    private TrackActions() {
    }

    public static void show(final Activity activity, final Track track) {
        show(activity, track, null, null);
    }

    /**
     * Downloads manager variant: the same track menu plus "Delete download"
     * at the end; {@code onDeleted} runs on the UI thread after the file is
     * removed.
     */
    public static void showDownloaded(final Activity activity, final Track track,
                                      final String downloadPath, final Runnable onDeleted) {
        show(activity, track, downloadPath, onDeleted);
    }

    private static void show(final Activity activity, final Track track,
                             final String downloadPath,
                             final Runnable onDeleted) {
        if (AppWiring.library() == null || track.videoId == null || track.videoId.isEmpty()) {
            return;
        }
        final LibraryActions actions = new LibraryActions(AppWiring.library());
        final boolean liked = actions.isLiked(track.videoId);
        final boolean disliked = actions.isDisliked(track.videoId);
        ArrayList<String> labels = new ArrayList<String>();
        labels.add(activity.getString(liked
                ? R.string.action_unlike : R.string.action_like));
        labels.add(activity.getString(disliked
                ? R.string.action_remove_dislike : R.string.action_dislike));
        labels.add(activity.getString(R.string.action_add_to_playlist));
        labels.add(activity.getString(R.string.action_add_to_yt_playlist));
        labels.add(activity.getString(R.string.action_download));
        labels.add(activity.getString(R.string.action_cache));
        labels.add(activity.getString(R.string.action_radio));
        labels.add(activity.getString(R.string.action_related));
        labels.add(activity.getString(R.string.action_lyrics));
        labels.add(activity.getString(R.string.action_share));
        labels.add(activity.getString(R.string.action_comments));
        labels.add(activity.getString(R.string.action_live_chat));
        if (downloadPath != null) {
            labels.add(activity.getString(R.string.action_delete_download));
        }
        final String[] items = labels.toArray(new String[0]);

        TokenDialogs.options(activity,
                track.title != null ? track.title : track.videoId,
                items, -1, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        if (which == 0) {
                            boolean nowLiked = actions.toggleLike(track);
                            Toast.makeText(activity,
                                    nowLiked ? R.string.action_like : R.string.action_unlike,
                                    Toast.LENGTH_SHORT).show();
                            runFeedback(actions.feedbackSync(track.videoId, nowLiked, false));
                        } else if (which == 1) {
                            boolean nowDisliked = actions.toggleDislike(track);
                            Toast.makeText(activity,
                                    nowDisliked ? R.string.action_dislike
                                            : R.string.action_remove_dislike,
                                    Toast.LENGTH_SHORT).show();
                            runFeedback(actions.feedbackSync(track.videoId, false, nowDisliked));
                        } else if (which == 2) {
                            PlaylistActions.addToPlaylist(activity, actions, track);
                        } else if (which == 3) {
                            addToYtPlaylist(activity, track);
                        } else if (which == 4) {
                            DownloadAccess.ensure(activity, new Runnable() {
                                @Override
                                public void run() {
                                    DownloadService.start(activity, track);
                                    Toast.makeText(activity,
                                            R.string.download_notification_title,
                                            Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else if (which == 5) {
                            boolean queued = CacheManager.enqueueManual(track);
                            Toast.makeText(activity, queued
                                            ? R.string.cache_added
                                            : (CacheManager.isAvailable()
                                            ? R.string.cache_up_to_date
                                            : R.string.settings_cache_off),
                                    Toast.LENGTH_SHORT).show();
                        } else if (which == 6) {
                            com.ylight.app.player.PlaybackService.requestRadio(activity, track);
                        } else if (which == 7) {
                            activity.startActivity(RelatedActivity.intent(activity, track));
                        } else if (which == 8) {
                            activity.startActivity(LyricsActivity.intent(activity, track));
                        } else if (which == 9) {
                            share(activity, track);
                        } else if (which == 10) {
                            activity.startActivity(CommentsActivity.intent(activity, track));
                        } else if (which == 11) {
                            activity.startActivity(LiveChatActivity.intent(activity, track));
                        } else if (which == 12 && downloadPath != null) {
                            TrackBatch.removeDownloadFiles(activity,
                                    java.util.Collections.singletonList(downloadPath),
                                    onDeleted);
                        }
                    }
                });
    }

    /** Picks one of the account's YouTube playlists and adds the track. */
    private static void addToYtPlaylist(final Activity activity, final Track track) {
        Toast.makeText(activity, R.string.playlist_loading, Toast.LENGTH_SHORT).show();
        IO.execute(new Runnable() {
            @Override
            public void run() {
                List<YtMusic.MixCard> loaded = null;
                Exception failure = null;
                try {
                    loaded = YtMusic.tvLibraryPlaylists();
                } catch (Exception e) {
                    failure = e;
                }
                final List<YtMusic.MixCard> playlists = loaded;
                final Exception error = failure;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            return;
                        }
                        List<YtMusic.MixCard> selectable = new ArrayList<YtMusic.MixCard>();
                        if (playlists != null) {
                            for (YtMusic.MixCard card : playlists) {
                                // Liked videos is edited through the like API.
                                if (!"VLLL".equals(card.browseId)) {
                                    selectable.add(card);
                                }
                            }
                        }
                        if (error != null || playlists == null) {
                            Toast.makeText(activity, R.string.playlist_add_failed,
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }
                        final List<YtMusic.MixCard> choices = selectable;
                        final String[] names = new String[choices.size() + 1];
                        for (int i = 0; i < choices.size(); i++) {
                            YtMusic.MixCard card = choices.get(i);
                            names[i] = card.title != null && !card.title.isEmpty()
                                    ? card.title : card.browseId;
                        }
                        names[choices.size()] = activity.getString(R.string.playlist_new);
                        TokenDialogs.options(activity,
                                activity.getString(R.string.action_add_to_yt_playlist),
                                names, -1, false, new TokenDialogs.OnPick() {
                                    @Override
                                    public void onPick(int which) {
                                        if (which == choices.size()) {
                                            PlaylistActions.askName(activity,
                                                    new PlaylistActions.NameCallback() {
                                                        @Override
                                                        public void onName(String name) {
                                                            createYtPlaylist(activity, name, track);
                                                        }
                                                    });
                                            return;
                                        }
                                        final YtMusic.MixCard card = choices.get(which);
                                        final String title = names[which];
                                        IO.execute(new Runnable() {
                                            @Override
                                            public void run() {
                                                boolean ok = true;
                                                try {
                                                    String playlistId = card.browseId.startsWith("VL")
                                                            ? card.browseId.substring(2)
                                                            : card.browseId;
                                                    YtMusic.addToTvPlaylist(playlistId,
                                                            track.videoId);
                                                } catch (Exception e) {
                                                    ok = false;
                                                }
                                                final boolean success = ok;
                                                activity.runOnUiThread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        if (activity.isFinishing()
                                                                || activity.isDestroyed()) {
                                                            return;
                                                        }
                                                        Toast.makeText(activity, success
                                                                ? activity.getString(
                                                                R.string.playlist_added, title)
                                                                : activity.getString(
                                                                R.string.playlist_add_failed),
                                                                Toast.LENGTH_SHORT).show();
                                                    }
                                                });
                                            }
                                        });
                                    }
                                });
                    }
                });
            }
        });
    }

    /** Creates a private YouTube playlist seeded with the track. */
    private static void createYtPlaylist(final Activity activity, final String name,
                                         final Track track) {
        IO.execute(new Runnable() {
            @Override
            public void run() {
                boolean ok = true;
                try {
                    com.ylight.app.innertube.AccountActions.createPlaylist(name,
                            java.util.Collections.singletonList(track.videoId));
                } catch (Exception e) {
                    ok = false;
                }
                final boolean success = ok;
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            return;
                        }
                        Toast.makeText(activity, success
                                ? activity.getString(R.string.playlist_created)
                                : activity.getString(R.string.playlist_create_failed),
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    /** Share submenu, everywhere the track menu opens: link or downloaded file. */
    private static void share(final Activity activity, final Track track) {
        com.ylight.app.player.DownloadedLibrary downloads = AppWiring.downloaded();
        com.ylight.app.download.DownloadedFile downloaded = downloads != null
                ? downloads.findByVideoId(track.videoId) : null;
        File file = downloaded != null && downloaded.filePath != null
                ? new File(downloaded.filePath) : null;
        String mime = downloaded != null ? downloaded.mimeType : null;
        boolean fromCache = false;
        if (file == null || !file.exists() || file.length() == 0) {
            // A fully cached track is shared through a tagged copy: cache
            // files are raw streams without metadata.
            com.ylight.app.cache.CacheEntry cached = CacheManager.cachedEntry(
                    track.videoId);
            if (cached != null) {
                file = new File(cached.filePath);
                mime = cached.mimeType;
                fromCache = true;
            }
        }
        final File shared = file;
        final String sharedMime = mime;
        final boolean cachedFile = fromCache;
        final boolean hasFile = shared != null && shared.exists() && shared.length() > 0;
        // The file entry is only offered when a local file really exists.
        ArrayList<String> shareItems = new ArrayList<String>();
        shareItems.add(activity.getString(R.string.share_link));
        if (hasFile) {
            String name = shared.getName();
            int dot = name.lastIndexOf('.');
            String extension = dot >= 0
                    ? name.substring(dot + 1).toUpperCase() : "FILE";
            shareItems.add(activity.getString(R.string.share_file, extension));
        }
        TokenDialogs.options(activity, activity.getString(R.string.action_share),
                shareItems.toArray(new String[0]), -1, false,
                new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        if (which == 0) {
                            shareLink(activity, track);
                        } else if (cachedFile) {
                            shareTaggedCopy(activity, track, shared, sharedMime);
                        } else {
                            shareFile(activity, track, shared, sharedMime);
                        }
                    }
                });
    }

    /**
     * Cache files are raw streams without metadata: remux a tagged copy
     * (title/artist/cover, friendly file name) into cache/share and send it.
     */
    private static void shareTaggedCopy(final Activity activity, final Track track,
                                        final File source, final String mime) {
        Toast.makeText(activity, R.string.share_preparing, Toast.LENGTH_SHORT).show();
        IO.execute(new Runnable() {
            @Override
            public void run() {
                final File copy = buildTaggedCopy(activity, track, source, mime);
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (copy == null) {
                            Toast.makeText(activity, R.string.share_failed,
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            shareFile(activity, track, copy, mime);
                        }
                    }
                });
            }
        });
    }

    /** Remuxes the cache stream with tags into cache/share; null on failure. */
    private static File buildTaggedCopy(Activity activity, Track track,
                                        File source, String mime) {
        try {
            String title = track.title;
            String author = track.author;
            String videoId = track.videoId;
            DownloadFormat format = DownloadFormat.of(mime);
            File dir = new File(activity.getCacheDir(), "share");
            if (!dir.exists() && !dir.mkdirs()) {
                return null;
            }
            // Earlier shares are stale: keep exactly one staged file.
            File[] stale = dir.listFiles();
            if (stale != null) {
                for (File f : stale) {
                    f.delete();
                }
            }
            RemuxMetadata metadata = new RemuxMetadata(title, author, track.album,
                    CoverArt.fetch(videoId), false, videoId);
            File target = new File(dir, PublicDownloads.displayName(
                    author, title, videoId, format.extension));
            if (TaggedCopy.remux(source, target, mime, metadata) == null) {
                // Remux unavailable for this stream: send a plain copy.
                try (java.io.InputStream in = new java.io.FileInputStream(source);
                     java.io.OutputStream out = new java.io.FileOutputStream(target)) {
                    byte[] buffer = new byte[64 * 1024];
                    int read;
                    while ((read = in.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }
                }
            }
            return target;
        } catch (Exception e) {
            return null;
        }
    }

    private static void shareLink(Activity activity, Track track) {
        Intent send = new Intent(Intent.ACTION_SEND)
                .setType("text/plain")
                .putExtra(Intent.EXTRA_TEXT,
                        "https://music.youtube.com/watch?v=" + track.videoId);
        try {
            activity.startActivity(Intent.createChooser(send,
                    activity.getString(R.string.action_share)));
        } catch (RuntimeException e) {
            Toast.makeText(activity, R.string.share_failed, Toast.LENGTH_SHORT).show();
        }
    }

    private static void shareFile(Activity activity, Track track, File file, String mime) {
        if (file == null || !file.exists() || file.length() == 0) {
            Toast.makeText(activity, R.string.share_no_file, Toast.LENGTH_SHORT).show();
            return;
        }
        if (mime == null || mime.isEmpty()) {
            mime = file.getName().endsWith(".mka") ? "audio/x-matroska" : "audio/mp4";
        }
        try {
            // Public Music/Gramophone downloads are outside the FileProvider
            // roots: share their MediaStore uri, internal copies via FileProvider.
            Uri uri = PublicDownloads.uriForPath(activity, file.getPath());
            if (uri == null) {
                uri = FileProvider.getUriForFile(activity,
                        activity.getPackageName() + ".files", file);
            }
            Intent send = new Intent(Intent.ACTION_SEND)
                    .setType(mime)
                    .putExtra(Intent.EXTRA_STREAM, uri)
                    .putExtra(Intent.EXTRA_TEXT,
                            "https://music.youtube.com/watch?v=" + track.videoId)
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(Intent.createChooser(send,
                    activity.getString(R.string.action_share)));
        } catch (RuntimeException e) {
            android.util.Log.w("TrackActions", "share failed for " + file, e);
            Toast.makeText(activity, R.string.share_failed, Toast.LENGTH_SHORT).show();
        }
    }

    private static void runFeedback(Runnable sync) {
        if (sync != null) {
            IO.execute(sync);
        }
    }
}
