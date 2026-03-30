package com.tplink.libtapocameranetwork.model;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Base.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PassThroughRequestData;", ExifInterface.GPS_DIRECTION_TRUE, "", "requestData", "deviceId", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getRequestData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/PassThroughRequestData;", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PassThroughRequestData<T> {
    private final String deviceId;
    private final T requestData;

    public PassThroughRequestData(T t11, String str) {
        this.requestData = t11;
        this.deviceId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassThroughRequestData copy$default(PassThroughRequestData passThroughRequestData, Object obj, String str, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = passThroughRequestData.requestData;
        }
        if ((i11 & 2) != 0) {
            str = passThroughRequestData.deviceId;
        }
        return passThroughRequestData.copy(obj, str);
    }

    public final T component1() {
        return this.requestData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final PassThroughRequestData<T> copy(T requestData, String deviceId) {
        return new PassThroughRequestData<>(requestData, deviceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassThroughRequestData)) {
            return false;
        }
        PassThroughRequestData passThroughRequestData = (PassThroughRequestData) other;
        return j.c(this.requestData, passThroughRequestData.requestData) && j.c(this.deviceId, passThroughRequestData.deviceId);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final T getRequestData() {
        return this.requestData;
    }

    public int hashCode() {
        T t11 = this.requestData;
        int iHashCode = (t11 == null ? 0 : t11.hashCode()) * 31;
        String str = this.deviceId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PassThroughRequestData(requestData=" + this.requestData + ", deviceId=" + this.deviceId + ')';
    }
}
