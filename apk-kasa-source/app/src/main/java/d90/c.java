package d90;

import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;

/* JADX INFO: compiled from: RobotIoTTransportParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends y80.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f74533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPRobotDeviceContext f74534b;

    public c(String str, TPRobotDeviceContext tPRobotDeviceContext) {
        this.f74533a = str;
        this.f74534b = tPRobotDeviceContext;
    }

    public String a() {
        return this.f74533a;
    }

    public TPRobotDeviceContext b() {
        return this.f74534b;
    }
}
