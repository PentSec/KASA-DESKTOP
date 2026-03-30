package s;

import java.util.Map;

/* JADX INFO: compiled from: MapUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static boolean a(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static boolean b(Map<?, ?> map) {
        return !a(map);
    }
}
