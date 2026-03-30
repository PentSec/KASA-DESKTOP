package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MotorAngleRange;", "", "xAngleRange", "", "yAngleRange", "(II)V", "getXAngleRange", "()I", "setXAngleRange", "(I)V", "getYAngleRange", "setYAngleRange", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MotorAngleRange {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("x_angle_range")
    private int xAngleRange;

    @z3.c("y_angle_range")
    private int yAngleRange;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MotorAngleRange$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/MotorAngleRange;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<MotorAngleRange> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ MotorAngleRange fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public MotorAngleRange fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_MOTOR_ANGLE_RANGE.getValue())) {
                Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
                if (it.hasNext()) {
                    return (MotorAngleRange) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), MotorAngleRange.class);
                }
            }
            return null;
        }
    }

    public MotorAngleRange(int i11, int i12) {
        this.xAngleRange = i11;
        this.yAngleRange = i12;
    }

    public static /* synthetic */ MotorAngleRange copy$default(MotorAngleRange motorAngleRange, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = motorAngleRange.xAngleRange;
        }
        if ((i13 & 2) != 0) {
            i12 = motorAngleRange.yAngleRange;
        }
        return motorAngleRange.copy(i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getXAngleRange() {
        return this.xAngleRange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getYAngleRange() {
        return this.yAngleRange;
    }

    public final MotorAngleRange copy(int xAngleRange, int yAngleRange) {
        return new MotorAngleRange(xAngleRange, yAngleRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotorAngleRange)) {
            return false;
        }
        MotorAngleRange motorAngleRange = (MotorAngleRange) other;
        return this.xAngleRange == motorAngleRange.xAngleRange && this.yAngleRange == motorAngleRange.yAngleRange;
    }

    public final int getXAngleRange() {
        return this.xAngleRange;
    }

    public final int getYAngleRange() {
        return this.yAngleRange;
    }

    public int hashCode() {
        return (Integer.hashCode(this.xAngleRange) * 31) + Integer.hashCode(this.yAngleRange);
    }

    public final void setXAngleRange(int i11) {
        this.xAngleRange = i11;
    }

    public final void setYAngleRange(int i11) {
        this.yAngleRange = i11;
    }

    public String toString() {
        return "MotorAngleRange(xAngleRange=" + this.xAngleRange + ", yAngleRange=" + this.yAngleRange + ')';
    }
}
