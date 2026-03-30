package kv;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: TipHelper.java */
/* JADX INFO: loaded from: classes5.dex */
class c {
    static String a(ConcurrentHashMap<String, b> concurrentHashMap) {
        String key = null;
        b value = null;
        for (Map.Entry<String, b> entry : concurrentHashMap.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                if (value == null) {
                    key = entry.getKey();
                    value = entry.getValue();
                } else {
                    b value2 = entry.getValue();
                    if (value.getPriority() < value2.getPriority()) {
                        key = entry.getKey();
                        value = value2;
                    }
                }
            }
        }
        return key;
    }
}
