package f30;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import df0.g;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: TapoIoTWidgetApi.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static Drawable d(Context context, String str) {
        return k80.a.f80703l.V(context, str);
    }

    public static q<BrightnessPresetsBean> e(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (!baseALIoTDeviceW0.isTapoBulb()) {
            return q.h0(new BrightnessPresetsBean());
        }
        if (baseALIoTDeviceW0.isTapoLightStrip()) {
            LightStripRepository lightStripRepository = (LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, LightStripRepository.class);
            BrightnessPresetsBean value = lightStripRepository.O2().getValue();
            return value != null ? q.h0(value) : lightStripRepository.I2();
        }
        BulbRepository bulbRepository = (BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, BulbRepository.class);
        BrightnessPresetsBean value2 = bulbRepository.i2().getValue();
        return value2 != null ? q.h0(value2) : bulbRepository.Y1();
    }

    public static q<BrightnessPresetsBean> f(String str) {
        if (!TPIoTClientManager.W0(str).isTapoRemodelKasaDimmer()) {
            return q.h0(new BrightnessPresetsBean());
        }
        WiFiSwitchRepository wiFiSwitchRepository = (WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, WiFiSwitchRepository.class);
        BrightnessPresetsBean value = wiFiSwitchRepository.v3().getValue();
        return value != null ? q.h0(value) : wiFiSwitchRepository.R2();
    }

    public static boolean g(ALIoTDevice aLIoTDevice) {
        return aLIoTDevice.getLocalIoTDevice() != null && aLIoTDevice.getLocalIoTDevice().isSupportComponent(EnumIoTComponent.COLOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(r rVar) throws Exception {
        rVar.onNext(Boolean.TRUE);
        rVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(ALIoTDevice aLIoTDevice, boolean z11, final r rVar) throws Exception {
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).n1(aLIoTDevice.getDeviceIdMD5()).P(aLIoTDevice, z11).E(new df0.a() { // from class: f30.b
            @Override // df0.a
            public final void run() throws Exception {
                d.h(rVar);
            }
        }, new g() { // from class: f30.c
            @Override // df0.g
            public final void accept(Object obj) {
                rVar.onError((Throwable) obj);
            }
        });
    }

    public static ze0.a k(String str, AutoLightBean autoLightBean) {
        return ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, LightStripRepository.class)).U2(autoLightBean);
    }

    @SuppressLint({"CheckResult"})
    public static q<Boolean> l(final ALIoTDevice aLIoTDevice, final boolean z11) {
        return q.o(new s() { // from class: f30.a
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                d.j(aLIoTDevice, z11, rVar);
            }
        });
    }

    public static ze0.a m(String str, int i11) {
        return TPIoTClientManager.W0(str).isTapoProtocolSwitch() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, WiFiSwitchRepository.class)).X3(i11) : ze0.a.e();
    }

    public static ze0.a n(String str, LightStateBean lightStateBean) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0.isTapoRemodelKasaDimmer()) {
            return ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, WiFiSwitchRepository.class)).D3(lightStateBean.getBrightness());
        }
        if (!baseALIoTDeviceW0.isTapoBulb()) {
            return ze0.a.p(new Exception("device type is not match"));
        }
        if (!baseALIoTDeviceW0.isTapoLightStrip()) {
            return ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, BulbRepository.class)).C2(lightStateBean);
        }
        LightStripRepository lightStripRepository = (LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, LightStripRepository.class);
        return lightStateBean.getLightingEffectData() == null ? lightStripRepository.m3(lightStateBean) : lightStripRepository.u3(lightStateBean.getLightingEffectData());
    }
}
