package e30;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider;

/* JADX INFO: compiled from: TapoBulbProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapoiotbulb/deviceRequest")
public class a implements iTapoBulbProvider {
    private BulbRepository f0(BaseALIoTDevice baseALIoTDevice) {
        return (BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), BulbRepository.class);
    }

    private LightStripRepository g0(BaseALIoTDevice baseALIoTDevice) {
        return (LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), LightStripRepository.class);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a a(BaseALIoTDevice baseALIoTDevice, int i11) {
        if (baseALIoTDevice.isTapoLightStrip()) {
            return baseALIoTDevice.getLocalIoTDevice() instanceof IoTLightStripDevice ? ((IoTLightStripDevice) baseALIoTDevice.getLocalIoTDevice()).isLightingEffectEnabled() : false ? g0(baseALIoTDevice).q3(i11, true) : g0(baseALIoTDevice).X2(i11, true);
        }
        return baseALIoTDevice.isTapoBulb() ? f0(baseALIoTDevice).x2(i11) : ze0.a.e();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("TapoBulbProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a n(BaseALIoTDevice baseALIoTDevice, AutoLightBean autoLightBean) {
        return baseALIoTDevice.isTapoLightStrip() ? g0(baseALIoTDevice).U2(autoLightBean) : baseALIoTDevice.isTapoBulb() ? f0(baseALIoTDevice).w2(autoLightBean) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a q(@NonNull BaseALIoTDevice baseALIoTDevice, @Nullable LightingEffectData lightingEffectData) {
        return (!baseALIoTDevice.isTapoLightStrip() || lightingEffectData == null) ? ze0.a.e() : g0(baseALIoTDevice).u3(lightingEffectData);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a s(BaseALIoTDevice baseALIoTDevice, LightStateBean lightStateBean) {
        return baseALIoTDevice.isTapoLightStrip() ? g0(baseALIoTDevice).m3(lightStateBean) : baseALIoTDevice.isTapoBulb() ? f0(baseALIoTDevice).C2(lightStateBean) : ze0.a.e();
    }
}
