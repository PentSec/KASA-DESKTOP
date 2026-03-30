package t70;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.ArrayList;

/* JADX INFO: compiled from: CameraLiveConnectionCreator.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: compiled from: CameraLiveConnectionCreator.java */
    static class a implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f89998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f89999b;

        a(final d val$connectionCallback, final e val$connection) {
            this.f89998a = val$connectionCallback;
            this.f89999b = val$connection;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            this.f89998a.setUrl(SSLClient.HTTP_PREFIX.concat(natBean.getIp()).concat(SSLClient.COLON).concat(String.valueOf(natBean.getPort())).concat("/stream"));
            this.f89998a.setIp(natBean.getIp());
            this.f89998a.setPort(natBean.getPort());
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f89998a);
            this.f89999b.u(arrayList);
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f89998a);
            this.f89999b.r(natBean);
            this.f89999b.q(arrayList);
        }
    }

    /* JADX INFO: compiled from: CameraLiveConnectionCreator.java */
    static class b implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f90000a;

        b(final g val$callback) {
            this.f90000a = val$callback;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            v70.d.c("PreRelayConnection", StreamFinish.StreamFinishReason.FINISH);
            this.f90000a.finish();
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            v70.d.c("PreRelayConnection", StreamFinish.StreamFinishReason.FINISH);
            this.f90000a.finish();
        }
    }

    public static void a(String deviceIdMD5, int connectionType, e connectionCallback, BitStreamType resolutionType) {
        c(deviceIdMD5, connectionType, connectionCallback, resolutionType);
    }

    public static void b(final String deviceIdMD5, int connectionType, BitStreamType bitStreamType, @NonNull final g callback) {
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        d dVar = new d(deviceIdMD5, connectionType, 1, DeviceModel.fromValue(tPMediaDeviceE.getModel()));
        if (bitStreamType == null) {
            bitStreamType = n40.a.b(deviceIdMD5);
        }
        if (tPMediaDeviceE.isForceMainStream() && !tPMediaDeviceE.isSupportMinorStream()) {
            bitStreamType = BitStreamType.MAIN_HD;
            n40.a.e(deviceIdMD5, bitStreamType);
        }
        dVar.setBitStreamType(bitStreamType);
        dVar.setRelayPreConnection(true);
        db0.a.d().a(dVar, new b(callback));
    }

    private static void c(final String deviceIdMD5, int connectionType, @NonNull final e connectionCallback, BitStreamType bitStreamType) {
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE == null) {
            NatBean natBean = new NatBean();
            natBean.setDeviceIdMD5(deviceIdMD5);
            connectionCallback.r(natBean);
            return;
        }
        d dVar = new d(deviceIdMD5, connectionType, 1, DeviceModel.fromValue(tPMediaDeviceE.getModel()));
        if (bitStreamType == null) {
            bitStreamType = n40.a.b(deviceIdMD5);
        }
        if (tPMediaDeviceE.isForceMainStream() && !tPMediaDeviceE.isSupportMinorStream()) {
            bitStreamType = BitStreamType.MAIN_HD;
            n40.a.e(deviceIdMD5, bitStreamType);
        }
        dVar.setBitStreamType(bitStreamType);
        db0.a.d().a(dVar, new a(dVar, connectionCallback));
    }
}
