package com.tplinkra.iot.common.index;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class ReindexResponse extends Response {
    private IndexStats indexStats;

    public IndexStats getIndexStats() {
        return this.indexStats;
    }

    public void setIndexStats(IndexStats indexStats) {
        this.indexStats = indexStats;
    }
}
