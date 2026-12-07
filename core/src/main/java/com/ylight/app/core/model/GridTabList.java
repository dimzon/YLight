/* Vendored from the MediaServiceCore project (github.com/yuliskov/MediaServiceCore),
 * MIT License, with minimal mechanical changes (package, annotation and
 * helper imports). See THIRD_PARTY_NOTICES.md. */
package com.ylight.app.core.model;

import com.ylight.app.core.jsonpath.JsonPath;

import java.util.Collections;
import java.util.List;

public class GridTabList {
    @JsonPath("$.contents.tvBrowseRenderer.content.tvSecondaryNavRenderer.sections[0].tvSecondaryNavSectionRenderer.tabs[*].tabRenderer")
    private List<GridTab> mTabs;

    @JsonPath("$.contents.tvBrowseRenderer.content.tvSurfaceContentRenderer.content.sectionListRenderer")
    private GridTab mHistoryTab;

    @JsonPath("$.responseContext.visitorData")
    private String mVisitorData;

    public List<GridTab> getTabs() {
        return mTabs != null ? mTabs : Collections.singletonList(mHistoryTab);
    }

    public String getVisitorData() {
        return mVisitorData;
    }
}
