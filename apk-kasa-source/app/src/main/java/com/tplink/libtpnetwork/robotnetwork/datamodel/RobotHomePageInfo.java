package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplinkra.iot.device.AbstractDevice;
import e90.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotHomePageInfo;", "", "deviceInfo", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "component", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "(Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;)V", "getComponent", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "setComponent", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;)V", AbstractDevice.getDeviceInfo, "()Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "setDeviceInfo", "(Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotHomePageInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RobotComponent component;
    private RobotBaseDeviceInfo deviceInfo;

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotHomePageInfo$Companion;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ParseFromMultipleResponse;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotHomePageInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleResponse;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements ParseFromMultipleResponse<RobotHomePageInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.ParseFromMultipleResponse
        public RobotHomePageInfo fromMultipleResponse(MultipleResponse response) {
            RobotHomePageInfo robotHomePageInfo = new RobotHomePageInfo(null, null);
            List<Response<?>> responses = response != null ? response.getResponses() : null;
            if (responses != null) {
                for (Response<?> response2 : responses) {
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_DEVICE_INFO.getValue())) {
                        robotHomePageInfo.setDeviceInfo((RobotBaseDeviceInfo) g.p(response2.getResult(), RobotBaseDeviceInfo.class));
                    } else if (j.c(method, Method.GET_COMPONENT_LIST.getValue())) {
                        robotHomePageInfo.setComponent((RobotComponent) g.p(response2.getResult(), RobotComponent.class));
                    }
                }
            }
            return robotHomePageInfo;
        }
    }

    public RobotHomePageInfo(RobotBaseDeviceInfo robotBaseDeviceInfo, RobotComponent robotComponent) {
        this.deviceInfo = robotBaseDeviceInfo;
        this.component = robotComponent;
    }

    public static /* synthetic */ RobotHomePageInfo copy$default(RobotHomePageInfo robotHomePageInfo, RobotBaseDeviceInfo robotBaseDeviceInfo, RobotComponent robotComponent, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            robotBaseDeviceInfo = robotHomePageInfo.deviceInfo;
        }
        if ((i11 & 2) != 0) {
            robotComponent = robotHomePageInfo.component;
        }
        return robotHomePageInfo.copy(robotBaseDeviceInfo, robotComponent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RobotBaseDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RobotComponent getComponent() {
        return this.component;
    }

    public final RobotHomePageInfo copy(RobotBaseDeviceInfo deviceInfo, RobotComponent component) {
        return new RobotHomePageInfo(deviceInfo, component);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotHomePageInfo)) {
            return false;
        }
        RobotHomePageInfo robotHomePageInfo = (RobotHomePageInfo) other;
        return j.c(this.deviceInfo, robotHomePageInfo.deviceInfo) && j.c(this.component, robotHomePageInfo.component);
    }

    public final RobotComponent getComponent() {
        return this.component;
    }

    public final RobotBaseDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public int hashCode() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.deviceInfo;
        int iHashCode = (robotBaseDeviceInfo == null ? 0 : robotBaseDeviceInfo.hashCode()) * 31;
        RobotComponent robotComponent = this.component;
        return iHashCode + (robotComponent != null ? robotComponent.hashCode() : 0);
    }

    public final void setComponent(RobotComponent robotComponent) {
        this.component = robotComponent;
    }

    public final void setDeviceInfo(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        this.deviceInfo = robotBaseDeviceInfo;
    }

    public String toString() {
        return "RobotHomePageInfo(deviceInfo=" + this.deviceInfo + ", component=" + this.component + ')';
    }
}
