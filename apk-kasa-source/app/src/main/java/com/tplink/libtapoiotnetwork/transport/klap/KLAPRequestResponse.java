package com.tplink.libtapoiotnetwork.transport.klap;

import kotlin.Metadata;

/* JADX INFO: compiled from: KLAPRequestResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapoiotnetwork/transport/klap/KLAPRequestResponse;", "", "", "component1", "", "component2", "Lcom/google/gson/h;", "component3", "errorCode", "errMsg", "result", "copy", "toString", "hashCode", "other", "", "equals", "I", "getErrorCode", "()I", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "Lcom/google/gson/h;", "getResult", "()Lcom/google/gson/h;", "<init>", "(ILjava/lang/String;Lcom/google/gson/h;)V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class KLAPRequestResponse {
    private final String errMsg;

    @z3.c("error_code")
    private final int errorCode;
    private final com.google.gson.h result;

    public KLAPRequestResponse(int i11, String str, com.google.gson.h hVar) {
        this.errorCode = i11;
        this.errMsg = str;
        this.result = hVar;
    }

    public static /* synthetic */ KLAPRequestResponse copy$default(KLAPRequestResponse kLAPRequestResponse, int i11, String str, com.google.gson.h hVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = kLAPRequestResponse.errorCode;
        }
        if ((i12 & 2) != 0) {
            str = kLAPRequestResponse.errMsg;
        }
        if ((i12 & 4) != 0) {
            hVar = kLAPRequestResponse.result;
        }
        return kLAPRequestResponse.copy(i11, str, hVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final com.google.gson.h getResult() {
        return this.result;
    }

    public final KLAPRequestResponse copy(int errorCode, String errMsg, com.google.gson.h result) {
        return new KLAPRequestResponse(errorCode, errMsg, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KLAPRequestResponse)) {
            return false;
        }
        KLAPRequestResponse kLAPRequestResponse = (KLAPRequestResponse) other;
        return this.errorCode == kLAPRequestResponse.errorCode && kotlin.jvm.internal.j.c(this.errMsg, kLAPRequestResponse.errMsg) && kotlin.jvm.internal.j.c(this.result, kLAPRequestResponse.result);
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final com.google.gson.h getResult() {
        return this.result;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        com.google.gson.h hVar = this.result;
        return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
    }

    public String toString() {
        return "KLAPRequestResponse(errorCode=" + this.errorCode + ", errMsg=" + this.errMsg + ", result=" + this.result + ')';
    }
}
