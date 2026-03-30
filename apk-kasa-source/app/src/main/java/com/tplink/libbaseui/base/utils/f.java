package com.tplink.libbaseui.base.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;

/* JADX INFO: compiled from: DeviceCommonUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {
    public static String a(Context context, BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || baseALIoTDevice.isUserRoleTypeDevice() || !baseALIoTDevice.isKasa()) {
            return "";
        }
        String strC = c(baseALIoTDevice);
        return TextUtils.isEmpty(strC) ? context.getString(rz.i.onBoarding_set_location_home) : strC;
    }

    @SuppressLint({"DefaultLocale"})
    public static String b(int i11) {
        float f11 = i11 / 1000.0f;
        return f11 < 0.1f ? String.format("%s%.1f", SimpleComparison.LESS_THAN_OPERATION, Double.valueOf(0.1d)) : String.format("%.1f", Float.valueOf(f11));
    }

    private static String c(BaseALIoTDevice baseALIoTDevice) {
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

    @SuppressLint({"DefaultLocale"})
    public static String d(int i11) {
        return String.format("%.1f", Float.valueOf(i11 / 60.0f));
    }

    public static String e(Context context, int i11) {
        switch (i11) {
            case 1:
                return context.getString(rz.i.week_sun);
            case 2:
                return context.getString(rz.i.week_mon);
            case 3:
                return context.getString(rz.i.week_tue);
            case 4:
                return context.getString(rz.i.week_wed);
            case 5:
                return context.getString(rz.i.week_thu);
            case 6:
                return context.getString(rz.i.week_fri);
            case 7:
                return context.getString(rz.i.week_sat);
            default:
                return "";
        }
    }
}
