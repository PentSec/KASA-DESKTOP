package i6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MLogClasses.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f77880a = {"com.mchange.v2.log.slf4j.Slf4jMLog", "com.mchange.v2.log.log4j.Log4jMLog", "com.mchange.v2.log.log4j2.Log4j2MLog", "com.mchange.v2.log.jdk14logging.Jdk14MLog"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Map<String, String> f77881b;

    static {
        HashMap map = new HashMap();
        map.put("log4j", "com.mchange.v2.log.log4j.Log4jMLog");
        map.put("log4j2", "com.mchange.v2.log.log4j2.Log4j2MLog");
        map.put("slf4j", "com.mchange.v2.log.slf4j.Slf4jMLog");
        map.put("jdk14", "com.mchange.v2.log.jdk14logging.Jdk14MLog");
        map.put("jul", "com.mchange.v2.log.jdk14logging.Jdk14MLog");
        map.put("java.util.logging", "com.mchange.v2.log.jdk14logging.Jdk14MLog");
        map.put("fallback", "com.mchange.v2.log.FallbackMLog");
        f77881b = Collections.unmodifiableMap(map);
    }

    static String a(String str) {
        String str2 = f77881b.get(str.toLowerCase());
        return str2 == null ? str : str2;
    }
}
