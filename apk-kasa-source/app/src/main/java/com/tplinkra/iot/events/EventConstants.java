package com.tplinkra.iot.events;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.util.IOTUtils;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class EventConstants {
    public static final String INTERNAL_EVENT_SOURCE = "kasacloud";
    private static Set<String> MEDIA_EVENT_NAMES;
    public static Map<String, EventMeta> EVENT_REGISTRY = new HashMap();
    public static Map<String, List<EventMeta>> EVENT_NAME_INVERSE_INDEX = new HashMap();
    private static Set<String> CAMERA_MEDIA_EVENT_NAMES = new HashSet(Arrays.asList(Device.NAME_MOTION_TRIGGERED, Device.NAME_SOUND_TRIGGERED, Device.NAME_PERSON_DETECTED, Device.NAME_BABY_CRY_DETECTED, Device.NAME_RING));

    /* JADX INFO: renamed from: com.tplinkra.iot.events.EventConstants$1, reason: invalid class name */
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
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_LOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_LIGHT_BULB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[DeviceCategory.DEVICE_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class Account {
        public static final String NAME_CREATED = "created";
        public static final String NAME_LINK = "link";
        public static final String NAME_LOGIN = "login";
        public static final String NAME_LOGOUT = "logout";
        public static final String NAME_UNLINK = "unlink";
        public static final String TYPE = "IOT.ACCOUNT";
        public static final EventMeta LOGIN = new EventMeta(TYPE, "login");
        public static final EventMeta LOGOUT = new EventMeta(TYPE, "logout");
        public static final EventMeta CREATED = new EventMeta(TYPE, "created");
        public static final EventMeta LINK = new EventMeta(TYPE, "link");
        public static final EventMeta UNLINK = new EventMeta(TYPE, "unlink");
        public static final String NAME_PASSWORD_CHANGE = "passwordChange";
        public static final EventMeta PASSWORD_CHANGE = new EventMeta(TYPE, NAME_PASSWORD_CHANGE);
        public static final String NAME_PASSWORD_RESET = "passwordReset";
        public static final EventMeta PASSWORD_RESET = new EventMeta(TYPE, NAME_PASSWORD_RESET);
    }

    public static class AccountFeatures {
        public static final String TYPE = "IOT.ACCOUNT_FEATURES";
        public static final String NAME_ACCOUNT_FEATURES_CREATED = "ACCOUNT_FEATURES_CREATED";
        public static final EventMeta ACCOUNT_FEATURES_CREATED = new EventMeta(TYPE, NAME_ACCOUNT_FEATURES_CREATED);
        public static final String NAME_ACCOUNT_FEATURES_UPDATED = "ACCOUNT_FEATURES_UPDATED";
        public static final EventMeta ACCOUNT_FEATURES_UPDATED = new EventMeta(TYPE, NAME_ACCOUNT_FEATURES_UPDATED);
        public static final String NAME_ACCOUNT_FEATURES_DELETED = "ACCOUNT_FEATURES_DELETED";
        public static final EventMeta ACCOUNT_FEATURES_DELETED = new EventMeta(TYPE, NAME_ACCOUNT_FEATURES_DELETED);

        public static Integer getEventLevel(Message message) {
            return 0;
        }
    }

    public static class ActivityCenter {
        public static final String NAME_UPDATED = "UPDATED";
        public static final String TYPE = "IOT.ACTIVITYCENTER";
        public static final String NAME_CREATED = "CREATED";
        public static final EventMeta CREATED = new EventMeta(TYPE, NAME_CREATED);
        public static final EventMeta UPDATED = new EventMeta(TYPE, "UPDATED");
        public static final String NAME_DELETED = "DELETED";
        public static final EventMeta DELETED = new EventMeta(TYPE, NAME_DELETED);
    }

    public static class ClientConnection {
        public static final String TYPE = "IOT.CLIENT.CONNECTION";
        public static final String NAME_CHANGED = "changed";
        public static final EventMeta CHANGED = new EventMeta(TYPE, NAME_CHANGED);
    }

    public static class Device {
        public static final String NAME_HELLO_IOT_CLOUD = "HELLO_IOT_CLOUD";
        public static final String NAME_RULE_TRIGGERED = "RULE_TRIGGERED";
        public static final String TYPE = "IOT.DEVICE";
        public static final String NAME_ONLINE = "ONLINE";
        public static final EventMeta ONLINE = new EventMeta(TYPE, NAME_ONLINE);
        public static final String NAME_OFFLINE = "OFFLINE";
        public static final EventMeta OFFLINE = new EventMeta(TYPE, NAME_OFFLINE);
        public static final String NAME_BIND = "BIND";
        public static final EventMeta BIND = new EventMeta(TYPE, NAME_BIND);
        public static final String NAME_UNBIND = "UNBIND";
        public static final EventMeta UNBIND = new EventMeta(TYPE, NAME_UNBIND);
        public static final String NAME_ON = "ON";
        public static final EventMeta ON = new EventMeta(TYPE, NAME_ON);
        public static final String NAME_OFF = "OFF";
        public static final EventMeta OFF = new EventMeta(TYPE, NAME_OFF);
        public static final String NAME_DOUBLE_TAP = "DOUBLE_TAP";
        public static final EventMeta DOUBLE_TAP = new EventMeta(TYPE, NAME_DOUBLE_TAP);
        public static final String NAME_TRIPLE_TAP = "TRIPLE_TAP";
        public static final EventMeta TRIPLE_TAP = new EventMeta(TYPE, NAME_TRIPLE_TAP);
        public static final String NAME_COLOR = "COLOR";
        public static final EventMeta COLOR = new EventMeta(TYPE, NAME_COLOR);
        public static final String NAME_COLOR_TEMPERATURE = "COLOR_TEMPERATURE";
        public static final EventMeta COLOR_TEMPERATURE = new EventMeta(TYPE, NAME_COLOR_TEMPERATURE);
        public static final String NAME_BRIGHTNESS = "BRIGHTNESS";
        public static final EventMeta BRIGHTNESS = new EventMeta(TYPE, NAME_BRIGHTNESS);
        public static final String NAME_TRIGGER = "TRIGGER";
        public static final EventMeta TRIGGER = new EventMeta(TYPE, NAME_TRIGGER);
        public static final String NAME_TRIGGER_STOP = "TRIGGER_STOP";
        public static final EventMeta TRIGGER_STOP = new EventMeta(TYPE, NAME_TRIGGER_STOP);
        public static final String NAME_BATTERY = "BATTERY";
        public static final EventMeta BATTERY = new EventMeta(TYPE, NAME_BATTERY);
        public static final String NAME_TAMPERED = "TAMPERED";
        public static final EventMeta TAMPERED = new EventMeta(TYPE, NAME_TAMPERED);
        public static final String NAME_OPEN = "OPEN";
        public static final EventMeta OPEN = new EventMeta(TYPE, NAME_OPEN);
        public static final String NAME_CLOSE = "CLOSE";
        public static final EventMeta CLOSE = new EventMeta(TYPE, NAME_CLOSE);
        public static final String NAME_LOCK = "LOCK";
        public static final EventMeta LOCK = new EventMeta(TYPE, NAME_LOCK);
        public static final String NAME_UNLOCK = "UNLOCK";
        public static final EventMeta UNLOCK = new EventMeta(TYPE, NAME_UNLOCK);
        public static final String NAME_LOCKING = "LOCKING";
        public static final EventMeta LOCKING = new EventMeta(TYPE, NAME_LOCKING);
        public static final String NAME_UNLOCKING = "UNLOCKING";
        public static final EventMeta UNLOCKING = new EventMeta(TYPE, NAME_UNLOCKING);
        public static final String NAME_UNKNOWN = "UNKNOWN";
        public static final EventMeta UNKNOWN = new EventMeta(TYPE, NAME_UNKNOWN);
        public static final String NAME_TRANSACTION_TIMEOUT = "TRANSACTION_TIMEOUT";
        public static final EventMeta TRANSACTION_TIMEOUT = new EventMeta(TYPE, NAME_TRANSACTION_TIMEOUT);
        public static final String NAME_CLIENT_CONNECT = "CLIENT_CONNECT";
        public static final EventMeta CLIENT_CONNECT = new EventMeta(TYPE, NAME_CLIENT_CONNECT);
        public static final String NAME_CLIENT_DISCONNECT = "CLIENT_DISCONNECT";
        public static final EventMeta CLIENT_DISCONNECT = new EventMeta(TYPE, NAME_CLIENT_DISCONNECT);
        public static final EventMeta RULE_TRIGGERED = new EventMeta(TYPE, "RULE_TRIGGERED");
        public static final String NAME_Z_DEVICE_NOT_CERTIFIED = "Z_DEVICE_NOT_CERTIFIED";
        public static final EventMeta Z_DEVICE_NOT_CERTIFIED = new EventMeta(TYPE, NAME_Z_DEVICE_NOT_CERTIFIED);
        public static final String NAME_Z_DEVICE_UNKNOWN = "Z_DEVICE_UNKNOWN";
        public static final EventMeta Z_DEVICE_UNKNOWN = new EventMeta(TYPE, NAME_Z_DEVICE_UNKNOWN);
        public static final String NAME_MOTION_TRIGGERED = "MOTION_TRIGGERED";
        public static final EventMeta MOTION_TRIGGERED = new EventMeta(TYPE, NAME_MOTION_TRIGGERED);
        public static final String NAME_MOTION_TRIGGERED_STOP = "MOTION_TRIGGERED_STOP";
        public static final EventMeta MOTION_TRIGGERED_STOP = new EventMeta(TYPE, NAME_MOTION_TRIGGERED_STOP);
        public static final String NAME_SOUND_TRIGGERED = "SOUND_TRIGGERED";
        public static final EventMeta SOUND_TRIGGERED = new EventMeta(TYPE, NAME_SOUND_TRIGGERED);
        public static final String NAME_ALIAS_CHANGE = "ALIAS_CHANGE";
        public static final EventMeta ALIAS_CHANGE = new EventMeta(TYPE, NAME_ALIAS_CHANGE);
        public static final String NAME_FACTORY_RESET = "FACTORY_RESET";
        public static final EventMeta FACTORY_RESET = new EventMeta(TYPE, NAME_FACTORY_RESET);
        public static final String NAME_VIBRATION = "VIBRATION";
        public static final EventMeta VIBRATION = new EventMeta(TYPE, NAME_VIBRATION);
        public static final String NAME_DOUBLE_CLICK = "DOUBLE_CLICK";
        public static final EventMeta DOUBLE_CLICK = new EventMeta(TYPE, NAME_DOUBLE_CLICK);
        public static final String NAME_LONG_PRESS = "LONG_PRESS";
        public static final EventMeta LONG_PRESS = new EventMeta(TYPE, NAME_LONG_PRESS);
        public static final String NAME_BLINK_START = "BLINK_START";
        public static final EventMeta BLINK_START = new EventMeta(TYPE, NAME_BLINK_START);
        public static final String NAME_BLINK_END = "BLINK_END";
        public static final EventMeta BLINK_END = new EventMeta(TYPE, NAME_BLINK_END);
        public static final String NAME_MANUAL_RECORDING = "MANUAL_RECORDING";
        public static final EventMeta MANUAL_RECORDING = new EventMeta(TYPE, NAME_MANUAL_RECORDING);
        public static final String NAME_SIREN_ON = "SIREN_ON";
        public static final EventMeta SIREN_ON = new EventMeta(TYPE, NAME_SIREN_ON);
        public static final String NAME_SIREN_OFF = "SIREN_OFF";
        public static final EventMeta SIREN_OFF = new EventMeta(TYPE, NAME_SIREN_OFF);
        public static final String NAME_STREAMING_START = "STREAMING_START";
        public static final EventMeta STREAMING_START = new EventMeta(TYPE, NAME_STREAMING_START);
        public static final String NAME_STREAMING_STOP = "STREAMING_STOP";
        public static final EventMeta STREAMING_STOP = new EventMeta(TYPE, NAME_STREAMING_STOP);
        public static final String NAME_TEMP_OVERHEAT = "TEMP_OVERHEAT";
        public static final EventMeta TEMP_OVERHEAT = new EventMeta(TYPE, NAME_TEMP_OVERHEAT);
        public static final String NAME_TEMP_RECOVER = "TEMP_RECOVER";
        public static final EventMeta TEMP_RECOVER = new EventMeta(TYPE, NAME_TEMP_RECOVER);
        public static final String NAME_VIDEO_SUMMARY = "VIDEO_SUMMARY";
        public static final EventMeta VIDEO_SUMMARY = new EventMeta(TYPE, NAME_VIDEO_SUMMARY);
        public static final String NAME_AUDIO_ON = "AUDIO_ON";
        public static final EventMeta AUDIO_ON = new EventMeta(TYPE, NAME_AUDIO_ON);
        public static final String NAME_AUDIO_OFF = "AUDIO_OFF";
        public static final EventMeta AUDIO_OFF = new EventMeta(TYPE, NAME_AUDIO_OFF);
        public static final String NAME_BATTERY_CHARGING_DISABLED = "BATTERY_CHARGING_DISABLED";
        public static final EventMeta BATTERY_CHARGING_DISABLED = new EventMeta(TYPE, NAME_BATTERY_CHARGING_DISABLED);
        public static final String NAME_BUTTON_PRESSED = "BUTTON_PRESSED";
        public static final EventMeta BUTTON_PRESSED = new EventMeta(TYPE, NAME_BUTTON_PRESSED);
        public static final String NAME_LOCAL_STORAGE_ATTACHED = "LOCAL_STORAGE_ATTACHED";
        public static final EventMeta LOCAL_STORAGE_ATTACHED = new EventMeta(TYPE, NAME_LOCAL_STORAGE_ATTACHED);
        public static final String NAME_LOCAL_STORAGE_DETACHED = "LOCAL_STORAGE_DETACHED";
        public static final EventMeta LOCAL_STORAGE_DETACHED = new EventMeta(TYPE, NAME_LOCAL_STORAGE_DETACHED);
        public static final String NAME_LOCAL_STORAGE_CORRUPTED = "LOCAL_STORAGE_CORRUPTED";
        public static final EventMeta LOCAL_STORAGE_CORRUPTED = new EventMeta(TYPE, NAME_LOCAL_STORAGE_CORRUPTED);
        public static final String NAME_TEMP_LOW = "TEMP_LOW";
        public static final EventMeta TEMP_LOW = new EventMeta(TYPE, NAME_TEMP_LOW);
        public static final String NAME_TEMP_LOW_RECOVER = "TEMP_LOW_RECOVER";
        public static final EventMeta TEMP_LOW_RECOVER = new EventMeta(TYPE, NAME_TEMP_LOW_RECOVER);
        public static final String NAME_TRANSFER = "TRANSFER";
        public static final EventMeta TRANSFER = new EventMeta(TYPE, NAME_TRANSFER);
        public static final String NAME_PERSON_DETECTED = "PERSON_DETECTED";
        public static final EventMeta PERSON_DETECTED = new EventMeta(TYPE, NAME_PERSON_DETECTED);
        public static final String NAME_BABY_CRY_DETECTED = "BABY_CRY_DETECTED";
        public static final EventMeta BABY_CRY_DETECTED = new EventMeta(TYPE, NAME_BABY_CRY_DETECTED);
        public static final String NAME_RING = "RING";
        public static final EventMeta RING = new EventMeta(TYPE, NAME_RING);
        public static final String NAME_PIR_START = "PIR_START";
        public static final EventMeta PIR_START = new EventMeta(TYPE, NAME_PIR_START);
        public static final String NAME_PIR_END = "PIR_END";
        public static final EventMeta PIR_END = new EventMeta(TYPE, NAME_PIR_END);
        public static final String NAME_DEVICE_ABNORMAL = "DEVICE_ABNORMAL";
        public static final EventMeta DEVICE_ABNORMAL = new EventMeta(TYPE, NAME_DEVICE_ABNORMAL);
        public static final String NAME_DEVICE_NORMAL = "NAME_DEVICE_NORMAL";
        public static final EventMeta DEVICE_NORMAL = new EventMeta(TYPE, NAME_DEVICE_NORMAL);
        public static final String NAME_DEVICE_LOAD_ABNORMAL = "DEVICE_LOAD_ABNORMAL";
        public static final EventMeta DEVICE_LOAD_ABNORMAL = new EventMeta(TYPE, NAME_DEVICE_LOAD_ABNORMAL);

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static Integer getEventLevel(Message message, DeviceContext deviceContext) {
            DeviceCategory deviceCategory;
            String deviceType;
            int i11;
            if (deviceContext != null) {
                deviceCategory = deviceContext.getDeviceCategory();
                deviceType = deviceContext.getDeviceType();
            } else {
                deviceCategory = null;
                deviceType = null;
            }
            String eventName = message.extractor().getEventName();
            eventName.hashCode();
            byte b11 = -1;
            switch (eventName.hashCode()) {
                case -2080159552:
                    if (eventName.equals(NAME_TRANSACTION_TIMEOUT)) {
                        b11 = 0;
                    }
                    break;
                case -1958892973:
                    if (eventName.equals(NAME_ONLINE)) {
                        b11 = 1;
                    }
                    break;
                case -1787112636:
                    if (eventName.equals(NAME_UNLOCK)) {
                        b11 = 2;
                    }
                    break;
                case -1746475282:
                    if (eventName.equals(NAME_MOTION_TRIGGERED)) {
                        b11 = 3;
                    }
                    break;
                case -1590230414:
                    if (eventName.equals(NAME_VIBRATION)) {
                        b11 = 4;
                    }
                    break;
                case -1386014676:
                    if (eventName.equals(NAME_PERSON_DETECTED)) {
                        b11 = 5;
                    }
                    break;
                case -1349782216:
                    if (eventName.equals(NAME_BLINK_END)) {
                        b11 = 6;
                    }
                    break;
                case -1092994444:
                    if (eventName.equals(NAME_LOCAL_STORAGE_CORRUPTED)) {
                        b11 = 7;
                    }
                    break;
                case -1074304094:
                    if (eventName.equals(NAME_VIDEO_SUMMARY)) {
                        b11 = 8;
                    }
                    break;
                case -918915889:
                    if (eventName.equals(NAME_TEMP_OVERHEAT)) {
                        b11 = 9;
                    }
                    break;
                case -830629437:
                    if (eventName.equals(NAME_OFFLINE)) {
                        b11 = 10;
                    }
                    break;
                case -538343351:
                    if (eventName.equals(NAME_TEMP_LOW)) {
                        b11 = 11;
                    }
                    break;
                case -311287208:
                    if (eventName.equals(NAME_COLOR_TEMPERATURE)) {
                        b11 = 12;
                    }
                    break;
                case -47478401:
                    if (eventName.equals(NAME_BLINK_START)) {
                        b11 = 13;
                    }
                    break;
                case 2527:
                    if (eventName.equals(NAME_ON)) {
                        b11 = 14;
                    }
                    break;
                case 78159:
                    if (eventName.equals(NAME_OFF)) {
                        b11 = BinaryMemcacheOpcodes.PREPEND;
                    }
                    break;
                case 2342187:
                    if (eventName.equals(NAME_LOCK)) {
                        b11 = 16;
                    }
                    break;
                case 2432586:
                    if (eventName.equals(NAME_OPEN)) {
                        b11 = 17;
                    }
                    break;
                case 2515504:
                    if (eventName.equals(NAME_RING)) {
                        b11 = BinaryMemcacheOpcodes.ADDQ;
                    }
                    break;
                case 32155637:
                    if (eventName.equals(NAME_BUTTON_PRESSED)) {
                        b11 = BinaryMemcacheOpcodes.REPLACEQ;
                    }
                    break;
                case 64218584:
                    if (eventName.equals(NAME_CLOSE)) {
                        b11 = BinaryMemcacheOpcodes.DELETEQ;
                    }
                    break;
                case 64304963:
                    if (eventName.equals(NAME_COLOR)) {
                        b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                    }
                    break;
                case 132750008:
                    if (eventName.equals(NAME_BATTERY_CHARGING_DISABLED)) {
                        b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                    }
                    break;
                case 205840092:
                    if (eventName.equals(NAME_TAMPERED)) {
                        b11 = BinaryMemcacheOpcodes.QUITQ;
                    }
                    break;
                case 312590202:
                    if (eventName.equals(NAME_DOUBLE_CLICK)) {
                        b11 = BinaryMemcacheOpcodes.FLUSHQ;
                    }
                    break;
                case 312709351:
                    if (eventName.equals(NAME_SOUND_TRIGGERED)) {
                        b11 = BinaryMemcacheOpcodes.APPENDQ;
                    }
                    break;
                case 386742765:
                    if (eventName.equals(NAME_BATTERY)) {
                        b11 = BinaryMemcacheOpcodes.PREPENDQ;
                    }
                    break;
                case 403464572:
                    if (eventName.equals(NAME_LOCAL_STORAGE_ATTACHED)) {
                        b11 = 27;
                    }
                    break;
                case 433141802:
                    if (eventName.equals(NAME_UNKNOWN)) {
                        b11 = BinaryMemcacheOpcodes.TOUCH;
                    }
                    break;
                case 542134782:
                    if (eventName.equals(NAME_UNLOCKING)) {
                        b11 = BinaryMemcacheOpcodes.GAT;
                    }
                    break;
                case 909274954:
                    if (eventName.equals(NAME_LOCAL_STORAGE_DETACHED)) {
                        b11 = BinaryMemcacheOpcodes.GATQ;
                    }
                    break;
                case 1056688823:
                    if (eventName.equals(NAME_LOCKING)) {
                        b11 = 31;
                    }
                    break;
                case 1074528416:
                    if (eventName.equals(NAME_LONG_PRESS)) {
                        b11 = 32;
                    }
                    break;
                case 1133254737:
                    if (eventName.equals(NAME_BRIGHTNESS)) {
                        b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                    }
                    break;
                case 1136096656:
                    if (eventName.equals(NAME_CLIENT_DISCONNECT)) {
                        b11 = 34;
                    }
                    break;
                case 1143117910:
                    if (eventName.equals(NAME_CLIENT_CONNECT)) {
                        b11 = BinaryMemcacheOpcodes.GATK;
                    }
                    break;
                case 1265144341:
                    if (eventName.equals(NAME_DOUBLE_TAP)) {
                        b11 = BinaryMemcacheOpcodes.GATKQ;
                    }
                    break;
                case 1389761570:
                    if (eventName.equals(NAME_TRIPLE_TAP)) {
                        b11 = 37;
                    }
                    break;
                case 1401359865:
                    if (eventName.equals(NAME_SIREN_ON)) {
                        b11 = 38;
                    }
                    break;
                case 1508806176:
                    if (eventName.equals(NAME_BABY_CRY_DETECTED)) {
                        b11 = 39;
                    }
                    break;
                case 1564206232:
                    if (eventName.equals(NAME_MANUAL_RECORDING)) {
                        b11 = 40;
                    }
                    break;
                case 1575775642:
                    if (eventName.equals(NAME_FACTORY_RESET)) {
                        b11 = 41;
                    }
                    break;
                case 1758570248:
                    if (eventName.equals(NAME_AUDIO_ON)) {
                        b11 = 42;
                    }
                    break;
                case 2113664691:
                    if (eventName.equals(NAME_MOTION_TRIGGERED_STOP)) {
                        b11 = 43;
                    }
                    break;
            }
            switch (b11) {
                case 0:
                case 28:
                case 29:
                case 31:
                case 34:
                case 35:
                    return 1;
                case 1:
                    if (deviceCategory != null) {
                        if (AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] == 1) {
                            return 60;
                        }
                    } else if (Utils.k0(deviceType)) {
                        deviceType.hashCode();
                        if (deviceType.equals(DeviceRegistry.IOT_CAMERA)) {
                            return 60;
                        }
                    }
                    return 10;
                case 2:
                case 16:
                    return (deviceCategory == null || AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] != 4) ? 10 : 60;
                case 3:
                    if (deviceCategory != null) {
                        int i12 = AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()];
                        if (i12 == 1) {
                            return 70;
                        }
                        if (i12 == 2) {
                            return 60;
                        }
                    }
                    return 10;
                case 4:
                case 6:
                case 7:
                case 12:
                case 13:
                case 14:
                case 15:
                case 21:
                case 22:
                case 23:
                case 24:
                case 27:
                case 30:
                case 32:
                case 36:
                case 37:
                case 38:
                case 41:
                case 42:
                    return 10;
                case 5:
                case 39:
                    return 60;
                case 8:
                case 9:
                case 11:
                    return 70;
                case 10:
                    if (deviceCategory != null) {
                        if (AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] == 1) {
                            return 70;
                        }
                    } else if (Utils.k0(deviceType)) {
                        deviceType.hashCode();
                        if (deviceType.equals(DeviceRegistry.IOT_CAMERA)) {
                            return 70;
                        }
                    }
                    return 10;
                case 17:
                case 20:
                    return (deviceCategory == null || AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] != 3) ? 10 : 60;
                case 18:
                    return 80;
                case 19:
                case 26:
                case 40:
                    return (deviceCategory == null || AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] != 1) ? 10 : 60;
                case 25:
                    return (deviceCategory == null || AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] != 1) ? 10 : 70;
                case 33:
                    return (deviceCategory == null || !((i11 = AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()]) == 5 || i11 == 6)) ? 10 : 10;
                case 43:
                    return (deviceCategory == null || AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCategory[deviceCategory.ordinal()] != 2) ? 10 : 60;
                default:
                    return 10;
            }
        }
    }

    public static class DeviceFeature {
        public static final String NAME_DEVICE_FEATURE_UPDATED = "UPDATED";
        public static final String TYPE = "IOT.DEVICE_FEATURE";
        public static final EventMeta DEVICE_FEATURE_UPDATED = new EventMeta(TYPE, "UPDATED");
    }

    public static class DeviceGroup {
        public static final String NAME_DEVICE_GROUP_CREATED = "created";
        public static final String NAME_DEVICE_GROUP_DELETED = "deleted";
        public static final String NAME_DEVICE_GROUP_UPDATED = "updated";
        public static final String TYPE = "IOT.CLOUD.DEVICE_GROUP";
        public static final EventMeta CREATED = new EventMeta(TYPE, "created");
        public static final EventMeta UPDATED = new EventMeta(TYPE, "updated");
        public static final EventMeta DELETED = new EventMeta(TYPE, "deleted");
    }

    public static class Discovery {
        public static final String TYPE = "IOT.DISCOVERY";
        public static final String NAME_DEVICE_FOUND = "device.found";
        public static final EventMeta DEVICE_FOUND = new EventMeta(TYPE, NAME_DEVICE_FOUND);
        public static final String NAME_CACHE_DEVICE_ADDED = "cache.device.added";
        public static final EventMeta CACHE_DEVICE_ADDED = new EventMeta(TYPE, NAME_CACHE_DEVICE_ADDED);
        public static final String NAME_CACHE_DEVICE_UPDATED = "cache.device.updated";
        public static final EventMeta CACHE_DEVICE_UPDATED = new EventMeta(TYPE, NAME_CACHE_DEVICE_UPDATED);
        public static final String NAME_CACHE_DEVICE_REMOVED = "cache.device.removed";
        public static final EventMeta CACHE_DEVICE_REMOVED = new EventMeta(TYPE, NAME_CACHE_DEVICE_REMOVED);
        public static final String NAME_HUB_DEVICE_ADDED = "hub.device.added";
        public static final EventMeta HUB_DEVICE_ADDED = new EventMeta(TYPE, NAME_HUB_DEVICE_ADDED);
        public static final String NAME_HUB_DEVICE_UPDATED = "hub.device.updated";
        public static final EventMeta HUB_DEVICE_UPDATED = new EventMeta(TYPE, NAME_HUB_DEVICE_UPDATED);
        public static final String NAME_HUB_DEVICE_REMOVED = "hub.device.removed";
        public static final EventMeta HUB_DEVICE_REMOVED = new EventMeta(TYPE, NAME_HUB_DEVICE_REMOVED);
    }

    public static class EventMeta {
        private String name;
        private String type;

        public EventMeta(String str, String str2) {
            this.type = str;
            this.name = str2;
            EventConstants.register(this);
        }

        public String name() {
            return this.name;
        }

        public String toString() {
            return this.type + "." + this.name;
        }

        public String type() {
            return this.type;
        }
    }

    public static class KasaCare {
        public static final String TYPE = "KASA_CARE";
        public static final String NAME_KASA_CARE_SUBSCRIPTION_EXPIRED = "SUBSCRIPTION_EXPIRED";
        public static final EventMeta SUBSCRIPTION_EXPIRED = new EventMeta(TYPE, NAME_KASA_CARE_SUBSCRIPTION_EXPIRED);
        public static final String NAME_KASA_CARE_FREE_TRIAL_ENDED = "FREE_TRIAL_ENDED";
        public static final EventMeta TRIAL_ENDED = new EventMeta(TYPE, NAME_KASA_CARE_FREE_TRIAL_ENDED);
        public static final String NAME_KASA_CARE_PAYMENT_FAILED = "PAYMENT_FAILED";
        public static final EventMeta PAYMENT_FAILED = new EventMeta(TYPE, NAME_KASA_CARE_PAYMENT_FAILED);

        public static Integer getEventLevel(Message message) {
            String eventName = message.extractor().getEventName();
            eventName.hashCode();
            switch (eventName) {
                case "FREE_TRIAL_ENDED":
                case "PAYMENT_FAILED":
                case "SUBSCRIPTION_EXPIRED":
                    return 60;
                default:
                    return 10;
            }
        }
    }

    public static class Locations {
        public static final String NAME_ENTER = "ENTER";
        public static final String NAME_EXIT = "EXIT";
        public static final String TYPE = "IOT.LOCATION";
        public static final String NAME_HOME = "HOME";
        public static final EventMeta HOME = new EventMeta(TYPE, NAME_HOME);
        public static final String NAME_AWAY = "AWAY";
        public static final EventMeta AWAY = new EventMeta(TYPE, NAME_AWAY);
        public static final EventMeta ENTER = new EventMeta(TYPE, "ENTER");
        public static final EventMeta EXIT = new EventMeta(TYPE, "EXIT");

        public static Integer getEventLevel(Message message) {
            String eventName = message.extractor().getEventName();
            eventName.hashCode();
            return (eventName.equals("EXIT") || eventName.equals("ENTER")) ? 60 : 10;
        }
    }

    public static class PaymentGateway {
        public static final String TYPE = "IOT.CLOUD.PGW";
        public static final String NAME_SUBSCRIPTION_CREATED = "SUBSCRIPTION.CREATED";
        public static final EventMeta SUBSCRIPTION_CREATED = new EventMeta(TYPE, NAME_SUBSCRIPTION_CREATED);
        public static final String NAME_SUBSCRIPTION_CANCELLED = "SUBSCRIPTION.CANCELED";
        public static final EventMeta SUBSCRIPTION_CANCELED = new EventMeta(TYPE, NAME_SUBSCRIPTION_CANCELLED);
    }

    public static class RouterRule {
        public static final String NAME_ROUTER_RULE_CREATED = "created";
        public static final String NAME_ROUTER_RULE_DELETED = "deleted";
        public static final String NAME_ROUTER_RULE_UPDATED = "updated";
        public static final String TYPE = "IOT.CLOUD.ROUTER.RULE";
        public static final EventMeta CREATED = new EventMeta(TYPE, "created");
        public static final EventMeta UPDATED = new EventMeta(TYPE, "updated");
        public static final EventMeta DELETED = new EventMeta(TYPE, "deleted");
        public static final String NAME_ROUTER_RULE_ENABLED = "enabled";
        public static final EventMeta ENABLED = new EventMeta(TYPE, NAME_ROUTER_RULE_ENABLED);
        public static final String NAME_ROUTER_RULE_DISABLED = "disabled";
        public static final EventMeta DISABLED = new EventMeta(TYPE, NAME_ROUTER_RULE_DISABLED);
    }

    public static class Scene {
        public static final String NAME_SCENE_CREATED = "created";
        public static final String NAME_SCENE_DELETED = "deleted";
        public static final String NAME_SCENE_UPDATED = "updated";
        public static final String TYPE = "IOT.CLOUD.SCENE";
        public static final EventMeta CREATED = new EventMeta(TYPE, "created");
        public static final EventMeta UPDATED = new EventMeta(TYPE, "updated");
        public static final EventMeta DELETED = new EventMeta(TYPE, "deleted");
    }

    public static class Schedule {
        public static final String TYPE = "IOT.SCHEDULE";
        public static final String NAME_SCHEDULE = "SCHEDULE";
        public static final EventMeta SCHEDULE = new EventMeta(TYPE, NAME_SCHEDULE);
        public static final String NAME_EXECUTE = "EXECUTE";
        public static final EventMeta EXECUTE = new EventMeta(TYPE, NAME_EXECUTE);
    }

    public static class SmartActions {
        public static final String NAME_RULE_TRIGGERED = "RULE_TRIGGERED";
        public static final String TYPE = "IOT.SMART_ACTIONS";
        public static final String NAME_RULE_CREATED = "RULE_CREATED";
        public static final EventMeta RULE_CREATED = new EventMeta(TYPE, NAME_RULE_CREATED);
        public static final String NAME_RULE_UPDATED = "RULE_UPDATED";
        public static final EventMeta RULE_UPDATED = new EventMeta(TYPE, NAME_RULE_UPDATED);
        public static final String NAME_RULE_DELETED = "RULE_DELETED";
        public static final EventMeta RULE_DELETED = new EventMeta(TYPE, NAME_RULE_DELETED);
        public static final String NAME_RULE_ENABLED = "RULE_ENABLED";
        public static final EventMeta RULE_ENABLED = new EventMeta(TYPE, NAME_RULE_ENABLED);
        public static final String NAME_RULE_DISABLED = "RULE_DISABLED";
        public static final EventMeta RULE_DISABLED = new EventMeta(TYPE, NAME_RULE_DISABLED);
        public static final EventMeta RULE_TRIGGERED = new EventMeta(TYPE, "RULE_TRIGGERED");
        public static final String NAME_RULE_MANUAL_TRIGGER = "RULE_MANUAL_TRIGGER";
        public static final EventMeta RULE_MANUAL_TRIGGER = new EventMeta(TYPE, NAME_RULE_MANUAL_TRIGGER);
    }

    public static class Terminal {
        public static final String NAME_ENTER = "ENTER";
        public static final String NAME_EXIT = "EXIT";
        public static final String TYPE = "IOT.TERMINAL";
        public static final EventMeta ENTER = new EventMeta(TYPE, "ENTER");
        public static final EventMeta EXIT = new EventMeta(TYPE, "EXIT");
    }

    public static class UserPlace {
        public static final String TYPE = "IOT.USER_PLACE";
        public static final String NAME_USER_PLACE_CREATED = "USER_PLACE_CREATED";
        public static final EventMeta USER_PLACE_CREATED = new EventMeta(TYPE, NAME_USER_PLACE_CREATED);
        public static final String NAME_USER_PLACE_UPDATED = "USER_PLACE_UPDATED";
        public static final EventMeta USER_PLACE_UPDATED = new EventMeta(TYPE, NAME_USER_PLACE_UPDATED);
        public static final String NAME_USER_PLACE_DELETED = "USER_PLACE_DELETED";
        public static final EventMeta USER_PLACE_DELETED = new EventMeta(TYPE, NAME_USER_PLACE_DELETED);

        public static Integer getEventLevel(Message message) {
            return 0;
        }
    }

    public static class UserProfile {
        public static final String TYPE = "IOT.USER_PROFILE";
        public static final String NAME_USER_PROFILE_CREATED = "USER_PROFILE_CREATED";
        public static final EventMeta USER_PROFILE_CREATED = new EventMeta(TYPE, NAME_USER_PROFILE_CREATED);
        public static final String NAME_USER_PROFILE_UPDATED = "USER_PROFILE_UPDATED";
        public static final EventMeta USER_PROFILE_UPDATED = new EventMeta(TYPE, NAME_USER_PROFILE_UPDATED);
        public static final String NAME_USER_PROFILE_DELETED = "USER_PROFILE_DELETED";
        public static final EventMeta USER_PROFILE_DELETED = new EventMeta(TYPE, NAME_USER_PROFILE_DELETED);

        public static Integer getEventLevel(Message message) {
            return 0;
        }
    }

    static {
        HashSet hashSet = new HashSet(CAMERA_MEDIA_EVENT_NAMES);
        MEDIA_EVENT_NAMES = hashSet;
        hashSet.addAll(Arrays.asList(Device.NAME_MANUAL_RECORDING, Device.NAME_VIDEO_SUMMARY));
    }

    public static EventMeta get(String str, String str2) {
        return EVENT_REGISTRY.get(registryKey(str, str2));
    }

    public static List<EventMeta> getByName(String str) {
        return EVENT_NAME_INVERSE_INDEX.get(str);
    }

    public static Set<String> getCameraMediaEventNames() {
        return CAMERA_MEDIA_EVENT_NAMES;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Integer getEventLevel(Message message, DeviceContext deviceContext) {
        String type = message.extractor().getType();
        type.hashCode();
        byte b11 = 1;
        switch (type.hashCode()) {
            case -2094510993:
                b11 = !type.equals(DeviceGroup.TYPE) ? (byte) -1 : (byte) 0;
                break;
            case -1869221451:
                if (!type.equals(Locations.TYPE)) {
                    b11 = -1;
                }
                break;
            case -1615534552:
                b11 = !type.equals(RouterRule.TYPE) ? (byte) -1 : (byte) 2;
                break;
            case -1340420121:
                b11 = !type.equals(PaymentGateway.TYPE) ? (byte) -1 : (byte) 3;
                break;
            case -1035308144:
                b11 = !type.equals(Discovery.TYPE) ? (byte) -1 : (byte) 4;
                break;
            case -787092499:
                b11 = !type.equals(DeviceFeature.TYPE) ? (byte) -1 : (byte) 5;
                break;
            case -731773163:
                b11 = !type.equals(UserProfile.TYPE) ? (byte) -1 : (byte) 6;
                break;
            case -656546692:
                b11 = !type.equals(Terminal.TYPE) ? (byte) -1 : (byte) 7;
                break;
            case 225080333:
                b11 = !type.equals(Account.TYPE) ? (byte) -1 : (byte) 8;
                break;
            case 280610163:
                b11 = !type.equals(UserPlace.TYPE) ? (byte) -1 : (byte) 9;
                break;
            case 349089107:
                b11 = !type.equals(Scene.TYPE) ? (byte) -1 : (byte) 10;
                break;
            case 998953007:
                b11 = !type.equals(AccountFeatures.TYPE) ? (byte) -1 : (byte) 11;
                break;
            case 1455833825:
                b11 = !type.equals(ClientConnection.TYPE) ? (byte) -1 : (byte) 12;
                break;
            case 1797475404:
                b11 = !type.equals(KasaCare.TYPE) ? (byte) -1 : (byte) 13;
                break;
            case 2035217494:
                b11 = !type.equals(Device.TYPE) ? (byte) -1 : (byte) 14;
                break;
            case 2036219463:
                b11 = !type.equals(SmartActions.TYPE) ? (byte) -1 : BinaryMemcacheOpcodes.PREPEND;
                break;
            default:
                b11 = -1;
                break;
        }
        switch (b11) {
            case 0:
            case 2:
            case 4:
            case 5:
            case 8:
            case 10:
            case 12:
                return 1;
            case 1:
                return Locations.getEventLevel(message);
            case 3:
                return 10;
            case 6:
                return UserProfile.getEventLevel(message);
            case 7:
                return 0;
            case 9:
                return UserPlace.getEventLevel(message);
            case 11:
                return AccountFeatures.getEventLevel(message);
            case 13:
                return KasaCare.getEventLevel(message);
            case 14:
                return Device.getEventLevel(message, deviceContext);
            case 15:
                return IOTUtils.U(message, "dev") ? 60 : 1;
            default:
                return 0;
        }
    }

    public static Set<String> getMediaEventNames() {
        return MEDIA_EVENT_NAMES;
    }

    public static boolean isCameraMediaEvent(String str) {
        if (str == null) {
            return false;
        }
        return CAMERA_MEDIA_EVENT_NAMES.contains(str);
    }

    public static boolean isMediaEvent(String str) {
        if (str == null) {
            return false;
        }
        return MEDIA_EVENT_NAMES.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void register(EventMeta eventMeta) {
        EVENT_REGISTRY.put(registryKey(eventMeta), eventMeta);
        List<EventMeta> arrayList = EVENT_NAME_INVERSE_INDEX.get(eventMeta.name);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            EVENT_NAME_INVERSE_INDEX.put(eventMeta.name, arrayList);
        }
        arrayList.add(eventMeta);
    }

    private static String registryKey(EventMeta eventMeta) {
        return registryKey(eventMeta.type, eventMeta.name);
    }

    private static String registryKey(String str, String str2) {
        return String.format("%s:%s", str, str2);
    }
}
