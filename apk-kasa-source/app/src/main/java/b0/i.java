package b0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f928d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f929i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f932c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f934e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f933d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f935f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f936g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f937h = 4194304;

        static {
            f929i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f934e = f929i;
            this.f930a = context;
            this.f931b = (ActivityManager) context.getSystemService("activity");
            this.f932c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.e(this.f931b)) {
                return;
            }
            this.f934e = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f938a;

        b(DisplayMetrics displayMetrics) {
            this.f938a = displayMetrics;
        }

        @Override // b0.i.c
        public int a() {
            return this.f938a.heightPixels;
        }

        @Override // b0.i.c
        public int b() {
            return this.f938a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f927c = aVar.f930a;
        int i11 = e(aVar.f931b) ? aVar.f937h / 2 : aVar.f937h;
        this.f928d = i11;
        int iC = c(aVar.f931b, aVar.f935f, aVar.f936g);
        float fB = aVar.f932c.b() * aVar.f932c.a() * 4;
        int iRound = Math.round(aVar.f934e * fB);
        int iRound2 = Math.round(fB * aVar.f933d);
        int i12 = iC - i11;
        int i13 = iRound2 + iRound;
        if (i13 <= i12) {
            this.f926b = iRound2;
            this.f925a = iRound;
        } else {
            float f11 = i12;
            float f12 = aVar.f934e;
            float f13 = aVar.f933d;
            float f14 = f11 / (f12 + f13);
            this.f926b = Math.round(f13 * f14);
            this.f925a = Math.round(f14 * aVar.f934e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f926b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f925a));
            sb2.append(", byte array size: ");
            sb2.append(f(i11));
            sb2.append(", memory class limited? ");
            sb2.append(i13 > iC);
            sb2.append(", max size: ");
            sb2.append(f(iC));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f931b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f931b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f11, float f12) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (e(activityManager)) {
            f11 = f12;
        }
        return Math.round(memoryClass * f11);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i11) {
        return Formatter.formatFileSize(this.f927c, i11);
    }

    public int a() {
        return this.f928d;
    }

    public int b() {
        return this.f925a;
    }

    public int d() {
        return this.f926b;
    }
}
