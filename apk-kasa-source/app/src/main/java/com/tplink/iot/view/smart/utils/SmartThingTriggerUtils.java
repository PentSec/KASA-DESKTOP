package com.tplink.iot.view.smart.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.cloud.bean.smart.common.SmartPendingConfig;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumRotateDirection;
import com.tplink.libutility.enumerate.EnumDeviceType;
import g80.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.s;
import yf0.l;

/* JADX INFO: compiled from: SmartThingTriggerUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002FDB\t\b\u0002¢\u0006\u0004\bP\u0010QJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J+\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0003¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u001c\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007J\b\u0010\u0017\u001a\u00020\u0012H\u0007J\b\u0010\u0018\u001a\u00020\u0012H\u0007J\u0012\u0010\u0019\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u001b\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u001c\u0010\u001d\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\u0012\u0010!\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\u0012\u0010\"\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\"\u0010'\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007J\u001a\u0010)\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020#H\u0007J,\u0010.\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007J$\u0010/\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J,\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u0002002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010-\u001a\u00020,H\u0002J,\u00104\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u00103\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0002J\u0012\u00105\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u00106\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u00107\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u00108\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u001e\u0010>\u001a\u00020=2\u0006\u0010:\u001a\u0002092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020;H\u0002J\u000e\u0010@\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u0004J\u0010\u0010A\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u000e\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020%J\u0006\u0010F\u001a\u00020EJ\u001a\u0010I\u001a\u0004\u0018\u00010H2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010G\u001a\u00020\u0004J\u0019\u0010J\u001a\u0004\u0018\u00010#2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010%2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0019\u0010M\u001a\u0004\u0018\u00010#2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bM\u0010KJ6\u0010O\u001a\u00020\u00042\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\n0;2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010:\u001a\u000209¨\u0006R"}, d2 = {"Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils;", "", "", "resId", "", "k", "", "formatArgs", "l", "(I[Ljava/lang/Object;)Ljava/lang/String;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "Lcom/tplink/libtpnetwork/enumerate/EnumRotateDirection;", "f", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "q", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "stateReported", "x", "t", "m", "d", "c", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "z", "v", "trigger", "w", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "deviceType", "j", "e", "r", "", "curTemp", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "curTempUnit", "y", "curHumidity", "u", "Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$b;", "options", "Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$a;", "helper", "H", "J", "Lcom/tplink/iot/cloud/bean/thing/params/ThingEventParams;", NotificationCompat.CATEGORY_EVENT, "I", "normalText", "n", "h", "g", "o", "i", "Landroid/widget/ImageView;", "iconsImageView", "", "triggerIconIds", "Lpf0/j;", "B", "deviceIdMD5", "p", "s", "tempUnit", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTriggerState;", "b", "Lcom/tplink/iot/cloud/bean/smart/common/SmartPendingConfig;", "a", "key", "Lcom/tplink/iot/cloud/enumerate/StateOperator;", "D", ExifInterface.LONGITUDE_EAST, "(Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;)Ljava/lang/Float;", "F", "C", "thingTriggers", "G", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartThingTriggerUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SmartThingTriggerUtils f57747a = new SmartThingTriggerUtils();

    /* JADX INFO: compiled from: SmartThingTriggerUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$a;", "", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        boolean a();
    }

    /* JADX INFO: compiled from: SmartThingTriggerUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$b;", "", "", "with", "b", "<set-?>", "a", "Z", "()Z", "withDevice", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean withDevice;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getWithDevice() {
            return this.withDevice;
        }

        public final b b(boolean with) {
            this.withDevice = with;
            return this;
        }
    }

    /* JADX INFO: compiled from: SmartThingTriggerUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57749a;

        static {
            int[] iArr = new int[StateOperator.values().length];
            try {
                iArr[StateOperator.GT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateOperator.LT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57749a = iArr;
        }
    }

    private SmartThingTriggerUtils() {
    }

    public static final boolean A(SmartThingTrigger thingTrigger) {
        SmartThingStateReported stateReported;
        List<SmartThingTriggerState> stateList;
        SmartThingTriggerState smartThingTriggerState;
        if (thingTrigger == null || (stateReported = thingTrigger.getStateReported()) == null || (stateList = stateReported.getStateList()) == null || (smartThingTriggerState = (SmartThingTriggerState) CollectionsKt___CollectionsKt.N(stateList)) == null || !j.c(smartThingTriggerState.getKey(), "on") || smartThingTriggerState.getDataType() != StateValueDataType.BOOL || smartThingTriggerState.getOp() != StateOperator.EQ) {
            return false;
        }
        SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
        return j.c(value != null ? value.getData() : null, "true");
    }

    private final void B(ImageView imageView, List<Integer> list) {
        imageView.setVisibility(0);
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof fy.a) {
            ((fy.a) drawable).d(list);
            return;
        }
        Context context = imageView.getContext();
        j.g(context, "iconsImageView.context");
        new fy.a(context, list).a(imageView);
    }

    public static final String H(SmartThingTrigger thingTrigger, BaseALIoTDevice device, b options, a helper) {
        j.h(options, "options");
        j.h(helper, "helper");
        if (options.getWithDevice()) {
            if (thingTrigger == null || device == null || !o.c(device)) {
                return k(R.string.tip_device_offline);
            }
            if (o.c(device) && device.getThingDevice() == null) {
                return k(R.string.live_list_camera_state_local);
            }
            if (device.isTapoProtocolSwitch()) {
                IoTWiFiSwitchDevice ioTWiFiSwitchDevice = (IoTWiFiSwitchDevice) device.getLocalIoTDevice();
                boolean z11 = false;
                if (ioTWiFiSwitchDevice != null && ioTWiFiSwitchDevice.getSmartSwitchState()) {
                    z11 = true;
                }
                if (z11 && !v(thingTrigger)) {
                    return k(R.string.smart_lighting_mode_enabled);
                }
            }
        }
        SmartThingStateReported stateReported = thingTrigger != null ? thingTrigger.getStateReported() : null;
        ThingEventParams event = thingTrigger != null ? thingTrigger.getEvent() : null;
        return stateReported != null ? f57747a.J(stateReported, thingTrigger, device) : event != null ? f57747a.I(event, thingTrigger, device, helper) : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String I(ThingEventParams event, SmartThingTrigger thingTrigger, BaseALIoTDevice device, a helper) {
        SmartThingTriggerState smartThingTriggerState;
        SmartThingTriggerStateValue value;
        Object next;
        String name = event.getName();
        if (name == null) {
            return "";
        }
        data = null;
        String data = null;
        switch (name.hashCode()) {
            case -1984451626:
                return !name.equals(NotificationMsgBean.MsgType.MOTION) ? "" : k(R.string.camera_motion_title);
            case -1757823456:
                if (name.equals("singleClick")) {
                    return j(device != null ? device.getEnumDeviceType() : null);
                }
                return "";
            case -1690695697:
                return !name.equals("tapoCameraCameraTampering") ? "" : k(R.string.smart_trigger_camera_camera_tampering_detected);
            case -1643834313:
                if (!name.equals("doubleClick")) {
                    return "";
                }
                if (q(thingTrigger, device)) {
                    return e(device != null ? device.getEnumDeviceType() : null);
                }
                return k(R.string.smart_action_double_click_disabled);
            case -1497745554:
                return !name.equals("tapoMeowDetected") ? "" : k(R.string.smart_trigger_camera_camera_meow_detected);
            case -1405971467:
                return !name.equals("tapoGlassBreakingDetected") ? "" : k(R.string.smart_trigger_camera_camera_glass_detected);
            case -1106258514:
                return !name.equals("VehicleDetected") ? "" : n(thingTrigger, device, k(R.string.smart_trigger_camera_camera_vehicle_detected), helper);
            case -1068318794:
                return !name.equals("motion") ? "" : k(R.string.smart_trigger_motion_detected);
            case -979805852:
                if (!name.equals("prompt")) {
                    return "";
                }
                List<SmartThingTriggerState> paramList = event.getParamList();
                if (paramList != null) {
                    Iterator<T> it = paramList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (j.c(((SmartThingTriggerState) next).getKey(), "prompt_code")) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    smartThingTriggerState = (SmartThingTriggerState) next;
                } else {
                    smartThingTriggerState = null;
                }
                if (smartThingTriggerState != null && (value = smartThingTriggerState.getValue()) != null) {
                    data = value.getData();
                }
                if (data == null) {
                    data = "";
                }
                return new Regex("@").split(data, 0).contains("6") ? k(R.string.robot_dust_bag_full) : "";
            case -646477673:
                return !name.equals("smartSingleClick") ? "" : k(R.string.smart_trigger_single_tap);
            case -496124649:
                return !name.equals(NotificationMsgBean.MsgType.PERSON_DETECTED) ? "" : n(thingTrigger, device, k(R.string.camera_person_detection), helper);
            case -399740762:
                return !name.equals("tapoBarkDetected") ? "" : k(R.string.smart_trigger_camera_camera_bark_detected);
            case -214403814:
                return !name.equals("waterLeak") ? "" : k(R.string.water_leak_detected);
            case -154750372:
                return !name.equals("tapoCameraAreaIntrusionDetection") ? "" : k(R.string.smart_trigger_camera_area_intrusion_detected);
            case -103138146:
                return !name.equals("tapoCameraLinecrossingDetection") ? "" : k(R.string.smart_trigger_camera_line_crossing_detected);
            case -56853649:
                return !name.equals("keepOpen") ? "" : k(R.string.smart_trigger_keep_open_one_minute_v2);
            case -40300674:
                if (!name.equals("rotation")) {
                    return "";
                }
                EnumRotateDirection enumRotateDirectionF = f(thingTrigger);
                return (enumRotateDirectionF == null || enumRotateDirectionF != EnumRotateDirection.CLOCKWISE) ? (enumRotateDirectionF == null || enumRotateDirectionF != EnumRotateDirection.ANTICLOCKWISE) ? "" : k(R.string.smart_trigger_rotate_anticlockwise_full_title) : k(R.string.smart_trigger_rotate_clockwise_full_title);
            case 3417674:
                return !name.equals("open") ? "" : k(R.string.smart_trigger_open);
            case 94756344:
                return !name.equals("close") ? "" : k(R.string.smart_trigger_close);
            case 201697539:
                return !name.equals("deliverPackageDetected") ? "" : k(R.string.notification_package_delivery_detected_title);
            case 277411402:
                return !name.equals("ringEvent") ? "" : k(R.string.smart_trigger_ring_triggered);
            case 547265812:
                return !name.equals("waterDry") ? "" : k(R.string.water_leak_solved);
            case 811336976:
                return !name.equals("tapoSmokeAlarmDetected") ? "" : k(R.string.smart_trigger_camera_camera_alarm_detected);
            case 1097936556:
                return !name.equals("pickUpPackageDetected") ? "" : k(R.string.notification_package_pickup_detected_title);
            case 1316906260:
                return !name.equals(NotificationMsgBean.MsgType.CRYING) ? "" : n(thingTrigger, device, k(R.string.smart_trigger_camera_baby_crying_detected), helper);
            case 1506362529:
                return !name.equals("PetDetected") ? "" : n(thingTrigger, device, k(R.string.smart_trigger_camera_camera_pet_detected), helper);
            case 1862401626:
                return !name.equals("windowOpen") ? "" : k(R.string.smart_trigger_open_window_detected);
            default:
                return "";
        }
    }

    private final String J(SmartThingStateReported stateReported, SmartThingTrigger thingTrigger, BaseALIoTDevice device) {
        return device == null ? "" : (device.isTapoPlug() || device.isTapoBulb()) ? h(thingTrigger) : device.isHub() ? g(stateReported) : device.isTapoSensor() ? rr.a.e(device) ? o(stateReported) : "" : device.isTapoProtocolEnergy() ? tr.a.q(device) ? m(stateReported) : es.g.c(device) ? o(stateReported) : "" : device.isRobot() ? i(stateReported) : (qz.a.d(device) || device.isKasaBulb() || device.isTapoRemodelKasaPlug() || device.isTapoRemodelKasaSwitch()) ? h(thingTrigger) : "";
    }

    public static final SmartThingStateReported c() {
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setKey("on");
        smartThingTriggerState.setDataType(StateValueDataType.BOOL);
        smartThingTriggerState.setOp(StateOperator.EQ);
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue("false"));
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        smartThingStateReported.setStateList(r.n(smartThingTriggerState));
        return smartThingStateReported;
    }

    public static final SmartThingStateReported d() {
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setKey("on");
        smartThingTriggerState.setDataType(StateValueDataType.BOOL);
        smartThingTriggerState.setOp(StateOperator.EQ);
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue("true"));
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        smartThingStateReported.setStateList(r.n(smartThingTriggerState));
        return smartThingStateReported;
    }

    public static final String e(EnumDeviceType deviceType) {
        return (deviceType == EnumDeviceType.TAPO_SWITCH || deviceType == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH) ? k(R.string.smart_trigger_double_tap_switch) : k(R.string.smart_trigger_double_tap);
    }

    public static final EnumRotateDirection f(SmartThingTrigger thingTrigger) {
        List<SmartThingTriggerState> paramList;
        Object next;
        if (thingTrigger == null) {
            return null;
        }
        ThingEventParams event = thingTrigger.getEvent();
        if (j.c(event != null ? event.getName() : null, "rotation") && (paramList = thingTrigger.getEvent().getParamList()) != null) {
            Iterator<T> it = paramList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (j.c(((SmartThingTriggerState) next).getKey(), "rotate_deg")) {
                    break;
                }
            }
            SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
            if (smartThingTriggerState != null) {
                SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
                return (j.c(value != null ? value.getData() : null, "0") && smartThingTriggerState.getOp() == StateOperator.LT) ? EnumRotateDirection.ANTICLOCKWISE : EnumRotateDirection.CLOCKWISE;
            }
        }
        return null;
    }

    private final String g(SmartThingStateReported stateReported) {
        return r(stateReported) ? k(R.string.smart_trigger_ring_triggered) : "";
    }

    private final String h(SmartThingTrigger thingTrigger) {
        return A(thingTrigger) ? k(R.string.smart_action_device_turn_on) : z(thingTrigger) ? k(R.string.smart_action_device_turn_off) : "";
    }

    private final String i(SmartThingStateReported stateReported) {
        String data;
        List<SmartThingTriggerState> stateList = stateReported != null ? stateReported.getStateList() : null;
        String strK = "";
        if (stateList == null) {
            return "";
        }
        for (SmartThingTriggerState smartThingTriggerState : stateList) {
            String key = smartThingTriggerState.getKey();
            if (j.c(key, "vacStatus")) {
                strK = k(R.string.robot_start_cleaning);
            } else if (j.c(key, "errorCode") && (data = smartThingTriggerState.getValue().getData()) != null) {
                for (String str : new Regex("@").split(data, 0)) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 49) {
                        if (iHashCode != 1567) {
                            if (iHashCode == 1568 && str.equals("11")) {
                                strK = k(R.string.robot_main_brush_exception);
                            }
                        } else if (str.equals("10")) {
                            strK = k(R.string.robot_side_brush_exception);
                        }
                    } else if (str.equals("1")) {
                        strK = k(R.string.robot_main_wheel_is_stuck);
                    }
                }
            }
        }
        return strK;
    }

    public static final String j(EnumDeviceType deviceType) {
        return (deviceType == EnumDeviceType.TAPO_SWITCH || deviceType == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH) ? k(R.string.smart_trigger_single_tap_switch) : k(R.string.smart_trigger_single_tap);
    }

    private static final String k(int resId) {
        String string = AppContext.f64084c.getString(resId);
        j.g(string, "instance.getString(resId)");
        return string;
    }

    private static final String l(int resId, Object... formatArgs) {
        String string = AppContext.f64084c.getString(resId, Arrays.copyOf(formatArgs, formatArgs.length));
        j.g(string, "instance.getString(resId, *formatArgs)");
        return string;
    }

    public static final String m(SmartThingStateReported stateReported) {
        Object next;
        Object next2;
        String data;
        Integer numK;
        List<SmartThingTriggerState> stateList = stateReported != null ? stateReported.getStateList() : null;
        if (stateList == null || stateList.size() != 2) {
            return "";
        }
        List<SmartThingTriggerState> list = stateList;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((SmartThingTriggerState) next).getKey(), "current_temp")) {
                break;
            }
        }
        SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
        if (smartThingTriggerState == null) {
            return "";
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (j.c(((SmartThingTriggerState) next2).getKey(), "temp_unit")) {
                break;
            }
        }
        SmartThingTriggerState smartThingTriggerState2 = (SmartThingTriggerState) next2;
        if (smartThingTriggerState2 == null) {
            return "";
        }
        SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
        int iIntValue = (value == null || (data = value.getData()) == null || (numK = s.k(data)) == null) ? 0 : numK.intValue();
        SmartThingTriggerStateValue value2 = smartThingTriggerState2.getValue();
        String strE = tr.a.e(iIntValue, value2 != null ? value2.getData() : null);
        StateOperator op2 = smartThingTriggerState.getOp();
        int i11 = op2 == null ? -1 : c.f57749a[op2.ordinal()];
        return i11 != 1 ? i11 != 2 ? "" : l(R.string.smart_trigger_inside_temperature_below_desc, strE) : l(R.string.smart_trigger_inside_temperature_above_desc, strE);
    }

    private final String n(SmartThingTrigger thingTrigger, BaseALIoTDevice device, String normalText, a helper) {
        return !w(thingTrigger, device) ? helper.a() ? k(R.string.smart_action_tapo_care_not_applied_to_device_hint) : k(R.string.smart_action_tapo_care_subscription_expired_hint) : normalText;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String o(com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported r11) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.utils.SmartThingTriggerUtils.o(com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported):java.lang.String");
    }

    public static final boolean q(SmartThingTrigger thingTrigger, BaseALIoTDevice device) {
        if (thingTrigger == null || device == null) {
            return true;
        }
        ThingEventParams event = thingTrigger.getEvent();
        if (!j.c(event != null ? event.getName() : null, "doubleClick")) {
            return true;
        }
        SmartThingTriggerUtils smartThingTriggerUtils = f57747a;
        String deviceIdMD5 = device.getDeviceIdMD5();
        j.g(deviceIdMD5, "device.deviceIdMD5");
        return smartThingTriggerUtils.p(deviceIdMD5);
    }

    private final boolean r(SmartThingStateReported stateReported) {
        List<SmartThingTriggerState> stateList;
        Object next;
        SmartThingTriggerStateValue value;
        String data;
        if (stateReported == null || (stateList = stateReported.getStateList()) == null) {
            return false;
        }
        Iterator<T> it = stateList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((SmartThingTriggerState) next).getKey(), "in_alarm")) {
                break;
            }
        }
        SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
        return (smartThingTriggerState == null || (value = smartThingTriggerState.getValue()) == null || (data = value.getData()) == null || !Boolean.parseBoolean(data)) ? false : true;
    }

    public static final boolean t(SmartThingStateReported stateReported) {
        List<SmartThingTriggerState> stateList = stateReported != null ? stateReported.getStateList() : null;
        if (stateList == null) {
            return false;
        }
        List<SmartThingTriggerState> list = stateList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (j.c(((SmartThingTriggerState) it.next()).getKey(), "current_humidity")) {
                return true;
            }
        }
        return false;
    }

    public static final boolean u(SmartThingTrigger thingTrigger, float curHumidity) {
        SmartThingStateReported stateReported = thingTrigger != null ? thingTrigger.getStateReported() : null;
        if (stateReported == null || !t(stateReported)) {
            return false;
        }
        SmartThingTriggerUtils smartThingTriggerUtils = f57747a;
        Float fC = smartThingTriggerUtils.C(stateReported);
        StateOperator stateOperatorD = smartThingTriggerUtils.D(stateReported, "current_humidity");
        if (fC == null || stateOperatorD == null) {
            return false;
        }
        int i11 = c.f57749a[stateOperatorD.ordinal()];
        if (i11 != 1) {
            if (i11 != 2 || curHumidity >= fC.floatValue()) {
                return false;
            }
        } else if (curHumidity <= fC.floatValue()) {
            return false;
        }
        return true;
    }

    public static final boolean v(SmartThingTrigger thingTrigger) {
        if (thingTrigger == null) {
            return false;
        }
        ThingEventParams event = thingTrigger.getEvent();
        return j.c(event != null ? event.getName() : null, "smartSingleClick");
    }

    public static final boolean w(SmartThingTrigger trigger, BaseALIoTDevice device) {
        if (trigger == null || device == null || !device.isCamera()) {
            return true;
        }
        ThingEventParams event = trigger.getEvent();
        String name = event != null ? event.getName() : null;
        if (name == null) {
            return true;
        }
        String deviceIdMD5 = device.getDeviceIdMD5();
        j.g(deviceIdMD5, "device.deviceIdMD5");
        return o.a(name, deviceIdMD5);
    }

    public static final boolean x(SmartThingStateReported stateReported) {
        boolean z11;
        boolean z12;
        List<SmartThingTriggerState> stateList = stateReported != null ? stateReported.getStateList() : null;
        if (stateList == null) {
            return false;
        }
        List<SmartThingTriggerState> list = stateList;
        boolean z13 = list instanceof Collection;
        if (z13 && list.isEmpty()) {
            z11 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (j.c(((SmartThingTriggerState) it.next()).getKey(), "current_temp")) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        if (!z11) {
            return false;
        }
        if (z13 && list.isEmpty()) {
            z12 = false;
        } else {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (j.c(((SmartThingTriggerState) it2.next()).getKey(), "temp_unit")) {
                    z12 = true;
                    break;
                }
            }
            z12 = false;
        }
        return z12;
    }

    public static final boolean y(SmartThingTrigger thingTrigger, float curTemp, EnumTemperatureUnit curTempUnit) {
        j.h(curTempUnit, "curTempUnit");
        SmartThingStateReported stateReported = thingTrigger != null ? thingTrigger.getStateReported() : null;
        if (stateReported == null || !x(stateReported)) {
            return false;
        }
        SmartThingTriggerUtils smartThingTriggerUtils = f57747a;
        Float fE = smartThingTriggerUtils.E(stateReported);
        EnumTemperatureUnit enumTemperatureUnitF = smartThingTriggerUtils.F(stateReported);
        StateOperator stateOperatorD = smartThingTriggerUtils.D(stateReported, "current_temp");
        if (fE == null || enumTemperatureUnitF == null || stateOperatorD == null) {
            return false;
        }
        int i11 = c.f57749a[stateOperatorD.ordinal()];
        if (i11 != 1) {
            if (i11 != 2 || curTempUnit != enumTemperatureUnitF || curTemp >= fE.floatValue()) {
                return false;
            }
        } else if (curTempUnit != enumTemperatureUnitF || curTemp <= fE.floatValue()) {
            return false;
        }
        return true;
    }

    public static final boolean z(SmartThingTrigger thingTrigger) {
        SmartThingStateReported stateReported;
        List<SmartThingTriggerState> stateList;
        SmartThingTriggerState smartThingTriggerState;
        if (thingTrigger == null || (stateReported = thingTrigger.getStateReported()) == null || (stateList = stateReported.getStateList()) == null || (smartThingTriggerState = (SmartThingTriggerState) CollectionsKt___CollectionsKt.N(stateList)) == null || !j.c(smartThingTriggerState.getKey(), "on") || smartThingTriggerState.getDataType() != StateValueDataType.BOOL || smartThingTriggerState.getOp() != StateOperator.EQ) {
            return false;
        }
        SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
        return j.c(value != null ? value.getData() : null, "false");
    }

    public final Float C(SmartThingStateReported stateReported) {
        List<SmartThingTriggerState> stateList;
        Object next;
        SmartThingTriggerStateValue value;
        String data;
        if (stateReported == null || (stateList = stateReported.getStateList()) == null) {
            return null;
        }
        Iterator<T> it = stateList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((SmartThingTriggerState) next).getKey(), "current_humidity")) {
                break;
            }
        }
        SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
        if (smartThingTriggerState == null || (value = smartThingTriggerState.getValue()) == null || (data = value.getData()) == null) {
            return null;
        }
        return kotlin.text.r.j(data);
    }

    public final StateOperator D(SmartThingStateReported stateReported, String key) {
        List<SmartThingTriggerState> stateList;
        Object next;
        j.h(key, "key");
        if (stateReported == null || (stateList = stateReported.getStateList()) == null) {
            return null;
        }
        Iterator<T> it = stateList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((SmartThingTriggerState) next).getKey(), key)) {
                break;
            }
        }
        SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
        if (smartThingTriggerState != null) {
            return smartThingTriggerState.getOp();
        }
        return null;
    }

    public final Float E(SmartThingStateReported stateReported) {
        List<SmartThingTriggerState> stateList;
        Object next;
        SmartThingTriggerStateValue value;
        String data;
        if (stateReported == null || (stateList = stateReported.getStateList()) == null) {
            return null;
        }
        Iterator<T> it = stateList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((SmartThingTriggerState) next).getKey(), "current_temp")) {
                break;
            }
        }
        SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
        if (smartThingTriggerState == null || (value = smartThingTriggerState.getValue()) == null || (data = value.getData()) == null) {
            return null;
        }
        return kotlin.text.r.j(data);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit F(com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L39
            java.util.List r5 = r5.getStateList()
            if (r5 == 0) goto L39
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Lf:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r5.next()
            r2 = r1
            com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState r2 = (com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState) r2
            java.lang.String r2 = r2.getKey()
            java.lang.String r3 = "temp_unit"
            boolean r2 = kotlin.jvm.internal.j.c(r2, r3)
            if (r2 == 0) goto Lf
            goto L2a
        L29:
            r1 = r0
        L2a:
            com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState r1 = (com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState) r1
            if (r1 == 0) goto L39
            com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue r5 = r1.getValue()
            if (r5 == 0) goto L39
            java.lang.String r5 = r5.getData()
            goto L3a
        L39:
            r5 = r0
        L3a:
            if (r5 == 0) goto L42
            com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit$a r0 = com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit.INSTANCE
            com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit r0 = r0.a(r5)
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.utils.SmartThingTriggerUtils.F(com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported):com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit");
    }

    public final String G(List<? extends SmartThingTrigger> thingTriggers, final BaseALIoTDevice device, final b options, final a helper, ImageView iconsImageView) {
        Integer numValueOf;
        String name;
        j.h(thingTriggers, "thingTriggers");
        j.h(options, "options");
        j.h(helper, "helper");
        j.h(iconsImageView, "iconsImageView");
        if (options.getWithDevice()) {
            if (device == null || !device.isOnline()) {
                return k(R.string.tip_device_offline);
            }
            if (device.isOnline() && device.getThingDevice() == null) {
                return k(R.string.live_list_camera_state_local);
            }
        }
        if (thingTriggers.isEmpty()) {
            return "";
        }
        if (!f.e((SmartThingTrigger) CollectionsKt___CollectionsKt.L(thingTriggers))) {
            return CollectionsKt___CollectionsKt.U(thingTriggers, null, null, null, 0, null, new l<SmartThingTrigger, CharSequence>() { // from class: com.tplink.iot.view.smart.utils.SmartThingTriggerUtils$resolveThingMultiTriggerTextAndIcons$texts$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final CharSequence invoke(SmartThingTrigger it) {
                    j.h(it, "it");
                    return SmartThingTriggerUtils.H(it, device, options, helper);
                }
            }, 31, null);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = thingTriggers.iterator();
        while (it.hasNext()) {
            ThingEventParams event = ((SmartThingTrigger) it.next()).getEvent();
            if (event == null || (name = event.getName()) == null) {
                numValueOf = null;
            } else {
                j.g(name, "name");
                numValueOf = Integer.valueOf(f.c(name));
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        B(iconsImageView, arrayList);
        return k(R.string.smart_trigger_detects);
    }

    public final SmartPendingConfig a() {
        return new SmartPendingConfig(5, 0);
    }

    public final SmartThingTriggerState b(EnumTemperatureUnit tempUnit) {
        j.h(tempUnit, "tempUnit");
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue(tempUnit.getValue()));
        smartThingTriggerState.setDataType(StateValueDataType.STRING);
        smartThingTriggerState.setOp(StateOperator.EQ);
        smartThingTriggerState.setKey("temp_unit");
        return smartThingTriggerState;
    }

    public final boolean p(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        if (!so.a.h(deviceIdMD5, EnumIoTComponent.DOUBLE_CLICK)) {
            return false;
        }
        com.tplink.libtapoiotapi.iotcomponent.doubleclick.a aVarC = d30.b.c(deviceIdMD5);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isDoubleClickEventEnabled: ");
        DoubleClickInfoBean value = aVarC.p().getValue();
        sb2.append(value != null ? Boolean.valueOf(value.getEnable()) : null);
        qb0.a.q("Smart", sb2.toString());
        DoubleClickInfoBean value2 = aVarC.p().getValue();
        if (value2 != null) {
            return value2.getEnable();
        }
        return false;
    }

    public final boolean s(SmartThingTrigger thingTrigger) {
        return r(thingTrigger != null ? thingTrigger.getStateReported() : null);
    }
}
