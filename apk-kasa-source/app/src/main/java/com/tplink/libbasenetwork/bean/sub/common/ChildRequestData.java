package com.tplink.libbasenetwork.bean.sub.common;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: IoTSubBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\r\u001a\u00020\u0005HÆ\u0003J(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/libbasenetwork/bean/sub/common/ChildRequestData;", ExifInterface.GPS_DIRECTION_TRUE, "", "requestData", "device_id", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getDevice_id", "()Ljava/lang/String;", "getRequestData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/tplink/libbasenetwork/bean/sub/common/ChildRequestData;", "equals", "", "other", "hashCode", "", "toString", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChildRequestData<T> {
    private final String device_id;

    @c("requestData")
    private final T requestData;

    public ChildRequestData(T t11, String device_id) {
        j.h(device_id, "device_id");
        this.requestData = t11;
        this.device_id = device_id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChildRequestData copy$default(ChildRequestData childRequestData, Object obj, String str, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = childRequestData.requestData;
        }
        if ((i11 & 2) != 0) {
            str = childRequestData.device_id;
        }
        return childRequestData.copy(obj, str);
    }

    public final T component1() {
        return this.requestData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDevice_id() {
        return this.device_id;
    }

    public final ChildRequestData<T> copy(T requestData, String device_id) {
        j.h(device_id, "device_id");
        return new ChildRequestData<>(requestData, device_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildRequestData)) {
            return false;
        }
        ChildRequestData childRequestData = (ChildRequestData) other;
        return j.c(this.requestData, childRequestData.requestData) && j.c(this.device_id, childRequestData.device_id);
    }

    public final String getDevice_id() {
        return this.device_id;
    }

    public final T getRequestData() {
        return this.requestData;
    }

    public int hashCode() {
        T t11 = this.requestData;
        return ((t11 == null ? 0 : t11.hashCode()) * 31) + this.device_id.hashCode();
    }

    public String toString() {
        return "ChildRequestData(requestData=" + this.requestData + ", device_id=" + this.device_id + ')';
    }
}
