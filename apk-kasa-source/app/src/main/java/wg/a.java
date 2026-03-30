package wg;

import android.content.res.Resources;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.GentleOffTime;
import u7.p;

/* JADX INFO: compiled from: GentleOffListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements xn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f92081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GentleOffTime f92082b;

    /* JADX INFO: renamed from: wg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GentleOffListItemViewModel.java */
    static /* synthetic */ class C0785a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92083a;

        static {
            int[] iArr = new int[GentleOffTime.values().length];
            f92083a = iArr;
            try {
                iArr[GentleOffTime.THREE_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92083a[GentleOffTime.TEN_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92083a[GentleOffTime.THIRTY_SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92083a[GentleOffTime.ONE_MINUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92083a[GentleOffTime.FIVE_MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92083a[GentleOffTime.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public a(Resources resources, GentleOffTime gentleOffTime) {
        this.f92082b = gentleOffTime;
        this.f92081a = a(resources, gentleOffTime);
    }

    private String a(Resources resources, GentleOffTime gentleOffTime) {
        switch (C0785a.f92083a[gentleOffTime.ordinal()]) {
            case 1:
                return resources.getString(p.dimmer_settings_seconds, ExifInterface.GPS_MEASUREMENT_3D);
            case 2:
                return resources.getString(p.dimmer_settings_seconds, "10");
            case 3:
                return resources.getString(p.dimmer_settings_seconds, "30");
            case 4:
                return resources.getString(p.dimmer_settings_minute, "1");
            case 5:
                return resources.getString(p.dimmer_settings_minutes, "5");
            case 6:
                return resources.getString(p.bulb_custom);
            default:
                return "";
        }
    }

    @Override // xn.b
    public String getTitle() {
        return this.f92081a;
    }
}
