package com.tplinkra.camera.network;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TPStreamingUtils {
    public static int a(DataInputStream dataInputStream, byte[] bArr, int i11) throws IOException {
        if (dataInputStream == null || bArr == null || i11 < 0 || i11 > bArr.length) {
            return -2;
        }
        int i12 = 0;
        while (i12 < i11) {
            int i13 = dataInputStream.read(bArr, i12, i11 - i12);
            if (i13 < 0) {
                return -1;
            }
            i12 += i13;
        }
        return i12;
    }

    public static StreamType b(String str) {
        if (TextUtils.a(str)) {
            return null;
        }
        if ("video/x-h264".equals(str)) {
            return StreamType.VIDEO;
        }
        if ("audio/x-aac".equals(str)) {
            return StreamType.AUDIO;
        }
        if ("audio/g711a".equals(str)) {
            return StreamType.AUDIO;
        }
        if ("audio/g711u".equals(str)) {
            return StreamType.AUDIO;
        }
        return null;
    }

    public static boolean c(byte[] bArr) {
        return bArr != null && bArr.length > 0 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && 1 == bArr[3] && (bArr[4] & 31) == 7;
    }

    public static boolean d(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (DeviceFactory.isClassBChildDevice(deviceContext) && d(deviceContext.getParentDeviceContext())) {
            return true;
        }
        return Utils.O(deviceContext.isLocal(), false) && !TextUtils.a(deviceContext.getIPAddress());
    }

    public static Map<String, String> e(DataInputStream dataInputStream) throws IOException {
        if (dataInputStream == null) {
            return null;
        }
        HashMap map = new HashMap();
        while (true) {
            String line = dataInputStream.readLine();
            if (TextUtils.a(line) || line.trim().isEmpty()) {
                break;
            }
            String[] strArrSplit = line.split(SSLClient.COLON, 2);
            if (strArrSplit.length >= 2) {
                map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
            }
        }
        return map;
    }
}
