package com.ylight.app.pot;

/**
 * Supplies BotGuard PoTokens. YouTube binds tokens to an identifier:
 * - the visitor identity (streaming token, goes into the SABR streamer
 *   context), and
 * - the video id (player request token, attests the playback session).
 * Without them YouTube stops serving Opus segments after a short allowance.
 *
 * The implementation lives outside the core (app module) and is optional:
 * when no provider is installed, SABR works exactly as before. Pure Java so
 * the data layer stays JVM-testable.
 */
public interface PoTokenProvider {

    /**
     * Raw PoToken bytes minted for {@code identifier} (visitorData or
     * videoId). Blocking; called from worker threads. Returns null when a
     * token cannot be produced. A TV session provider mints one session
     * token and serves it for every identifier of that session.
     */
    byte[] tokenFor(String identifier);

    /**
     * Visitor identity of the attested TV session (parsed from the /tv page
     * together with {@link #livingRoomPoTokenId()}); null until a token has
     * been minted. TV player/SABR requests attest with this pair.
     */
    default String tvVisitorData() {
        return null;
    }

    /**
     * tvAppInfo.livingRoomPoTokenId: the id the TV session token is bound
     * to, sent in the player body's context.client.tvAppInfo; null until a
     * token has been minted.
     */
    default String livingRoomPoTokenId() {
        return null;
    }
}
