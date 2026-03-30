package com.tplink.libkasanetwork.bean;

import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtdp.bean.TDPKasaDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import e20.c;
import e20.f;
import e20.g;
import java.util.Map;
import org.apache.commons.lang.e;
import xc0.d;

/* JADX INFO: loaded from: classes6.dex */
public class ALKasaDevice extends BaseALIoTDevice {
    private DeviceContextImpl kasaDeviceInfo;
    private DeviceContextImpl kasaUDPDevice;
    protected TDPKasaDevice tdpKasaDevice;
    private ThingDevice thingDevice;

    public ALKasaDevice(ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
        createUpdateDeviceContext();
    }

    private DeviceContextImpl createParentDeviceContext(DeviceContextImpl deviceContextImpl) {
        DeviceContextImpl deviceContextImpl2 = new DeviceContextImpl();
        deviceContextImpl2.setDeviceAddress(deviceContextImpl.getDeviceAddress());
        deviceContextImpl2.setRole(deviceContextImpl.getRole());
        deviceContextImpl2.setDeviceType(deviceContextImpl.getDeviceType());
        deviceContextImpl2.setDeviceModel(deviceContextImpl.getDeviceModel());
        deviceContextImpl2.setDeviceAlias(deviceContextImpl.getDeviceAlias());
        deviceContextImpl2.setHardwareVersion(deviceContextImpl.getHardwareVersion());
        deviceContextImpl2.setModel(deviceContextImpl.getModel());
        deviceContextImpl2.setAppServerUrl(deviceContextImpl.getAppServerUrl());
        deviceContextImpl2.setIPAddress(deviceContextImpl.getIPAddress());
        deviceContextImpl2.setIsLocal(deviceContextImpl.isLocal());
        deviceContextImpl2.setIsRemote(deviceContextImpl.isRemote());
        deviceContextImpl2.setIsBoundToCloud(Boolean.valueOf(getBoundCloudState()));
        deviceContextImpl2.setIsParent(Boolean.TRUE);
        return deviceContextImpl2;
    }

    private boolean getBoundCloudState() {
        if (this.thingDevice != null) {
            return true;
        }
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        if (deviceContextImpl == null || deviceContextImpl.isBoundToCloud() == null) {
            return false;
        }
        return this.kasaDeviceInfo.isBoundToCloud().booleanValue();
    }

    private String getModel() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String model = deviceContextImpl != null ? deviceContextImpl.getModel() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        String model2 = deviceContextImpl2 != null ? deviceContextImpl2.getModel() : null;
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        String deviceModel = tDPKasaDevice != null ? tDPKasaDevice.getDeviceModel() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(model, model2, deviceModel, thingDevice != null ? thingDevice.getModel().split("\\(")[0] : null, "");
    }

    private void mergeDeviceContextFrom(DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl == null) {
            return;
        }
        if (this.kasaDeviceInfo == null) {
            this.kasaDeviceInfo = new DeviceContextImpl();
        }
        this.kasaDeviceInfo.mergeFrom(deviceContextImpl);
    }

    public void createUpdateDeviceContext() {
        if (this.kasaDeviceInfo == null) {
            this.kasaDeviceInfo = new DeviceContextImpl();
        }
        this.kasaDeviceInfo.setDeviceId(getDeviceId());
        this.kasaDeviceInfo.setDeviceAddress(getDeviceMac());
        this.kasaDeviceInfo.setRole(Integer.valueOf(isUserRoleTypeDevice() ? 1 : 0));
        this.kasaDeviceInfo.setDeviceType(getDeviceType());
        this.kasaDeviceInfo.setDeviceModel(getDeviceModel());
        this.kasaDeviceInfo.setDeviceAlias(getDeviceName());
        this.kasaDeviceInfo.setHardwareVersion(getDeviceHwVer());
        this.kasaDeviceInfo.setModel(getModel());
        this.kasaDeviceInfo.setFirmwareId(getDeviceFwId());
        this.kasaDeviceInfo.setHardwareId(getDeviceHwId());
        this.kasaDeviceInfo.setOemId(getDeviceOemId());
        this.kasaDeviceInfo.setAppServerUrl(getAppServerUrl());
        this.kasaDeviceInfo.setIPAddress(getIp());
        this.kasaDeviceInfo.setIsLocal(Boolean.valueOf((this.tdpKasaDevice == null && this.kasaUDPDevice == null) ? false : true));
        this.kasaDeviceInfo.setIsBoundToCloud(Boolean.valueOf(getBoundCloudState()));
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(getDeviceType(), getModel());
            if (smartDeviceResolve != null) {
                this.kasaDeviceInfo.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
            }
        } catch (Exception unused) {
            qb0.a.f("kasaDevice", "init category exception");
        }
        DeviceContextImpl parentDeviceContext = this.kasaDeviceInfo.getParentDeviceContext();
        String originalDeviceId = getOriginalDeviceId();
        String parentDeviceId = getParentDeviceId();
        if (TextUtils.a(originalDeviceId)) {
            if (TextUtils.a(parentDeviceId)) {
                this.kasaDeviceInfo.setParentDeviceContext(null);
            }
        } else {
            if (parentDeviceContext == null) {
                parentDeviceContext = createParentDeviceContext(this.kasaDeviceInfo);
            }
            parentDeviceContext.setDeviceId(originalDeviceId);
            this.kasaDeviceInfo.setParentDeviceContext(parentDeviceContext);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ALKasaDevice) {
            return getDeviceIdMD5().equals(((ALKasaDevice) obj).getDeviceIdMD5());
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getAppServerUrl() {
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        if (deviceContextImpl != null && !TextUtils.a(deviceContextImpl.getAppServerUrl())) {
            return this.kasaDeviceInfo.getAppServerUrl();
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || TextUtils.a(thingDevice.getPcAppServerUrl())) ? "" : this.thingDevice.getPcAppServerUrl();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBindCount() {
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBrightness() {
        LightState lightStateC;
        if (this.kasaDeviceInfo == null) {
            return 0;
        }
        if ((!isKasaBulb() && !isKasaDimmer()) || (lightStateC = g.c(this.kasaDeviceInfo)) == null || lightStateC.getBrightness() == null) {
            return 0;
        }
        return lightStateC.getBrightness().intValue();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getCategory() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getCategory();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public TCDeviceBean getCloudIoTDevice() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getColorTemp() {
        LightState lightStateC;
        if (this.kasaDeviceInfo == null || !isKasaBulb() || (lightStateC = g.c(this.kasaDeviceInfo)) == null || lightStateC.getColorTemperature() == null) {
            return 0;
        }
        return lightStateC.getColorTemperature().intValue();
    }

    public DeviceContextImpl getDeviceContext() {
        return this.kasaDeviceInfo;
    }

    public String getDeviceFwId() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String firmwareId = deviceContextImpl != null ? deviceContextImpl.getFirmwareId() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        String firmwareId2 = deviceContextImpl2 != null ? deviceContextImpl2.getFirmwareId() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(firmwareId, firmwareId2, thingDevice != null ? thingDevice.getFwId() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceFwVer() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String softwareVersion = deviceContextImpl != null ? deviceContextImpl.getSoftwareVersion() : null;
        ThingDevice thingDevice = this.thingDevice;
        String fwVer = thingDevice != null ? thingDevice.getFwVer() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        return getSuitableValue(softwareVersion, deviceContextImpl2 != null ? deviceContextImpl2.getSoftwareVersion() : null, fwVer, "");
    }

    public String getDeviceHwId() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String hardwareId = deviceContextImpl != null ? deviceContextImpl.getHardwareId() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        String hardwareId2 = deviceContextImpl2 != null ? deviceContextImpl2.getHardwareId() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(hardwareId, hardwareId2, thingDevice != null ? thingDevice.getHwId() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceHwVer() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String hardwareVersion = deviceContextImpl != null ? deviceContextImpl.getHardwareVersion() : null;
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        String hardwareVersion2 = tDPKasaDevice != null ? tDPKasaDevice.getHardwareVersion() : null;
        ThingDevice thingDevice = this.thingDevice;
        String hwVer = thingDevice != null ? thingDevice.getHwVer() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        return getSuitableValue(hardwareVersion, hardwareVersion2, deviceContextImpl2 != null ? deviceContextImpl2.getHardwareVersion() : null, hwVer, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIcon() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !ac0.b.d(thingDevice.getThingName())) {
            return this.thingDevice.getThingName();
        }
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        if (deviceContextImpl != null && !ac0.b.d(deviceContextImpl.getDeviceId())) {
            return this.kasaUDPDevice.getDeviceId();
        }
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        return (deviceContextImpl2 == null || ac0.b.d(deviceContextImpl2.getDeviceId())) ? "" : this.kasaDeviceInfo.getDeviceId();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIdMD5() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !ac0.b.d(thingDevice.getThingName())) {
            return ac0.a.h(this.thingDevice.getThingName());
        }
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        if (deviceContextImpl != null && !ac0.b.d(deviceContextImpl.getDeviceId())) {
            return ac0.a.h(this.kasaUDPDevice.getDeviceId());
        }
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        if (deviceContextImpl2 != null && !ac0.b.d(deviceContextImpl2.getDeviceId())) {
            return ac0.a.h(this.kasaDeviceInfo.getDeviceId());
        }
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        return (tDPKasaDevice == null || ac0.b.d(tDPKasaDevice.getDeviceIdMd5())) ? "" : this.tdpKasaDevice.getDeviceIdMd5();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceLocation() {
        return "kasa_location";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceMac() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String deviceAddress = deviceContextImpl != null ? deviceContextImpl.getDeviceAddress() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        String deviceAddress2 = deviceContextImpl2 != null ? deviceContextImpl2.getDeviceAddress() : null;
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        String mac = tDPKasaDevice != null ? tDPKasaDevice.getMac() : null;
        ThingDevice thingDevice = this.thingDevice;
        return d.a(getSuitableValue(deviceAddress, deviceAddress2, mac, thingDevice != null ? thingDevice.getMac() : null, ""));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceModel() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String deviceModel = deviceContextImpl != null ? deviceContextImpl.getDeviceModel() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        String deviceModel2 = deviceContextImpl2 != null ? deviceContextImpl2.getDeviceModel() : null;
        ThingDevice thingDevice = this.thingDevice;
        String model = thingDevice != null ? thingDevice.getModel() : null;
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        return getSuitableValue(deviceModel, deviceModel2, model, tDPKasaDevice != null ? tDPKasaDevice.getDeviceModel() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceName() {
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        if (deviceContextImpl != null && !ac0.b.d(deviceContextImpl.getDeviceAlias())) {
            return this.kasaDeviceInfo.getDeviceAlias();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !ac0.b.d(thingDevice.getNickname())) {
            return this.thingDevice.getNickname();
        }
        DeviceContextImpl deviceContextImpl2 = this.kasaUDPDevice;
        return (deviceContextImpl2 == null || ac0.b.d(deviceContextImpl2.getDeviceAlias())) ? "" : this.kasaUDPDevice.getDeviceAlias();
    }

    public String getDeviceOemId() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String oemId = deviceContextImpl != null ? deviceContextImpl.getOemId() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        String oemId2 = deviceContextImpl2 != null ? deviceContextImpl2.getOemId() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(oemId, oemId2, thingDevice != null ? thingDevice.getOemId() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceRegion() {
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getThingInfo() == null || e.d(this.thingDevice.getThingInfo().getRegion())) ? "" : this.thingDevice.getThingInfo().getRegion();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceType() {
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        String deviceType = deviceContextImpl != null ? deviceContextImpl.getDeviceType() : null;
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        String deviceType2 = tDPKasaDevice != null ? tDPKasaDevice.getDeviceType() : null;
        ThingDevice thingDevice = this.thingDevice;
        String deviceType3 = thingDevice != null ? thingDevice.getDeviceType() : null;
        DeviceContextImpl deviceContextImpl2 = this.kasaDeviceInfo;
        return getSuitableValue(deviceType, deviceType3, deviceType2, deviceContextImpl2 != null ? deviceContextImpl2.getDeviceType() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDynamicLightEffectId() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public EnumDeviceType getEnumDeviceType() {
        return EnumDeviceType.fromType(getDeviceType());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getFamilyId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getFamilyId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getFanSpeedLevel() {
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getHue() {
        LightState lightStateC;
        if (this.kasaDeviceInfo == null || !isKasaBulb() || (lightStateC = g.c(this.kasaDeviceInfo)) == null || lightStateC.getHue() == null) {
            return 0;
        }
        return lightStateC.getHue().intValue();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getIp() {
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        if (tDPKasaDevice != null) {
            return tDPKasaDevice.getIp();
        }
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        return deviceContextImpl != null ? deviceContextImpl.getIPAddress() : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public long getLatestLogTimestamp() {
        return 0L;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getOnBoardingTime() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getOnBoardingTime();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getOriginalDeviceId() {
        DeviceContextImpl parentDeviceContext;
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !e.d(thingDevice.getOriginalThingName())) {
            return this.thingDevice.getOriginalThingName();
        }
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        return (deviceContextImpl == null || (parentDeviceContext = deviceContextImpl.getParentDeviceContext()) == null || TextUtils.a(parentDeviceContext.getDeviceId())) ? "" : parentDeviceContext.getDeviceId();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getOriginalDeviceIdMD5() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceIDMD5() {
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || e.d(thingDevice.getEdgeThingName())) ? "" : ac0.a.h(this.thingDevice.getEdgeThingName());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceId() {
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || e.d(thingDevice.getEdgeThingName())) ? "" : this.thingDevice.getEdgeThingName();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getRoomId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getRoomId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getSaturation() {
        LightState lightStateC;
        if (this.kasaDeviceInfo == null || !isKasaBulb() || (lightStateC = g.c(this.kasaDeviceInfo)) == null || lightStateC.getSaturation() == null) {
            return 0;
        }
        return lightStateC.getSaturation().intValue();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getSpecs() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public TPDiscoverDevice getTDPDevice() {
        TDPKasaDevice tDPKasaDevice = this.tdpKasaDevice;
        if (tDPKasaDevice != null) {
            return new TPDiscoverDevice(tDPKasaDevice);
        }
        DeviceContextImpl deviceContextImpl = this.kasaUDPDevice;
        if (deviceContextImpl != null) {
            return new TPDiscoverDevice(deviceContextImpl);
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public ThingDevice getThingDevice() {
        return this.thingDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getThingGatewayUrl() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getThingGatewayUrlV2() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getThingModelId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingModelId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public ThingShadow getThingShadow() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isCommonDevice() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isCommonDevice();
        }
        return true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDataFromThing() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDeviceOffLine() {
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        return deviceContextImpl != null ? (org.apache.commons.lang.b.d(deviceContextImpl.isLocal()) || org.apache.commons.lang.b.d(this.kasaDeviceInfo.isRemote())) ? false : true : super.isDeviceOffLine();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDeviceOn() {
        if (this.kasaDeviceInfo == null) {
            return false;
        }
        if (isKasaPlug()) {
            return e20.e.a(this.kasaDeviceInfo);
        }
        if (isKasaBulb()) {
            return c.a(this.kasaDeviceInfo);
        }
        if (isKasaCamera()) {
            return !e20.d.a(this.kasaDeviceInfo);
        }
        if (isKasaREPlug()) {
            return f.a(this.kasaDeviceInfo);
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDynamicLightEffectEnable() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isFirmwareSupportIoTCloud() {
        return this.thingDevice != null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isHasThingOrCloudDevice() {
        return this.thingDevice != null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaBulb() {
        return EnumDeviceType.KASA_BULB == EnumDeviceType.fromType(getDeviceType());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaCamera() {
        return EnumDeviceType.KASA_CAMERA == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaDimmer() {
        DeviceContextImpl deviceContextImpl;
        return EnumDeviceType.KASA_PLUG == EnumDeviceType.fromType(getDeviceType()) && (deviceContextImpl = this.kasaDeviceInfo) != null && (DeviceRegistry.SmartPlug.KS220M.equals(deviceContextImpl.getModel()) || DeviceRegistry.SmartPlug.ES20M.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.KP405.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.HS220.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.KS230.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.KS220.equals(this.kasaDeviceInfo.getModel()));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaHub() {
        return EnumDeviceType.KASA_HUB == EnumDeviceType.fromType(getDeviceType());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaLightStrip() {
        DeviceContextImpl deviceContextImpl;
        return EnumDeviceType.KASA_BULB == EnumDeviceType.fromType(getDeviceType()) && (deviceContextImpl = this.kasaDeviceInfo) != null && (DeviceRegistry.Light.KL400L5.equals(deviceContextImpl.getModel()) || DeviceRegistry.Light.KL400L10.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.Light.KL400L20.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.Light.KL420L5.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.Light.KL430.equals(this.kasaDeviceInfo.getModel()));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaPlug() {
        return EnumDeviceType.KASA_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaPlugDimmer() {
        DeviceContextImpl deviceContextImpl;
        return EnumDeviceType.KASA_PLUG == EnumDeviceType.fromType(getDeviceType()) && (deviceContextImpl = this.kasaDeviceInfo) != null && DeviceRegistry.SmartPlug.KP405.equals(deviceContextImpl.getModel());
    }

    public boolean isKasaRE() {
        return EnumDeviceType.KASA_RANGE_EXTENDER == EnumDeviceType.fromType(getDeviceType());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaREPlug() {
        return EnumDeviceType.KASA_RE_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaRouter() {
        return EnumDeviceType.KASA_SMART_ROUTER == EnumDeviceType.fromType(getDeviceType());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isKasaSupportColorBulb() {
        if (this.kasaDeviceInfo == null || !isKasaBulb()) {
            return false;
        }
        return e20.b.d(this.kasaDeviceInfo, "traits.devices.ColorSpectrum");
    }

    public boolean isKasaSwitchDimmer() {
        DeviceContextImpl deviceContextImpl;
        return EnumDeviceType.KASA_PLUG == EnumDeviceType.fromType(getDeviceType()) && (deviceContextImpl = this.kasaDeviceInfo) != null && (DeviceRegistry.SmartPlug.KS220M.equals(deviceContextImpl.getModel()) || DeviceRegistry.SmartPlug.ES20M.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.HS220.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.KS230.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.KS220.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.HS200.equals(this.kasaDeviceInfo.getModel()) || DeviceRegistry.SmartPlug.HS210.equals(this.kasaDeviceInfo.getModel()));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isLocalOnly() {
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        return deviceContextImpl != null ? deviceContextImpl.isLocal().booleanValue() && !this.kasaDeviceInfo.isRemote().booleanValue() : this.thingDevice == null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isOnline() {
        DeviceContextImpl deviceContextImpl = this.kasaDeviceInfo;
        return deviceContextImpl != null ? org.apache.commons.lang.b.d(deviceContextImpl.isLocal()) || org.apache.commons.lang.b.d(this.kasaDeviceInfo.isRemote()) : super.isOnline();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportChild() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportCloudConnect() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportDeviceShare() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportIoTCloud() {
        return this.thingDevice != null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportLED() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportSunriseSunset() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoSubDevice() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isThingOnline() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isThingOnline();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isUserRoleTypeDevice() {
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getThingInfo() == null || this.thingDevice.getThingInfo().getRole() != 1) ? false : true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setCommonDevice(boolean z11) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.setCommonDevice(z11);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setDeviceOn(boolean z11) {
        if (this.kasaDeviceInfo == null) {
            return;
        }
        DeviceState deviceStateC = isKasaREPlug() ? e20.b.c(this.kasaDeviceInfo, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH") : this.kasaDeviceInfo.getDeviceState();
        if (deviceStateC == null) {
            qb0.a.e("error: setDeviceOn state == null");
        }
        if (isKasaPlug()) {
            if (deviceStateC instanceof SmartPlugDeviceState) {
                ((SmartPlugDeviceState) deviceStateC).setRelayState(Integer.valueOf(z11 ? 1 : 0));
                return;
            } else {
                if (deviceStateC instanceof SmartDimmerDeviceState) {
                    ((SmartDimmerDeviceState) deviceStateC).setRelayState(Integer.valueOf(z11 ? 1 : 0));
                    return;
                }
                SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
                smartPlugDeviceState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
                this.kasaDeviceInfo.setDeviceState(smartPlugDeviceState);
                return;
            }
        }
        if (!isKasaBulb()) {
            if (isKasaCamera()) {
                (deviceStateC instanceof CameraDeviceState ? (CameraDeviceState) deviceStateC : new CameraDeviceState()).setSwitchState(z11 ? CameraSwitchState.ON : CameraSwitchState.OFF);
                return;
            } else {
                if (isKasaREPlug()) {
                    ((SmartPlugDeviceState) deviceStateC).setRelayState(Integer.valueOf(z11 ? 1 : 0));
                    return;
                }
                return;
            }
        }
        if (!(deviceStateC instanceof LightDeviceState)) {
            LightDeviceState lightDeviceState = new LightDeviceState();
            lightDeviceState.setLightState(g.b(z11));
            this.kasaDeviceInfo.setDeviceState(lightDeviceState);
        } else {
            LightDeviceState lightDeviceState2 = (LightDeviceState) deviceStateC;
            LightState lightState = lightDeviceState2.getLightState();
            if (lightState == null) {
                lightState = new LightState();
            }
            lightState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
            lightDeviceState2.setLightState(lightState);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setLocalIoTDevice(Object obj) {
        if (obj instanceof DeviceContextImpl) {
            mergeDeviceContextFrom((DeviceContextImpl) obj);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setTDPDevice(TPDiscoverDevice tPDiscoverDevice) {
        if (tPDiscoverDevice != null) {
            TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
            if (tdpIoTDevice instanceof TDPKasaDevice) {
                this.tdpKasaDevice = (TDPKasaDevice) tdpIoTDevice;
            } else {
                this.tdpKasaDevice = null;
            }
            DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
            this.kasaUDPDevice = kasaUdpDevice;
            mergeDeviceContextFrom(kasaUdpDevice);
        } else {
            this.tdpKasaDevice = null;
            this.kasaUDPDevice = null;
        }
        createUpdateDeviceContext();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setThingDevice(ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
        createUpdateDeviceContext();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public DeviceContextImpl getLocalIoTDevice() {
        return this.kasaDeviceInfo;
    }

    public ALKasaDevice(TDPKasaDevice tDPKasaDevice) {
        this.tdpKasaDevice = tDPKasaDevice;
        createUpdateDeviceContext();
    }

    public ALKasaDevice(DeviceContextImpl deviceContextImpl) {
        this.kasaUDPDevice = deviceContextImpl;
        mergeDeviceContextFrom(deviceContextImpl);
        createUpdateDeviceContext();
    }

    public ALKasaDevice(DeviceContextImpl deviceContextImpl, boolean z11) {
        if (deviceContextImpl != null) {
            mergeDeviceContextFrom(deviceContextImpl);
        } else {
            createUpdateDeviceContext();
        }
    }

    public ALKasaDevice(b bVar) {
        if (bVar.getThingDevice() != null) {
            this.thingDevice = bVar.getThingDevice();
        }
        DeviceContextImpl deviceContextImplA = bVar.a();
        this.kasaDeviceInfo = deviceContextImplA;
        deviceContextImplA.setIsLocal(Boolean.FALSE);
        this.isBackupFromCache = true;
        this.deviceState = bVar.getDeviceState();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setCloudIoTDevice(TCDeviceBean tCDeviceBean) {
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setDataFromThing(boolean z11) {
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setThingShadow(ThingShadow thingShadow) {
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void updateThingShadow(long j11, Map<String, Object> map, Map<String, Object> map2) {
    }
}
