package org.bouncycastle.util;

import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f85491a = new ThreadLocal();

    static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f85492a;

        a(String str) {
            this.f85492a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Map map = (Map) g.f85491a.get();
            return map != null ? map.get(this.f85492a) : System.getProperty(this.f85492a);
        }
    }

    private static String b(String str) {
        return (String) AccessController.doPrivileged(new a(str));
    }

    public static boolean c(String str) {
        try {
            String strB = b(str);
            if (strB != null) {
                return "true".equals(i.f(strB));
            }
        } catch (AccessControlException unused) {
        }
        return false;
    }
}
