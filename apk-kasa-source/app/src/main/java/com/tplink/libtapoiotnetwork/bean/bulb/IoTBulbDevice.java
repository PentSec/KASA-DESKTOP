package com.tplink.libtapoiotnetwork.bean.bulb;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtapoiotnetwork.bean.bulb.params.BulbDeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.bulb.result.BulbDeviceRunningInfoResult;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.util.Map;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTBulbDevice extends LocalIoTBaseDevice {
    private transient boolean autoEnable;
    private transient String autoMode;
    private int brightness;

    @c("color_temp")
    private int colorTemp;

    @Nullable
    @c("color_temp_range")
    private int[] colorTempRange;

    @c("dynamic_light_effect_enable")
    private boolean dynamicLightEffectEnable;

    @c("dynamic_light_effect_id")
    private String dynamicLightEffectId;
    private int hue;
    private int saturation;

    public IoTBulbDevice() {
    }

    public String getAutoMode() {
        return this.autoMode;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public int getColorTemp() {
        return this.colorTemp;
    }

    @Nullable
    public int[] getColorTempRange() {
        return this.colorTempRange;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public DeviceInfoParams getDeviceInfoParams() {
        BulbDeviceInfoParams bulbDeviceInfoParams = new BulbDeviceInfoParams();
        bulbDeviceInfoParams.setNickname(this.nickname);
        bulbDeviceInfoParams.setAvatar(this.avatar);
        bulbDeviceInfoParams.setDeviceOn(Boolean.valueOf(this.deviceOn));
        bulbDeviceInfoParams.setLongitude(this.longitude);
        bulbDeviceInfoParams.setLatitude(this.latitude);
        bulbDeviceInfoParams.setBrightness(Integer.valueOf(this.brightness));
        bulbDeviceInfoParams.setColorTemp(Integer.valueOf(this.colorTemp));
        bulbDeviceInfoParams.setSaturation(Integer.valueOf(this.saturation));
        bulbDeviceInfoParams.setHue(Integer.valueOf(this.hue));
        bulbDeviceInfoParams.setDefaultStates(this.defaultStates);
        bulbDeviceInfoParams.setDynamicLightEffectEnable(Boolean.valueOf(this.dynamicLightEffectEnable));
        bulbDeviceInfoParams.setDynamicLightEffectId(this.dynamicLightEffectId);
        return bulbDeviceInfoParams;
    }

    public String getDynamicLightEffectId() {
        return this.dynamicLightEffectId;
    }

    public int getHue() {
        return this.hue;
    }

    public int getSaturation() {
        return this.saturation;
    }

    public boolean isAutoEnable() {
        return this.autoEnable;
    }

    public boolean isDynamicLightEffectEnable() {
        return this.dynamicLightEffectEnable;
    }

    public void setAutoEnable(boolean z11) {
        this.autoEnable = z11;
    }

    public void setAutoMode(String str) {
        this.autoMode = str;
    }

    public void setBrightness(int i11) {
        this.brightness = i11;
    }

    public void setColorTemp(int i11) {
        this.colorTemp = i11;
    }

    public void setColorTempRange(@Nullable int[] iArr) {
        this.colorTempRange = iArr;
    }

    public void setDynamicLightEffectEnable(boolean z11) {
        this.dynamicLightEffectEnable = z11;
    }

    public void setDynamicLightEffectId(String str) {
        this.dynamicLightEffectId = str;
    }

    public void setHue(int i11) {
        this.hue = i11;
    }

    public void setSaturation(int i11) {
        this.saturation = i11;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceInfoParam(DeviceInfoParams deviceInfoParams) {
        super.updateDeviceInfoParam(deviceInfoParams);
        if (deviceInfoParams instanceof BulbDeviceInfoParams) {
            BulbDeviceInfoParams bulbDeviceInfoParams = (BulbDeviceInfoParams) deviceInfoParams;
            if (bulbDeviceInfoParams.getBrightness() != null) {
                this.brightness = bulbDeviceInfoParams.getBrightness().intValue();
            }
            if (bulbDeviceInfoParams.getHue() != null) {
                this.hue = bulbDeviceInfoParams.getHue().intValue();
            }
            if (bulbDeviceInfoParams.getSaturation() != null) {
                this.saturation = bulbDeviceInfoParams.getSaturation().intValue();
            }
            if (bulbDeviceInfoParams.getColorTemp() != null) {
                this.colorTemp = bulbDeviceInfoParams.getColorTemp().intValue();
            }
            if (bulbDeviceInfoParams.getDynamicLightEffectEnable() != null) {
                this.dynamicLightEffectEnable = bulbDeviceInfoParams.getDynamicLightEffectEnable().booleanValue();
            }
            if (bulbDeviceInfoParams.getDynamicLightEffectId() != null) {
                this.dynamicLightEffectId = bulbDeviceInfoParams.getDynamicLightEffectId();
            }
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceRunningInfo(DeviceRunningInfoResult deviceRunningInfoResult, boolean z11) {
        super.updateDeviceRunningInfo(deviceRunningInfoResult, z11);
        if (deviceRunningInfoResult instanceof BulbDeviceRunningInfoResult) {
            BulbDeviceRunningInfoResult bulbDeviceRunningInfoResult = (BulbDeviceRunningInfoResult) deviceRunningInfoResult;
            this.brightness = bulbDeviceRunningInfoResult.getBrightness();
            this.colorTemp = bulbDeviceRunningInfoResult.getColorTemp();
            this.hue = bulbDeviceRunningInfoResult.getHue();
            this.saturation = bulbDeviceRunningInfoResult.getSaturation();
            if (bulbDeviceRunningInfoResult.getAutoMode() != null) {
                this.autoMode = bulbDeviceRunningInfoResult.getAutoMode();
            }
            this.dynamicLightEffectEnable = bulbDeviceRunningInfoResult.isDynamicLightEffectEnable();
            this.dynamicLightEffectId = bulbDeviceRunningInfoResult.getDynamicLightEffectId();
        }
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice
    public void updateDeviceShadow(Map<String, Object> map) {
        super.updateDeviceShadow(map);
        if (map != null) {
            if (map.containsKey("on")) {
                Object obj = map.get("on");
                this.deviceOn = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            }
            if (map.containsKey(DefaultStatesBean.KEY_BRIGHTNESS)) {
                Object obj2 = map.get(DefaultStatesBean.KEY_BRIGHTNESS);
                this.brightness = obj2 instanceof Number ? ((Number) obj2).intValue() : 0;
            }
            if (map.containsKey("color_temp")) {
                Object obj3 = map.get("color_temp");
                this.colorTemp = obj3 instanceof Number ? ((Number) obj3).intValue() : 0;
            }
            if (map.containsKey("hue")) {
                Object obj4 = map.get("hue");
                this.hue = obj4 instanceof Number ? ((Number) obj4).intValue() : 0;
            }
            if (map.containsKey("saturation")) {
                Object obj5 = map.get("saturation");
                this.saturation = obj5 instanceof Number ? ((Number) obj5).intValue() : 0;
            }
            if (map.containsKey(CurrentSmartMode.AUTO_MODE)) {
                Object obj6 = map.get(CurrentSmartMode.AUTO_MODE);
                this.autoEnable = (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
            }
            if (map.containsKey("auto_mode")) {
                this.autoMode = (String) map.get("auto_mode");
            }
            if (map.containsKey("dynamic_light_effect_enable")) {
                Object obj7 = map.get("dynamic_light_effect_enable");
                this.dynamicLightEffectEnable = (obj7 instanceof Boolean) && ((Boolean) obj7).booleanValue();
            }
            if (map.containsKey("dynamic_light_effect_id")) {
                this.dynamicLightEffectId = (String) map.get("dynamic_light_effect_id");
            }
        }
    }

    public IoTBulbDevice(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.deviceId = thingShadowResult.getThingName();
        this.type = thingDetail.getDeviceType();
        this.model = thingDetail.getModel();
        this.ssid = thingDetail.getSsid();
        this.mac = thingDetail.getMac();
        this.hwVer = thingDetail.getHwVer();
        this.hwId = thingDetail.getHwId();
        this.fwVer = thingDetail.getFwVer();
        this.fwId = thingDetail.getFwId();
        this.oemId = thingDetail.getOemId();
        this.f67954ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.timeDiff = thingSetting.getTimeDiff().intValue();
        this.region = thingSetting.getRegion();
        this.lang = thingSetting.getLang();
        this.specs = thingSetting.getSpecs();
        this.defaultStates = (DefaultStatesBean) b.a(thingSetting.getDefaultStates(), DefaultStatesBean.class);
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("on");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.deviceOn = (reportedValue instanceof Boolean) && ((Boolean) reportedValue).booleanValue();
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty(DefaultStatesBean.KEY_BRIGHTNESS);
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                this.brightness = reportedValue2 instanceof Number ? ((Number) reportedValue2).intValue() : 0;
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("color_temp");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.colorTemp = reportedValue3 instanceof Number ? ((Number) reportedValue3).intValue() : 0;
                if (thingProperty3.getSpecs() != null) {
                    int min = (int) thingProperty3.getSpecs().getMin();
                    int max = (int) thingProperty3.getSpecs().getMax();
                    if (min != 0 && max != 0 && min <= max) {
                        this.colorTempRange = new int[]{min, max};
                    }
                }
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("hue");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.hue = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("saturation");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.saturation = reportedValue5 instanceof Number ? ((Number) reportedValue5).intValue() : 0;
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty(CurrentSmartMode.AUTO_MODE);
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.autoEnable = (reportedValue6 instanceof Boolean) && ((Boolean) reportedValue6).booleanValue();
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("auto_mode");
            if (thingProperty7 != null) {
                this.autoMode = (String) thingShadowResult.getReportedValue(thingProperty7);
            }
            ThingProperty thingProperty8 = thingModel.getThingProperty("dynamic_light_effect_enable");
            if (thingProperty8 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty8);
                this.dynamicLightEffectEnable = (reportedValue7 instanceof Boolean) && ((Boolean) reportedValue7).booleanValue();
            }
            ThingProperty thingProperty9 = thingModel.getThingProperty("dynamic_light_effect_id");
            if (thingProperty9 != null) {
                this.dynamicLightEffectId = (String) thingShadowResult.getReportedValue(thingProperty9);
            }
        }
    }
}
