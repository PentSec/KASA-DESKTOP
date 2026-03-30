package k5;

import java.util.Calendar;

/* JADX INFO: compiled from: SunriseSunsetCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m5.a f80591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l5.a f80592b;

    public a(m5.a aVar, String str) {
        this.f80591a = aVar;
        this.f80592b = new l5.a(aVar, str);
    }

    public Calendar a(Calendar calendar) {
        return this.f80592b.c(b.f80596e, calendar);
    }

    public Calendar b(Calendar calendar) {
        return this.f80592b.d(b.f80596e, calendar);
    }
}
