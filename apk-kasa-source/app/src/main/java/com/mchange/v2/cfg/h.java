package com.mchange.v2.cfg;

import java.util.List;
import java.util.Properties;

/* JADX INFO: compiled from: PropertiesConfigSource.java */
/* JADX INFO: loaded from: classes3.dex */
public interface h {

    /* JADX INFO: compiled from: PropertiesConfigSource.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Properties f10111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<DelayedLogItem> f10112b;

        public a(Properties properties, List<DelayedLogItem> list) {
            this.f10111a = properties;
            this.f10112b = list;
        }

        public List<DelayedLogItem> a() {
            return this.f10112b;
        }

        public Properties b() {
            return this.f10111a;
        }
    }

    a a(String str) throws Exception;
}
