package com.tplink.iot.view.smart.utils;

import android.content.Context;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.view.smart.model.CameraTriggerClassifyType;
import com.tplink.iot.view.smart.model.CameraTriggerType;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartThingTriggerUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\f\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0000\u001a\f\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\u0000\u001a\f\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\u0000\u001a \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005\u001a\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003\u001a0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016`\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010\u001a\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0005H\u0007¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "Landroid/content/Context;", "context", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "h", "Lcom/tplink/iot/view/smart/model/CameraTriggerType;", "g", "Lcom/tplink/iot/view/smart/model/CameraTriggerClassifyType;", "f", "", "e", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTrigger;", "thingName", "thingTriggerId", "", "d", "device", "b", "thingTriggers", "Ljava/util/LinkedHashMap;", "Lay/g;", "Lkotlin/collections/LinkedHashMap;", "a", "eventId", "", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: compiled from: SmartThingTriggerUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57769a;

        static {
            int[] iArr = new int[CameraTriggerType.values().length];
            try {
                iArr[CameraTriggerType.EVENT_MOTION_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraTriggerType.EVENT_BABY_CRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraTriggerType.EVENT_PERSON_DETECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraTriggerType.EVENT_AREA_INTRUSION_DETECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraTriggerType.EVENT_LINE_CROSSING_DETECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CameraTriggerType.EVENT_CAMERA_TAMPERING_DETECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CameraTriggerType.EVENT_PET_DETECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CameraTriggerType.EVENT_VEHICLE_DETECTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CameraTriggerType.EVENT_DELIVER_PACKAGE_DETECTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CameraTriggerType.EVENT_PICK_UP_PACKAGE_DETECTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CameraTriggerType.EVENT_MEOW_DETECTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CameraTriggerType.EVENT_BARK_DETECTED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CameraTriggerType.EVENT_GLASS_BREAKING_DETECTED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CameraTriggerType.EVENT_SMOKE_ALARM_DETECTED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CameraTriggerType.UNKNOWN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f57769a = iArr;
        }
    }

    public static final LinkedHashMap<String, ay.g> a(List<? extends SmartThingTrigger> thingTriggers) {
        j.h(thingTriggers, "thingTriggers");
        LinkedHashMap<String, ay.g> linkedHashMap = new LinkedHashMap<>();
        for (SmartThingTrigger smartThingTrigger : thingTriggers) {
            String thingName = smartThingTrigger.getThingName();
            j.g(thingName, "thingName");
            ay.g gVar = linkedHashMap.get(thingName);
            if (gVar == null) {
                gVar = new ay.g(thingName);
                linkedHashMap.put(thingName, gVar);
            }
            gVar.a(smartThingTrigger);
        }
        return linkedHashMap;
    }

    public static final String b(BaseALIoTDevice device) {
        j.h(device, "device");
        String deviceId = device.getDeviceId();
        j.g(deviceId, "device.deviceId");
        return deviceId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d2 A[ORIG_RETURN, RETURN] */
    @androidx.annotation.DrawableRes
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int c(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.utils.f.c(java.lang.String):int");
    }

    public static final List<SmartThingTrigger> d(SmartTrigger smartTrigger, String thingName, String thingTriggerId) {
        ArrayList arrayList;
        j.h(smartTrigger, "<this>");
        j.h(thingName, "thingName");
        j.h(thingTriggerId, "thingTriggerId");
        List<SmartThingTrigger> things = smartTrigger.getThings();
        if (things != null) {
            arrayList = new ArrayList();
            for (Object obj : things) {
                SmartThingTrigger smartThingTrigger = (SmartThingTrigger) obj;
                if (j.c(smartThingTrigger.getThingName(), thingName) && j.c(smartThingTrigger.getThingTriggerId(), thingTriggerId)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? r.i() : arrayList;
    }

    public static final boolean e(SmartThingTrigger smartThingTrigger) {
        EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(smartThingTrigger != null ? smartThingTrigger.getCategory() : null);
        return enumIoTCategoryFromString == EnumIoTCategory.CAMERA || enumIoTCategoryFromString == EnumIoTCategory.TAPODOORBELL;
    }

    public static final CameraTriggerClassifyType f(SmartThingTrigger smartThingTrigger) {
        switch (a.f57769a[g(smartThingTrigger).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return CameraTriggerClassifyType.EVENT_DETECTED;
            case 15:
                return CameraTriggerClassifyType.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final CameraTriggerType g(SmartThingTrigger smartThingTrigger) {
        if (smartThingTrigger == null) {
            return CameraTriggerType.UNKNOWN;
        }
        if (smartThingTrigger.getEvent() == null) {
            return CameraTriggerType.UNKNOWN;
        }
        String name = smartThingTrigger.getEvent().getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1984451626:
                    if (name.equals(NotificationMsgBean.MsgType.MOTION)) {
                        return CameraTriggerType.EVENT_MOTION_DETECTED;
                    }
                    break;
                case -1690695697:
                    if (name.equals("tapoCameraCameraTampering")) {
                        return CameraTriggerType.EVENT_CAMERA_TAMPERING_DETECTED;
                    }
                    break;
                case -1497745554:
                    if (name.equals("tapoMeowDetected")) {
                        return CameraTriggerType.EVENT_MEOW_DETECTED;
                    }
                    break;
                case -1405971467:
                    if (name.equals("tapoGlassBreakingDetected")) {
                        return CameraTriggerType.EVENT_GLASS_BREAKING_DETECTED;
                    }
                    break;
                case -1106258514:
                    if (name.equals("VehicleDetected")) {
                        return CameraTriggerType.EVENT_VEHICLE_DETECTED;
                    }
                    break;
                case -496124649:
                    if (name.equals(NotificationMsgBean.MsgType.PERSON_DETECTED)) {
                        return CameraTriggerType.EVENT_PERSON_DETECTED;
                    }
                    break;
                case -399740762:
                    if (name.equals("tapoBarkDetected")) {
                        return CameraTriggerType.EVENT_BARK_DETECTED;
                    }
                    break;
                case -154750372:
                    if (name.equals("tapoCameraAreaIntrusionDetection")) {
                        return CameraTriggerType.EVENT_AREA_INTRUSION_DETECTED;
                    }
                    break;
                case -103138146:
                    if (name.equals("tapoCameraLinecrossingDetection")) {
                        return CameraTriggerType.EVENT_LINE_CROSSING_DETECTED;
                    }
                    break;
                case 201697539:
                    if (name.equals("deliverPackageDetected")) {
                        return CameraTriggerType.EVENT_DELIVER_PACKAGE_DETECTED;
                    }
                    break;
                case 811336976:
                    if (name.equals("tapoSmokeAlarmDetected")) {
                        return CameraTriggerType.EVENT_SMOKE_ALARM_DETECTED;
                    }
                    break;
                case 1097936556:
                    if (name.equals("pickUpPackageDetected")) {
                        return CameraTriggerType.EVENT_PICK_UP_PACKAGE_DETECTED;
                    }
                    break;
                case 1316906260:
                    if (name.equals(NotificationMsgBean.MsgType.CRYING)) {
                        return CameraTriggerType.EVENT_BABY_CRY;
                    }
                    break;
                case 1506362529:
                    if (name.equals("PetDetected")) {
                        return CameraTriggerType.EVENT_PET_DETECTED;
                    }
                    break;
            }
        }
        return CameraTriggerType.UNKNOWN;
    }

    public static final String h(SmartThingTrigger smartThingTrigger, Context context, BaseALIoTDevice baseALIoTDevice) {
        j.h(smartThingTrigger, "<this>");
        j.h(context, "context");
        if (baseALIoTDevice == null) {
            String nickname = smartThingTrigger.getNickname();
            return nickname == null ? "" : nickname;
        }
        String strF = q.f(context, baseALIoTDevice);
        j.g(strF, "getDeviceName(context, baseALIoTDevice)");
        return strF;
    }
}
