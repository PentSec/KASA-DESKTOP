package sb;

import android.content.Context;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;

/* JADX INFO: compiled from: ClassADeviceDetailTextResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: compiled from: ClassADeviceDetailTextResolver.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f88824a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f88824a = iArr;
            try {
                iArr[DeviceType.SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Nullable
    public static String a(Context context, DeviceContext deviceContext, int i11) {
        if (a.f88824a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] != 1) {
            return null;
        }
        return b(context, i11);
    }

    private static String b(Context context, int i11) {
        if (i11 == 0) {
            return context.getString(p.device_settings_plug1);
        }
        if (i11 == 1) {
            return context.getString(p.device_settings_plug2);
        }
        if (i11 == 2) {
            return context.getString(p.device_settings_plug3);
        }
        if (i11 == 3) {
            return context.getString(p.device_settings_plug4);
        }
        if (i11 == 4) {
            return context.getString(p.device_settings_plug5);
        }
        if (i11 != 5) {
            return null;
        }
        return context.getString(p.device_settings_plug6);
    }
}
