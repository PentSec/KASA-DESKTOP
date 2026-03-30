package bw;

import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import g80.q;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import vv.c;
import w10.e;

/* JADX INFO: compiled from: CameraFirstShowUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Lbw/a;", "", "", "deviceIdMd5", "Lcom/tplink/libtapocameranetwork/bean/DeviceModel;", "model", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1522a = new a();

    private a() {
    }

    public static final boolean a(String deviceIdMd5, DeviceModel model) {
        ALCameraDevice cameraDevice;
        j.e(deviceIdMd5);
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(deviceIdMd5);
        if (tPCameraDeviceContextY0 == null || (cameraDevice = tPCameraDeviceContextY0.getCameraDevice()) == null || !cameraDevice.isUserRoleTypeDevice()) {
            return (c.J(model) || c.K(model) || c.L(model) || c.M(model) || c.P(model) || c.O(model) || c.Q(model) || c.R(model) || c.S(model) || c.N(model)) && e.g(deviceIdMd5) && !q.b(deviceIdMd5) && q.a();
        }
        return false;
    }
}
