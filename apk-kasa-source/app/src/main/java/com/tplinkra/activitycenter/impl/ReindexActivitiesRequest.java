package com.tplinkra.activitycenter.impl;

import com.tplinkra.iot.common.index.ReindexRequest;

/* JADX INFO: loaded from: classes4.dex */
public class ReindexActivitiesRequest extends ReindexRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "reindexActivities";
    }
}
