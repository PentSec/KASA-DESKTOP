package com.mchange.v3.hocon;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class HoconUtils {

    public static class SubstituteNotAvailableException extends Exception {
        SubstituteNotAvailableException(String str) {
            super(str);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Properties f10247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Set<String> f10248b;
    }

    public static a a(Config config) {
        String string;
        Set setEntrySet = config.entrySet();
        Properties properties = new Properties();
        HashSet hashSet = new HashSet();
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            try {
                string = config.getString(str);
            } catch (ConfigException.WrongType unused) {
                hashSet.add(str);
                string = null;
            }
            if (string != null) {
                properties.setProperty(str, string);
            }
        }
        a aVar = new a();
        aVar.f10247a = properties;
        aVar.f10248b = hashSet;
        return aVar;
    }
}
