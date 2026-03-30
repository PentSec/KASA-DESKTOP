package com.tplink.libtapocameranetwork.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PatrolInfoContent;", "", "errorCode", "", FirebaseAnalytics.Param.METHOD, "result", "Lcom/tplink/libtapocameranetwork/model/PatrolInfoWrapperList;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/libtapocameranetwork/model/PatrolInfoWrapperList;)V", "getErrorCode", "()Ljava/lang/String;", "setErrorCode", "(Ljava/lang/String;)V", "getMethod", "setMethod", "getResult", "()Lcom/tplink/libtapocameranetwork/model/PatrolInfoWrapperList;", "setResult", "(Lcom/tplink/libtapocameranetwork/model/PatrolInfoWrapperList;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PatrolInfoContent {

    @z3.c("error_code")
    private String errorCode;

    @z3.c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @z3.c("result")
    private PatrolInfoWrapperList result;

    public PatrolInfoContent(String str, String str2, PatrolInfoWrapperList patrolInfoWrapperList) {
        this.errorCode = str;
        this.method = str2;
        this.result = patrolInfoWrapperList;
    }

    public static /* synthetic */ PatrolInfoContent copy$default(PatrolInfoContent patrolInfoContent, String str, String str2, PatrolInfoWrapperList patrolInfoWrapperList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = patrolInfoContent.errorCode;
        }
        if ((i11 & 2) != 0) {
            str2 = patrolInfoContent.method;
        }
        if ((i11 & 4) != 0) {
            patrolInfoWrapperList = patrolInfoContent.result;
        }
        return patrolInfoContent.copy(str, str2, patrolInfoWrapperList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PatrolInfoWrapperList getResult() {
        return this.result;
    }

    public final PatrolInfoContent copy(String errorCode, String method, PatrolInfoWrapperList result) {
        return new PatrolInfoContent(errorCode, method, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PatrolInfoContent)) {
            return false;
        }
        PatrolInfoContent patrolInfoContent = (PatrolInfoContent) other;
        return j.c(this.errorCode, patrolInfoContent.errorCode) && j.c(this.method, patrolInfoContent.method) && j.c(this.result, patrolInfoContent.result);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getMethod() {
        return this.method;
    }

    public final PatrolInfoWrapperList getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.errorCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.method;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PatrolInfoWrapperList patrolInfoWrapperList = this.result;
        return iHashCode2 + (patrolInfoWrapperList != null ? patrolInfoWrapperList.hashCode() : 0);
    }

    public final void setErrorCode(String str) {
        this.errorCode = str;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setResult(PatrolInfoWrapperList patrolInfoWrapperList) {
        this.result = patrolInfoWrapperList;
    }

    public String toString() {
        return "PatrolInfoContent(errorCode=" + this.errorCode + ", method=" + this.method + ", result=" + this.result + ')';
    }
}
