package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.content.res.Resources;
import com.google.android.exoplayer2.PlaybackException;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DimmerSettingsHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Integer, Integer> f17189a = new HashMap<Integer, Integer>() { // from class: com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper.1
        {
            put(0, Integer.valueOf(p.dimmer_settings_fade_on_off_instant));
            put(1000, Integer.valueOf(p.dimmer_settings_fade_on_off_fast));
            put(Integer.valueOf(PlaybackException.ERROR_CODE_IO_UNSPECIFIED), Integer.valueOf(p.dimmer_settings_fade_on_off_medium));
            put(3000, Integer.valueOf(p.dimmer_settings_fade_on_off_slow));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, Integer> f17190b = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper.2
        {
            put(LightMode.INSTANT_ON_OFF.getValue(), Integer.valueOf(p.dimmer_settings_instant_on_off));
            put(LightMode.GENTLE_ON_OFF.getValue(), Integer.valueOf(p.device_settings_gentle_off));
            put(LightMode.NONE.getValue(), Integer.valueOf(p.text_none));
            put(LightMode.CUSTOMIZE_PRESET.getValue(), Integer.valueOf(p.text_preset));
        }
    };

    public static int a(Integer num) {
        if (num.intValue() >= 0 && num.intValue() <= 0) {
            return 0;
        }
        if (num.intValue() <= 0 || num.intValue() > 1000) {
            return (num.intValue() <= 1000 || num.intValue() > 2000) ? (num.intValue() <= 2000 || num.intValue() > 3000) ? 1000 : 3000 : PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
        }
        return 1000;
    }

    public static String b(Resources resources, LightMode lightMode) {
        Integer num;
        String string = resources.getString(p.text_none);
        return (lightMode == null || (num = f17190b.get(lightMode.getValue())) == null) ? string : resources.getString(num.intValue());
    }

    public static String c(Resources resources, LightState lightState) {
        Integer num;
        String string = resources.getString(p.text_none);
        return (lightState == null || lightState.getMode() == null || (num = f17190b.get(lightState.getMode().getValue())) == null) ? string : resources.getString(num.intValue());
    }

    public static String d(Resources resources, Integer num) {
        if (num == null) {
            return "";
        }
        int iValueOf = (num.intValue() < 0 || num.intValue() > 0) ? (num.intValue() <= 0 || num.intValue() > 1000) ? (num.intValue() <= 1000 || num.intValue() > 2000) ? (num.intValue() <= 2000 || num.intValue() > 3000) ? 0 : 3000 : Integer.valueOf(PlaybackException.ERROR_CODE_IO_UNSPECIFIED) : 1000 : 0;
        String string = resources.getString(p.dimmer_settings_fade_on_off_instant);
        Integer num2 = f17189a.get(iValueOf);
        return num2 != null ? resources.getString(num2.intValue()) : string;
    }

    public static String e(Resources resources, Integer num) {
        if (num == null) {
            return "";
        }
        long jConvert = TimeUnit.SECONDS.convert(num.intValue(), TimeUnit.MILLISECONDS);
        long j11 = jConvert / 60;
        long j12 = jConvert % 60;
        return (j11 <= 0 || j12 <= 0) ? (j11 <= 0 || j12 != 0) ? resources.getString(p.dimmer_settings_sec, String.valueOf(j12)) : resources.getString(p.dimmer_settings_min, String.valueOf(j11)) : resources.getString(p.dimmer_settings_min_sec, String.valueOf(j11), String.valueOf(j12));
    }
}
