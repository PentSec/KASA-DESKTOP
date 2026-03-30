package com.tplink.hellotp.features.devicesettings.camera.sirensettings;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class AlertSoundVolume {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, AlertSoundVolume> f16719d = new HashMap<com.tplink.hellotp.features.device.a, AlertSoundVolume>() { // from class: com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume.1
        {
            int i11 = 80;
            int i12 = 70;
            int i13 = 60;
            put(new com.tplink.hellotp.features.device.a(DeviceType.IP_CAMERA.getValue(), null), new AlertSoundVolume(i11, i12, i13));
            put(new com.tplink.hellotp.features.device.a(DeviceType.HUB.getValue(), null), new AlertSoundVolume(100, 95, 90));
            put(new com.tplink.hellotp.features.device.a(DeviceType.UNKNOWN.getValue(), null), new AlertSoundVolume(i11, i12, i13));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, AlertSoundVolume> f16720e = new HashMap<com.tplink.hellotp.features.device.a, AlertSoundVolume>() { // from class: com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume.2
        {
            int i11 = 80;
            int i12 = 70;
            put(new com.tplink.hellotp.features.device.a(DeviceType.HUB.getValue(), null), new AlertSoundVolume(90, i11, i12));
            put(new com.tplink.hellotp.features.device.a(DeviceType.UNKNOWN.getValue(), null), new AlertSoundVolume(i11, i12, 60));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<String> f16721f = new HashSet<String>() { // from class: com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume.3
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16724c;

    public enum Setting {
        HIGH("high"),
        MEDIUM("medium"),
        LOW("low");

        private final String value;

        Setting(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    public enum Source {
        SIREN,
        AUDIO_FILE
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16725a;

        static {
            int[] iArr = new int[Setting.values().length];
            f16725a = iArr;
            try {
                iArr[Setting.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16725a[Setting.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16725a[Setting.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String a(String str) {
        if (!TextUtils.isEmpty(str) && f16721f.contains(str)) {
            return str;
        }
        return null;
    }

    private static com.tplink.hellotp.features.device.a b(DeviceContext deviceContext) {
        return new com.tplink.hellotp.features.device.a(DeviceType.getDeviceTypeFrom(deviceContext).getValue(), deviceContext != null ? !TextUtils.isEmpty(deviceContext.getModel()) ? a(deviceContext.getModel()) : a(deviceContext.getDeviceModel()) : null);
    }

    @NonNull
    private static AlertSoundVolume f(DeviceContext deviceContext, Source source) {
        com.tplink.hellotp.features.device.a aVarB = b(deviceContext);
        if (Source.AUDIO_FILE == source) {
            AlertSoundVolume alertSoundVolume = f16720e.get(aVarB);
            if (alertSoundVolume != null) {
                return alertSoundVolume;
            }
        } else {
            AlertSoundVolume alertSoundVolume2 = f16719d.get(aVarB);
            if (alertSoundVolume2 != null) {
                return alertSoundVolume2;
            }
        }
        return new AlertSoundVolume(80, 70, 60);
    }

    @NonNull
    public static Setting g(DeviceContext deviceContext, int i11) {
        return h(deviceContext, Source.SIREN, i11);
    }

    @NonNull
    public static Setting h(DeviceContext deviceContext, Source source, int i11) {
        AlertSoundVolume alertSoundVolumeF = f(deviceContext, source);
        return i11 > alertSoundVolumeF.e() ? Setting.HIGH : (i11 > alertSoundVolumeF.e() || i11 <= alertSoundVolumeF.d()) ? i11 <= alertSoundVolumeF.d() ? Setting.LOW : Setting.HIGH : Setting.MEDIUM;
    }

    @NonNull
    public static int i(DeviceContext deviceContext, @Nullable Setting setting) {
        return j(deviceContext, Source.SIREN, setting);
    }

    @NonNull
    public static int j(DeviceContext deviceContext, @Nullable Source source, @Nullable Setting setting) {
        if (source == null) {
            source = Source.SIREN;
        }
        AlertSoundVolume alertSoundVolumeF = f(deviceContext, source);
        if (setting == null) {
            setting = Setting.HIGH;
        }
        int i11 = a.f16725a[setting.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? alertSoundVolumeF.c() : alertSoundVolumeF.c() : alertSoundVolumeF.e() : alertSoundVolumeF.d();
    }

    public int c() {
        return this.f16722a;
    }

    public int d() {
        return this.f16724c;
    }

    public int e() {
        return this.f16723b;
    }

    private AlertSoundVolume(int i11, int i12, int i13) {
        this.f16722a = i11;
        this.f16723b = i12;
        this.f16724c = i13;
    }
}
