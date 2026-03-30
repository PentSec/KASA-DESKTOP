package com.tplink.iot.cloud.bean.thing.result;

/* JADX INFO: loaded from: classes4.dex */
public class ThingPanoramaViewResult {
    private int angle;
    private String url;
    private long urlExpiresAt;

    public int getAngle() {
        return this.angle;
    }

    public String getUrl() {
        return this.url;
    }

    public long getUrlExpiresAt() {
        return this.urlExpiresAt;
    }

    public void setAngle(int i11) {
        this.angle = i11;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlExpiresAt(long j11) {
        this.urlExpiresAt = j11;
    }
}
