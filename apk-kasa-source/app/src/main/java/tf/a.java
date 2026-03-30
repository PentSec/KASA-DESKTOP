package tf;

import android.content.res.Resources;
import androidx.exifinterface.media.ExifInterface;
import u7.p;

/* JADX INFO: compiled from: PresetLayoverDuration.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static String a(Resources resources, int i11) {
        return i11 != 60 ? i11 != 120 ? i11 != 300 ? i11 != 600 ? resources.getString(p.dimmer_settings_min, "1") : resources.getString(p.dimmer_settings_min, "10") : resources.getString(p.dimmer_settings_min, "5") : resources.getString(p.dimmer_settings_min, ExifInterface.GPS_MEASUREMENT_2D) : resources.getString(p.dimmer_settings_min, "1");
    }
}
