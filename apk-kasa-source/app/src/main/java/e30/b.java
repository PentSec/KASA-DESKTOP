package e30;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.DimmerPlugRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider;
import ze0.q;

/* JADX INFO: compiled from: TapoIoTProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapoiothome/deviceRequest")
public class b implements iTapoIoTProvider {
    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a B(BaseALIoTDevice baseALIoTDevice, TemperatureCorrectionBean temperatureCorrectionBean) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).Z9(temperatureCorrectionBean) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a C(BaseALIoTDevice baseALIoTDevice, ScreenSettingBean screenSettingBean) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).H9(screenSettingBean) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ShutdownInfoBean> E(BaseALIoTDevice baseALIoTDevice) {
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return q.h0(new ShutdownInfoBean(false, null, null, null, null));
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class);
        return tRVRepository.V7().getValue() != null ? q.h0(tRVRepository.V7().getValue()) : tRVRepository.S7();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ProgressCalibrationInfoResult> G(BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).x7() : q.h0(new ProgressCalibrationInfoResult(0));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> J(BaseALIoTDevice baseALIoTDevice) {
        qb0.a.b("TapoIoTProvider syncComponentInfoAndDeviceInfo deviceId=" + baseALIoTDevice.getDeviceId());
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        return baseALIoTDevice.isTapoPowerStrip() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, LightStripRepository.class)).syncComponentInfoAndDeviceInfo() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, BulbRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoProtocolHub() ? ((HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoSensor() ? ((SensorRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SensorRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoProtocolSwitch() ? baseALIoTDevice.isTapoSwitchStrip() ? ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, WiFiSwitchRepository.class)).syncComponentInfoAndDeviceInfo() : ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, TRVRepository.class)).syncComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, DimmerPlugRepository.class)).syncComponentInfoAndDeviceInfo() : ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PlugRepository.class)).syncComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ScreenSettingBean> N(BaseALIoTDevice baseALIoTDevice) {
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return q.h0(new ScreenSettingBean(null));
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class);
        return tRVRepository.R7().getValue() != null ? q.h0(tRVRepository.R7().getValue()) : tRVRepository.O7();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public ze0.a P(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isTapoPowerStrip()) {
            return ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).R1(z11);
        }
        if (baseALIoTDevice.isTapoBulb()) {
            return baseALIoTDevice.isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, LightStripRepository.class)).Z2(z11) : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, BulbRepository.class)).A2(z11);
        }
        if (baseALIoTDevice.isTapoProtocolHub()) {
            return ze0.a.e();
        }
        if (baseALIoTDevice.isTapoSensor()) {
            return ze0.a.e();
        }
        if (baseALIoTDevice.isTapoProtocolSwitch()) {
            return baseALIoTDevice.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, WiFiSwitchRepository.class)).P3(z11) : ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchRepository.class)).Q3(z11);
        }
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return baseALIoTDevice.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, DimmerPlugRepository.class)).B2(z11) : ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PlugRepository.class)).H3(z11);
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, TRVRepository.class);
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setFrostProtectionOn(Boolean.valueOf(!z11));
        return tRVRepository.f9(subDeviceInfoParams);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a U(BaseALIoTDevice baseALIoTDevice, FrostProtectionBean frostProtectionBean) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).p9(frostProtectionBean) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<SmartControlSchedule> Z(BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).W7() : q.h0(new SmartControlSchedule(null, null));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> a0(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        return baseALIoTDevice.isTapoPowerStrip() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, LightStripRepository.class)).refreshComponentInfoAndDeviceInfo() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, BulbRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoProtocolHub() ? ((HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoSensor() ? ((SensorRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SensorRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoProtocolSwitch() ? baseALIoTDevice.isTapoSwitchStrip() ? ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, WiFiSwitchRepository.class)).refreshComponentInfoAndDeviceInfo() : ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, TRVRepository.class)).refreshComponentInfoAndDeviceInfo() : baseALIoTDevice.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, DimmerPlugRepository.class)).refreshComponentInfoAndDeviceInfo() : ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PlugRepository.class)).refreshComponentInfoAndDeviceInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a b0(BaseALIoTDevice baseALIoTDevice, ShutdownInfoBean shutdownInfoBean) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).L9(shutdownInfoBean) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ChildProtectionBean> c(BaseALIoTDevice baseALIoTDevice) {
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return q.h0(new ChildProtectionBean(false));
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class);
        return tRVRepository.P6().getValue() != null ? q.h0(tRVRepository.P6().getValue()) : tRVRepository.M6();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a d(BaseALIoTDevice baseALIoTDevice, ChildProtectionBean childProtectionBean) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).X8(childProtectionBean) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a d0(BaseALIoTDevice baseALIoTDevice, SmartControlSchedule smartControlSchedule) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).S9(smartControlSchedule) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<NightModeInfo> e(BaseALIoTDevice baseALIoTDevice) {
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return q.h0(new NightModeInfo(null, null));
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class);
        return tRVRepository.r7().getValue() != null ? q.h0(tRVRepository.r7().getValue()) : tRVRepository.n7();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a e0(BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).ua() : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> g(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        return baseALIoTDevice.isTapoPowerStrip() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).reset() : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, LightStripRepository.class)).reset() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, BulbRepository.class)).reset() : baseALIoTDevice.isTapoProtocolHub() ? ((HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class)).reset() : baseALIoTDevice.isTapoSensor() ? ((SensorRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SensorRepository.class)).reset() : baseALIoTDevice.isTapoProtocolSwitch() ? baseALIoTDevice.isTapoSwitchStrip() ? ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).reset() : baseALIoTDevice.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, WiFiSwitchRepository.class)).reset() : ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchRepository.class)).reset() : baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, TRVRepository.class)).reset() : baseALIoTDevice.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, DimmerPlugRepository.class)).reset() : ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PlugRepository.class)).reset();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("TapoIoTProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a j(BaseALIoTDevice baseALIoTDevice, NightModeInfo nightModeInfo) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).z9(nightModeInfo) : ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<ThingFirmware> m(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        return baseALIoTDevice.isTapoPowerStrip() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, LightStripRepository.class)).getFirmwareLatestInfo() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, BulbRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoProtocolHub() ? ((HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoSensor() ? ((SensorRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SensorRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoProtocolSwitch() ? baseALIoTDevice.isTapoSwitchStrip() ? ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, WiFiSwitchRepository.class)).getFirmwareLatestInfo() : ((SwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, TRVRepository.class)).getFirmwareLatestInfo() : baseALIoTDevice.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, DimmerPlugRepository.class)).getFirmwareLatestInfo() : ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PlugRepository.class)).getFirmwareLatestInfo();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<TemperatureCorrectionBean> o(BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice.isTapoProtocolEnergy() ? ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class)).v8() : q.h0(new TemperatureCorrectionBean(false, 0, "", false));
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iDeviceProvider
    public q<Boolean> w(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        return baseALIoTDevice.isTapoPowerStrip() ? ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PowerStripRepository.class)).loginDevice() : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? ((LightStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, LightStripRepository.class)).loginDevice() : ((BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, BulbRepository.class)).loginDevice() : baseALIoTDevice.isTapoProtocolHub() ? ((HubRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class)).loginDevice() : baseALIoTDevice.isTapoSensor() ? q.h0(Boolean.FALSE) : baseALIoTDevice.isTapoProtocolSwitch() ? baseALIoTDevice.isTapoSwitchStrip() ? ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).loginDevice() : baseALIoTDevice.isWiFiSwitchDevice() ? ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, WiFiSwitchRepository.class)).loginDevice() : q.h0(Boolean.FALSE) : baseALIoTDevice.isTapoProtocolEnergy() ? q.h0(Boolean.FALSE) : baseALIoTDevice.isTapoDimmerPlug() ? ((DimmerPlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, DimmerPlugRepository.class)).loginDevice() : ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, PlugRepository.class)).loginDevice();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public ze0.a y(BaseALIoTDevice baseALIoTDevice, int i11) {
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return ze0.a.e();
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class);
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTargetTemp(Integer.valueOf(i11));
        subDeviceInfoParams.setTempUnit(EnumTemperatureUnit.CELSIUS.getValue());
        subDeviceInfoParams.setFrostProtectionOn(Boolean.FALSE);
        return tRVRepository.f9(subDeviceInfoParams);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider
    public q<FrostProtectionBean> z(BaseALIoTDevice baseALIoTDevice) {
        if (!baseALIoTDevice.isTapoProtocolEnergy()) {
            return q.h0(new FrostProtectionBean(0, DesiredStates.TEMP_UNIT_CELSIUS));
        }
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), TRVRepository.class);
        return tRVRepository.g7().getValue() != null ? q.h0(tRVRepository.g7().getValue()) : tRVRepository.d7();
    }
}
