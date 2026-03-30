package com.tplink.hellotp.features.device.region;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceRegionResolver {
    private static final String TAG = "DeviceRegionResolver";

    @Nullable
    private static String getRegionCode(DeviceContext deviceContext) {
        String region = parseRegion(deviceContext);
        if (TextUtils.isEmpty(region)) {
            return null;
        }
        return region;
    }

    public static boolean isRegionMatch(DeviceContext deviceContext, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(getRegionCode(deviceContext));
    }

    @Nullable
    private static String parseRegion(DeviceContext deviceContext) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceModel())) {
            return null;
        }
        String deviceModel = deviceContext.getDeviceModel();
        if (deviceModel.matches(".*\\(.*\\)$")) {
            int iIndexOf = deviceModel.indexOf("(");
            int iIndexOf2 = deviceModel.indexOf(")");
            if (iIndexOf == -1 || iIndexOf2 == -1) {
                return null;
            }
            try {
                return deviceModel.substring(iIndexOf + 1, iIndexOf2);
            } catch (IndexOutOfBoundsException e11) {
                r.b(TAG, r.d(e11));
            }
        }
        return null;
    }
}
