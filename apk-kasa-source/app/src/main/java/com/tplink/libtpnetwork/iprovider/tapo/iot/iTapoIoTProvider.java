package com.tplink.libtpnetwork.iprovider.tapo.iot;

import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import com.tplink.libtpnetwork.iprovider.base.iDeviceProvider;
import ze0.a;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface iTapoIoTProvider extends iDeviceProvider {
    a B(BaseALIoTDevice baseALIoTDevice, TemperatureCorrectionBean temperatureCorrectionBean);

    a C(BaseALIoTDevice baseALIoTDevice, ScreenSettingBean screenSettingBean);

    q<ShutdownInfoBean> E(BaseALIoTDevice baseALIoTDevice);

    q<ProgressCalibrationInfoResult> G(BaseALIoTDevice baseALIoTDevice);

    q<ScreenSettingBean> N(BaseALIoTDevice baseALIoTDevice);

    a U(BaseALIoTDevice baseALIoTDevice, FrostProtectionBean frostProtectionBean);

    q<SmartControlSchedule> Z(BaseALIoTDevice baseALIoTDevice);

    a b0(BaseALIoTDevice baseALIoTDevice, ShutdownInfoBean shutdownInfoBean);

    q<ChildProtectionBean> c(BaseALIoTDevice baseALIoTDevice);

    a d(BaseALIoTDevice baseALIoTDevice, ChildProtectionBean childProtectionBean);

    a d0(BaseALIoTDevice baseALIoTDevice, SmartControlSchedule smartControlSchedule);

    q<NightModeInfo> e(BaseALIoTDevice baseALIoTDevice);

    a e0(BaseALIoTDevice baseALIoTDevice);

    a j(BaseALIoTDevice baseALIoTDevice, NightModeInfo nightModeInfo);

    q<ThingFirmware> m(BaseALIoTDevice baseALIoTDevice);

    q<TemperatureCorrectionBean> o(BaseALIoTDevice baseALIoTDevice);

    a y(BaseALIoTDevice baseALIoTDevice, int i11);

    q<FrostProtectionBean> z(BaseALIoTDevice baseALIoTDevice);
}
