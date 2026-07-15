package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class ForumStats {

    private ForumStats() {
    }

    public static int count(List<Forum> items) {
        return items == null ? 0 : items.size();
    }
}
