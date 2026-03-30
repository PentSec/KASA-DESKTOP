package i20;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoCameraProvider;
import ze0.q;

/* JADX INFO: compiled from: TapoCameraProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapocamerahome/deviceRequest")
public class a implements iTapoCameraProvider {
    private CommonCameraRepository f0(BaseALIoTDevice baseALIoTDevice) {
        qb0.a.b("TapoCameraProvider syncComponentInfoAndDeviceInfo deviceId=" + baseALIoTDevice.getDeviceId());
        return (CommonCameraRepository) d.e(baseALIoTDevice.getDeviceIdMD5(), CommonCameraRepository.class);
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        return f0(baseALIoTDevice).syncComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        return ze0.a.e();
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
        qb0.a.b("TapoCameraProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        return f0(baseALIoTDevice).loginDevice();
    }
}
