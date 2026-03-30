package com.tplinkra.smartactions.model;

import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ApplyMirrorResult {
    private boolean isApplied;
    private String triggeredBy;

    public ApplyMirrorResult(boolean z11) {
        this(z11, null);
    }

    public String getTriggeredBy() {
        return this.triggeredBy;
    }

    public boolean isApplied() {
        return this.isApplied;
    }

    public ApplyMirrorResult(boolean z11, String str) {
        if (z11) {
            IOTUtils.b(str, "triggeredBy");
        }
        this.isApplied = z11;
        this.triggeredBy = str;
    }
}
