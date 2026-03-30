package org.joda.time.tz;

/* JADX INFO: compiled from: ZoneInfoLogger.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ThreadLocal<Boolean> f85791a = new a();

    /* JADX INFO: compiled from: ZoneInfoLogger.java */
    static class a extends ThreadLocal<Boolean> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    public static boolean a() {
        return f85791a.get().booleanValue();
    }
}
