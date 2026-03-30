package com.tplink.iot.Utils.iot;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: compiled from: DeviceCommonUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: compiled from: DeviceCommonUtils.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23515a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f23515a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_PLUG.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23515a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23515a[EnumDeviceType.ROBOVAC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23515a[EnumDeviceType.KASA_PLUG.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f23515a[EnumDeviceType.KASA_BULB.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23515a[EnumDeviceType.KASA_CAMERA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f23515a[EnumDeviceType.KASA_HUB.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public static void A(Context context, TextView textView, Integer num, Integer num2, boolean z11) {
        String str;
        if (!z11) {
            textView.setCompoundDrawablesWithIntrinsicBounds(num != null ? num.intValue() >= 3 ? ContextCompat.getDrawable(context, R.drawable.ic_wi_fi_great) : num.intValue() == 2 ? ContextCompat.getDrawable(context, R.drawable.ic_wi_fi_good) : ContextCompat.getDrawable(context, R.drawable.ic_wi_fi_fair) : ContextCompat.getDrawable(context, R.drawable.ic_wi_fi_fair), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setText("");
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        if (num2 != null) {
            str = num2 + "dBm";
        } else {
            str = "--";
        }
        textView.setText(str);
    }

    public static String B(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(32);
        return iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
    }

    public static void a(DrawableEditText drawableEditText, int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        drawableEditText.f(new a(i11, drawableEditText));
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("-") || str.length() != 12) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 12; i11++) {
            sb2.append(str.charAt(i11));
            if (i11 % 2 == 1 && i11 <= 9) {
                sb2.append("-");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(com.tplink.iot.view.quicksetup.base.EnumCountry r1, java.lang.String r2, java.lang.String r3) {
        /*
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.fromType(r3)
            com.tplink.libutility.enumerate.EnumDeviceType r3 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_CAMERA
            if (r3 != r1) goto L11
            com.tplink.libtapocameranetwork.bean.DeviceModel r1 = com.tplink.libtapocameranetwork.bean.DeviceModel.fromValue(r2)
            int r1 = vv.c.b(r1)
            return r1
        L11:
            r1 = -1
            if (r2 == 0) goto L30
            java.lang.String r3 = "("
            int r3 = r2.indexOf(r3)
            if (r3 == r1) goto L21
            r0 = 0
            java.lang.String r2 = r2.substring(r0, r3)
        L21:
            com.tplink.libbaseui.kasa.KasaDeviceOnboardingType r2 = com.tplink.iot.Utils.iot.KasaDeviceMapUtils.a(r2)
            if (r2 == 0) goto L30
            java.lang.String r2 = r2.getValue()
            int r2 = com.tplink.iot.Utils.iot.w.i(r2)
            goto L31
        L30:
            r2 = r1
        L31:
            if (r2 == r1) goto L34
            return r2
        L34:
            r1 = 2131232251(0x7f0805fb, float:1.8080606E38)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.iot.q.c(com.tplink.iot.view.quicksetup.base.EnumCountry, java.lang.String, java.lang.String):int");
    }

    public static Drawable d(Context context, String str) {
        int iN;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 == null) {
            return null;
        }
        if (baseALIoTDeviceW0.isTapoBulb()) {
            iN = baseALIoTDeviceW0.isTapoLightStrip() ? jr.b.b(EnumLightStripAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon())) : com.tplink.iot.Utils.iot.a.e(EnumBulbAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()), baseALIoTDeviceW0.getDeviceModel());
        } else {
            if (baseALIoTDeviceW0.isTapoCamera() && (baseALIoTDeviceW0 instanceof ALCameraDevice)) {
                return m.k(context, (ALCameraDevice) baseALIoTDeviceW0);
            }
            if (baseALIoTDeviceW0.isTapoHub()) {
                iN = v.f(EnumHubAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()), baseALIoTDeviceW0.getDeviceModel());
            } else if (baseALIoTDeviceW0.isTapoRemodelKasaHub()) {
                iN = bs.a.a(EnumKasaHubAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()), true);
            } else if (baseALIoTDeviceW0.isTapoSensor()) {
                iN = a0.j(baseALIoTDeviceW0.getDeviceIcon(), baseALIoTDeviceW0.getDeviceModel(), baseALIoTDeviceW0.getSpecs());
            } else if (baseALIoTDeviceW0.isTapoSwitch() || baseALIoTDeviceW0.isTapoRemodelKasaSwitch()) {
                iN = pr.a.d(EnumSwitchAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()), baseALIoTDeviceW0.getDeviceModel());
            } else if (baseALIoTDeviceW0.isTapoEnergy()) {
                iN = tr.a.i(EnumSubGCommonAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()));
            } else if (baseALIoTDeviceW0.isTapoRemodelKasaEnergy()) {
                iN = es.g.a(EnumKasaTRVAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()), baseALIoTDeviceW0.getDeviceModel(), true);
            } else {
                if (baseALIoTDeviceW0.isKasa()) {
                    return m(context, baseALIoTDeviceW0);
                }
                iN = y.n(EnumIoTAvatarType.fromString(baseALIoTDeviceW0.getDeviceIcon()), baseALIoTDeviceW0.getDeviceModel(), baseALIoTDeviceW0.getSpecs());
            }
        }
        return ContextCompat.getDrawable(context, iN);
    }

    public static String e(Context context, @Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice == null ? "" : baseALIoTDevice.isTapoProtocolPlug() ? y.l(baseALIoTDevice) : (baseALIoTDevice.isTapoCamera() && !baseALIoTDevice.isFirmwareSupportIoTCloud() && (baseALIoTDevice instanceof ALCameraDevice)) ? m.l(context, (ALCameraDevice) baseALIoTDevice) : baseALIoTDevice.isKasa() ? com.tplink.libbaseui.base.utils.f.a(context, baseALIoTDevice) : o(baseALIoTDevice);
    }

    @NonNull
    public static String f(Context context, @Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice == null ? h(context, null, null, null) : h(context, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel());
    }

    @NonNull
    public static String g(Context context, String str, String str2) {
        return h(context, str, str2, null);
    }

    @NonNull
    public static String h(Context context, @Nullable String str, String str2, @Nullable String str3) {
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (context == null) {
            return "";
        }
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        switch (b.f23515a[enumDeviceTypeFromType.ordinal()]) {
            case 1:
                return jr.b.i(str3) ? context.getString(R.string.smart_light_strip) : context.getString(R.string.smart_bulb);
            case 2:
                return yc0.c.k(enumDeviceTypeFromType, str3) ? context.getString(R.string.smart_doorbell) : context.getString(R.string.smart_camera);
            case 3:
                return context.getString(R.string.smart_doorbell);
            case 4:
            case 5:
                return context.getString(R.string.smart_hub);
            case 6:
                return a0.c(str3);
            case 7:
            case 8:
                return context.getString(R.string.smart_switch);
            case 9:
            case 10:
                return context.getString(R.string.plug);
            case 11:
            case 12:
                return context.getString(R.string.smart_thermostat);
            case 13:
                return context.getString(R.string.robot_vacuum);
            case 14:
                return "kasa plug_";
            case 15:
                return "kasa bulb_";
            case 16:
                return "kasa cam_";
            case 17:
                return "kasa hub_";
            default:
                return context.getString(R.string.device);
        }
    }

    @DrawableRes
    public static int i(@Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice == null ? R.drawable.iot_physical_p100_us : s.a(baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs());
    }

    public static EnumDeviceType j(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return EnumDeviceType.UNKNOWN;
        }
        String strH = r.h(str);
        return com.tplink.iot.view.quicksetup.base.d.g().contains(strH) ? EnumDeviceType.TAPO_PLUG : com.tplink.iot.view.quicksetup.base.d.l().contains(strH) ? EnumDeviceType.TAPO_REMODEL_KASA_PLUG : (com.tplink.iot.view.quicksetup.base.d.a().contains(strH) || com.tplink.iot.view.quicksetup.base.d.f().contains(strH)) ? EnumDeviceType.TAPO_BULB : com.tplink.iot.view.quicksetup.base.d.d().contains(strH) ? EnumDeviceType.TAPO_HUB : com.tplink.iot.view.quicksetup.base.d.j().contains(strH) ? a0.t(strH) ? EnumDeviceType.TAPO_SENSOR : EnumDeviceType.TAPO_SWITCH : com.tplink.iot.view.quicksetup.base.d.m().contains(strH) ? EnumDeviceType.TAPO_REMODEL_KASA_SWITCH : com.tplink.iot.view.quicksetup.base.d.i().contains(strH) ? EnumDeviceType.TAPO_SENSOR : com.tplink.iot.view.quicksetup.base.d.b().contains(strH) ? EnumDeviceType.TAPO_CAMERA : com.tplink.iot.view.quicksetup.base.d.c().contains(strH) ? EnumDeviceType.TAPO_DOORBELL : com.tplink.iot.view.quicksetup.base.d.h().contains(strH) ? EnumDeviceType.ROBOVAC : com.tplink.iot.view.quicksetup.base.d.o().contains(strH) ? EnumDeviceType.TAPO_ENERGY : com.tplink.iot.view.quicksetup.base.d.k().contains(strH) ? EnumDeviceType.TAPO_REMODEL_KASA_HUB : com.tplink.iot.view.quicksetup.base.d.n().contains(strH) ? EnumDeviceType.TAPO_REMODEL_KASA_ENERGY : EnumDeviceType.UNKNOWN;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int k(@androidx.annotation.Nullable com.tplink.iot.view.quicksetup.base.EnumCountry r3, java.lang.String r4, java.lang.String r5, com.tplink.hellotp.features.device.region.KasaUserFormFactors r6) {
        /*
            com.tplink.libutility.enumerate.EnumDeviceType r0 = com.tplink.libutility.enumerate.EnumDeviceType.fromType(r5)
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_BULB
            if (r1 != r0) goto L18
            boolean r3 = jr.b.i(r4)
            if (r3 == 0) goto L13
            int r3 = jr.b.a(r4)
            return r3
        L13:
            int r3 = com.tplink.iot.Utils.iot.a.c(r4)
            return r3
        L18:
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_CAMERA
            if (r1 == r0) goto Lac
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_DOORBELL
            if (r1 != r0) goto L22
            goto Lac
        L22:
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_HUB
            if (r1 != r0) goto L34
            boolean r3 = yc0.c.f(r0, r4)
            if (r3 == 0) goto L30
            r3 = 2131689931(0x7f0f01cb, float:1.9008891E38)
            return r3
        L30:
            r3 = 2131689930(0x7f0f01ca, float:1.900889E38)
            return r3
        L34:
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_SENSOR
            if (r1 == r0) goto La3
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_ENERGY
            if (r1 != r0) goto L3d
            goto La3
        L3d:
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.TAPO_SWITCH
            if (r1 != r0) goto L55
            boolean r5 = com.tplink.iot.devices.wifiswitch.utils.a.l(r4)
            if (r5 == 0) goto L4c
            int r3 = com.tplink.iot.devices.wifiswitch.utils.a.e(r4)
            return r3
        L4c:
            com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel r4 = com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel.fromValue(r4)
            int r3 = sx.f.g(r4, r3)
            return r3
        L55:
            boolean r1 = com.tplink.iot.Utils.iot.z.n(r4)
            if (r1 == 0) goto L60
            int r3 = com.tplink.iot.Utils.iot.z.j(r4)
            return r3
        L60:
            com.tplink.libutility.enumerate.EnumDeviceType r1 = com.tplink.libutility.enumerate.EnumDeviceType.ROBOVAC
            if (r1 != r0) goto L69
            int r3 = com.tplink.iot.robot.utils.RobotUtils.g(r4)
            return r3
        L69:
            r0 = -1
            if (r4 == 0) goto L9a
            java.lang.String r1 = "("
            int r1 = r4.indexOf(r1)
            if (r1 == r0) goto L7a
            r2 = 0
            java.lang.String r1 = r4.substring(r2, r1)
            goto L7b
        L7a:
            r1 = r4
        L7b:
            com.tplink.libbaseui.kasa.KasaDeviceOnboardingType r5 = com.tplink.iot.Utils.iot.KasaDeviceMapUtils.b(r5, r1)
            if (r5 == 0) goto L9a
            boolean r1 = com.tplink.libbaseui.base.core.m.i()
            r2 = 1
            if (r1 == 0) goto L91
            java.lang.String r5 = r5.getValue()
            int r5 = com.tplink.iot.Utils.iot.w.m(r5, r2, r6)
            goto L9b
        L91:
            java.lang.String r5 = r5.getValue()
            int r5 = com.tplink.iot.Utils.iot.w.j(r5, r2, r6)
            goto L9b
        L9a:
            r5 = r0
        L9b:
            if (r5 == r0) goto L9e
            return r5
        L9e:
            int r3 = com.tplink.iot.Utils.iot.y.b(r3, r4)
            return r3
        La3:
            com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel r4 = com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel.fromValue(r4)
            int r3 = sx.f.g(r4, r3)
            return r3
        Lac:
            com.tplink.libtapocameranetwork.bean.DeviceModel r3 = com.tplink.libtapocameranetwork.bean.DeviceModel.fromValue(r4)
            int r3 = vv.c.j(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.iot.q.k(com.tplink.iot.view.quicksetup.base.EnumCountry, java.lang.String, java.lang.String, com.tplink.hellotp.features.device.region.KasaUserFormFactors):int");
    }

    public static int l(Context context, @Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice == null ? com.tplink.libbaseui.base.core.m.i() ? R.drawable.icon_kp400_on : R.mipmap.iot_plug_36 : baseALIoTDevice.isTapoPowerStrip() ? z.c(baseALIoTDevice) : baseALIoTDevice.isTapoBulb() ? baseALIoTDevice.isTapoLightStrip() ? jr.b.b(EnumLightStripAvatarType.fromString(baseALIoTDevice.getDeviceIcon())) : com.tplink.iot.Utils.iot.a.e(EnumBulbAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()) : baseALIoTDevice.isTapoHub() ? v.f(EnumHubAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()) : baseALIoTDevice.isTapoRemodelKasaHub() ? bs.a.a(EnumKasaHubAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), true) : baseALIoTDevice.isTapoSensor() ? a0.j(baseALIoTDevice.getDeviceIcon(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs()) : baseALIoTDevice.isTapoSwitch() ? pr.a.d(EnumSwitchAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()) : baseALIoTDevice.isTapoRemodelKasaSwitch() ? pr.a.d(EnumSwitchAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()) : baseALIoTDevice.isTapoEnergy() ? tr.a.i(EnumSubGCommonAvatarType.fromString(baseALIoTDevice.getDeviceIcon())) : baseALIoTDevice.isTapoRemodelKasaEnergy() ? es.g.a(EnumKasaTRVAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel(), true) : baseALIoTDevice.isRobot() ? RobotUtils.k(baseALIoTDevice.getDeviceModel()) : y.n(EnumIoTAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs());
    }

    public static Drawable m(Context context, @NonNull BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            return ContextCompat.getDrawable(context, R.drawable.icon_kp400_on);
        }
        if (x7.i.u() == null) {
            return ContextCompat.getDrawable(context, R.drawable.icon_kp400_on);
        }
        StateListDrawable stateListDrawableA = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context).a(((ALKasaDevice) baseALIoTDevice).getDeviceContext());
        return stateListDrawableA != null ? stateListDrawableA.getCurrent() : ContextCompat.getDrawable(context, R.drawable.icon_kp400_on);
    }

    public static int n(@Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice == null ? R.mipmap.iot_plug_36 : com.tplink.iot.view.quicksetup.base.c.L1(baseALIoTDevice.getDeviceModel()) ? R.mipmap.iot_plug_p300_36 : com.tplink.iot.view.quicksetup.base.c.N1(baseALIoTDevice.getDeviceModel()) ? baseALIoTDevice.getDeviceModel().contains(DeviceRegistry.SmartPlug.EP40M) ? R.drawable.icon_ep40m : R.mipmap.iot_plug_p400m_36 : R.mipmap.iot_plug_36;
    }

    public static String o(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null && !baseALIoTDevice.isUserRoleTypeDevice()) {
            String familyId = baseALIoTDevice.getFamilyId();
            String roomId = baseALIoTDevice.getRoomId();
            if (!TextUtils.isEmpty(familyId) && !TextUtils.isEmpty(roomId)) {
                String strP0 = ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).p0(familyId, roomId);
                return TextUtils.isEmpty(strP0) ? "" : strP0;
            }
        }
        return "";
    }

    public static String p(Context context, int i11) {
        switch (i11) {
            case 1:
                return context.getString(R.string.week_sun);
            case 2:
                return context.getString(R.string.week_mon);
            case 3:
                return context.getString(R.string.week_tue);
            case 4:
                return context.getString(R.string.week_wed);
            case 5:
                return context.getString(R.string.week_thu);
            case 6:
                return context.getString(R.string.week_fri);
            case 7:
                return context.getString(R.string.week_sat);
            default:
                return "";
        }
    }

    public static void q(DrawableEditText drawableEditText, String str) {
        r(drawableEditText, str, 64);
    }

    public static void r(DrawableEditText drawableEditText, String str, int i11) {
        if (TextUtils.isEmpty(str) || i11 <= 0) {
            drawableEditText.setText("");
            drawableEditText.setSelection(0);
            return;
        }
        if (str.getBytes().length <= i11) {
            drawableEditText.setText(str);
            drawableEditText.setSelection(str.length());
            return;
        }
        int length = str.length();
        int i12 = 1;
        while (i12 < length && str.substring(0, i12).getBytes().length <= i11) {
            i12++;
        }
        if (i12 <= 1) {
            drawableEditText.setText("");
            drawableEditText.setSelection(0);
        } else {
            String strSubstring = str.substring(0, i12 - 1);
            drawableEditText.setText(strSubstring);
            drawableEditText.setSelection(strSubstring.length());
        }
    }

    public static void s(Context context, @Nullable BaseALIoTDevice baseALIoTDevice, @Nullable ImageView imageView) {
        if (imageView == null) {
            return;
        }
        if (baseALIoTDevice != null && baseALIoTDevice.isKasa()) {
            imageView.setImageDrawable(m(context, baseALIoTDevice));
            return;
        }
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoCamera() && (baseALIoTDevice instanceof ALCameraDevice)) {
            m.Y(context, (ALCameraDevice) baseALIoTDevice, imageView);
        } else if (baseALIoTDevice == null || !baseALIoTDevice.isTapoPowerStripParentDevice()) {
            imageView.setImageResource(l(context, baseALIoTDevice));
        } else {
            imageView.setImageResource(n(baseALIoTDevice));
        }
    }

    public static void t(Context context, @Nullable BaseALIoTDevice baseALIoTDevice, @Nullable ImageView imageView) {
        if (imageView == null) {
            return;
        }
        if (baseALIoTDevice == null) {
            if (com.tplink.libbaseui.base.core.m.i()) {
                imageView.setImageResource(R.drawable.icon_kp400_on);
                return;
            } else {
                imageView.setImageResource(R.mipmap.iot_plug_48);
                return;
            }
        }
        if (baseALIoTDevice.isTapoPowerStrip()) {
            imageView.setImageResource(z.e(baseALIoTDevice));
            return;
        }
        if (baseALIoTDevice.isTapoBulb()) {
            if (baseALIoTDevice.isTapoLightStrip()) {
                imageView.setImageResource(jr.b.c(EnumLightStripAvatarType.fromString(baseALIoTDevice.getDeviceIcon())));
                return;
            } else {
                imageView.setImageResource(com.tplink.iot.Utils.iot.a.f(EnumBulbAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()));
                return;
            }
        }
        if (baseALIoTDevice.isTapoCamera() && (baseALIoTDevice instanceof ALCameraDevice)) {
            m.Z(context, (ALCameraDevice) baseALIoTDevice, imageView);
            return;
        }
        if (baseALIoTDevice.isTapoHub()) {
            imageView.setImageResource(v.g(EnumHubAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()));
            return;
        }
        if (baseALIoTDevice.isTapoRemodelKasaHub()) {
            imageView.setImageResource(bs.a.a(EnumKasaHubAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), true));
            return;
        }
        if (baseALIoTDevice.isTapoSensor()) {
            imageView.setImageResource(a0.k(baseALIoTDevice.getDeviceIcon(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs()));
            return;
        }
        if (baseALIoTDevice.isTapoSwitch()) {
            imageView.setImageResource(pr.a.e(EnumSwitchAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()));
            return;
        }
        if (baseALIoTDevice.isTapoRemodelKasaSwitch()) {
            imageView.setImageResource(pr.a.e(EnumSwitchAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()));
            return;
        }
        if (baseALIoTDevice.isTapoEnergy()) {
            imageView.setImageResource(tr.a.j(EnumSubGCommonAvatarType.fromString(baseALIoTDevice.getDeviceIcon())));
            return;
        }
        if (baseALIoTDevice.isTapoRemodelKasaEnergy()) {
            imageView.setImageResource(es.g.a(EnumKasaTRVAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel(), true));
            return;
        }
        if (baseALIoTDevice.isRobot()) {
            imageView.setImageResource(RobotUtils.l(baseALIoTDevice.getDeviceModel()));
        } else if (baseALIoTDevice.isKasa()) {
            v(context, baseALIoTDevice, imageView);
        } else {
            imageView.setImageResource(y.o(EnumIoTAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs()));
        }
    }

    public static void u(Context context, @NonNull BaseALIoTDevice baseALIoTDevice, @NonNull ImageView imageView) {
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            imageView.setImageResource(R.mipmap.iot_bulb_36);
            return;
        }
        if (x7.i.u() == null) {
            imageView.setImageResource(R.drawable.icon_kp400_on);
            return;
        }
        StateListDrawable stateListDrawableA = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context).a(((ALKasaDevice) baseALIoTDevice).getDeviceContext());
        if (stateListDrawableA != null) {
            imageView.setImageDrawable(stateListDrawableA);
        } else {
            imageView.setImageResource(R.drawable.icon_kp400_on);
        }
    }

    private static void v(Context context, @NonNull BaseALIoTDevice baseALIoTDevice, @NonNull ImageView imageView) {
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            imageView.setImageResource(R.mipmap.iot_bulb_48);
            return;
        }
        StateListDrawable stateListDrawableA = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context).a(((ALKasaDevice) baseALIoTDevice).getDeviceContext());
        if (stateListDrawableA != null) {
            imageView.setImageDrawable(stateListDrawableA);
        } else {
            imageView.setImageResource(R.drawable.icon_kp400_on);
        }
    }

    public static void w(Context context, TextView textView, Integer num, Integer num2, boolean z11) {
        String str;
        if (!z11) {
            textView.setCompoundDrawablesWithIntrinsicBounds(num != null ? num.intValue() >= 3 ? ContextCompat.getDrawable(context, 2131233936) : num.intValue() == 2 ? ContextCompat.getDrawable(context, 2131233935) : num.intValue() == 1 ? ContextCompat.getDrawable(context, 2131233934) : ContextCompat.getDrawable(context, 2131233937) : ContextCompat.getDrawable(context, 2131233937), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setText("");
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        if (num2 != null) {
            str = num2 + "dBm";
        } else {
            str = "--";
        }
        textView.setText(str);
    }

    public static void x(TextView textView, Integer num, Integer num2, boolean z11) {
        String str;
        if (z11) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            if (num2 != null) {
                str = num2 + "dBm";
            } else {
                str = "--";
            }
            textView.setText(str);
            return;
        }
        if (num == null) {
            textView.setText(R.string.signal_weak);
            return;
        }
        if (num.intValue() >= 3) {
            textView.setText(R.string.signal_strong);
        } else if (num.intValue() == 2) {
            textView.setText(R.string.setting_load_level_middle);
        } else {
            textView.setText(R.string.signal_weak);
        }
    }

    public static void y(Context context, @Nullable BaseALIoTDevice baseALIoTDevice, @Nullable ImageView imageView) {
        if (imageView == null) {
            return;
        }
        if (baseALIoTDevice != null && baseALIoTDevice.isKasa()) {
            u(context, baseALIoTDevice, imageView);
            return;
        }
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoCamera() && (baseALIoTDevice instanceof ALCameraDevice)) {
            m.Y(context, (ALCameraDevice) baseALIoTDevice, imageView);
        } else if (baseALIoTDevice == null || !baseALIoTDevice.isTapoPowerStripParentDevice()) {
            imageView.setImageResource(l(context, baseALIoTDevice));
        } else {
            imageView.setImageResource(n(baseALIoTDevice));
        }
    }

    public static void z(Context context, TextView textView, Integer num, Integer num2, boolean z11) {
        String str;
        if (!z11) {
            textView.setCompoundDrawablesWithIntrinsicBounds(num != null ? num.intValue() >= 3 ? ContextCompat.getDrawable(context, R.mipmap.ic_wifi_3) : num.intValue() == 2 ? ContextCompat.getDrawable(context, R.mipmap.ic_wifi_2) : ContextCompat.getDrawable(context, R.mipmap.ic_wifi_1) : ContextCompat.getDrawable(context, R.mipmap.ic_wifi_1), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setText("");
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        if (num2 != null) {
            str = num2 + "dBm";
        } else {
            str = "--";
        }
        textView.setText(str);
    }

    /* JADX INFO: compiled from: DeviceCommonUtils.java */
    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DrawableEditText f23514b;

        a(int i11, DrawableEditText drawableEditText) {
            this.f23513a = i11;
            this.f23514b = drawableEditText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > this.f23513a) {
                editable.delete(editable.length() - 1, editable.length());
                this.f23514b.setText(editable);
                this.f23514b.setSelection(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
