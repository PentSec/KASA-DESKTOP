package com.tplink.libtpnetwork.libwss.bean.result;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AlexaLinkInfoResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/libwss/bean/result/AlexaLinkInfoResult;", "Ljava/io/Serializable;", "linkStatus", "", "authorizationUrl", "", "iosUrl", "androidUrl", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAndroidUrl", "()Ljava/lang/String;", "setAndroidUrl", "(Ljava/lang/String;)V", "getAuthorizationUrl", "setAuthorizationUrl", "getIosUrl", "setIosUrl", "getLinkStatus", "()Z", "setLinkStatus", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlexaLinkInfoResult implements Serializable {
    private String androidUrl;
    private String authorizationUrl;
    private String iosUrl;
    private boolean linkStatus;

    public AlexaLinkInfoResult(boolean z11, String str, String str2, String str3) {
        this.linkStatus = z11;
        this.authorizationUrl = str;
        this.iosUrl = str2;
        this.androidUrl = str3;
    }

    public static /* synthetic */ AlexaLinkInfoResult copy$default(AlexaLinkInfoResult alexaLinkInfoResult, boolean z11, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = alexaLinkInfoResult.linkStatus;
        }
        if ((i11 & 2) != 0) {
            str = alexaLinkInfoResult.authorizationUrl;
        }
        if ((i11 & 4) != 0) {
            str2 = alexaLinkInfoResult.iosUrl;
        }
        if ((i11 & 8) != 0) {
            str3 = alexaLinkInfoResult.androidUrl;
        }
        return alexaLinkInfoResult.copy(z11, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLinkStatus() {
        return this.linkStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthorizationUrl() {
        return this.authorizationUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIosUrl() {
        return this.iosUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAndroidUrl() {
        return this.androidUrl;
    }

    public final AlexaLinkInfoResult copy(boolean linkStatus, String authorizationUrl, String iosUrl, String androidUrl) {
        return new AlexaLinkInfoResult(linkStatus, authorizationUrl, iosUrl, androidUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlexaLinkInfoResult)) {
            return false;
        }
        AlexaLinkInfoResult alexaLinkInfoResult = (AlexaLinkInfoResult) other;
        return this.linkStatus == alexaLinkInfoResult.linkStatus && j.c(this.authorizationUrl, alexaLinkInfoResult.authorizationUrl) && j.c(this.iosUrl, alexaLinkInfoResult.iosUrl) && j.c(this.androidUrl, alexaLinkInfoResult.androidUrl);
    }

    public final String getAndroidUrl() {
        return this.androidUrl;
    }

    public final String getAuthorizationUrl() {
        return this.authorizationUrl;
    }

    public final String getIosUrl() {
        return this.iosUrl;
    }

    public final boolean getLinkStatus() {
        return this.linkStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z11 = this.linkStatus;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        String str = this.authorizationUrl;
        int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iosUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.androidUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAndroidUrl(String str) {
        this.androidUrl = str;
    }

    public final void setAuthorizationUrl(String str) {
        this.authorizationUrl = str;
    }

    public final void setIosUrl(String str) {
        this.iosUrl = str;
    }

    public final void setLinkStatus(boolean z11) {
        this.linkStatus = z11;
    }

    public String toString() {
        return "AlexaLinkInfoResult(linkStatus=" + this.linkStatus + ", authorizationUrl=" + this.authorizationUrl + ", iosUrl=" + this.iosUrl + ", androidUrl=" + this.androidUrl + ')';
    }

    public /* synthetic */ AlexaLinkInfoResult(boolean z11, String str, String str2, String str3, int i11, f fVar) {
        this(z11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
    }
}
