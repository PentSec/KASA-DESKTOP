package com.tplinkra.iot.events;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.data.AccountEventData;
import com.tplinkra.iot.events.data.AccountFeaturesEventData;
import com.tplinkra.iot.events.data.ActivityEventData;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.DeviceAbnormalEventData;
import com.tplinkra.iot.events.data.DeviceGroupsEventData;
import com.tplinkra.iot.events.data.DeviceLoadAbnormalEventData;
import com.tplinkra.iot.events.data.DeviceNormalEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.HubEventData;
import com.tplinkra.iot.events.data.LightEventData;
import com.tplinkra.iot.events.data.LocationEventData;
import com.tplinkra.iot.events.data.LockEventData;
import com.tplinkra.iot.events.data.RouterEventData;
import com.tplinkra.iot.events.data.SceneEventData;
import com.tplinkra.iot.events.data.SensorEventData;
import com.tplinkra.iot.events.data.SmartActionEventData;
import com.tplinkra.iot.events.data.SubscriptionGatewayEventData;
import com.tplinkra.iot.events.data.SwitchEventData;
import com.tplinkra.iot.events.data.TerminalEventData;
import com.tplinkra.iot.events.data.UserPlaceEventData;
import com.tplinkra.iot.events.data.UserProfileEventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;
import com.tplinkra.iot.util.IOTUtils;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public class JsonEventDataParser {
    j j_eventData;
    private Message message;

    /* JADX INFO: renamed from: com.tplinkra.iot.events.JsonEventDataParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory = iArr;
            try {
                iArr[DeviceCategory.DEVICE_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public JsonEventDataParser(Message message, j jVar) {
        this.message = message;
        this.j_eventData = jVar;
    }

    private EventData getAccountFeaturesEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, AccountFeaturesEventData.class);
    }

    private EventData getActivityEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, ActivityEventData.class);
    }

    private EventData getAudioOnOffEventData() {
        DeviceCategory deviceCategory;
        if (this.j_eventData == null || (deviceCategory = this.message.getDevice().getDeviceCategory()) == null) {
            return null;
        }
        return deviceCategory == DeviceCategory.DEVICE_HUB ? getHubEventData() : (EventData) Utils.B(this.j_eventData, EventData.class);
    }

    private EventData getButtonPressedEventData() {
        DeviceCategory deviceCategory;
        if (this.j_eventData == null || (deviceCategory = this.message.getDevice().getDeviceCategory()) == null) {
            return null;
        }
        return deviceCategory == DeviceCategory.DEVICE_CAMERA ? getCameraEventData() : (EventData) Utils.B(this.j_eventData, EventData.class);
    }

    private EventData getDeviceAbnormalEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, DeviceAbnormalEventData.class);
    }

    private EventData getDeviceGroupEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, DeviceGroupsEventData.class);
    }

    private EventData getDeviceLoadAbnormalEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, DeviceLoadAbnormalEventData.class);
    }

    private EventData getDeviceNormalEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, DeviceNormalEventData.class);
    }

    private EventData getRouterEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, RouterEventData.class);
    }

    private EventData getSirenOnOffEventData() {
        DeviceCategory deviceCategory;
        if (this.j_eventData == null || (deviceCategory = this.message.getDevice().getDeviceCategory()) == null) {
            return null;
        }
        if (deviceCategory == DeviceCategory.DEVICE_HUB) {
            return getHubEventData();
        }
        if (deviceCategory.getNormalizedCategory() == DeviceCategory.DEVICE_CAMERA) {
            return getCameraEventData();
        }
        return null;
    }

    private EventData getSmartActionEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SmartActionEventData.class);
    }

    private EventData getSubscriptionEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SubscriptionGatewayEventData.class);
    }

    private EventData getTemperatureEventData() {
        DeviceCategory deviceCategory;
        if (this.j_eventData == null || (deviceCategory = this.message.getDevice().getDeviceCategory()) == null) {
            return null;
        }
        if (deviceCategory == DeviceCategory.DEVICE_SWITCH) {
            return getSwitchEventData();
        }
        if (deviceCategory == DeviceCategory.DEVICE_CAMERA) {
            return getCameraEventData();
        }
        return null;
    }

    private EventData getTerminalEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, TerminalEventData.class);
    }

    private EventData getUserPlaceEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, UserPlaceEventData.class);
    }

    private EventData getUserProfileEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, UserProfileEventData.class);
    }

    public EventData accountEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, AccountEventData.class);
    }

    public EventData getBatteryEventData() {
        DeviceCategory deviceCategory;
        if (this.j_eventData == null || (deviceCategory = this.message.getDevice().getDeviceCategory()) == null) {
            return null;
        }
        DeviceCategory normalizedCategory = deviceCategory.getNormalizedCategory();
        return normalizedCategory == DeviceCategory.DEVICE_CAMERA ? getCameraEventData() : normalizedCategory == DeviceCategory.DEVICE_LOCK ? getLockEventData() : (EventData) Utils.B(this.j_eventData, SensorEventData.class);
    }

    public EventData getBrightnessEventData() {
        return getOnOffEventData();
    }

    public EventData getCameraEventData() {
        return (EventData) Utils.B(this.j_eventData, CameraEventData.class);
    }

    public EventData getClientConnectDisconnectEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, RouterEventData.class);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public EventData getEventData() {
        byte b11;
        String type = this.message.extractor().getType();
        type.hashCode();
        b11 = 12;
        switch (type) {
            case "IOT.CLOUD.DEVICE_GROUP":
                return getDeviceGroupEventData();
            case "IOT.LOCATION":
                return locationEventData();
            case "IOT.CLOUD.ROUTER.RULE":
                return getRouterEventData();
            case "IOT.USER_PROFILE":
                return getUserProfileEventData();
            case "IOT.TERMINAL":
                return getTerminalEventData();
            case "IOT.ACCOUNT":
                return accountEventData();
            case "IOT.USER_PLACE":
                return getUserPlaceEventData();
            case "IOT.CLOUD.SCENE":
                return getSceneEventData();
            case "IOT.ACTIVITYCENTER":
                return getActivityEventData();
            case "IOT.ACCOUNT_FEATURES":
                return getAccountFeaturesEventData();
            case "KASA_CARE":
                return getSubscriptionEventData();
            case "IOT.DEVICE":
                String eventName = this.message.extractor().getEventName();
                eventName.hashCode();
                switch (eventName.hashCode()) {
                    case -2126016690:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TEMP_LOW_RECOVER) ? (byte) -1 : (byte) 0;
                        break;
                    case -2080159552:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TRANSACTION_TIMEOUT) ? (byte) -1 : (byte) 1;
                        break;
                    case -2067003048:
                        b11 = !eventName.equals(EventConstants.Device.NAME_DEVICE_LOAD_ABNORMAL) ? (byte) -1 : (byte) 2;
                        break;
                    case -1926453764:
                        b11 = !eventName.equals(EventConstants.Device.NAME_PIR_START) ? (byte) -1 : (byte) 3;
                        break;
                    case -1787112636:
                        b11 = !eventName.equals(EventConstants.Device.NAME_UNLOCK) ? (byte) -1 : (byte) 4;
                        break;
                    case -1746475282:
                        b11 = !eventName.equals(EventConstants.Device.NAME_MOTION_TRIGGERED) ? (byte) -1 : (byte) 5;
                        break;
                    case -1572334007:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TRIGGER_STOP) ? (byte) -1 : (byte) 6;
                        break;
                    case -1386014676:
                        b11 = !eventName.equals(EventConstants.Device.NAME_PERSON_DETECTED) ? (byte) -1 : (byte) 7;
                        break;
                    case -1349782216:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BLINK_END) ? (byte) -1 : (byte) 8;
                        break;
                    case -1318897338:
                        b11 = !eventName.equals(EventConstants.Device.NAME_AUDIO_OFF) ? (byte) -1 : (byte) 9;
                        break;
                    case -1092994444:
                        b11 = !eventName.equals(EventConstants.Device.NAME_LOCAL_STORAGE_CORRUPTED) ? (byte) -1 : (byte) 10;
                        break;
                    case -1074304094:
                        b11 = !eventName.equals(EventConstants.Device.NAME_VIDEO_SUMMARY) ? (byte) -1 : (byte) 11;
                        break;
                    case -918915889:
                        if (!eventName.equals(EventConstants.Device.NAME_TEMP_OVERHEAT)) {
                            b11 = -1;
                        }
                        break;
                    case -538343351:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TEMP_LOW) ? (byte) -1 : (byte) 13;
                        break;
                    case -358594857:
                        b11 = !eventName.equals(EventConstants.Device.NAME_Z_DEVICE_NOT_CERTIFIED) ? (byte) -1 : (byte) 14;
                        break;
                    case -341909096:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TRIGGER) ? (byte) -1 : BinaryMemcacheOpcodes.PREPEND;
                        break;
                    case -311287208:
                        b11 = !eventName.equals(EventConstants.Device.NAME_COLOR_TEMPERATURE) ? (byte) -1 : (byte) 16;
                        break;
                    case -242062881:
                        b11 = !eventName.equals(EventConstants.Device.NAME_STREAMING_STOP) ? (byte) -1 : (byte) 17;
                        break;
                    case -47478401:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BLINK_START) ? (byte) -1 : BinaryMemcacheOpcodes.ADDQ;
                        break;
                    case 2527:
                        b11 = !eventName.equals(EventConstants.Device.NAME_ON) ? (byte) -1 : BinaryMemcacheOpcodes.REPLACEQ;
                        break;
                    case 78159:
                        b11 = !eventName.equals(EventConstants.Device.NAME_OFF) ? (byte) -1 : BinaryMemcacheOpcodes.DELETEQ;
                        break;
                    case 2342187:
                        b11 = !eventName.equals(EventConstants.Device.NAME_LOCK) ? (byte) -1 : BinaryMemcacheOpcodes.INCREMENTQ;
                        break;
                    case 2432586:
                        b11 = !eventName.equals(EventConstants.Device.NAME_OPEN) ? (byte) -1 : BinaryMemcacheOpcodes.DECREMENTQ;
                        break;
                    case 2515504:
                        b11 = !eventName.equals(EventConstants.Device.NAME_RING) ? (byte) -1 : BinaryMemcacheOpcodes.QUITQ;
                        break;
                    case 32155637:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BUTTON_PRESSED) ? (byte) -1 : BinaryMemcacheOpcodes.FLUSHQ;
                        break;
                    case 64218584:
                        b11 = !eventName.equals(EventConstants.Device.NAME_CLOSE) ? (byte) -1 : BinaryMemcacheOpcodes.APPENDQ;
                        break;
                    case 64304963:
                        b11 = !eventName.equals(EventConstants.Device.NAME_COLOR) ? (byte) -1 : BinaryMemcacheOpcodes.PREPENDQ;
                        break;
                    case 132750008:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BATTERY_CHARGING_DISABLED) ? (byte) -1 : (byte) 27;
                        break;
                    case 154406133:
                        b11 = !eventName.equals(EventConstants.Device.NAME_PIR_END) ? (byte) -1 : BinaryMemcacheOpcodes.TOUCH;
                        break;
                    case 205840092:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TAMPERED) ? (byte) -1 : BinaryMemcacheOpcodes.GAT;
                        break;
                    case 312590202:
                        b11 = !eventName.equals(EventConstants.Device.NAME_DOUBLE_CLICK) ? (byte) -1 : BinaryMemcacheOpcodes.GATQ;
                        break;
                    case 312709351:
                        b11 = !eventName.equals(EventConstants.Device.NAME_SOUND_TRIGGERED) ? (byte) -1 : (byte) 31;
                        break;
                    case 386742765:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BATTERY) ? (byte) -1 : (byte) 32;
                        break;
                    case 403464572:
                        b11 = !eventName.equals(EventConstants.Device.NAME_LOCAL_STORAGE_ATTACHED) ? (byte) -1 : BinaryMemcacheOpcodes.SASL_AUTH;
                        break;
                    case 433141802:
                        b11 = !eventName.equals(EventConstants.Device.NAME_UNKNOWN) ? (byte) -1 : (byte) 34;
                        break;
                    case 463135412:
                        b11 = !eventName.equals("RULE_TRIGGERED") ? (byte) -1 : BinaryMemcacheOpcodes.GATK;
                        break;
                    case 492482677:
                        b11 = !eventName.equals(EventConstants.Device.NAME_SIREN_OFF) ? (byte) -1 : BinaryMemcacheOpcodes.GATKQ;
                        break;
                    case 542134782:
                        b11 = !eventName.equals(EventConstants.Device.NAME_UNLOCKING) ? (byte) -1 : (byte) 37;
                        break;
                    case 909274954:
                        b11 = !eventName.equals(EventConstants.Device.NAME_LOCAL_STORAGE_DETACHED) ? (byte) -1 : (byte) 38;
                        break;
                    case 1056688823:
                        b11 = !eventName.equals(EventConstants.Device.NAME_LOCKING) ? (byte) -1 : (byte) 39;
                        break;
                    case 1074528416:
                        b11 = !eventName.equals(EventConstants.Device.NAME_LONG_PRESS) ? (byte) -1 : (byte) 40;
                        break;
                    case 1085971973:
                        b11 = !eventName.equals(EventConstants.Device.NAME_STREAMING_START) ? (byte) -1 : (byte) 41;
                        break;
                    case 1133254737:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BRIGHTNESS) ? (byte) -1 : (byte) 42;
                        break;
                    case 1136096656:
                        b11 = !eventName.equals(EventConstants.Device.NAME_CLIENT_DISCONNECT) ? (byte) -1 : (byte) 43;
                        break;
                    case 1143117910:
                        b11 = !eventName.equals(EventConstants.Device.NAME_CLIENT_CONNECT) ? (byte) -1 : HttpConstants.COMMA;
                        break;
                    case 1401359865:
                        b11 = !eventName.equals(EventConstants.Device.NAME_SIREN_ON) ? (byte) -1 : (byte) 45;
                        break;
                    case 1442702396:
                        b11 = !eventName.equals(EventConstants.Device.NAME_DEVICE_NORMAL) ? (byte) -1 : (byte) 46;
                        break;
                    case 1508806176:
                        b11 = !eventName.equals(EventConstants.Device.NAME_BABY_CRY_DETECTED) ? (byte) -1 : (byte) 47;
                        break;
                    case 1758570248:
                        b11 = !eventName.equals(EventConstants.Device.NAME_AUDIO_ON) ? (byte) -1 : (byte) 48;
                        break;
                    case 1867155417:
                        b11 = !eventName.equals(EventConstants.Device.NAME_TEMP_RECOVER) ? (byte) -1 : (byte) 49;
                        break;
                    case 1927855121:
                        b11 = !eventName.equals(EventConstants.Device.NAME_DEVICE_ABNORMAL) ? (byte) -1 : (byte) 50;
                        break;
                    case 2113664691:
                        b11 = !eventName.equals(EventConstants.Device.NAME_MOTION_TRIGGERED_STOP) ? (byte) -1 : (byte) 51;
                        break;
                    default:
                        b11 = -1;
                        break;
                }
                switch (b11) {
                    case 0:
                    case 12:
                    case 13:
                    case 49:
                        return getTemperatureEventData();
                    case 1:
                    case 4:
                    case 21:
                    case 34:
                    case 37:
                    case 39:
                        return getLockEventData();
                    case 2:
                        return getDeviceLoadAbnormalEventData();
                    case 3:
                    case 8:
                    case 18:
                    case 28:
                    case 30:
                    case 40:
                        return getSwitchEventData();
                    case 5:
                    case 7:
                    case 23:
                    case 31:
                    case 47:
                    case 51:
                        IOTUtils.b(this.message.getDevice(), "Device Context is mandatory for + " + this.message.extractor().getEventName());
                        if (this.message.getDevice().getDeviceCategory() == null) {
                            return (EventData) Utils.B(this.j_eventData, EventData.class);
                        }
                        int i11 = AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[this.message.getDevice().getDeviceCategory().ordinal()];
                        return i11 != 1 ? (i11 == 2 || i11 == 3) ? (EventData) Utils.B(this.j_eventData, SensorEventData.class) : (EventData) Utils.B(this.j_eventData, EventData.class) : getCameraEventData();
                    case 6:
                    case 15:
                        return getTriggerEventData();
                    case 9:
                    case 48:
                        return getAudioOnOffEventData();
                    case 10:
                    case 17:
                    case 33:
                    case 38:
                    case 41:
                        return getCameraEventData();
                    case 11:
                        return getVideoSummaryEventData();
                    case 14:
                        return getZDeviceNotCertifiedEventData();
                    case 16:
                    case 26:
                        return getLightEventData();
                    case 19:
                    case 20:
                        return getOnOffEventData();
                    case 22:
                    case 25:
                        return getOpenCloseEventData();
                    case 24:
                        return getButtonPressedEventData();
                    case 27:
                    case 32:
                        return getBatteryEventData();
                    case 29:
                        return getTamperedEventData();
                    case 35:
                        return getRuleTriggeredEventData();
                    case 36:
                    case 45:
                        return getSirenOnOffEventData();
                    case 42:
                        return getBrightnessEventData();
                    case 43:
                    case 44:
                        return getClientConnectDisconnectEventData();
                    case 46:
                        return getDeviceNormalEventData();
                    case 50:
                        return getDeviceAbnormalEventData();
                    default:
                        return (EventData) Utils.B(this.j_eventData, EventData.class);
                }
            case "IOT.SMART_ACTIONS":
                return getSmartActionEventData();
            default:
                return null;
        }
    }

    public EventData getHubEventData() {
        return (EventData) Utils.B(this.j_eventData, HubEventData.class);
    }

    public EventData getLightEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, LightEventData.class);
    }

    public EventData getLockEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, LockEventData.class);
    }

    public EventData getOnOffEventData() {
        DeviceCategory deviceCategory;
        if (this.j_eventData == null || (deviceCategory = this.message.getDevice().getDeviceCategory()) == null) {
            return null;
        }
        DeviceCategory normalizedCategory = deviceCategory.getNormalizedCategory();
        if (normalizedCategory == DeviceCategory.DEVICE_SWITCH) {
            return (EventData) Utils.B(this.j_eventData, SwitchEventData.class);
        }
        if (normalizedCategory == DeviceCategory.DEVICE_LIGHT_BULB) {
            return (EventData) Utils.B(this.j_eventData, LightEventData.class);
        }
        return null;
    }

    public EventData getOpenCloseEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SensorEventData.class);
    }

    public EventData getRuleTriggeredEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, RouterEventData.class);
    }

    public EventData getSceneEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SceneEventData.class);
    }

    public EventData getSwitchEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SwitchEventData.class);
    }

    public EventData getTamperedEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SensorEventData.class);
    }

    public EventData getTriggerEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, SensorEventData.class);
    }

    public EventData getVideoSummaryEventData() {
        return (EventData) Utils.B(this.j_eventData, VideoSummaryEventData.class);
    }

    public EventData getZDeviceNotCertifiedEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, RouterEventData.class);
    }

    public EventData locationEventData() {
        j jVar = this.j_eventData;
        if (jVar == null) {
            return null;
        }
        return (EventData) Utils.B(jVar, LocationEventData.class);
    }
}
