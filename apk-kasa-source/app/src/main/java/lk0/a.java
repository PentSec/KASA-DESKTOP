package lk0;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import jk0.b;

/* JADX INFO: compiled from: LibraryLoadUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f81990a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f81991b;

    private static boolean a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.load((context.getApplicationInfo().dataDir + "/lib") + File.separator + "lib" + str + ".so");
            return true;
        } catch (Throwable th2) {
            Log.i(f81990a, "load  fail! Error: " + th2.getMessage());
            return false;
        }
    }

    private static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th2) {
            Log.i(f81990a, "loadLibrary " + str + " fail! Error: " + th2.getMessage());
            return false;
        }
    }

    private static void c(Context context, String str) {
        if (b(str) || a(context, str)) {
            return;
        }
        e(context, str);
    }

    public static void d(String str) {
        try {
            f81991b = ((Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext();
        } catch (Exception unused) {
        }
        c(f81991b, str);
    }

    private static boolean e(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                b.a(context, str);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
