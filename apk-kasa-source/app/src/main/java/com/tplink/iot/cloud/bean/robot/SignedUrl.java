package com.tplink.iot.cloud.bean.robot;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotDataModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/cloud/bean/robot/SignedUrl;", "", "url", "", "urlExpiresAt", "", "md5", "(Ljava/lang/String;JLjava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "getUrl", "getUrlExpiresAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SignedUrl {
    private final String md5;
    private final String url;
    private final long urlExpiresAt;

    public SignedUrl(String url, long j11, String md5) {
        j.h(url, "url");
        j.h(md5, "md5");
        this.url = url;
        this.urlExpiresAt = j11;
        this.md5 = md5;
    }

    public static /* synthetic */ SignedUrl copy$default(SignedUrl signedUrl, String str, long j11, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = signedUrl.url;
        }
        if ((i11 & 2) != 0) {
            j11 = signedUrl.urlExpiresAt;
        }
        if ((i11 & 4) != 0) {
            str2 = signedUrl.md5;
        }
        return signedUrl.copy(str, j11, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getUrlExpiresAt() {
        return this.urlExpiresAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final SignedUrl copy(String url, long urlExpiresAt, String md5) {
        j.h(url, "url");
        j.h(md5, "md5");
        return new SignedUrl(url, urlExpiresAt, md5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignedUrl)) {
            return false;
        }
        SignedUrl signedUrl = (SignedUrl) other;
        return j.c(this.url, signedUrl.url) && this.urlExpiresAt == signedUrl.urlExpiresAt && j.c(this.md5, signedUrl.md5);
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getUrlExpiresAt() {
        return this.urlExpiresAt;
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + Long.hashCode(this.urlExpiresAt)) * 31) + this.md5.hashCode();
    }

    public String toString() {
        return "SignedUrl(url=" + this.url + ", urlExpiresAt=" + this.urlExpiresAt + ", md5=" + this.md5 + ')';
    }
}
