package com.tplink.hellotp.tpanalytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.cameralist.CameraListFragment;
import com.tplink.hellotp.features.device.camera.clipplayer.CameraClipPlayerFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.tpanalytics.b;
import com.tplink.hellotp.util.h;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.light.AbstractLight;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class AnalyticsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21919a = "AnalyticsUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f21920b = new HashMap<String, String>() { // from class: com.tplink.hellotp.tpanalytics.AnalyticsUtil.1
        {
            put(AddDeviceViewType.DEVICE_SMART_PLUG.getValue(), "Smart Plug");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), "Smart Plug Mini");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.getValue(), "Smart Plug Mini");
            put(AddDeviceViewType.DEVICE_RANGE_EXTENDER.getValue(), "Range Extender");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH.getValue(), "Smart Switch");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.getValue(), "Smart Switch");
            put(AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.getValue(), "Smart 3-Way Switch");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.getValue(), "Smart 3-Way Dimmer");
            put(AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.getValue(), "Smart Switch HomeKit");
            put(AddDeviceViewType.DEVICE_SMART_BULB.getValue(), "Smart Bulb");
            put(AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.getValue(), "Smart Bulb");
            put(AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.getValue(), "Smart Bulb LB200 Series");
            put(AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.getValue(), "Smart Bulb Filament Series");
            put(AddDeviceViewType.DEVICE_SMART_ROUTER.getValue(), "Smart Router");
            put(AddDeviceViewType.DEVICE_SMART_ROUTER_CONFIGURED.getValue(), "Smart Router");
            put(AddDeviceViewType.DEVICE_IP_CAMERA.getValue(), "Kasa Cam");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB.getValue(), "Kasa Hub KH300");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.getValue(), "Kasa Hub KH310");
            put(AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.getValue(), "Kasa Cam Battery");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.getValue(), "Kasa Cam Outdoor");
            put(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.getValue(), "Kasa Cam Outdoor, Full Color");
            put(AddDeviceViewType.DEVICE_EXTENDER_SMART_PLUG.getValue(), "Wi-Fi Extender+");
            put(AddDeviceViewType.DEVICE_MOTION_SENSOR_100_ENABLED.getValue(), "Motion Sensor");
            put(AddDeviceViewType.DEVICE_MOTION_SENSOR_100_DISABLED.getValue(), "Motion Sensor");
            put(AddDeviceViewType.DEVICE_CONTACT_SENSOR_100_ENABLED.getValue(), "Contact Sensor");
            put(AddDeviceViewType.DEVICE_CONTACT_SENSOR_100_DISABLED.getValue(), "Contact Sensor");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.getValue(), "Smart Dimmer");
            put(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.getValue(), "Motion Actived Dimmer");
            put(AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.getValue(), "Smart Plug, 2-Outlet");
            put(AddDeviceViewType.DEVICE_SMART_POWER_STRIP.getValue(), "Smart Power Strip");
            put(AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.getValue(), "Smart Outlet");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.getValue(), "Outdoor Smart Plug, 2-Outlet");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.getValue(), "Outdoor Smart Plug, 2-Outlet");
            put(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.getValue(), "Outdoor Smart Plug");
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set<String> f21921c = new HashSet<String>() { // from class: com.tplink.hellotp.tpanalytics.AnalyticsUtil.2
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<String, String> f21922d = new HashMap<String, String>() { // from class: com.tplink.hellotp.tpanalytics.AnalyticsUtil.3
        {
            put(CameraListFragment.class.getName(), "camera_tab");
        }
    };

    @NonNull
    public static b.C0352b a(DeviceContext deviceContext) {
        b.C0352b c0352bC = b.c();
        if (deviceContext == null) {
            return c0352bC;
        }
        c0352bC.e("device_type", deviceContext.getDeviceType()).e("device_id", deviceContext.getDeviceId()).e("device_model", deviceContext.getDeviceModel());
        return c0352bC;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(@androidx.annotation.Nullable com.tplinkra.iot.devices.DeviceContext r3, boolean r4) {
        /*
            if (r3 == 0) goto L10
            java.lang.Boolean r0 = r3.isBoundToCloud()     // Catch: java.lang.ClassCastException -> Le
            boolean r0 = org.apache.commons.lang.b.d(r0)     // Catch: java.lang.ClassCastException -> Le
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        Le:
            r3 = move-exception
            goto L37
        L10:
            r0 = 0
        L11:
            com.tplink.hellotp.tpanalytics.b$b r1 = com.tplink.hellotp.tpanalytics.b.c()     // Catch: java.lang.ClassCastException -> Le
            java.lang.String r2 = "onboarding_end"
            com.tplink.hellotp.tpanalytics.b$b r1 = r1.i(r2)     // Catch: java.lang.ClassCastException -> Le
            java.lang.String r2 = "is_successful"
            com.tplink.hellotp.tpanalytics.b$b r4 = r1.f(r2, r4)     // Catch: java.lang.ClassCastException -> Le
            java.lang.String r1 = "is_bound"
            com.tplink.hellotp.tpanalytics.b$b r4 = r4.f(r1, r0)     // Catch: java.lang.ClassCastException -> Le
            com.tplink.hellotp.tpanalytics.b$b r3 = a(r3)     // Catch: java.lang.ClassCastException -> Le
            com.tplink.hellotp.tpanalytics.b$b r3 = r4.g(r3)     // Catch: java.lang.ClassCastException -> Le
            com.tplink.hellotp.tpanalytics.b r3 = r3.h()     // Catch: java.lang.ClassCastException -> Le
            com.tplink.hellotp.tpanalytics.a.a(r3)     // Catch: java.lang.ClassCastException -> Le
            goto L40
        L37:
            java.lang.String r4 = com.tplink.hellotp.tpanalytics.AnalyticsUtil.f21919a
            java.lang.String r3 = com.tplink.hellotp.util.r.d(r3)
            com.tplink.hellotp.util.r.b(r4, r3)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.tpanalytics.AnalyticsUtil.b(com.tplinkra.iot.devices.DeviceContext, boolean):void");
    }

    public static b c(DeviceContext deviceContext, @Nullable Schedule schedule, @Nullable IOTResponse iOTResponse) {
        b.C0352b c0352bG = b.c().i("device_control").c("error_code", e(iOTResponse)).g(a(deviceContext));
        if (schedule != null) {
            c0352bG.d("value_2", g(schedule.getMin()));
            List<Integer> wday = schedule.getWday();
            if (!Utils.O(schedule.getRepeating(), false) || wday == null || wday.isEmpty()) {
                c0352bG.c("value_3", 0);
            } else {
                c0352bG.d("value_3", d(wday));
            }
        }
        return c0352bG.h();
    }

    @VisibleForTesting
    public static Integer d(List<Integer> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.rotate(arrayList, 6);
        int iPow = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((Integer) arrayList.get(i11)).intValue() == 1) {
                iPow = (int) (((double) iPow) + Math.pow(2.0d, i11));
            }
        }
        return Integer.valueOf(iPow);
    }

    public static int e(@Nullable IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            return 0;
        }
        return Utils.J(iOTResponse.getErrorCode(), 0);
    }

    public static b f(DeviceContext deviceContext, String str, Boolean bool, @Nullable IOTResponse iOTResponse) {
        return b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractPanTiltZoomCamera.setPatrolIsEnable).c("value", bool.booleanValue() ? 1 : 0).c("error_code", e(iOTResponse)).e("context", str).g(a(deviceContext)).h();
    }

    private static Integer g(Integer num) {
        return Integer.valueOf(((Utils.J(num, 0) / 60) * 100) + (Utils.J(num, 0) % 60));
    }

    public static boolean h(String str) {
        if (TextUtils.a(str)) {
            return false;
        }
        return f21921c.contains(str);
    }

    @Nullable
    public static String i(@Nullable AddDeviceViewType addDeviceViewType) {
        if (addDeviceViewType == null) {
            return null;
        }
        return f21920b.get(addDeviceViewType.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(com.tplinkra.iot.devices.DeviceContext r2, @androidx.annotation.Nullable java.lang.String r3) {
        /*
            boolean r0 = com.tplinkra.common.utils.TextUtils.a(r3)
            if (r0 != 0) goto L34
            java.lang.Class<com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity> r0 = com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity.class
            java.lang.String r0 = r0.getName()
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L15
            java.lang.String r3 = "device_detail"
            goto L35
        L15:
            java.lang.Class<com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivity> r0 = com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivity.class
            java.lang.String r0 = r0.getName()
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L24
            java.lang.String r3 = "device_settings"
            goto L35
        L24:
            java.lang.Class<com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity> r0 = com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity.class
            java.lang.String r0 = r0.getName()
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 == 0) goto L34
            java.lang.String r3 = "wall_mount_guide"
            goto L35
        L34:
            r3 = 0
        L35:
            if (r3 != 0) goto L38
            return
        L38:
            com.tplink.hellotp.tpanalytics.b$b r0 = com.tplink.hellotp.tpanalytics.b.c()
            java.lang.String r1 = "live_media_stream_session"
            com.tplink.hellotp.tpanalytics.b$b r0 = r0.i(r1)
            com.tplink.hellotp.tpanalytics.b$b r2 = a(r2)
            com.tplink.hellotp.tpanalytics.b$b r2 = r0.g(r2)
            java.lang.String r0 = "context"
            com.tplink.hellotp.tpanalytics.b$b r2 = r2.e(r0, r3)
            com.tplink.hellotp.tpanalytics.b r2 = r2.h()
            com.tplink.hellotp.tpanalytics.a.e(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.tpanalytics.AnalyticsUtil.j(com.tplinkra.iot.devices.DeviceContext, java.lang.String):void");
    }

    public static void k(@Nullable DeviceContext deviceContext, @Nullable AddDeviceViewType addDeviceViewType, String str) {
        try {
            a.c(b.c().i("onboarding_error").e("error_type", str).e("category", i(addDeviceViewType)).g(a(deviceContext)).h());
        } catch (ClassCastException e11) {
            r.b(f21919a, r.d(e11));
        }
    }

    public static void l(String str, String str2, String str3) {
        a.c(b.c().i("smart_actions_error").e("context", str).e("type", str2).e("error_type", str3).h());
    }

    public static void m(DeviceContext deviceContext, @Nullable LightState lightState, IOTResponse iOTResponse, String str) {
        String upperCase = null;
        if (lightState != null) {
            try {
                upperCase = h.e(ae.a.g(deviceContext, lightState)).toUpperCase();
            } catch (Exception e11) {
                r.b(f21919a, r.d(e11));
            }
        }
        a.c(b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractLight.transitionLightState).e("value", upperCase).c("error_code", e(iOTResponse)).e("context", str).g(a(deviceContext)).h());
    }

    public static void n(@Nullable DeviceContext deviceContext, String str, @Nullable String str2) {
        String str3 = (TextUtils.a(str2) || !CameraClipPlayerFragment.class.getName().equalsIgnoreCase(str2)) ? null : "clip_player";
        if (str3 == null) {
            return;
        }
        a.c(b.c().i("video_play_session").g(a(deviceContext)).e("id", str).e("origin", str3).e("type", "clip").h());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(java.lang.String r2, @androidx.annotation.Nullable java.lang.String r3) {
        /*
            boolean r0 = com.tplinkra.common.utils.TextUtils.a(r3)
            if (r0 != 0) goto L30
            java.lang.Class<com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity> r0 = com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity.class
            java.lang.String r0 = r0.getName()
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L15
            java.lang.String r3 = "add_device"
            goto L31
        L15:
            java.lang.Class<com.tplink.hellotp.features.rules.rulelist.RuleListFragment> r0 = com.tplink.hellotp.features.rules.rulelist.RuleListFragment.class
            java.lang.String r0 = r0.getName()
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L2d
            java.lang.Class<com.tplink.hellotp.features.cameralist.CameraListFragment> r0 = com.tplink.hellotp.features.cameralist.CameraListFragment.class
            java.lang.String r0 = r0.getName()
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 == 0) goto L30
        L2d:
            java.lang.String r3 = "home_screen"
            goto L31
        L30:
            r3 = 0
        L31:
            if (r3 != 0) goto L34
            return
        L34:
            com.tplink.hellotp.tpanalytics.b$b r0 = com.tplink.hellotp.tpanalytics.b.c()
            java.lang.String r1 = "web_link_view"
            com.tplink.hellotp.tpanalytics.b$b r0 = r0.i(r1)
            java.lang.String r1 = "url"
            com.tplink.hellotp.tpanalytics.b$b r2 = r0.e(r1, r2)
            java.lang.String r0 = "link_text"
            java.lang.String r1 = "Learn More"
            com.tplink.hellotp.tpanalytics.b$b r2 = r2.e(r0, r1)
            java.lang.String r0 = "context"
            com.tplink.hellotp.tpanalytics.b$b r2 = r2.e(r0, r3)
            com.tplink.hellotp.tpanalytics.b r2 = r2.h()
            com.tplink.hellotp.tpanalytics.a.c(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.tpanalytics.AnalyticsUtil.o(java.lang.String, java.lang.String):void");
    }
}
