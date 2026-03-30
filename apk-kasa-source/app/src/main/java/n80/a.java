package n80;

import android.content.Context;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import ze0.q;

/* JADX INFO: compiled from: EmptyKasaProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iKasaProvider {
    @Override // com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider
    public ze0.a F(BaseALIoTDevice baseALIoTDevice, DeviceLightingEffect deviceLightingEffect) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider
    public ze0.a H(BaseALIoTDevice baseALIoTDevice, LightStateBean lightStateBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider
    public ze0.a a(BaseALIoTDevice baseALIoTDevice, int i11) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> a0(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> g(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyKasaProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }
}
