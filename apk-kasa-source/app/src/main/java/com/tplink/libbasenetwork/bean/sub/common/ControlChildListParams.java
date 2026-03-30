package com.tplink.libbasenetwork.bean.sub.common;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTSubBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u0004¢\u0006\u0002\u0010\u0007J\u001b\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u0004HÆ\u0003J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001a\b\u0002\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R#\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/tplink/libbasenetwork/bean/sub/common/ControlChildListParams;", ExifInterface.GPS_DIRECTION_TRUE, "", "requests", "", "Lcom/tplink/libbasenetwork/bean/sub/common/ChildRequestData;", "Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubRequest;", "(Ljava/util/List;)V", "getRequests", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ControlChildListParams<T> {
    private final List<ChildRequestData<IoTSubRequest<T>>> requests;

    public ControlChildListParams(List<ChildRequestData<IoTSubRequest<T>>> requests) {
        j.h(requests, "requests");
        this.requests = requests;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ControlChildListParams copy$default(ControlChildListParams controlChildListParams, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = controlChildListParams.requests;
        }
        return controlChildListParams.copy(list);
    }

    public final List<ChildRequestData<IoTSubRequest<T>>> component1() {
        return this.requests;
    }

    public final ControlChildListParams<T> copy(List<ChildRequestData<IoTSubRequest<T>>> requests) {
        j.h(requests, "requests");
        return new ControlChildListParams<>(requests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ControlChildListParams) && j.c(this.requests, ((ControlChildListParams) other).requests);
    }

    public final List<ChildRequestData<IoTSubRequest<T>>> getRequests() {
        return this.requests;
    }

    public int hashCode() {
        return this.requests.hashCode();
    }

    public String toString() {
        return "ControlChildListParams(requests=" + this.requests + ')';
    }
}
