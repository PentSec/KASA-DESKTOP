package jk0;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: ReLinker.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: compiled from: ReLinker.java */
    public interface a {
        void a(Context context, String[] strArr, String str, File file, jk0.c cVar);
    }

    /* JADX INFO: renamed from: jk0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReLinker.java */
    public interface InterfaceC0569b {
        String a(String str);

        String[] b();

        void c(String str);

        void d(String str);

        String e(String str);
    }

    /* JADX INFO: compiled from: ReLinker.java */
    public interface c {
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new jk0.c().f(context, str, str2, cVar);
    }
}
