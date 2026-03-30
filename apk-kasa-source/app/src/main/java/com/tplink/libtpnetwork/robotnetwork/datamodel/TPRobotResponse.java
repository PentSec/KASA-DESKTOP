package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.h;
import com.tplink.libtpmediastatistics.SSLClient;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataParse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b*\u0010+B\t\b\u0016¢\u0006\u0004\b*\u0010,J\u0006\u0010\u0003\u001a\u00020\u0002J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\t\u0010\u0016\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R$\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/TPRobotResponse;", "", "", "isSuccess", "R", "data", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Response;", "repack", "(Ljava/lang/Object;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Response;", "", "toString", "", "component1", "component2", "component3", "Lcom/google/gson/h;", "component4", "errorCode", "errorMsg", FirebaseAnalytics.Param.METHOD, "result", "copy", "hashCode", "other", "equals", "I", "getErrorCode", "()I", "setErrorCode", "(I)V", "Ljava/lang/String;", "getErrorMsg", "()Ljava/lang/String;", "setErrorMsg", "(Ljava/lang/String;)V", "getMethod", "setMethod", "Lcom/google/gson/h;", "getResult", "()Lcom/google/gson/h;", "setResult", "(Lcom/google/gson/h;)V", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/google/gson/h;)V", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class TPRobotResponse {

    @c("error_code")
    private int errorCode;
    private String errorMsg;
    private String method;
    private h result;

    public TPRobotResponse(int i11, String str, String str2, h hVar) {
        this.errorCode = i11;
        this.errorMsg = str;
        this.method = str2;
        this.result = hVar;
    }

    public static /* synthetic */ TPRobotResponse copy$default(TPRobotResponse tPRobotResponse, int i11, String str, String str2, h hVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = tPRobotResponse.errorCode;
        }
        if ((i12 & 2) != 0) {
            str = tPRobotResponse.errorMsg;
        }
        if ((i12 & 4) != 0) {
            str2 = tPRobotResponse.method;
        }
        if ((i12 & 8) != 0) {
            hVar = tPRobotResponse.result;
        }
        return tPRobotResponse.copy(i11, str, str2, hVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final h getResult() {
        return this.result;
    }

    public final TPRobotResponse copy(int errorCode, String errorMsg, String method, h result) {
        return new TPRobotResponse(errorCode, errorMsg, method, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPRobotResponse)) {
            return false;
        }
        TPRobotResponse tPRobotResponse = (TPRobotResponse) other;
        return this.errorCode == tPRobotResponse.errorCode && j.c(this.errorMsg, tPRobotResponse.errorMsg) && j.c(this.method, tPRobotResponse.method) && j.c(this.result, tPRobotResponse.result);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getMethod() {
        return this.method;
    }

    public final h getResult() {
        return this.result;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.method;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        h hVar = this.result;
        return iHashCode3 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.errorCode == 0;
    }

    public final <R> Response<R> repack(R data) {
        return new Response<>(this.errorCode, this.method, data);
    }

    public final void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setResult(h hVar) {
        this.result = hVar;
    }

    public String toString() {
        return "#########" + this.method + "#########\r\nerrorCode:" + this.errorCode + "\r\nresult:" + this.result + SSLClient.NEW_LINE;
    }

    public TPRobotResponse() {
        this(0, null, null, null);
    }
}
