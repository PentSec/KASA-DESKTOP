package cq;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: MapUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static boolean a(@Nullable Map<String, Object> map, @Nullable Map<String, Object> map2) {
        boolean zEquals = true;
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Object objValueOf = map2.get(key);
            if (value != null || objValueOf != null) {
                if (value == null || objValueOf == null) {
                    return false;
                }
                if ((value instanceof Number) && (objValueOf instanceof Number)) {
                    value = String.valueOf(value);
                    objValueOf = String.valueOf(objValueOf);
                }
                zEquals = value.equals(objValueOf);
                if (!zEquals) {
                    break;
                }
            }
        }
        return zEquals;
    }
}
