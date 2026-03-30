package com.tplink.libtpnetwork.robotnetwork.bean;

import ac0.a;
import ac0.b;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotComponentType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import g80.p;
import java.util.Map;
import org.apache.commons.lang.e;
import xc0.d;

/* JADX INFO: loaded from: classes6.dex */
public class ALRobotDevice extends BaseALIoTDevice {
    private RobotBaseDeviceInfo baseDeviceInfo;
    protected TCDeviceBean cloudIoTDevice;
    private boolean isDataFromThing = false;
    protected TDPIoTDevice tdpIoTDevice;

    @Nullable
    private ThingDevice thingDevice;

    public ALRobotDevice(TCDeviceBean tCDeviceBean) {
        this.cloudIoTDevice = tCDeviceBean;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getAppServerUrl() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return tCDeviceBean != null ? tCDeviceBean.getAppServerUrl() : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBindCount() {
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBrightness() {
        return 0;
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
        return this.cloudIoTDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getColorTemp() {
        return 0;
    }

    @Nullable
    public RobotComponent getDeviceComponet() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo != null) {
            return robotBaseDeviceInfo.robotComponent;
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceFwVer() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        String fwVer = robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getFwVer() : null;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return getSuitableValue(fwVer, tCDeviceBean != null ? tCDeviceBean.getFwVer() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceHwVer() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceHwVer = tCDeviceBean != null ? tCDeviceBean.getDeviceHwVer() : null;
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        return getSuitableValue(deviceHwVer, robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getHwVer() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIcon() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo == null || robotBaseDeviceInfo.getAvatar() == null) {
            return null;
        }
        return this.baseDeviceInfo.getAvatar();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceId() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo != null && !b.d(robotBaseDeviceInfo.getDeviceId())) {
            return this.baseDeviceInfo.getDeviceId();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !b.d(thingDevice.getThingName())) {
            return this.thingDevice.getThingName();
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return (tCDeviceBean == null || b.d(tCDeviceBean.getDeviceId())) ? "" : this.cloudIoTDevice.getDeviceId();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIdMD5() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo != null && !b.d(robotBaseDeviceInfo.getDeviceId())) {
            return a.h(this.baseDeviceInfo.getDeviceId());
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !b.d(thingDevice.getThingName())) {
            return a.h(this.thingDevice.getThingName());
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null && !b.d(tCDeviceBean.getDeviceId())) {
            return a.h(this.cloudIoTDevice.getDeviceId());
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return (tDPIoTDevice == null || b.d(tDPIoTDevice.getDeviceIdMd5())) ? "" : this.tdpIoTDevice.getDeviceIdMd5();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceLocation() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        return robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getLocation() : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceMac() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceMac = tCDeviceBean != null ? tCDeviceBean.getDeviceMac() : null;
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        String mac = robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getMac() : null;
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        String mac2 = tDPIoTDevice != null ? tDPIoTDevice.getMac() : null;
        ThingDevice thingDevice = this.thingDevice;
        return d.a(getSuitableValue(deviceMac, mac, mac2, thingDevice != null ? thingDevice.getMac() : null, ""));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceModel() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceName = tCDeviceBean != null ? tCDeviceBean.getDeviceName() : null;
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        String model = robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getModel() : null;
        ThingDevice thingDevice = this.thingDevice;
        String model2 = thingDevice != null ? thingDevice.getModel() : null;
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return getSuitableValue(deviceName, model, model2, tDPIoTDevice != null ? tDPIoTDevice.getDeviceModel() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceName() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo != null && !b.d(robotBaseDeviceInfo.getNickname())) {
            return this.baseDeviceInfo.getNickname();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !b.d(thingDevice.getNickname())) {
            return this.thingDevice.getNickname();
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean == null || b.d(tCDeviceBean.getAlias())) {
            return "";
        }
        try {
            return a.a(this.cloudIoTDevice.getAlias());
        } catch (IllegalArgumentException e11) {
            qb0.a.e("Base64 decode error. Origin string: " + this.cloudIoTDevice.getAlias());
            e11.printStackTrace();
            return "";
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceRegion() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo != null && !e.d(robotBaseDeviceInfo.getRegion())) {
            return this.baseDeviceInfo.getRegion();
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getThingInfo() == null || e.d(this.thingDevice.getThingInfo().getRegion())) ? "" : this.thingDevice.getThingInfo().getRegion();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceType() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceType = tCDeviceBean != null ? tCDeviceBean.getDeviceType() : null;
        ThingDevice thingDevice = this.thingDevice;
        String deviceType2 = thingDevice != null ? thingDevice.getDeviceType() : null;
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        String deviceType3 = tDPIoTDevice != null ? tDPIoTDevice.getDeviceType() : null;
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        return getSuitableValue(deviceType, deviceType2, deviceType3, robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getType() : null, "");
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
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getIp() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return (tDPIoTDevice == null || tDPIoTDevice.getIp() == null) ? "" : this.tdpIoTDevice.getIp();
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
        return "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getOriginalDeviceIdMD5() {
        return "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceIDMD5() {
        return "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceId() {
        return "";
    }

    public RobotBaseDeviceInfo getRobotBaseDeviceInfo() {
        return this.baseDeviceInfo;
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
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public String getSpecs() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        String specs = robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getSpecs() : null;
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        String strA = tDPIoTDevice != null ? p.a(tDPIoTDevice.getDeviceModel()) : null;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return getSuitableValue(specs, strA, tCDeviceBean != null ? p.a(tCDeviceBean.getDeviceModel()) : null, null);
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public TPDiscoverDevice getTDPDevice() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        if (tDPIoTDevice != null) {
            return new TPDiscoverDevice(tDPIoTDevice);
        }
        return null;
    }

    public TDPIoTDevice getTdpRobotDevice() {
        return this.tdpIoTDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public ThingDevice getThingDevice() {
        return this.thingDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getThingGatewayUrl() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingGatewayUrlV2();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getThingGatewayUrlV2() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingGatewayUrlV2();
        }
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

    public ThingSetting getThingSetting() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingSetting();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public ThingShadow getThingShadow() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingShadow();
        }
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
        return this.isDataFromThing;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDeviceOn() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDynamicLightEffectEnable() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isFirmwareSupportIoTCloud() {
        return true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isHasThingOrCloudDevice() {
        return (this.cloudIoTDevice == null && this.thingDevice == null) ? false : true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isLocalOnly() {
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (robotBaseDeviceInfo == null) {
            return this.thingDevice == null && this.cloudIoTDevice == null;
        }
        if (robotBaseDeviceInfo.getRobotComponent() != null && this.baseDeviceInfo.getRobotComponent().hasComponent(RobotComponentType.IOT_CLOUD)) {
            if (this.thingDevice == null) {
                return true;
            }
        } else if (this.cloudIoTDevice == null) {
            return true;
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSubDevice() {
        return false;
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
        return true;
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
        ThingDevice thingDevice;
        boolean z11 = this.cloudIoTDevice == null && (thingDevice = this.thingDevice) != null && thingDevice.getThingInfo() != null && this.thingDevice.getThingInfo().getRole() == EnumUserRole.ROLE_USER.getValue();
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return (tCDeviceBean != null && tCDeviceBean.getRole() == EnumUserRole.ROLE_USER) || z11;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setCloudIoTDevice(TCDeviceBean tCDeviceBean) {
        this.cloudIoTDevice = tCDeviceBean;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setCommonDevice(boolean z11) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.setCommonDevice(z11);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setDataFromThing(boolean z11) {
        this.isDataFromThing = z11;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setLocalIoTDevice(Object obj) {
        if (obj instanceof RobotBaseDeviceInfo) {
            this.baseDeviceInfo = (RobotBaseDeviceInfo) obj;
        }
    }

    public void setRobotBaseDeviceInfo(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        this.baseDeviceInfo = robotBaseDeviceInfo;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setTDPDevice(TPDiscoverDevice tPDiscoverDevice) {
        if (tPDiscoverDevice != null) {
            this.tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
        } else {
            this.tdpIoTDevice = null;
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setThingDevice(@Nullable ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
    }

    public void setThingSetting(ThingSetting thingSetting) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.setThingSetting(thingSetting);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setThingShadow(ThingShadow thingShadow) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.setThingShadow(thingShadow);
        }
        if (this.baseDeviceInfo == null || thingShadow == null || thingShadow.getState() == null) {
            return;
        }
        this.baseDeviceInfo.updateDeviceShadow(thingShadow.getState().getReported());
    }

    public void updateIoTDeviceStateOnline() {
        ThingDevice thingDevice;
        if (!this.isDataFromThing || (thingDevice = this.thingDevice) == null || thingDevice.isThingOnline()) {
            setDeviceState(EnumIoTDeviceState.ONLINE);
        } else {
            setDeviceState(EnumIoTDeviceState.OFFLINE);
        }
        qz.d.i("updateIoTDeviceStateOnline", this);
    }

    public void updateLocalIoTDevice(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        RobotBaseDeviceInfo robotBaseDeviceInfo2 = this.baseDeviceInfo;
        this.baseDeviceInfo = robotBaseDeviceInfo;
        if (robotBaseDeviceInfo != null && robotBaseDeviceInfo.getRobotComponent() == null && robotBaseDeviceInfo2 != null && robotBaseDeviceInfo2.getRobotComponent() != null) {
            this.baseDeviceInfo.setRobotComponent(robotBaseDeviceInfo2.robotComponent);
        }
        RobotBaseDeviceInfo robotBaseDeviceInfo3 = this.baseDeviceInfo;
        if (robotBaseDeviceInfo3 != null && robotBaseDeviceInfo2 != null && robotBaseDeviceInfo3.getVacStatus() == 0 && this.baseDeviceInfo.getVacStatus() != robotBaseDeviceInfo2.getVacStatus()) {
            this.baseDeviceInfo.setVacStatus(robotBaseDeviceInfo2.getVacStatus());
        }
        updateIoTDeviceStateOnline();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void updateThingShadow(long j11, Map<String, Object> map, Map<String, Object> map2) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.updateThingShadow(j11, map, map2);
        }
        ThingShadow thingShadow = getThingShadow();
        if (this.baseDeviceInfo == null || thingShadow == null || j11 < thingShadow.getVersion()) {
            return;
        }
        RobotBaseDeviceInfo robotBaseDeviceInfo = this.baseDeviceInfo;
        if (map2 != null) {
            map = map2;
        }
        robotBaseDeviceInfo.updateDeviceShadow(map);
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public RobotBaseDeviceInfo getLocalIoTDevice() {
        return this.baseDeviceInfo;
    }

    public ALRobotDevice(TDPIoTDevice tDPIoTDevice) {
        this.tdpIoTDevice = tDPIoTDevice;
    }

    public ALRobotDevice(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        this.baseDeviceInfo = robotBaseDeviceInfo;
    }

    public ALRobotDevice(@Nullable ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
    }

    public ALRobotDevice(RobotDeviceCache robotDeviceCache) {
        if (robotDeviceCache.getCloudIoTDevice() != null) {
            this.cloudIoTDevice = new TCDeviceBean(robotDeviceCache.getCloudIoTDevice());
        }
        if (robotDeviceCache.getThingDevice() != null) {
            this.thingDevice = robotDeviceCache.getThingDevice();
        }
        this.baseDeviceInfo = robotDeviceCache.getRobotBaseDeviceInfo();
        this.isBackupFromCache = true;
        setDeviceState(robotDeviceCache.getDeviceState());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setDeviceOn(boolean z11) {
    }
}
