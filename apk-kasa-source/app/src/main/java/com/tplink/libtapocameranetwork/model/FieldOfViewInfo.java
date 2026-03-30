package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FieldOfViewInfo;", "", "hFieldOfView", "", "vFieldOfView", "dFieldOfView", "(III)V", "getDFieldOfView", "()I", "setDFieldOfView", "(I)V", "getHFieldOfView", "setHFieldOfView", "getVFieldOfView", "setVFieldOfView", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FieldOfViewInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("d_fov")
    private int dFieldOfView;

    @z3.c("h_fov")
    private int hFieldOfView;

    @z3.c("v_fov")
    private int vFieldOfView;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FieldOfViewInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/FieldOfViewInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<FieldOfViewInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ FieldOfViewInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public FieldOfViewInfo fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_MOTOR_FOV.getValue())) {
                Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
                if (it.hasNext()) {
                    return (FieldOfViewInfo) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), FieldOfViewInfo.class);
                }
            }
            return null;
        }
    }

    public FieldOfViewInfo(int i11, int i12, int i13) {
        this.hFieldOfView = i11;
        this.vFieldOfView = i12;
        this.dFieldOfView = i13;
    }

    public static /* synthetic */ FieldOfViewInfo copy$default(FieldOfViewInfo fieldOfViewInfo, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = fieldOfViewInfo.hFieldOfView;
        }
        if ((i14 & 2) != 0) {
            i12 = fieldOfViewInfo.vFieldOfView;
        }
        if ((i14 & 4) != 0) {
            i13 = fieldOfViewInfo.dFieldOfView;
        }
        return fieldOfViewInfo.copy(i11, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHFieldOfView() {
        return this.hFieldOfView;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVFieldOfView() {
        return this.vFieldOfView;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDFieldOfView() {
        return this.dFieldOfView;
    }

    public final FieldOfViewInfo copy(int hFieldOfView, int vFieldOfView, int dFieldOfView) {
        return new FieldOfViewInfo(hFieldOfView, vFieldOfView, dFieldOfView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldOfViewInfo)) {
            return false;
        }
        FieldOfViewInfo fieldOfViewInfo = (FieldOfViewInfo) other;
        return this.hFieldOfView == fieldOfViewInfo.hFieldOfView && this.vFieldOfView == fieldOfViewInfo.vFieldOfView && this.dFieldOfView == fieldOfViewInfo.dFieldOfView;
    }

    public final int getDFieldOfView() {
        return this.dFieldOfView;
    }

    public final int getHFieldOfView() {
        return this.hFieldOfView;
    }

    public final int getVFieldOfView() {
        return this.vFieldOfView;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.hFieldOfView) * 31) + Integer.hashCode(this.vFieldOfView)) * 31) + Integer.hashCode(this.dFieldOfView);
    }

    public final void setDFieldOfView(int i11) {
        this.dFieldOfView = i11;
    }

    public final void setHFieldOfView(int i11) {
        this.hFieldOfView = i11;
    }

    public final void setVFieldOfView(int i11) {
        this.vFieldOfView = i11;
    }

    public String toString() {
        return "FieldOfViewInfo(hFieldOfView=" + this.hFieldOfView + ", vFieldOfView=" + this.vFieldOfView + ", dFieldOfView=" + this.dFieldOfView + ')';
    }
}
