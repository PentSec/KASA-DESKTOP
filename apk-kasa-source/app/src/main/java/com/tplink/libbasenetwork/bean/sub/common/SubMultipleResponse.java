package com.tplink.libbasenetwork.bean.sub.common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTSubBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/libbasenetwork/bean/sub/common/SubMultipleResponse;", "", "responses", "", "Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubResponse;", "(Ljava/util/List;)V", "getResponses", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SubMultipleResponse {
    private final List<IoTSubResponse<?>> responses;

    /* JADX WARN: Multi-variable type inference failed */
    public SubMultipleResponse(List<? extends IoTSubResponse<?>> responses) {
        j.h(responses, "responses");
        this.responses = responses;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubMultipleResponse copy$default(SubMultipleResponse subMultipleResponse, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = subMultipleResponse.responses;
        }
        return subMultipleResponse.copy(list);
    }

    public final List<IoTSubResponse<?>> component1() {
        return this.responses;
    }

    public final SubMultipleResponse copy(List<? extends IoTSubResponse<?>> responses) {
        j.h(responses, "responses");
        return new SubMultipleResponse(responses);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SubMultipleResponse) && j.c(this.responses, ((SubMultipleResponse) other).responses);
    }

    public final List<IoTSubResponse<?>> getResponses() {
        return this.responses;
    }

    public int hashCode() {
        return this.responses.hashCode();
    }

    public String toString() {
        return "SubMultipleResponse(responses=" + this.responses + ')';
    }
}
