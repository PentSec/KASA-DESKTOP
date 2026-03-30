package u80;

import android.content.Context;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.iprovider.tapo.robot.iTapoRobotProvider;
import ze0.q;

/* JADX INFO: compiled from: EmptyTapoRobotProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iTapoRobotProvider {
    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        return q.K();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> a0(BaseALIoTDevice baseALIoTDevice) {
        return q.K();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> g(BaseALIoTDevice baseALIoTDevice) {
        return q.K();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyTapoRobotProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        return q.K();
    }
}
