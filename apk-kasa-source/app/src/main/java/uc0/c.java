package uc0;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpstreampreconnect.bean.NatBean;

/* JADX INFO: compiled from: CameraVodConnectionCreator.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: compiled from: CameraVodConnectionCreator.java */
    static class a implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f90754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f90755b;

        a(final d val$vodConnectionCallback, final e val$connection) {
            this.f90754a = val$vodConnectionCallback;
            this.f90755b = val$connection;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            c.c(this.f90754a, natBean);
            e eVar = this.f90755b;
            if (eVar != null) {
                eVar.e(this.f90754a);
            }
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            c.c(this.f90754a, natBean);
            e eVar = this.f90755b;
            if (eVar != null) {
                eVar.n(this.f90754a);
                this.f90755b.l(natBean);
            }
        }
    }

    public static void b(final String deviceIdMD5, int connectionType, long startTime, long endTime, int[] eventType, boolean supprotFilter, final e vodConnectionCallback) {
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE == null) {
            NatBean natBean = new NatBean();
            natBean.setDeviceIdMD5(deviceIdMD5);
            vodConnectionCallback.l(natBean);
            return;
        }
        d dVar = new d(deviceIdMD5, DeviceModel.fromValue(tPMediaDeviceE.getModel()));
        dVar.setBitStreamType(BitStreamType.MAIN_HD);
        dVar.setConnectionType(connectionType);
        dVar.setStartTime(startTime);
        dVar.setEndTime(endTime);
        dVar.setEventType(eventType);
        dVar.setSupprotFilter(supprotFilter);
        db0.a.d().a(dVar, new a(dVar, vodConnectionCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(d connection, NatBean natBean) {
        connection.setIp(natBean.getIp());
        connection.setPort(natBean.getPort());
    }
}
