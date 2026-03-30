package com.tplink.hellotp.features.devicesettings.common.deviceinfo;

import android.text.TextUtils;
import com.tplink.common.i;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class FirmwareVersionStringParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, c> f16850a = new HashMap<String, c>() { // from class: com.tplink.hellotp.features.devicesettings.common.deviceinfo.FirmwareVersionStringParser.1
        {
            put(DeviceType.RANGE_EXTENDER.getValue(), new b());
            put(DeviceType.UNKNOWN.getValue(), new a());
        }
    };

    private static class a implements c {
        private a() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfo.FirmwareVersionStringParser.c
        public String parse(String str) {
            return i.f(str);
        }
    }

    private static class b implements c {
        private b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfo.FirmwareVersionStringParser.c
        public String parse(String str) {
            int iIndexOf;
            return (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf("Build") + (-1)) <= 0 || iIndexOf >= str.length()) ? str : str.substring(0, iIndexOf).trim();
        }
    }

    public interface c {
        String parse(String str);
    }

    public static c a(DeviceContext deviceContext) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        Map<String, c> map = f16850a;
        c cVar = map.get(deviceTypeFrom.getValue());
        return cVar == null ? map.get(DeviceType.UNKNOWN.getValue()) : cVar;
    }
}
