package com.tplinkra.iot.config.logging;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LoggingBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f72828a = System.getProperty("line.separator");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static Map<String, String> f72829b;

    static {
        HashMap map = new HashMap();
        map.put("all", Level.ALL.getName());
        map.put("debug", Level.FINE.getName());
        map.put("info", Level.INFO.getName());
        map.put("warn", Level.WARNING.getName());
        map.put("error", Level.SEVERE.getName());
        map.put("off", Level.OFF.getName());
        f72829b = Collections.unmodifiableMap(map);
    }
}
