package com.tplink.iot.Utils.iot;

import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PowerStripUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f23542a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f23543b = -1;

    public static boolean a(@Nullable BaseALIoTDevice baseALIoTDevice, EnumOverheatStatus enumOverheatStatus) {
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice)) {
            return false;
        }
        return TextUtils.equals(((IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice()).getOverheatStatus(), enumOverheatStatus.getValue());
    }

    public static List<String> b(String str) {
        String strH = ac0.a.h(str);
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(strH);
        if (baseALIoTDeviceS1 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String originalDeviceId = baseALIoTDeviceS1.getOriginalDeviceId();
        for (BaseALIoTDevice baseALIoTDevice : tPIoTClientManager.v1()) {
            if (TextUtils.equals(originalDeviceId, baseALIoTDevice.getOriginalDeviceId())) {
                arrayList.add(baseALIoTDevice.getDeviceId());
            }
        }
        return arrayList;
    }

    @DrawableRes
    public static int c(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return 0;
        }
        return d(baseALIoTDevice.getDeviceIcon(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs(), baseALIoTDevice.isBulb());
    }

    @DrawableRes
    public static int d(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11) {
        return z11 ? a.e(EnumBulbAvatarType.fromString(str), str2) : y.n(EnumIoTAvatarType.fromString(str), str2, str3);
    }

    @DrawableRes
    public static int e(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return 0;
        }
        return f(baseALIoTDevice.getDeviceIcon(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs(), baseALIoTDevice.isBulb(), baseALIoTDevice.isTapoProtocolSwitch());
    }

    @DrawableRes
    public static int f(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11, boolean z12) {
        return z12 ? pr.a.e(EnumSwitchAvatarType.fromString(str), str2) : z11 ? a.f(EnumBulbAvatarType.fromString(str), str2) : y.o(EnumIoTAvatarType.fromString(str), str2, str3);
    }

    public static String g(String str, int i11) {
        boolean zEquals = TextUtils.equals(str, EnumDeviceType.TAPO_BULB.getDeviceType());
        boolean z11 = TextUtils.equals(str, EnumDeviceType.TAPO_SWITCH.getDeviceType()) || TextUtils.equals(str, EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType());
        Formatter formatter = new Formatter().format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i11));
        String string = formatter.toString();
        formatter.close();
        if (zEquals) {
            return AppContext.f64084c.getString(R.string.iot_bulb) + SSLClient.WHITE_SPACE + string;
        }
        if (z11) {
            return AppContext.f64084c.getString(R.string.iot_switch_x, Integer.valueOf(i11));
        }
        return AppContext.f64084c.getString(R.string.iot_plug) + SSLClient.WHITE_SPACE + string;
    }

    public static List<String> h(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return new ArrayList();
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        ArrayList arrayList = new ArrayList();
        List<BaseALIoTDevice> listV1 = tPIoTClientManager.v1();
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        for (BaseALIoTDevice baseALIoTDevice2 : listV1) {
            if (TextUtils.equals(deviceIdMD5, baseALIoTDevice2.getOriginalDeviceIdMD5())) {
                arrayList.add(baseALIoTDevice2.getDeviceIdMD5());
            }
        }
        return arrayList;
    }

    public static int i(@Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice == null ? f23543b : baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice ? ((IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice()).getPosition().intValue() : f23543b;
    }

    public static int j(String str) {
        return (TextUtils.isEmpty(str) || str.startsWith("P300")) ? R.mipmap.ic_fw_p300 : str.startsWith("P400M") ? R.mipmap.ic_fw_p400 : str.startsWith(DeviceRegistry.SmartPlug.EP40M) ? R.drawable.ic_kasa_ep40m : str.startsWith("P306") ? R.mipmap.ic_fw_p306 : R.mipmap.ic_fw_p300;
    }

    public static boolean k(@Nullable BaseALIoTDevice baseALIoTDevice, int i11) {
        return baseALIoTDevice != null && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice) && ((IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice()).getPosition().intValue() == i11;
    }

    public static boolean l(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return n(baseALIoTDevice.getDeviceModel());
    }

    public static boolean m(String str) {
        return l(TPIoTClientManager.W0(ac0.a.h(str)));
    }

    public static boolean n(@Nullable String str) {
        return yc0.c.w(str);
    }

    public static void o(String str) {
        List<String> listB = b(str);
        if (listB == null || listB.isEmpty()) {
            return;
        }
        Iterator<String> it = listB.iterator();
        while (it.hasNext()) {
            ((PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ac0.a.h(it.next()), PowerStripRepository.class)).O1();
        }
    }
}
