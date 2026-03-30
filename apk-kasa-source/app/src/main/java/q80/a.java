package q80;

import android.content.Context;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider;
import ze0.q;

/* JADX INFO: compiled from: EmptyTapoIoTProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iTapoIoTProvider {
    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a B(BaseALIoTDevice baseALIoTDevice, TemperatureCorrectionBean temperatureCorrectionBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a C(BaseALIoTDevice baseALIoTDevice, ScreenSettingBean screenSettingBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ShutdownInfoBean> E(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new ShutdownInfoBean(false, null, null, null, null));
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ProgressCalibrationInfoResult> G(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new ProgressCalibrationInfoResult(1));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        qb0.a.b("EmptyTapoIoTProvider syncComponentInfoAndDeviceInfo");
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ScreenSettingBean> N(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new ScreenSettingBean(null));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a U(BaseALIoTDevice baseALIoTDevice, FrostProtectionBean frostProtectionBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<SmartControlSchedule> Z(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new SmartControlSchedule(null, null));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> a0(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a b0(BaseALIoTDevice baseALIoTDevice, ShutdownInfoBean shutdownInfoBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ChildProtectionBean> c(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new ChildProtectionBean(false));
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a d(BaseALIoTDevice baseALIoTDevice, ChildProtectionBean childProtectionBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a d0(BaseALIoTDevice baseALIoTDevice, SmartControlSchedule smartControlSchedule) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<NightModeInfo> e(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new NightModeInfo(null, null));
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a e0(BaseALIoTDevice baseALIoTDevice) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> g(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyTapoIoTProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a j(BaseALIoTDevice baseALIoTDevice, NightModeInfo nightModeInfo) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ThingFirmware> m(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new ThingFirmware());
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<TemperatureCorrectionBean> o(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new TemperatureCorrectionBean(false, 0, "", false));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(Boolean.FALSE);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a y(BaseALIoTDevice baseALIoTDevice, int i11) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<FrostProtectionBean> z(BaseALIoTDevice baseALIoTDevice) {
        return q.h0(new FrostProtectionBean(0, DesiredStates.TEMP_UNIT_CELSIUS));
    }
}
