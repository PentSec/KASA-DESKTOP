package sb0;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import v6.d;

/* JADX INFO: compiled from: PureDiskLogAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f88825d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v6.c f88826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f88828c;

    private a(Context context, String str, long j11) {
        String str2 = context.getApplicationContext().getCacheDir().getAbsolutePath() + File.separatorChar + "logger";
        this.f88827b = str2;
        byte[] bArrC = c();
        this.f88828c = bArrC;
        d(str2);
        f(str2);
        this.f88826a = b.c(context).d(str.toUpperCase()).b(bArrC).c(j11).a();
    }

    private byte[] c() {
        try {
            return ac0.a.g(PlainEncryptKeyDelegate.b().getBytes("utf-8"));
        } catch (Exception unused) {
            return null;
        }
    }

    private void d(String str) {
        File file = new File(str);
        if (!file.exists() || ob0.b.f(file) <= 491520032) {
            return;
        }
        ob0.b.d(file);
    }

    public static a e(Context context, String str, long j11) {
        if (f88825d == null) {
            synchronized (a.class) {
                if (f88825d == null) {
                    f88825d = new a(context, str, j11);
                }
            }
        }
        return f88825d;
    }

    private void f(String str) {
        File file = new File(str);
        if (!file.exists() || file.isFile()) {
            return;
        }
        List<File> listG = ob0.b.g(file.listFiles());
        if (listG.isEmpty() || "logs_0000.dat".equals(listG.get(0).getName())) {
            return;
        }
        Iterator<File> it = listG.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next().renameTo(new File(str, String.format(Locale.US, "logs_%04d.dat", Integer.valueOf(i11))));
            i11++;
        }
    }

    @Override // v6.d
    public void a(int i11, @Nullable String str, @NonNull String str2) {
        this.f88826a.a(i11, str, str2);
    }

    @Override // v6.d
    public boolean b(int i11, @Nullable String str) {
        return true;
    }
}
