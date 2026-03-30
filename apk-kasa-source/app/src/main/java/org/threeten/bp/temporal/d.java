package org.threeten.bp.temporal;

import org.threeten.bp.DayOfWeek;

/* JADX INFO: compiled from: TemporalAdjusters.java */
/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: compiled from: TemporalAdjusters.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f86054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86055b;

        @Override // org.threeten.bp.temporal.c
        public org.threeten.bp.temporal.a adjustInto(org.threeten.bp.temporal.a aVar) {
            int i11 = aVar.get(ChronoField.DAY_OF_WEEK);
            int i12 = this.f86054a;
            if (i12 < 2 && i11 == this.f86055b) {
                return aVar;
            }
            if ((i12 & 1) == 0) {
                return aVar.plus(i11 - this.f86055b >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            }
            return aVar.minus(this.f86055b - i11 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }

        private b(int i11, DayOfWeek dayOfWeek) {
            vk0.d.h(dayOfWeek, "dayOfWeek");
            this.f86054a = i11;
            this.f86055b = dayOfWeek.getValue();
        }
    }

    public static c a(DayOfWeek dayOfWeek) {
        return new b(0, dayOfWeek);
    }

    public static c b(DayOfWeek dayOfWeek) {
        return new b(1, dayOfWeek);
    }
}
