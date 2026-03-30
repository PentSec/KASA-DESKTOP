package com.tplink.libbasenetwork.base;

import ac0.b;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libiotcloud.bean.DeviceManagerInfoBean;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.io.Serializable;
import java.util.Map;
import org.apache.commons.lang.e;
import yc0.c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseALIoTDevice implements Serializable {
    protected transient int cloudTTL;
    protected DeviceManagerInfoBean deviceManagerInfo;
    protected EnumIoTDeviceState deviceState;
    protected boolean hasOnline;
    protected boolean isBackupFromCache;
    private EnumIoTDeviceState lastDeviceStatus;
    private long loadingStartTimestamp;

    public BaseALIoTDevice() {
        EnumIoTDeviceState enumIoTDeviceState = EnumIoTDeviceState.OFFLINE;
        this.deviceState = enumIoTDeviceState;
        this.isBackupFromCache = false;
        this.deviceManagerInfo = new DeviceManagerInfoBean();
        this.loadingStartTimestamp = System.currentTimeMillis();
        this.lastDeviceStatus = enumIoTDeviceState;
    }

    public abstract String getAppServerUrl();

    public abstract int getBindCount();

    public abstract int getBrightness();

    public abstract String getCategory();

    public abstract TCDeviceBean getCloudIoTDevice();

    public int getCloudTTL() {
        return this.cloudTTL;
    }

    public abstract int getColorTemp();

    public abstract String getDeviceFwVer();

    public abstract String getDeviceHwVer();

    public abstract String getDeviceIcon();

    public abstract String getDeviceId();

    public abstract String getDeviceIdMD5();

    public abstract String getDeviceLocation();

    public abstract String getDeviceMac();

    public DeviceManagerInfoBean getDeviceManagerInfo() {
        return this.deviceManagerInfo;
    }

    public abstract String getDeviceModel();

    public abstract String getDeviceName();

    public abstract String getDeviceRegion();

    public EnumIoTDeviceState getDeviceState() {
        return this.deviceState;
    }

    public abstract String getDeviceType();

    public abstract String getDynamicLightEffectId();

    public abstract EnumDeviceType getEnumDeviceType();

    public abstract String getFamilyId();

    public abstract int getFanSpeedLevel();

    public abstract int getHue();

    public abstract String getIp();

    public EnumIoTDeviceState getLastDeviceStatus() {
        return this.lastDeviceStatus;
    }

    public abstract long getLatestLogTimestamp();

    public long getLoadingStartTimestamp() {
        return this.loadingStartTimestamp;
    }

    public abstract Object getLocalIoTDevice();

    public abstract int getOnBoardingTime();

    public abstract String getOriginalDeviceId();

    public abstract String getOriginalDeviceIdMD5();

    public abstract String getParentDeviceIDMD5();

    public abstract String getParentDeviceId();

    public abstract String getRoomId();

    public abstract int getSaturation();

    @Nullable
    public abstract String getSpecs();

    protected String getSuitableValue(String str, String str2, String str3) {
        return !b.d(str) ? str : !b.d(str2) ? str2 : str3;
    }

    public abstract TPDiscoverDevice getTDPDevice();

    public abstract ThingDevice getThingDevice();

    public abstract String getThingGatewayUrl();

    public abstract String getThingGatewayUrlV2();

    public abstract String getThingModelId();

    public abstract ThingShadow getThingShadow();

    public boolean isBackupFromCache() {
        return this.isBackupFromCache;
    }

    public boolean isBulb() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.TAPO_BULB == enumDeviceTypeFromType || EnumDeviceType.KASA_BULB == enumDeviceTypeFromType;
    }

    public boolean isCamera() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.TAPO_CAMERA == enumDeviceTypeFromType || EnumDeviceType.TAPO_DOORBELL == enumDeviceTypeFromType || EnumDeviceType.KASA_CAMERA == enumDeviceTypeFromType;
    }

    public boolean isCameraHub() {
        return c.f(getEnumDeviceType(), getDeviceModel());
    }

    public boolean isCameraObject() {
        return isTapoCamera() || isDoorbell() || isCameraHub();
    }

    public abstract boolean isCommonDevice();

    public abstract boolean isDataFromThing();

    public boolean isDeviceOffLine() {
        return this.deviceState == EnumIoTDeviceState.OFFLINE;
    }

    public abstract boolean isDeviceOn();

    public boolean isDoorbell() {
        return EnumDeviceType.TAPO_DOORBELL == EnumDeviceType.fromType(getDeviceType()) || c.m(getDeviceType(), getDeviceModel());
    }

    public abstract boolean isDynamicLightEffectEnable();

    public boolean isEnergy() {
        return EnumDeviceType.TAPO_REMODEL_KASA_ENERGY == EnumDeviceType.fromType(getDeviceType());
    }

    public abstract boolean isFirmwareSupportIoTCloud();

    public boolean isHasOnline() {
        return this.hasOnline;
    }

    public abstract boolean isHasThingOrCloudDevice();

    public boolean isHub() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.TAPO_HUB == enumDeviceTypeFromType || EnumDeviceType.KASA_HUB == enumDeviceTypeFromType || EnumDeviceType.TAPO_REMODEL_KASA_HUB == enumDeviceTypeFromType;
    }

    public boolean isKasa() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.KASA_PLUG == enumDeviceTypeFromType || EnumDeviceType.KASA_BULB == enumDeviceTypeFromType || EnumDeviceType.KASA_CAMERA == enumDeviceTypeFromType || EnumDeviceType.KASA_HUB == enumDeviceTypeFromType || EnumDeviceType.KASA_RANGE_EXTENDER == enumDeviceTypeFromType || EnumDeviceType.KASA_RE_PLUG == enumDeviceTypeFromType || EnumDeviceType.KASA_SMART_ROUTER == enumDeviceTypeFromType;
    }

    public boolean isKasaBulb() {
        return EnumDeviceType.KASA_BULB == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaCamera() {
        return EnumDeviceType.KASA_CAMERA == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaHub() {
        return EnumDeviceType.KASA_HUB == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaLightStrip() {
        return false;
    }

    public boolean isKasaPlug() {
        return EnumDeviceType.KASA_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaREPlug() {
        return EnumDeviceType.KASA_RE_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isKasaSupportColorBulb() {
        return false;
    }

    public boolean isKeepAlive() {
        return this.cloudTTL > 0;
    }

    public boolean isLoading() {
        return this.deviceState == EnumIoTDeviceState.LOADING;
    }

    public abstract boolean isLocalOnly();

    public boolean isOnline() {
        return this.deviceState == EnumIoTDeviceState.ONLINE;
    }

    public boolean isPlug() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.TAPO_PLUG == enumDeviceTypeFromType || EnumDeviceType.KASA_PLUG == enumDeviceTypeFromType || EnumDeviceType.TAPO_REMODEL_KASA_PLUG == enumDeviceTypeFromType;
    }

    public boolean isRobot() {
        return EnumDeviceType.ROBOVAC == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isSmartButton() {
        return c.e(getDeviceModel());
    }

    public boolean isSubDevice() {
        if (!e.d(getParentDeviceId())) {
            return true;
        }
        ThingDevice thingDevice = getThingDevice();
        if (thingDevice != null) {
            return thingDevice.isSubThing();
        }
        return false;
    }

    public abstract boolean isSupportChild();

    public abstract boolean isSupportCloudConnect();

    public abstract boolean isSupportDeviceShare();

    public boolean isSupportGroup() {
        return isTapoBulb() || isTapoProtocolPlug() || isTapoProtocolSwitch() || isKasaBulb() || isKasaPlug() || isKasaREPlug() || isEnergy();
    }

    public abstract boolean isSupportIoTCloud();

    public boolean isSupportKeepAliveTTL() {
        return getTDPDevice() == null;
    }

    public abstract boolean isSupportLED();

    public abstract boolean isSupportSunriseSunset();

    public boolean isTapoBulb() {
        return EnumDeviceType.TAPO_BULB == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoCamera() {
        return EnumDeviceType.TAPO_CAMERA == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoDimmerPlug() {
        return false;
    }

    public boolean isTapoEnergy() {
        return EnumDeviceType.TAPO_ENERGY == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoHub() {
        return EnumDeviceType.TAPO_HUB == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoLightStrip() {
        return false;
    }

    public boolean isTapoPlug() {
        return EnumDeviceType.TAPO_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoPowerStrip() {
        return false;
    }

    public boolean isTapoPowerStripChildDevice() {
        return false;
    }

    public boolean isTapoPowerStripParentDevice() {
        return false;
    }

    public boolean isTapoProtocolEnergy() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.TAPO_ENERGY == enumDeviceTypeFromType || EnumDeviceType.TAPO_REMODEL_KASA_ENERGY == enumDeviceTypeFromType;
    }

    public boolean isTapoProtocolHub() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return EnumDeviceType.TAPO_HUB == enumDeviceTypeFromType || EnumDeviceType.TAPO_REMODEL_KASA_HUB == enumDeviceTypeFromType;
    }

    public boolean isTapoProtocolPlug() {
        return EnumDeviceType.TAPO_PLUG == EnumDeviceType.fromType(getDeviceType()) || EnumDeviceType.TAPO_REMODEL_KASA_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoProtocolSwitch() {
        return EnumDeviceType.TAPO_SWITCH == EnumDeviceType.fromType(getDeviceType()) || EnumDeviceType.TAPO_REMODEL_KASA_SWITCH == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoRemodelKasaDimmer() {
        return false;
    }

    public boolean isTapoRemodelKasaEnergy() {
        return EnumDeviceType.TAPO_REMODEL_KASA_ENERGY == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoRemodelKasaHub() {
        return EnumDeviceType.TAPO_REMODEL_KASA_HUB == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoRemodelKasaPlug() {
        return EnumDeviceType.TAPO_REMODEL_KASA_PLUG == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoRemodelKasaSwitch() {
        return EnumDeviceType.TAPO_REMODEL_KASA_SWITCH == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoSensor() {
        return EnumDeviceType.TAPO_SENSOR == EnumDeviceType.fromType(getDeviceType());
    }

    public abstract boolean isTapoSubDevice();

    public boolean isTapoSwitch() {
        return EnumDeviceType.TAPO_SWITCH == EnumDeviceType.fromType(getDeviceType());
    }

    public boolean isTapoSwitchChildDevice() {
        return false;
    }

    public boolean isTapoSwitchParentDevice() {
        return false;
    }

    public boolean isTapoSwitchStrip() {
        return false;
    }

    public abstract boolean isThingOnline();

    public abstract boolean isUserRoleTypeDevice();

    public boolean isWiFiSwitchDevice() {
        return false;
    }

    public void setBackupFromCache(boolean z11) {
        this.isBackupFromCache = z11;
    }

    public abstract void setCloudIoTDevice(TCDeviceBean tCDeviceBean);

    public void setCloudTTL(int i11) {
        this.cloudTTL = i11;
    }

    public abstract void setCommonDevice(boolean z11);

    public abstract void setDataFromThing(boolean z11);

    public void setDeviceManagerInfo(DeviceManagerInfoBean deviceManagerInfoBean) {
        this.deviceManagerInfo = deviceManagerInfoBean;
    }

    public abstract void setDeviceOn(boolean z11);

    public void setDeviceState(EnumIoTDeviceState enumIoTDeviceState) {
        EnumIoTDeviceState enumIoTDeviceState2 = this.lastDeviceStatus;
        EnumIoTDeviceState enumIoTDeviceState3 = EnumIoTDeviceState.LOADING;
        if (enumIoTDeviceState2 == enumIoTDeviceState3 && enumIoTDeviceState != enumIoTDeviceState3) {
            xc0.c.v(getDeviceModel(), getDeviceName());
        }
        this.lastDeviceStatus = this.deviceState;
        this.deviceState = enumIoTDeviceState;
    }

    public void setHasOnline(boolean z11) {
        this.hasOnline = z11;
    }

    public void setLoadingStartTimestamp(long j11) {
        this.loadingStartTimestamp = j11;
    }

    public abstract void setLocalIoTDevice(Object obj);

    public abstract void setTDPDevice(TPDiscoverDevice tPDiscoverDevice);

    public abstract void setThingDevice(ThingDevice thingDevice);

    public abstract void setThingShadow(ThingShadow thingShadow);

    public abstract void updateThingShadow(long j11, Map<String, Object> map, Map<String, Object> map2);

    protected String getSuitableValue(String str, String str2, String str3, String str4) {
        return !b.d(str) ? str : !b.d(str2) ? str2 : !b.d(str3) ? str3 : str4;
    }

    protected String getSuitableValue(String str, String str2, String str3, String str4, String str5) {
        return !b.d(str) ? str : !b.d(str2) ? str2 : !b.d(str3) ? str3 : !b.d(str4) ? str4 : str5;
    }
}
