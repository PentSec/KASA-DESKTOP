package uo;

import f00.EventValuePair;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BatteryPowerFirebaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, a> f90941a = new HashMap();

    /* JADX INFO: compiled from: BatteryPowerFirebaseUtils.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f90942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f90943b;

        public a(boolean z11, int i11) {
            this.f90942a = z11;
            this.f90943b = i11;
        }

        public int a() {
            return this.f90943b;
        }

        public boolean b() {
            return this.f90942a;
        }

        public void c(boolean z11) {
            this.f90942a = z11;
        }

        public void d(int i11) {
            this.f90943b = i11;
        }
    }

    public static void a(String str, int i11) {
        f00.c.e("detail", "statistics_power_after_charging", str, new EventValuePair("battery_power_after_charging", Integer.valueOf(i11)));
    }

    public static void b(String str, int i11) {
        f00.c.e("detail", "statistics_power_before_charging", str, new EventValuePair("battery_power_before_charging", Integer.valueOf(i11)));
    }

    public static void c(String str, int i11) {
        f00.c.e("detail", "statistics_used_days", str, new EventValuePair("battery_used_days", Integer.valueOf(i11)));
    }

    public static void d(String str, int i11, boolean z11) {
        Map<String, a> map = f90941a;
        a aVar = map.get(str);
        if (aVar == null) {
            map.put(str, new a(z11, i11));
            if (i11 < 0 || i11 > 20) {
                return;
            }
            f.d(str, i11);
            return;
        }
        if (aVar.b() && !z11) {
            a(str, i11);
        }
        if (!aVar.b() && z11) {
            b(str, i11);
        }
        int iA = aVar.a();
        if (i11 >= 0 && i11 <= 20) {
            if (iA > 20) {
                f.d(str, i11);
            } else if (iA > 10 && i11 <= 10) {
                f.d(str, i11);
            } else if (iA > 5 && i11 <= 5) {
                f.d(str, i11);
            } else if (iA != 0 && i11 == 0) {
                f.d(str, i11);
            }
        }
        aVar.c(z11);
        aVar.d(i11);
    }
}
