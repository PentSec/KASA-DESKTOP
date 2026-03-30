package com.tplink.hellotp.features.onboarding.softap;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.model.DeviceType;
import u7.p;

/* JADX INFO: compiled from: UnableToConnectDeviceTextResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softap.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UnableToConnectDeviceTextResolver.java */
    static /* synthetic */ class C0324a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19604b;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f19604b = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19604b[DeviceType.SMART_DIMMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19604b[DeviceType.SMART_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19604b[DeviceType.SMART_PLUG_MINI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19604b[DeviceType.SMART_PLUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19604b[DeviceType.SMART_BULB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[AddDeviceViewType.values().length];
            f19603a = iArr2;
            try {
                iArr2[AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19603a[AddDeviceViewType.DEVICE_LIGHT_STRIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19603a[AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19603a[AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @NonNull
    static String a(Context context, AddDeviceViewType addDeviceViewType) {
        DeviceType deviceType = addDeviceViewType.getDeviceType();
        int i11 = C0324a.f19603a[addDeviceViewType.ordinal()];
        if (i11 == 1) {
            return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_outlets);
        }
        if (i11 == 2 || i11 == 3 || i11 == 4) {
            return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_light_strip, addDeviceViewType.getDisplayString(context));
        }
        switch (C0324a.f19604b[deviceType.ordinal()]) {
            case 1:
                return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_camera, deviceType.getPossessiveDisplayString(context));
            case 2:
            case 3:
                return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_switch, deviceType.getDisplayString(context));
            case 4:
            case 5:
                return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_plug, addDeviceViewType.getDisplayString(context));
            case 6:
                return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_bulb, deviceType.getDisplayString(context));
            default:
                return context.getString(p.wifi_setup_unable_to_connect_bullet_two_text_plug, deviceType.getDisplayString(context));
        }
    }
}
