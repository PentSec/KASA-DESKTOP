package com.tplink.libbasenetwork.bean.sub.common;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTSubBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubRequest;", ExifInterface.GPS_DIRECTION_TRUE, "", FirebaseAnalytics.Param.METHOD, "", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "getMethod", "()Ljava/lang/String;", "getParams", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubRequest;", "equals", "", "other", "hashCode", "", "toString", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IoTSubRequest<T> {
    private final String method;
    private final T params;

    public IoTSubRequest(String method, T t11) {
        j.h(method, "method");
        this.method = method;
        this.params = t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IoTSubRequest copy$default(IoTSubRequest ioTSubRequest, String str, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = ioTSubRequest.method;
        }
        if ((i11 & 2) != 0) {
            obj = ioTSubRequest.params;
        }
        return ioTSubRequest.copy(str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    public final T component2() {
        return this.params;
    }

    public final IoTSubRequest<T> copy(String method, T params) {
        j.h(method, "method");
        return new IoTSubRequest<>(method, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IoTSubRequest)) {
            return false;
        }
        IoTSubRequest ioTSubRequest = (IoTSubRequest) other;
        return j.c(this.method, ioTSubRequest.method) && j.c(this.params, ioTSubRequest.params);
    }

    public final String getMethod() {
        return this.method;
    }

    public final T getParams() {
        return this.params;
    }

    public int hashCode() {
        int iHashCode = this.method.hashCode() * 31;
        T t11 = this.params;
        return iHashCode + (t11 == null ? 0 : t11.hashCode());
    }

    public String toString() {
        return "IoTSubRequest(method=" + this.method + ", params=" + this.params + ')';
    }
}
