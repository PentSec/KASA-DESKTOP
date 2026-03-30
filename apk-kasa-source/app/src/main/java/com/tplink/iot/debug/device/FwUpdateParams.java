package com.tplink.iot.debug.device;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/debug/device/FwUpdateParams;", "", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FwUpdateParams {
    private String url;

    public FwUpdateParams(String url) {
        kotlin.jvm.internal.j.h(url, "url");
        this.url = url;
    }

    public static /* synthetic */ FwUpdateParams copy$default(FwUpdateParams fwUpdateParams, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = fwUpdateParams.url;
        }
        return fwUpdateParams.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final FwUpdateParams copy(String url) {
        kotlin.jvm.internal.j.h(url, "url");
        return new FwUpdateParams(url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FwUpdateParams) && kotlin.jvm.internal.j.c(this.url, ((FwUpdateParams) other).url);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public final void setUrl(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        return "FwUpdateParams(url=" + this.url + ')';
    }
}
