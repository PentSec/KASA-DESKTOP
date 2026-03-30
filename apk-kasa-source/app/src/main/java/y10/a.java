package y10;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import ze0.q;

/* JADX INFO: compiled from: KasaProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/kasahome/deviceRequest")
public class a implements iKasaProvider {
    private LightState f0(ALKasaDevice aLKasaDevice) {
        DeviceState deviceState;
        DeviceContextImpl deviceContext = aLKasaDevice.getDeviceContext();
        if (deviceContext == null || (deviceState = deviceContext.getDeviceState()) == null || !(deviceState instanceof LightDeviceState)) {
            return null;
        }
        return ((LightDeviceState) deviceState).getLightState();
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider
    public ze0.a F(BaseALIoTDevice baseALIoTDevice, DeviceLightingEffect deviceLightingEffect) {
        return ((baseALIoTDevice instanceof ALKasaDevice) && ((ALKasaDevice) baseALIoTDevice).isKasaBulb()) ? ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).V(deviceLightingEffect) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider
    public ze0.a H(BaseALIoTDevice baseALIoTDevice, LightStateBean lightStateBean) {
        if (baseALIoTDevice instanceof ALKasaDevice) {
            ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
            if (aLKasaDevice.isKasaBulb() || aLKasaDevice.isKasaDimmer()) {
                KasaProviderRepository kasaProviderRepository = (KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class);
                LightState lightState = new LightState();
                lightState.setRelayState(1);
                lightState.setBrightness(Integer.valueOf(lightStateBean.getBrightness()));
                lightState.setColorTemperature(Integer.valueOf(lightStateBean.getColorTemp()));
                lightState.setHue(Integer.valueOf(lightStateBean.getHue()));
                lightState.setSaturation(Integer.valueOf(lightStateBean.getSaturation()));
                kasaProviderRepository.G0(aLKasaDevice.getDeviceContext(), lightState).L0();
            }
        }
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        qb0.a.b("KasaProvider syncComponentInfoAndDeviceInfo deviceId=" + baseALIoTDevice.getDeviceId());
        return ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).syncComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        if (baseALIoTDevice instanceof ALKasaDevice) {
            ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
            if (aLKasaDevice.isKasaPlug()) {
                return ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).F0(z11);
            }
            if (aLKasaDevice.isKasaBulb()) {
                return ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).E0(aLKasaDevice.getDeviceContext(), z11);
            }
            if (aLKasaDevice.isKasaREPlug()) {
                return ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).I0(z11);
            }
        }
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider
    public ze0.a a(BaseALIoTDevice baseALIoTDevice, int i11) {
        LightState lightState;
        if (baseALIoTDevice instanceof ALKasaDevice) {
            ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
            if (aLKasaDevice.isKasaBulb() || aLKasaDevice.isKasaDimmer()) {
                KasaProviderRepository kasaProviderRepository = (KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class);
                if (aLKasaDevice.getDeviceContext().getDeviceState() instanceof LightDeviceState) {
                    lightState = f0(aLKasaDevice);
                    if (lightState != null) {
                        lightState.setBrightness(Integer.valueOf(i11));
                    }
                } else {
                    lightState = new LightState();
                    lightState.setBrightness(Integer.valueOf(i11));
                }
                kasaProviderRepository.G0(aLKasaDevice.getDeviceContext(), lightState).L0();
            }
        }
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> a0(BaseALIoTDevice baseALIoTDevice) {
        return ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).refreshComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> g(BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice instanceof ALKasaDevice ? ((KasaProviderRepository) d.f(baseALIoTDevice.getDeviceIdMD5(), KasaProviderRepository.class)).y0((ALKasaDevice) baseALIoTDevice) : q.h0(Boolean.FALSE);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.e("KasaProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }
}
