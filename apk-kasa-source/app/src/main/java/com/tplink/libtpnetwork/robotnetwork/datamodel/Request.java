package com.tplink.libtpnetwork.robotnetwork.datamodel;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataParse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015J6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Request;", ExifInterface.GPS_DIRECTION_TRUE, "", FirebaseAnalytics.Param.METHOD, "", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Method;", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Method;Ljava/lang/Object;)V", "requestID", "", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Method;Ljava/lang/Object;Ljava/lang/Long;)V", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Long;)V", "getMethod", "()Ljava/lang/String;", "getParams", "()Ljava/lang/Object;", "setParams", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getRequestID", "()Ljava/lang/Long;", "setRequestID", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Long;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Request;", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Request<T> {
    private final String method;
    private T params;
    private transient Long requestID;

    public Request(String method, T t11, Long l11) {
        j.h(method, "method");
        this.method = method;
        this.params = t11;
        this.requestID = l11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Request copy$default(Request request, String str, Object obj, Long l11, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = request.method;
        }
        if ((i11 & 2) != 0) {
            obj = request.params;
        }
        if ((i11 & 4) != 0) {
            l11 = request.requestID;
        }
        return request.copy(str, obj, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    public final T component2() {
        return this.params;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRequestID() {
        return this.requestID;
    }

    public final Request<T> copy(String method, T params, Long requestID) {
        j.h(method, "method");
        return new Request<>(method, params, requestID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Request)) {
            return false;
        }
        Request request = (Request) other;
        return j.c(this.method, request.method) && j.c(this.params, request.params) && j.c(this.requestID, request.requestID);
    }

    public final String getMethod() {
        return this.method;
    }

    public final T getParams() {
        return this.params;
    }

    public final Long getRequestID() {
        return this.requestID;
    }

    public int hashCode() {
        int iHashCode = this.method.hashCode() * 31;
        T t11 = this.params;
        int iHashCode2 = (iHashCode + (t11 == null ? 0 : t11.hashCode())) * 31;
        Long l11 = this.requestID;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setParams(T t11) {
        this.params = t11;
    }

    public final void setRequestID(Long l11) {
        this.requestID = l11;
    }

    public String toString() {
        return "Request(method=" + this.method + ", params=" + this.params + ", requestID=" + this.requestID + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Request(String method, T t11) {
        this(method, t11, (Long) null);
        j.h(method, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Request(Method method, T t11) {
        this(method.getValue(), t11, (Long) null);
        j.h(method, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Request(Method method, T t11, Long l11) {
        this(method.getValue(), t11, l11);
        j.h(method, "method");
    }
}
