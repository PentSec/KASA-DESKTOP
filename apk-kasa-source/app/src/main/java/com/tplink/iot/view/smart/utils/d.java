package com.tplink.iot.view.smart.utils;

import androidx.core.app.NotificationCompat;
import com.tplink.iot.adapter.smart.SmartDurationAdapter;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SmartAction;
import com.tplinkra.iot.devices.light.AbstractLight;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import com.tplinkra.iot.events.EventConstants;
import g80.o;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartThingActionTextUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J+\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0003¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0010\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J6\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0002J*\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003J\u0012\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/view/smart/utils/d;", "", "", "resId", "", "a", "", "formatArgs", "b", "(I[Ljava/lang/Object;)Ljava/lang/String;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/smart/utils/d$a;", "options", "e", "", "stateDesired", "baseALIoTDevice", "g", "", "c", "Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", NotificationCompat.CATEGORY_SERVICE, "f", "Lcom/tplink/iot/cloud/bean/smart/common/SmartGroupAction;", "groupAction", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f57763a = new d();

    /* JADX INFO: compiled from: SmartThingActionTextUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002R$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR$\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u000b\u0010\u000eR$\u0010\u0014\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/view/smart/utils/d$a;", "", "", "with", "g", "show", "f", "in", "d", "e", "<set-?>", "a", "Z", "c", "()Z", "withDevice", "b", "showBrightness", "inHistoryLog", "getInTemplatePage", "inTemplatePage", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean withDevice;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean showBrightness;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean inHistoryLog;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean inTemplatePage;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getInHistoryLog() {
            return this.inHistoryLog;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShowBrightness() {
            return this.showBrightness;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getWithDevice() {
            return this.withDevice;
        }

        public final a d(boolean in2) {
            this.inHistoryLog = in2;
            return this;
        }

        public final a e(boolean in2) {
            this.inTemplatePage = in2;
            return this;
        }

        public final a f(boolean show) {
            this.showBrightness = show;
            return this;
        }

        public final a g(boolean with) {
            this.withDevice = with;
            return this;
        }
    }

    private d() {
    }

    private static final String a(int resId) {
        String string = AppContext.f64084c.getString(resId);
        j.g(string, "instance.getString(resId)");
        return string;
    }

    private static final String b(int resId, Object... formatArgs) {
        String string = AppContext.f64084c.getString(resId, Arrays.copyOf(formatArgs, formatArgs.length));
        j.g(string, "instance.getString(resId, *formatArgs)");
        return string;
    }

    private final boolean c(SmartThingAction thingAction, BaseALIoTDevice baseALIoTDevice) {
        if (e.A(thingAction)) {
            return true;
        }
        return baseALIoTDevice != null && baseALIoTDevice.isCamera();
    }

    public static final String d(SmartGroupAction groupAction) {
        Map<String, Object> stateDesired;
        if (groupAction == null || (stateDesired = groupAction.getStateDesired()) == null) {
            return "";
        }
        Object obj = stateDesired.get("on");
        String strA = obj instanceof Boolean ? ((Boolean) obj).booleanValue() ? a(R.string.smart_action_device_turn_on) : a(R.string.smart_action_device_turn_off) : "";
        Object obj2 = stateDesired.get("frost_protection_on");
        if (obj2 instanceof Boolean) {
            return ((Boolean) obj2).booleanValue() ? a(R.string.smart_action_device_turn_off) : a(R.string.smart_action_device_turn_on);
        }
        return strA;
    }

    public static final String e(SmartThingAction thingAction, BaseALIoTDevice device, a options) {
        j.h(options, "options");
        if (options.getWithDevice()) {
            if (thingAction == null || device == null || !o.c(device)) {
                return a(R.string.tip_device_offline);
            }
            if (o.c(device) && device.getThingDevice() == null) {
                return a(R.string.live_list_camera_state_local);
            }
        }
        Map<String, Object> stateDesired = thingAction != null ? thingAction.getStateDesired() : null;
        ThingServiceParams service = thingAction != null ? thingAction.getService() : null;
        return stateDesired != null ? g(stateDesired, thingAction, device, options) : service != null ? f(service, thingAction, device, options) : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final String f(ThingServiceParams service, SmartThingAction thingAction, BaseALIoTDevice baseALIoTDevice, a options) {
        String strA;
        com.google.gson.j jVarF;
        com.google.gson.h hVarS;
        String serviceId = service.getServiceId();
        if (serviceId == null) {
            return "";
        }
        switch (serviceId.hashCode()) {
            case -2094800326:
                if (!serviceId.equals("targetTrack")) {
                    return "";
                }
                Boolean boolB = e.b(service.getInputParams(), EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED);
                return j.c(boolB, Boolean.TRUE) ? a(R.string.smart_action_enable_target_track) : j.c(boolB, Boolean.FALSE) ? a(R.string.smart_action_disable_target_track) : "";
            case -1954248723:
                return !serviceId.equals(AbstractLight.applyPreset) ? "" : a(R.string.smart_action_set_effect);
            case -1868261056:
                return !serviceId.equals("motorMoveToPreset") ? "" : a(R.string.smart_action_pan_and_tilt_control_title);
            case -1377087850:
                return !serviceId.equals("decreaseCCT") ? "" : a(R.string.smart_action_decrease_color_temp);
            case -995351988:
                if (!serviceId.equals("patrol")) {
                    return "";
                }
                Boolean boolB2 = e.b(service.getInputParams(), EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED);
                return j.c(boolB2, Boolean.TRUE) ? a(R.string.smart_action_turn_on_patrol_mode) : j.c(boolB2, Boolean.FALSE) ? a(R.string.smart_action_turn_off_patrol_mode) : "";
            case -827406750:
                return !serviceId.equals("increaseLevel") ? "" : a(R.string.increase_speed);
            case -728556493:
                if (!serviceId.equals("increaseBrightness")) {
                    return "";
                }
                if (f57763a.c(thingAction, baseALIoTDevice)) {
                    return a(R.string.smart_action_increase_light_brightness);
                }
                return a(R.string.smart_action_increase_brightness) + "5%";
            case -725558176:
                return !serviceId.equals("randomColor") ? "" : a(R.string.smart_action_random_color);
            case -522136186:
                return !serviceId.equals("decreaseLevel") ? "" : a(R.string.decrease_speed);
            case -370404734:
                return !serviceId.equals("soundAlarm") ? "" : a(R.string.camera_alarm_sound);
            case 3500592:
                if (!serviceId.equals("ring")) {
                    return "";
                }
                try {
                    com.google.gson.h inputParams = service.getInputParams();
                    strA = AlarmVolume.INSTANCE.fromString((inputParams == null || (jVarF = inputParams.f()) == null || (hVarS = jVarF.s("volume")) == null) ? null : hVarS.j()) == AlarmVolume.MUTE ? a(R.string.smart_action_mute_ring) : a(R.string.smart_trigger_ring_triggered);
                } catch (Exception unused) {
                    strA = a(R.string.smart_trigger_ring_triggered);
                }
                return strA;
            case 666952591:
                if (!serviceId.equals("decreaseBrightness")) {
                    return "";
                }
                if (f57763a.c(thingAction, baseALIoTDevice)) {
                    return a(R.string.smart_action_decrease_light_brightness);
                }
                return a(R.string.smart_action_decrease_brightness) + "5%";
            case 754435698:
                return !serviceId.equals("increaseCCT") ? "" : a(R.string.smart_action_increase_color_temp);
            case 1702616436:
                if (!serviceId.equals("reverseStatus")) {
                    return "";
                }
                com.google.gson.h inputParams2 = service.getInputParams();
                return e.z(inputParams2, "lensMask") ? a(R.string.smart_action_reverse_privacy_mode) : e.z(inputParams2, "floodLight") ? a(R.string.smart_action_turn_on_off_light) : e.z(inputParams2, "targetTrack") ? a(R.string.smart_action_reverse_target_track) : e.z(inputParams2, "patrol") ? a(R.string.smart_action_reverse_patrol_mode) : a(R.string.smart_action_device_turn_on_off);
            default:
                return "";
        }
    }

    private static final String g(Map<String, ? extends Object> stateDesired, SmartThingAction thingAction, BaseALIoTDevice baseALIoTDevice, a options) {
        String strB;
        String strA;
        String strA2 = a(R.string.smart_action_device_turn_on);
        String strA3 = a(R.string.smart_action_turn_on_light);
        String strA4 = a(R.string.last_on_state);
        String strA5 = "";
        if (stateDesired.containsKey("on")) {
            boolean zC = f57763a.c(thingAction, baseALIoTDevice);
            if (!e.c(stateDesired, "on")) {
                strA = zC ? a(R.string.smart_action_turn_off_light) : a(R.string.smart_action_device_turn_off);
            } else if (stateDesired.containsKey(CurrentSmartMode.AUTO_MODE)) {
                if (e.c(stateDesired, CurrentSmartMode.AUTO_MODE)) {
                    strA2 = a(R.string.smart_enable_auto_mode);
                }
            } else if (stateDesired.containsKey("lighting_effect")) {
                if (stateDesired.get("lighting_effect") != null) {
                    strA2 = strA2 + " | " + a(R.string.smart_action_set_effect);
                }
            } else if (stateDesired.containsKey("speed_level")) {
                Integer numF = e.f(stateDesired, "speed_level");
                int iIntValue = numF != null ? numF.intValue() : 0;
                if (iIntValue > 0) {
                    strA2 = strA2 + " | " + b(R.string.smart_action_set_device_to_speed, Integer.valueOf(iIntValue));
                }
            } else {
                if (zC) {
                    Integer numD = e.d(thingAction);
                    int iIntValue2 = numD != null ? numD.intValue() : 0;
                    if (iIntValue2 > 0) {
                        SmartDurationAdapter.Companion companion = SmartDurationAdapter.INSTANCE;
                        AppContext instance = AppContext.f64084c;
                        j.g(instance, "instance");
                        strA2 = b(R.string.smart_action_turn_on_light_for_duration, companion.a(instance, iIntValue2));
                    } else {
                        strA2 = strA3;
                    }
                }
                if (stateDesired.containsKey(DefaultStatesBean.KEY_BRIGHTNESS)) {
                    if (options.getShowBrightness()) {
                        Integer numF2 = e.f(stateDesired, DefaultStatesBean.KEY_BRIGHTNESS);
                        strA = strA2 + " | " + b(R.string.smart_action_device_brightness_task, Integer.valueOf(numF2 != null ? numF2.intValue() : 0));
                    }
                } else if (zC) {
                    strA = strA2 + " | " + strA4;
                }
            }
            strA2 = strA;
        } else {
            strA2 = "";
        }
        if (stateDesired.containsKey("frost_protection_on")) {
            Object obj = stateDesired.get("frost_protection_on");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null ? bool.booleanValue() : false) {
                strB = a(R.string.common_off);
            } else if (stateDesired.containsKey("target_temp")) {
                Object obj2 = stateDesired.get("target_temp");
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                if (number == null) {
                    return "";
                }
                int iIntValue3 = number.intValue();
                Object obj3 = stateDesired.get("temp_unit");
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    return "";
                }
                strB = b(R.string.smart_action_set_temperature_to_temp, tr.a.e(iIntValue3, str));
            } else {
                strB = a(R.string.common_on);
            }
            strA2 = strB;
        }
        if (stateDesired.containsKey("lensMask")) {
            Object obj4 = stateDesired.get("lensMask");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            if (j.c(str2, "on")) {
                strA5 = a(R.string.smart_camera_enable_privacy);
            } else if (j.c(str2, "off")) {
                strA5 = a(R.string.smart_camera_disable_privacy);
            }
            strA2 = strA5;
        }
        if (!stateDesired.containsKey(MigrationParams.Trait.SMART_ACTION)) {
            return strA2;
        }
        Object obj5 = stateDesired.get(MigrationParams.Trait.SMART_ACTION);
        int workMode = (obj5 instanceof SmartAction ? (SmartAction) obj5 : (SmartAction) JsonUtils.a(String.valueOf(obj5), SmartAction.class)).getAction().getWorkMode();
        return workMode != 1 ? workMode != 2 ? strA2 : a(R.string.robot_goto_charge) : a(R.string.robot_start_cleaning);
    }
}
