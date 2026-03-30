package u80;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.iprovider.tapo.robot.iTapoRobotProvider;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotRepository;
import ze0.q;

/* JADX INFO: compiled from: TapoRobotProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/taporobothome/deviceRequest")
public class b implements iTapoRobotProvider {
    private RobotRepository f0(BaseALIoTDevice baseALIoTDevice) {
        return (RobotRepository) d.g(baseALIoTDevice.getDeviceIdMD5(), RobotRepository.class);
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        return f0(baseALIoTDevice).syncComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        return f0(baseALIoTDevice).V1(z11);
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> a0(BaseALIoTDevice baseALIoTDevice) {
        return f0(baseALIoTDevice).refreshComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> g(BaseALIoTDevice baseALIoTDevice) {
        return f0(baseALIoTDevice).reset();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("TapoRobotProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        return f0(baseALIoTDevice).loginDevice();
    }
}
