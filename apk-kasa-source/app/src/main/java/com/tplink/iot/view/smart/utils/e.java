package com.tplink.iot.view.smart.utils;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingFutureAction;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.view.smart.model.CameraActionClassifyType;
import com.tplink.iot.view.smart.model.CameraActionType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplinkra.iot.events.EventConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartThingActionUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\r\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\n\u0010\u0005\u001a\u00020\u0003*\u00020\u0000\u001a\u001a\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b\u001a\n\u0010\u000b\u001a\u00020\u0003*\u00020\u0000\u001a\u0012\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\f\u001a\u00020\b\u001a\u0012\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\b\u001a\n\u0010\u0010\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\u0011\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\u0012\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\u0013\u001a\u00020\u0003*\u00020\u0000\u001a\u0012\u0010\u0014\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\n\u0010\u0015\u001a\u00020\u0003*\u00020\u0000\u001a\u0012\u0010\u0016\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\n\u0010\u0017\u001a\u00020\u0003*\u00020\u0000\u001a\u0012\u0010\u0019\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006\u001a\f\u0010\u001b\u001a\u00020\u001a*\u0004\u0018\u00010\u0000\u001a\f\u0010\u001d\u001a\u00020\u001c*\u0004\u0018\u00010\u0000\u001a\u0014\u0010 \u001a\u00020\u0001*\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0006\u001a\u001d\u0010!\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001a\u0016\u0010#\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0006\u001a\u001d\u0010$\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%\u001a)\u0010)\u001a\u0004\u0018\u00010\b*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020'\u0018\u00010&2\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*\u001a \u0010+\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020'\u0018\u00010&2\u0006\u0010(\u001a\u00020\u0006\u001a\u0015\u0010,\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b,\u0010-\u001a\u0015\u0010.\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b.\u0010-\u001a\u000e\u0010/\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0000\u001a\u0015\u00100\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b0\u0010-\u001a\u0015\u00101\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b1\u0010-\u001a\f\u00102\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u00103\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¨\u00064"}, d2 = {"Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "q", "s", "", "type", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "u", "x", "delaySeconds", "a", DefaultStatesBean.KEY_BRIGHTNESS, "y", "w", "l", "n", "m", "v", "t", "p", "r", "posId", "o", "Lcom/tplink/iot/view/smart/model/CameraActionType;", "D", "Lcom/tplink/iot/view/smart/model/CameraActionClassifyType;", "C", "Lcom/google/gson/h;", "paramsName", "z", "b", "(Lcom/google/gson/h;Ljava/lang/String;)Ljava/lang/Boolean;", "k", "e", "(Lcom/google/gson/h;Ljava/lang/String;)Ljava/lang/Integer;", "", "", "key", "f", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;", "c", "d", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;)Ljava/lang/Integer;", "g", "j", "h", "i", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: compiled from: SmartThingActionUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57768a;

        static {
            int[] iArr = new int[CameraActionType.values().length];
            try {
                iArr[CameraActionType.ENABLE_PRIVACY_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraActionType.DISABLE_PRIVACY_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraActionType.REVERSE_PRIVACY_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraActionType.SOUND_ALARM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraActionType.TURN_ON.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CameraActionType.TURN_ON_DURATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CameraActionType.TURN_ON_TO_BRIGHTNESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CameraActionType.TURN_ON_TO_BRIGHTNESS_DURATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CameraActionType.TURN_OFF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CameraActionType.REVERSE_ON_OFF.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CameraActionType.INCREASE_BRIGHTNESS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CameraActionType.DECREASE_BRIGHTNESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CameraActionType.ENABLE_TARGET_TRACK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CameraActionType.DISABLE_TARGET_TRACK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CameraActionType.REVERSE_TARGET_TRACK.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[CameraActionType.PAN_TILT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[CameraActionType.ENABLE_PATROL_MODE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[CameraActionType.DISABLE_PATROL_MODE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[CameraActionType.REVERSE_PATROL_MODE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[CameraActionType.UNKNOWN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            f57768a = iArr;
        }
    }

    public static final boolean A(SmartThingAction smartThingAction) {
        EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(smartThingAction != null ? smartThingAction.getCategory() : null);
        return enumIoTCategoryFromString == EnumIoTCategory.CAMERA || enumIoTCategoryFromString == EnumIoTCategory.TAPODOORBELL;
    }

    public static final boolean B(SmartThingAction smartThingAction) {
        Map<String, Object> stateDesired;
        return (smartThingAction == null || (stateDesired = smartThingAction.getStateDesired()) == null || c(stateDesired, "on")) ? false : true;
    }

    public static final CameraActionClassifyType C(SmartThingAction smartThingAction) {
        switch (a.f57768a[D(smartThingAction).ordinal()]) {
            case 1:
            case 2:
            case 3:
                return CameraActionClassifyType.PRIVACY_MODE;
            case 4:
                return CameraActionClassifyType.SOUND_ALARM;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return CameraActionClassifyType.LIGHTING_CONTROL;
            case 13:
            case 14:
            case 15:
                return CameraActionClassifyType.TARGET_TRACK;
            case 16:
                return CameraActionClassifyType.PAN_TILT;
            case 17:
            case 18:
            case 19:
                return CameraActionClassifyType.PATROL_MODE;
            case 20:
                return CameraActionClassifyType.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final CameraActionType D(SmartThingAction smartThingAction) {
        String serviceId;
        if (smartThingAction == null) {
            return CameraActionType.UNKNOWN;
        }
        Map<String, Object> stateDesired = smartThingAction.getStateDesired();
        ThingServiceParams service = smartThingAction.getService();
        if (stateDesired != null && stateDesired.containsKey("on")) {
            boolean zC = c(stateDesired, "on");
            SmartThingFutureAction futureAction = smartThingAction.getFutureAction();
            int delaySeconds = futureAction != null ? futureAction.getDelaySeconds() : 0;
            return zC ? stateDesired.containsKey(DefaultStatesBean.KEY_BRIGHTNESS) ? delaySeconds > 0 ? CameraActionType.TURN_ON_TO_BRIGHTNESS_DURATION : CameraActionType.TURN_ON_TO_BRIGHTNESS : delaySeconds > 0 ? CameraActionType.TURN_ON_DURATION : CameraActionType.TURN_ON : CameraActionType.TURN_OFF;
        }
        if (!(stateDesired != null && stateDesired.containsKey("lensMask"))) {
            if (service != null && (serviceId = service.getServiceId()) != null) {
                switch (serviceId.hashCode()) {
                    case -2094800326:
                        if (serviceId.equals("targetTrack")) {
                            Boolean boolB = b(service.getInputParams(), EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED);
                            if (j.c(boolB, Boolean.TRUE)) {
                                return CameraActionType.ENABLE_TARGET_TRACK;
                            }
                            if (j.c(boolB, Boolean.FALSE)) {
                                return CameraActionType.DISABLE_TARGET_TRACK;
                            }
                        }
                        break;
                    case -1868261056:
                        if (serviceId.equals("motorMoveToPreset")) {
                            return CameraActionType.PAN_TILT;
                        }
                        break;
                    case -995351988:
                        if (serviceId.equals("patrol")) {
                            Boolean boolB2 = b(service.getInputParams(), EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED);
                            if (j.c(boolB2, Boolean.TRUE)) {
                                return CameraActionType.ENABLE_PATROL_MODE;
                            }
                            if (j.c(boolB2, Boolean.FALSE)) {
                                return CameraActionType.DISABLE_PATROL_MODE;
                            }
                        }
                        break;
                    case -728556493:
                        if (serviceId.equals("increaseBrightness")) {
                            return CameraActionType.INCREASE_BRIGHTNESS;
                        }
                        break;
                    case -370404734:
                        if (serviceId.equals("soundAlarm")) {
                            return CameraActionType.SOUND_ALARM;
                        }
                        break;
                    case 666952591:
                        if (serviceId.equals("decreaseBrightness")) {
                            return CameraActionType.DECREASE_BRIGHTNESS;
                        }
                        break;
                    case 1702616436:
                        if (serviceId.equals("reverseStatus")) {
                            com.google.gson.h inputParams = service.getInputParams();
                            if (z(inputParams, "lensMask")) {
                                return CameraActionType.REVERSE_PRIVACY_MODE;
                            }
                            if (z(inputParams, "floodLight")) {
                                return CameraActionType.REVERSE_ON_OFF;
                            }
                            if (z(inputParams, "targetTrack")) {
                                return CameraActionType.REVERSE_TARGET_TRACK;
                            }
                            if (z(inputParams, "patrol")) {
                                return CameraActionType.REVERSE_PATROL_MODE;
                            }
                        }
                        break;
                }
            }
        } else {
            Object obj = stateDesired.get("lensMask");
            String str = obj instanceof String ? (String) obj : null;
            if (j.c(str, OptionSwitch.ON.getRaw())) {
                return CameraActionType.ENABLE_PRIVACY_MODE;
            }
            if (j.c(str, OptionSwitch.OFF.getRaw())) {
                return CameraActionType.DISABLE_PRIVACY_MODE;
            }
        }
        return CameraActionType.UNKNOWN;
    }

    public static final void a(SmartThingAction smartThingAction, int i11) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setFutureAction(new SmartThingFutureAction(i11, i0.g(pf0.h.a("on", Boolean.FALSE))));
    }

    public static final Boolean b(com.google.gson.h hVar, String paramsName) {
        com.google.gson.h hVarS;
        j.h(paramsName, "paramsName");
        if (hVar == null) {
            return null;
        }
        try {
            com.google.gson.j jVarF = hVar.f();
            if (jVarF == null || (hVarS = jVarF.s(paramsName)) == null) {
                return null;
            }
            return Boolean.valueOf(hVarS.a());
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean c(Map<String, ? extends Object> map, String key) {
        j.h(key, "key");
        Object obj = map != null ? map.get(key) : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final Integer d(SmartThingAction smartThingAction) {
        SmartThingFutureAction futureAction;
        if (smartThingAction == null || (futureAction = smartThingAction.getFutureAction()) == null) {
            return null;
        }
        return Integer.valueOf(futureAction.getDelaySeconds());
    }

    public static final Integer e(com.google.gson.h hVar, String paramsName) {
        com.google.gson.h hVarS;
        Number numberI;
        j.h(paramsName, "paramsName");
        if (hVar == null) {
            return null;
        }
        try {
            com.google.gson.j jVarF = hVar.f();
            if (jVarF == null || (hVarS = jVarF.s(paramsName)) == null || (numberI = hVarS.i()) == null) {
                return null;
            }
            return Integer.valueOf(numberI.intValue());
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Integer f(Map<String, ? extends Object> map, String key) {
        j.h(key, "key");
        Object obj = map != null ? map.get(key) : null;
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    public static final Integer g(SmartThingAction smartThingAction) {
        Map<String, Object> stateDesired;
        if (smartThingAction == null || (stateDesired = smartThingAction.getStateDesired()) == null) {
            return null;
        }
        return f(stateDesired, DefaultStatesBean.KEY_BRIGHTNESS);
    }

    public static final Integer h(SmartThingAction smartThingAction) {
        ThingServiceParams service;
        com.google.gson.h inputParams;
        if (smartThingAction == null || (service = smartThingAction.getService()) == null || (inputParams = service.getInputParams()) == null) {
            return null;
        }
        return e(inputParams, FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION);
    }

    public static final Integer i(SmartThingAction smartThingAction) {
        ThingServiceParams service;
        com.google.gson.h inputParams;
        if (smartThingAction == null || (service = smartThingAction.getService()) == null || (inputParams = service.getInputParams()) == null) {
            return null;
        }
        return e(inputParams, "id");
    }

    public static final String j(SmartThingAction smartThingAction) {
        ThingServiceParams service;
        com.google.gson.h inputParams;
        if (smartThingAction == null || (service = smartThingAction.getService()) == null || (inputParams = service.getInputParams()) == null) {
            return null;
        }
        return k(inputParams, "type");
    }

    public static final String k(com.google.gson.h hVar, String paramsName) {
        com.google.gson.h hVarS;
        j.h(paramsName, "paramsName");
        if (hVar == null) {
            return null;
        }
        try {
            com.google.gson.j jVarF = hVar.f();
            if (jVarF == null || (hVarS = jVarF.s(paramsName)) == null) {
                return null;
            }
            return hVarS.j();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void l(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.p("floodLight", Boolean.TRUE);
        smartThingAction.setService(new ThingServiceParams("reverseStatus", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void m(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setService(new ThingServiceParams("decreaseBrightness"));
        smartThingAction.setStateDesired(null);
    }

    public static final void n(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setService(new ThingServiceParams("increaseBrightness"));
        smartThingAction.setStateDesired(null);
    }

    public static final void o(SmartThingAction smartThingAction, String posId) {
        j.h(smartThingAction, "<this>");
        j.h(posId, "posId");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("id", posId);
        smartThingAction.setService(new ThingServiceParams("motorMoveToPreset", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void p(SmartThingAction smartThingAction, boolean z11) {
        j.h(smartThingAction, "<this>");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.p(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, Boolean.valueOf(z11));
        smartThingAction.setService(new ThingServiceParams("patrol", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void q(SmartThingAction smartThingAction, boolean z11) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setStateDesired(i0.g(pf0.h.a("lensMask", z11 ? OptionSwitch.ON.getRaw() : OptionSwitch.OFF.getRaw())));
        smartThingAction.setService(null);
    }

    public static final void r(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.p("patrol", Boolean.TRUE);
        smartThingAction.setService(new ThingServiceParams("reverseStatus", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void s(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.p("lensMask", Boolean.TRUE);
        smartThingAction.setService(new ThingServiceParams("reverseStatus", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void t(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.p("targetTrack", Boolean.TRUE);
        smartThingAction.setService(new ThingServiceParams("reverseStatus", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void u(SmartThingAction smartThingAction, String type, int i11) {
        j.h(smartThingAction, "<this>");
        j.h(type, "type");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", type);
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(i11));
        smartThingAction.setService(new ThingServiceParams("soundAlarm", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void v(SmartThingAction smartThingAction, boolean z11) {
        j.h(smartThingAction, "<this>");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.p(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, Boolean.valueOf(z11));
        smartThingAction.setService(new ThingServiceParams("targetTrack", jVar));
        smartThingAction.setStateDesired(null);
    }

    public static final void w(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setStateDesired(i0.g(pf0.h.a("on", Boolean.FALSE)));
        smartThingAction.setService(null);
    }

    public static final void x(SmartThingAction smartThingAction) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setStateDesired(i0.g(pf0.h.a("on", Boolean.TRUE)));
        smartThingAction.setService(null);
    }

    public static final void y(SmartThingAction smartThingAction, int i11) {
        j.h(smartThingAction, "<this>");
        smartThingAction.setStateDesired(i0.g(pf0.h.a("on", Boolean.TRUE), pf0.h.a(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(i11))));
        smartThingAction.setService(null);
    }

    public static final boolean z(com.google.gson.h hVar, String paramsName) {
        j.h(paramsName, "paramsName");
        return j.c(b(hVar, paramsName), Boolean.TRUE);
    }
}
