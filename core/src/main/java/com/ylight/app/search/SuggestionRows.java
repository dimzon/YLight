package com.ylight.app.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Pure merge of server suggestions and matching local history for the search
 * screen: server rows first under their header, then filtered history that is
 * not already covered by the server list. Headers are localization strings
 * supplied by the caller, the model stays UI-free.
 */
public final class SuggestionRows {

    public static final class Row {
        public final boolean header;
        public final String text;

        Row(boolean header, String text) {
            this.header = header;
            this.text = text;
        }
    }

    private SuggestionRows() {
    }

    public static List<Row> merge(String suggestionsHeader, String recentHeader,
                                  List<String> server, List<String> history,
                                  String prefix) {
        List<Row> rows = new ArrayList<Row>();
        if (server != null && !server.isEmpty()) {
            rows.add(new Row(true, suggestionsHeader));
            for (String suggestion : server) {
                rows.add(new Row(false, suggestion));
            }
        }
        String needle = prefix != null ? prefix.toLowerCase(Locale.ROOT) : "";
        boolean historyHeaderAdded = false;
        if (history != null) {
            for (String query : history) {
                if (!query.toLowerCase(Locale.ROOT).contains(needle)) {
                    continue;
                }
                if (server != null && server.contains(query)) {
                    continue;
                }
                if (!historyHeaderAdded) {
                    rows.add(new Row(true, recentHeader));
                    historyHeaderAdded = true;
                }
                rows.add(new Row(false, query));
            }
        }
        return rows;
    }
}
