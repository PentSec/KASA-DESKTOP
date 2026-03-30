package s5;

import android.os.Build;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RomUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005¨\u0006\f"}, d2 = {"Ls5/b;", "", "", "propName", "e", "", "a", "c", "b", "d", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f88741a = new b();

    private b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String e(java.lang.String r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Exception while closing InputStream"
            java.lang.String r1 = "RomUtils--->"
            java.lang.String r2 = "propName"
            kotlin.jvm.internal.j.h(r6, r2)
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r4 = "getprop "
            java.lang.String r4 = kotlin.jvm.internal.j.p(r4, r6)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.Process r3 = r3.exec(r4)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.io.InputStream r3 = r3.getInputStream()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r3 = 1024(0x400, float:1.435E-42)
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r3 = r4.readLine()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L57
            java.lang.String r5 = "input.readLine()"
            kotlin.jvm.internal.j.g(r3, r5)     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L57
            r4.close()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L57
            r4.close()     // Catch: java.io.IOException -> L38
            goto L3c
        L38:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
        L3c:
            return r3
        L3d:
            r3 = move-exception
            goto L43
        L3f:
            r6 = move-exception
            goto L59
        L41:
            r3 = move-exception
            r4 = r2
        L43:
            java.lang.String r5 = "Unable to read sysprop "
            java.lang.String r6 = kotlin.jvm.internal.j.p(r5, r6)     // Catch: java.lang.Throwable -> L57
            android.util.Log.e(r1, r6, r3)     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L56
            r4.close()     // Catch: java.io.IOException -> L52
            goto L56
        L52:
            r6 = move-exception
            android.util.Log.e(r1, r0, r6)
        L56:
            return r2
        L57:
            r6 = move-exception
            r2 = r4
        L59:
            if (r2 == 0) goto L63
            r2.close()     // Catch: java.io.IOException -> L5f
            goto L63
        L5f:
            r2 = move-exception
            android.util.Log.e(r1, r0, r2)
        L63:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s5.b.e(java.lang.String):java.lang.String");
    }

    public final boolean a() {
        String MANUFACTURER = Build.MANUFACTURER;
        j.g(MANUFACTURER, "MANUFACTURER");
        return StringsKt__StringsKt.F(MANUFACTURER, "HUAWEI", false, 2, null);
    }

    public final boolean b() throws Throwable {
        String strE = e("ro.build.display.id");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        j.e(strE);
        if (!StringsKt__StringsKt.F(strE, "flyme", false, 2, null)) {
            String lowerCase = strE.toLowerCase();
            j.g(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (!StringsKt__StringsKt.F(lowerCase, "flyme", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean c() {
        return !TextUtils.isEmpty(e("ro.miui.ui.version.name"));
    }

    public final boolean d() {
        String MANUFACTURER = Build.MANUFACTURER;
        j.g(MANUFACTURER, "MANUFACTURER");
        if (!StringsKt__StringsKt.F(MANUFACTURER, "VIVO", false, 2, null)) {
            j.g(MANUFACTURER, "MANUFACTURER");
            if (!StringsKt__StringsKt.F(MANUFACTURER, "vivo", false, 2, null)) {
                return false;
            }
        }
        return true;
    }
}
