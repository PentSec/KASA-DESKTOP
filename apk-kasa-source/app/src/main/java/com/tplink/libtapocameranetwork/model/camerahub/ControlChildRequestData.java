package com.tplink.libtapocameranetwork.model.camerahub;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0011\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0005\u001a\u00028\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/ControlChildRequestData;", ExifInterface.GPS_DIRECTION_TRUE, "", "deviceId", "", "requestData", "(Ljava/lang/String;Ljava/lang/Object;)V", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getRequestData", "()Ljava/lang/Object;", "setRequestData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/tplink/libtapocameranetwork/model/camerahub/ControlChildRequestData;", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ControlChildRequestData<T> {

    @c("device_id")
    private String deviceId;

    @c("request_data")
    private T requestData;

    public ControlChildRequestData(String deviceId, T t11) {
        j.h(deviceId, "deviceId");
        this.deviceId = deviceId;
        this.requestData = t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ControlChildRequestData copy$default(ControlChildRequestData controlChildRequestData, String str, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = controlChildRequestData.deviceId;
        }
        if ((i11 & 2) != 0) {
            obj = controlChildRequestData.requestData;
        }
        return controlChildRequestData.copy(str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final T component2() {
        return this.requestData;
    }

    public final ControlChildRequestData<T> copy(String deviceId, T requestData) {
        j.h(deviceId, "deviceId");
        return new ControlChildRequestData<>(deviceId, requestData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControlChildRequestData)) {
            return false;
        }
        ControlChildRequestData controlChildRequestData = (ControlChildRequestData) other;
        return j.c(this.deviceId, controlChildRequestData.deviceId) && j.c(this.requestData, controlChildRequestData.requestData);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final T getRequestData() {
        return this.requestData;
    }

    public int hashCode() {
        int iHashCode = this.deviceId.hashCode() * 31;
        T t11 = this.requestData;
        return iHashCode + (t11 == null ? 0 : t11.hashCode());
    }

    public final void setDeviceId(String str) {
        j.h(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setRequestData(T t11) {
        this.requestData = t11;
    }

    public String toString() {
        return "ControlChildRequestData(deviceId=" + this.deviceId + ", requestData=" + this.requestData + ')';
    }
}
