package dc;

import com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol.PanTiltControlComponentView;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ub.b;

/* JADX INFO: compiled from: PanTiltCameraControlPanelDependency.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0013"}, d2 = {"Ldc/a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "a", "Lcom/tplinkra/iot/devices/DeviceContext;", "b", "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lub/b;", "Lub/b;", "()Lub/b;", "activityEventContainerDelegate", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "c", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "()Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "moveListener", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;Lub/b;Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b activityEventContainerDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PanTiltControlComponentView.b moveListener;

    public a(DeviceContext deviceContext, b activityEventContainerDelegate, PanTiltControlComponentView.b moveListener) {
        j.h(deviceContext, "deviceContext");
        j.h(activityEventContainerDelegate, "activityEventContainerDelegate");
        j.h(moveListener, "moveListener");
        this.deviceContext = deviceContext;
        this.activityEventContainerDelegate = activityEventContainerDelegate;
        this.moveListener = moveListener;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getActivityEventContainerDelegate() {
        return this.activityEventContainerDelegate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PanTiltControlComponentView.b getMoveListener() {
        return this.moveListener;
    }
}
