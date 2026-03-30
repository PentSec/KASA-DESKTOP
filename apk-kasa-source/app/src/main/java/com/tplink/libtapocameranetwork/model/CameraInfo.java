package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraInfo;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "basicInfo", "Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "systemInfo", "Lcom/tplink/libtapocameranetwork/model/SystemInfo;", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;Lcom/tplink/libtapocameranetwork/model/SystemInfo;)V", "getBasicInfo", "()Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "getSystemInfo", "()Lcom/tplink/libtapocameranetwork/model/SystemInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CameraInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BasicInfo basicInfo;
    private final SystemInfo systemInfo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/CameraInfo;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<CameraInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ CameraInfo fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public CameraInfo fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_DEVICE_INFO.getValue())) {
                return new CameraInfo(response.getResult());
            }
            return null;
        }
    }

    public CameraInfo(BasicInfo basicInfo, SystemInfo systemInfo) {
        this.basicInfo = basicInfo;
        this.systemInfo = systemInfo;
    }

    public static /* synthetic */ CameraInfo copy$default(CameraInfo cameraInfo, BasicInfo basicInfo, SystemInfo systemInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            basicInfo = cameraInfo.basicInfo;
        }
        if ((i11 & 2) != 0) {
            systemInfo = cameraInfo.systemInfo;
        }
        return cameraInfo.copy(basicInfo, systemInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SystemInfo getSystemInfo() {
        return this.systemInfo;
    }

    public final CameraInfo copy(BasicInfo basicInfo, SystemInfo systemInfo) {
        return new CameraInfo(basicInfo, systemInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraInfo)) {
            return false;
        }
        CameraInfo cameraInfo = (CameraInfo) other;
        return j.c(this.basicInfo, cameraInfo.basicInfo) && j.c(this.systemInfo, cameraInfo.systemInfo);
    }

    public final BasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public final SystemInfo getSystemInfo() {
        return this.systemInfo;
    }

    public int hashCode() {
        BasicInfo basicInfo = this.basicInfo;
        int iHashCode = (basicInfo == null ? 0 : basicInfo.hashCode()) * 31;
        SystemInfo systemInfo = this.systemInfo;
        return iHashCode + (systemInfo != null ? systemInfo.hashCode() : 0);
    }

    public String toString() {
        return "CameraInfo(basicInfo=" + this.basicInfo + ", systemInfo=" + this.systemInfo + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraInfo(Wrappers wrappers) {
        this((BasicInfo) Model.typeCast(wrappers, BasicInfo.class), (SystemInfo) Model.typeCast(wrappers, SystemInfo.class));
        j.h(wrappers, "wrappers");
    }
}
