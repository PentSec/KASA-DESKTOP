package vm;

import android.text.TextUtils;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.devices.common.TimeZone;

/* JADX INFO: compiled from: LocationUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static String a(String str) {
        return str.equals("90") ? "89.999" : str.equals("-90") ? "-89.999" : str;
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (!TextUtils.isEmpty(str2) && str.equals(TimeZone.resolveStandardIdFromTimeZone(TimeZone.resolveFromStandardId(str2)))) ? str2 : str;
    }

    public static boolean c(Location location) {
        if (location == null || location.getLatitude() == null || location.getLongitude() == null) {
            return false;
        }
        return !(location.getLongitude().doubleValue() == 0.0d && location.getLatitude().doubleValue() == 0.0d) && location.getLongitude().doubleValue() <= 180.0d && location.getLongitude().doubleValue() >= -180.0d && location.getLatitude().doubleValue() <= 90.0d && location.getLatitude().doubleValue() >= -90.0d;
    }

    public static boolean d(Location location) {
        return (location == null || TextUtils.isEmpty(location.getTimezoneId())) ? false : true;
    }

    public static String e(String str) {
        return str.equals("89.999") ? "90" : str.equals("-89.999") ? "-90" : str;
    }
}
