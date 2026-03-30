package com.tplink.libtapoiotnetwork.common;

import ac0.a;
import ac0.b;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.common.IoTDeviceCache;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import g80.p;
import java.util.Map;
import org.apache.commons.lang.e;
import xc0.d;
import yc0.c;

/* JADX INFO: loaded from: classes6.dex */
public class ALIoTDevice extends BaseALIoTDevice {
    protected TCDeviceBean cloudIoTDevice;
    private boolean isDataFromThing = false;

    @Nullable
    private LocalIoTBaseDevice localIoTDevice;
    protected TDPIoTDevice tdpIoTDevice;

    @Nullable
    private ThingDevice thingDevice;

    public ALIoTDevice(TCDeviceBean tCDeviceBean) {
        this.cloudIoTDevice = tCDeviceBean;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getAppServerUrl() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return tCDeviceBean != null ? tCDeviceBean.getAppServerUrl() : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBindCount() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            return ((IoTSubDevice) localIoTBaseDevice).getBindCount();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBrightness() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTBaseDevice).getBrightness();
        }
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return ((IoTLightStripDevice) localIoTBaseDevice).getBrightness();
        }
        if (localIoTBaseDevice instanceof IoTPowerStripDevice) {
            return ((IoTPowerStripDevice) localIoTBaseDevice).getBrightness().intValue();
        }
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            return ((IoTWiFiSwitchDevice) localIoTBaseDevice).getBrightness();
        }
        if (localIoTBaseDevice instanceof IoTPlugDevice) {
            return ((IoTPlugDevice) localIoTBaseDevice).getBrightness();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTBaseDevice).getColorTemp();
        }
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return ((IoTLightStripDevice) localIoTBaseDevice).getColorTemp();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceFwVer() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        String fwVer = localIoTBaseDevice != null ? localIoTBaseDevice.getFwVer() : null;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String fwVer2 = tCDeviceBean != null ? tCDeviceBean.getFwVer() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(fwVer, fwVer2, thingDevice != null ? thingDevice.getFwVer() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceHwVer() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceHwVer = tCDeviceBean != null ? tCDeviceBean.getDeviceHwVer() : null;
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        String hwVer = localIoTBaseDevice != null ? localIoTBaseDevice.getHwVer() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(deviceHwVer, hwVer, thingDevice != null ? thingDevice.getHwVer() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIcon() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice == null || localIoTBaseDevice.getAvatar() == null) {
            return null;
        }
        return this.localIoTDevice.getAvatar();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceId() {
        return getThingName();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIdMD5() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && !b.d(localIoTBaseDevice.getDeviceId())) {
            return a.h(this.localIoTDevice.getDeviceId());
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return localIoTBaseDevice != null ? localIoTBaseDevice.getLocation() : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceMac() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceMac = tCDeviceBean != null ? tCDeviceBean.getDeviceMac() : null;
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        String mac = localIoTBaseDevice != null ? localIoTBaseDevice.getMac() : null;
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        String mac2 = tDPIoTDevice != null ? tDPIoTDevice.getMac() : null;
        ThingDevice thingDevice = this.thingDevice;
        return d.a(getSuitableValue(deviceMac, mac, mac2, thingDevice != null ? thingDevice.getMac() : null, ""));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceModel() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceName = tCDeviceBean != null ? tCDeviceBean.getDeviceName() : null;
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        String model = localIoTBaseDevice != null ? localIoTBaseDevice.getModel() : null;
        ThingDevice thingDevice = this.thingDevice;
        String model2 = thingDevice != null ? thingDevice.getModel() : null;
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return getSuitableValue(deviceName, model, model2, tDPIoTDevice != null ? tDPIoTDevice.getDeviceModel() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceName() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && !b.d(localIoTBaseDevice.getNickname())) {
            return this.localIoTDevice.getNickname();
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && !e.d(localIoTBaseDevice.getRegion())) {
            return this.localIoTDevice.getRegion();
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return getSuitableValue(deviceType, deviceType2, deviceType3, localIoTBaseDevice != null ? localIoTBaseDevice.getType() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDynamicLightEffectId() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTBaseDevice).getDynamicLightEffectId();
        }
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            return ((IoTWiFiSwitchDevice) localIoTBaseDevice).getFanSpeedLevel();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getHue() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTBaseDevice).getHue();
        }
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return ((IoTLightStripDevice) localIoTBaseDevice).getHue();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getIp() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return (tDPIoTDevice == null || tDPIoTDevice.getIp() == null) ? "" : this.tdpIoTDevice.getIp();
    }

    public String getLang() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && localIoTBaseDevice.getLang() != null) {
            return this.localIoTDevice.getLang();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getLang();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public long getLatestLogTimestamp() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            return ((IoTSubDevice) localIoTBaseDevice).getLatestLogTimestamp();
        }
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            String originalDeviceId = ((IoTSubDevice) localIoTBaseDevice).getOriginalDeviceId();
            if (!e.d(originalDeviceId)) {
                return originalDeviceId;
            }
        } else if (localIoTBaseDevice instanceof IoTPowerStripDevice) {
            String originalDeviceId2 = ((IoTPowerStripDevice) localIoTBaseDevice).getOriginalDeviceId();
            if (!e.d(originalDeviceId2)) {
                return originalDeviceId2;
            }
        } else if (localIoTBaseDevice instanceof IoTWiFiSwitchDevice) {
            String originalDeviceId3 = ((IoTWiFiSwitchDevice) localIoTBaseDevice).getOriginalDeviceId();
            if (!e.d(originalDeviceId3)) {
                return originalDeviceId3;
            }
        }
        ThingDevice thingDevice = this.thingDevice;
        String originalThingName = thingDevice != null ? thingDevice.getOriginalThingName() : null;
        return !e.d(originalThingName) ? originalThingName : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getOriginalDeviceIdMD5() {
        String originalDeviceId = getOriginalDeviceId();
        return !TextUtils.isEmpty(originalDeviceId) ? a.h(originalDeviceId) : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceIDMD5() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && !b.d(localIoTBaseDevice.getParentDeviceId())) {
            return a.h(this.localIoTDevice.getParentDeviceId());
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || e.d(thingDevice.getEdgeThingName())) ? "" : a.h(this.thingDevice.getEdgeThingName());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceId() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && !b.d(localIoTBaseDevice.getParentDeviceId())) {
            return this.localIoTDevice.getParentDeviceId();
        }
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTBaseDevice).getSaturation();
        }
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return ((IoTLightStripDevice) localIoTBaseDevice).getSaturation();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public String getSpecs() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        String specs = localIoTBaseDevice != null ? localIoTBaseDevice.getSpecs() : null;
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

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public ThingDevice getThingDevice() {
        return this.thingDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Deprecated
    public String getThingGatewayUrl() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingGatewayUrl();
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
    @Nullable
    public String getThingModelId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingModelId();
        }
        return null;
    }

    public String getThingName() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null && !b.d(localIoTBaseDevice.getDeviceId())) {
            return this.localIoTDevice.getDeviceId();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null && !b.d(thingDevice.getThingName())) {
            return this.thingDevice.getThingName();
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return (tCDeviceBean == null || b.d(tCDeviceBean.getDeviceId())) ? "" : this.cloudIoTDevice.getDeviceId();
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

    public String getThingUrl() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingUrl();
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
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isDeviceOn();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDynamicLightEffectEnable() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTBaseDevice).isDynamicLightEffectEnable();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isFirmwareSupportIoTCloud() {
        if (isTapoBulb()) {
            return true;
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return tDPIoTDevice != null ? tDPIoTDevice.isSupportIoTCloud() : this.thingDevice != null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isHasThingOrCloudDevice() {
        return (this.cloudIoTDevice == null && this.thingDevice == null) ? false : true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isLocalOnly() {
        return isNoCloud();
    }

    public boolean isNoCloud() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice == null) {
            return this.thingDevice == null && this.cloudIoTDevice == null;
        }
        if (localIoTBaseDevice.isSupportComponent(EnumIoTComponent.IOT_CLOUD)) {
            if (this.thingDevice == null) {
                return true;
            }
        } else if (this.cloudIoTDevice == null) {
            return true;
        }
        return false;
    }

    public boolean isPlugP105OfJP() {
        if (!"P105".equals(getDeviceModel())) {
            return false;
        }
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if ((localIoTBaseDevice instanceof IoTPlugDevice) && "JP".equals(localIoTBaseDevice.getSpecs())) {
            return true;
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return (tCDeviceBean == null || tCDeviceBean.getDeviceModel() == null || !this.cloudIoTDevice.getDeviceModel().contains("JP")) ? false : true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportChild() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportChild();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportCloudConnect() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportCloudConnect();
        }
        return false;
    }

    public boolean isSupportColor() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportColor();
        }
        return false;
    }

    public boolean isSupportColorAndColorTemp() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportColorAndColorTemp();
        }
        return false;
    }

    public boolean isSupportColorTemp() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportColorTemp();
        }
        return false;
    }

    public boolean isSupportComponent(EnumIoTComponent enumIoTComponent) {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportComponent(enumIoTComponent);
        }
        return false;
    }

    public boolean isSupportDefaultStates() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportDefaultStates();
        }
        return false;
    }

    public boolean isSupportDeviceLocalTime() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportComponent(EnumIoTComponent.DEVICE_LOCAL_TIME);
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportDeviceShare() {
        return true;
    }

    public boolean isSupportFirmware() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportFirmware();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportIoTCloud() {
        return this.thingDevice != null;
    }

    public boolean isSupportIoTCloudComponent() {
        if (this.localIoTDevice == null) {
            return false;
        }
        if (isTapoBulb()) {
            return true;
        }
        return this.localIoTDevice.isSupportIoTCloudComponent();
    }

    public boolean isSupportIoTComponent(EnumIoTComponent enumIoTComponent) {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportComponent(enumIoTComponent);
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportLED() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportLED();
        }
        return false;
    }

    public boolean isSupportLightEffect() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportComponent(EnumIoTComponent.LIGHT_EFFECT);
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportSunriseSunset() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportSunriseSunset();
        }
        return false;
    }

    public boolean isSupportTempAndHumidity() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportTempAndHumidity();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoDimmerPlug() {
        if (isPlug()) {
            return c.q(getDeviceModel());
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoLightStrip() {
        if (!isTapoBulb()) {
            return false;
        }
        return isSupportComponent(EnumIoTComponent.LIGHT_STRIP) || c.t(getDeviceModel());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoPowerStrip() {
        if (isPlug() || isBulb()) {
            return c.w(getDeviceModel());
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoPowerStripChildDevice() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return localIoTBaseDevice != null && localIoTBaseDevice.getComponents() != null && !this.localIoTDevice.getComponents().isEmpty() ? (!isTapoPowerStrip() || isSupportChild() || TextUtils.isEmpty(getOriginalDeviceId())) ? false : true : isTapoPowerStrip() && !TextUtils.isEmpty(getOriginalDeviceId());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoPowerStripParentDevice() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return localIoTBaseDevice != null && localIoTBaseDevice.getComponents() != null && !this.localIoTDevice.getComponents().isEmpty() ? isTapoPowerStrip() && isSupportChild() && TextUtils.isEmpty(getOriginalDeviceId()) : isTapoPowerStrip() && TextUtils.isEmpty(getOriginalDeviceId());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoRemodelKasaDimmer() {
        return c.C(getDeviceModel()) || (c.z(getDeviceModel()) && isSupportComponent(EnumIoTComponent.DIMMER_CALIBRATION));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoSubDevice() {
        if (!e.d(getParentDeviceId())) {
            return true;
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isSubThing();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoSwitchChildDevice() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return localIoTBaseDevice != null && localIoTBaseDevice.getComponents() != null && !this.localIoTDevice.getComponents().isEmpty() ? (!isTapoSwitchStrip() || isSupportChild() || TextUtils.isEmpty(getOriginalDeviceId())) ? false : true : isTapoSwitchStrip() && !TextUtils.isEmpty(getOriginalDeviceId());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoSwitchParentDevice() {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        return localIoTBaseDevice != null && localIoTBaseDevice.getComponents() != null && !this.localIoTDevice.getComponents().isEmpty() ? isTapoSwitchStrip() && isSupportChild() && TextUtils.isEmpty(getOriginalDeviceId()) : isTapoSwitchStrip() && TextUtils.isEmpty(getOriginalDeviceId());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoSwitchStrip() {
        if (isTapoProtocolSwitch()) {
            return c.z(getDeviceModel());
        }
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
    public boolean isWiFiSwitchDevice() {
        return isTapoProtocolSwitch() && c.D(getDeviceModel());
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
    public void setDeviceOn(boolean z11) {
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (localIoTBaseDevice != null) {
            localIoTBaseDevice.setDeviceOn(z11);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setLocalIoTDevice(Object obj) {
        if (obj instanceof LocalIoTBaseDevice) {
            this.localIoTDevice = (LocalIoTBaseDevice) obj;
        }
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
    public void setThingDevice(ThingDevice thingDevice) {
        if (thingDevice == null) {
            this.thingDevice = null;
            return;
        }
        ThingDevice thingDevice2 = this.thingDevice;
        this.thingDevice = thingDevice;
        if (thingDevice.getThingShadow() == null && thingDevice2 != null && thingDevice2.getThingShadow() != null) {
            this.thingDevice.setThingShadow(thingDevice2.getThingShadow());
        }
        if (this.thingDevice.getThingSetting() != null || thingDevice2 == null || thingDevice2.getThingSetting() == null) {
            return;
        }
        this.thingDevice.setThingSetting(thingDevice2.getThingSetting());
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
        if (this.localIoTDevice == null || thingShadow == null || thingShadow.getState() == null) {
            return;
        }
        this.localIoTDevice.updateDeviceShadow(thingShadow.getState().getReported());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateIoTDeviceStateOnline() {
        /*
            r2 = this;
            boolean r0 = r2.isDataFromThing
            if (r0 == 0) goto L14
            com.tplink.libiotcloud.bean.ThingDevice r0 = r2.thingDevice
            if (r0 == 0) goto L14
            boolean r0 = r0.isThingOnline()
            if (r0 != 0) goto L14
            com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState r0 = com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState.OFFLINE
            r2.setDeviceState(r0)
            goto L4c
        L14:
            boolean r0 = r2.isSubDevice()
            if (r0 == 0) goto L47
            boolean r0 = r2.isDataFromThing
            if (r0 != 0) goto L47
            com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice r0 = r2.localIoTDevice
            boolean r1 = r0 instanceof com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice
            if (r1 == 0) goto L47
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r0 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r0
            java.lang.String r0 = r0.getStatus()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L41
            java.lang.String r1 = "online"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3b
            com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState r0 = com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState.ONLINE
            goto L3d
        L3b:
            com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState r0 = com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState.OFFLINE
        L3d:
            r2.setDeviceState(r0)
            goto L4c
        L41:
            com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState r0 = com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState.ONLINE
            r2.setDeviceState(r0)
            goto L4c
        L47:
            com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState r0 = com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState.ONLINE
            r2.setDeviceState(r0)
        L4c:
            java.lang.String r0 = "updateIoTDeviceStateOnline"
            qz.d.i(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotnetwork.common.ALIoTDevice.updateIoTDeviceStateOnline():void");
    }

    public void updateLocalIoTDevice(LocalIoTBaseDevice localIoTBaseDevice) {
        LocalIoTBaseDevice localIoTBaseDevice2 = this.localIoTDevice;
        this.localIoTDevice = localIoTBaseDevice;
        if (localIoTBaseDevice != null && localIoTBaseDevice2 != null) {
            localIoTBaseDevice.updateInfo(localIoTBaseDevice2);
        }
        LocalIoTBaseDevice localIoTBaseDevice3 = this.localIoTDevice;
        if (localIoTBaseDevice3 != null && localIoTBaseDevice3.getComponents() == null && localIoTBaseDevice2 != null && localIoTBaseDevice2.getComponents() != null) {
            this.localIoTDevice.setComponents(localIoTBaseDevice2.getComponents());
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
        if (this.localIoTDevice == null || thingShadow == null || j11 < thingShadow.getVersion()) {
            return;
        }
        LocalIoTBaseDevice localIoTBaseDevice = this.localIoTDevice;
        if (map2 != null) {
            map = map2;
        }
        localIoTBaseDevice.updateDeviceShadow(map);
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public LocalIoTBaseDevice getLocalIoTDevice() {
        return this.localIoTDevice;
    }

    public void setLocalIoTDevice(LocalIoTBaseDevice localIoTBaseDevice) {
        this.localIoTDevice = localIoTBaseDevice;
    }

    public ALIoTDevice(TDPIoTDevice tDPIoTDevice) {
        this.tdpIoTDevice = tDPIoTDevice;
    }

    public ALIoTDevice(@Nullable LocalIoTBaseDevice localIoTBaseDevice) {
        this.localIoTDevice = localIoTBaseDevice;
    }

    public ALIoTDevice(@Nullable ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
    }

    public ALIoTDevice(IoTDeviceCache ioTDeviceCache) {
        if (ioTDeviceCache.getCloudIoTDevice() != null) {
            this.cloudIoTDevice = new TCDeviceBean(ioTDeviceCache.getCloudIoTDevice());
        }
        if (ioTDeviceCache.getThingDevice() != null) {
            this.thingDevice = ioTDeviceCache.getThingDevice();
        }
        this.localIoTDevice = ioTDeviceCache.getLocalIoTDevice();
        q30.a.a(this, ioTDeviceCache.getDeviceInfoJson());
        this.isBackupFromCache = true;
        setDeviceState(ioTDeviceCache.getDeviceState());
    }
}
