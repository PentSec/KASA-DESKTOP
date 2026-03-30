package com.tplinkra.video.analytics.impl;

import com.tplinkra.common.listing.Paginator;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveVideoSummaryMetadataRequest extends Request {
    private String eventId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73722id;
    private Paginator paginator;

    public String getEventId() {
        return this.eventId;
    }

    public String getId() {
        return this.f73722id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveVideoSummaryMetadata";
    }

    public Paginator getPaginator() {
        return this.paginator;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setId(String str) {
        this.f73722id = str;
    }

    public void setPaginator(Paginator paginator) {
        this.paginator = paginator;
    }
}
