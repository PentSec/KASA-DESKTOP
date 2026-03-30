package com.tplink.libbasenetwork.bean.sub.common;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpmediastatistics.SSLClient;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: IoTSubBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000e\u0010\u0012\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000eJ4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\u0006\u0010\u0019\u001a\u00020\u0016J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u0000\"\u0004\b\u0001\u0010\u001b2\u0006\u0010\u001c\u001a\u0002H\u001b¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u0006H\u0016R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "errorCode", "", FirebaseAnalytics.Param.METHOD, "", "result", "(ILjava/lang/String;Ljava/lang/Object;)V", "getErrorCode", "()I", "getMethod", "()Ljava/lang/String;", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Object;)Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubResponse;", "equals", "", "other", "hashCode", "isSuccess", "repack", "R", "data", "(Ljava/lang/Object;)Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubResponse;", "toString", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IoTSubResponse<T> {

    @c("error_code")
    private final int errorCode;
    private final String method;
    private final T result;

    public IoTSubResponse(int i11, String str, T t11) {
        this.errorCode = i11;
        this.method = str;
        this.result = t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IoTSubResponse copy$default(IoTSubResponse ioTSubResponse, int i11, String str, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            i11 = ioTSubResponse.errorCode;
        }
        if ((i12 & 2) != 0) {
            str = ioTSubResponse.method;
        }
        if ((i12 & 4) != 0) {
            obj = ioTSubResponse.result;
        }
        return ioTSubResponse.copy(i11, str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    public final T component3() {
        return this.result;
    }

    public final IoTSubResponse<T> copy(int errorCode, String method, T result) {
        return new IoTSubResponse<>(errorCode, method, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IoTSubResponse)) {
            return false;
        }
        IoTSubResponse ioTSubResponse = (IoTSubResponse) other;
        return this.errorCode == ioTSubResponse.errorCode && j.c(this.method, ioTSubResponse.method) && j.c(this.result, ioTSubResponse.result);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getMethod() {
        return this.method;
    }

    public final T getResult() {
        return this.result;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.method;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t11 = this.result;
        return iHashCode2 + (t11 != null ? t11.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.errorCode == 0;
    }

    public final <R> IoTSubResponse<R> repack(R data) {
        return new IoTSubResponse<>(this.errorCode, this.method, data);
    }

    public String toString() {
        return "####-ChildControl-#####" + this.method + "#########\r\nerrorCode:" + this.errorCode + "\r\nresult:" + this.result + SSLClient.NEW_LINE;
    }
}
