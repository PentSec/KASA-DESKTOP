package com.tplink.libtpnetwork.robotnetwork.datamodel;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataParse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/PassThroughRequestData;", ExifInterface.GPS_DIRECTION_TRUE, "", "requestData", "(Ljava/lang/Object;)V", "getRequestData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/PassThroughRequestData;", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PassThroughRequestData<T> {
    private final T requestData;

    public PassThroughRequestData(T t11) {
        this.requestData = t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassThroughRequestData copy$default(PassThroughRequestData passThroughRequestData, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = passThroughRequestData.requestData;
        }
        return passThroughRequestData.copy(obj);
    }

    public final T component1() {
        return this.requestData;
    }

    public final PassThroughRequestData<T> copy(T requestData) {
        return new PassThroughRequestData<>(requestData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PassThroughRequestData) && j.c(this.requestData, ((PassThroughRequestData) other).requestData);
    }

    public final T getRequestData() {
        return this.requestData;
    }

    public int hashCode() {
        T t11 = this.requestData;
        if (t11 == null) {
            return 0;
        }
        return t11.hashCode();
    }

    public String toString() {
        return "PassThroughRequestData(requestData=" + this.requestData + ')';
    }
}
