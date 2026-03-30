package org.threeten.bp.temporal;

import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;

/* JADX INFO: compiled from: TemporalQueries.java */
/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final h<ZoneId> f86056a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final h<org.threeten.bp.chrono.e> f86057b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final h<i> f86058c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final h<ZoneId> f86059d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final h<ZoneOffset> f86060e = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final h<LocalDate> f86061f = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final h<LocalTime> f86062g = new C0666g();

    /* JADX INFO: compiled from: TemporalQueries.java */
    static class a implements h<ZoneId> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneId a(org.threeten.bp.temporal.b bVar) {
            return (ZoneId) bVar.query(this);
        }
    }

    /* JADX INFO: compiled from: TemporalQueries.java */
    static class b implements h<org.threeten.bp.chrono.e> {
        b() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.threeten.bp.chrono.e a(org.threeten.bp.temporal.b bVar) {
            return (org.threeten.bp.chrono.e) bVar.query(this);
        }
    }

    /* JADX INFO: compiled from: TemporalQueries.java */
    static class c implements h<i> {
        c() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i a(org.threeten.bp.temporal.b bVar) {
            return (i) bVar.query(this);
        }
    }

    /* JADX INFO: compiled from: TemporalQueries.java */
    static class d implements h<ZoneId> {
        d() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneId a(org.threeten.bp.temporal.b bVar) {
            ZoneId zoneId = (ZoneId) bVar.query(g.f86056a);
            return zoneId != null ? zoneId : (ZoneId) bVar.query(g.f86060e);
        }
    }

    /* JADX INFO: compiled from: TemporalQueries.java */
    static class e implements h<ZoneOffset> {
        e() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneOffset a(org.threeten.bp.temporal.b bVar) {
            ChronoField chronoField = ChronoField.OFFSET_SECONDS;
            if (bVar.isSupported(chronoField)) {
                return ZoneOffset.ofTotalSeconds(bVar.get(chronoField));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: TemporalQueries.java */
    static class f implements h<LocalDate> {
        f() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalDate a(org.threeten.bp.temporal.b bVar) {
            ChronoField chronoField = ChronoField.EPOCH_DAY;
            if (bVar.isSupported(chronoField)) {
                return LocalDate.ofEpochDay(bVar.getLong(chronoField));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: org.threeten.bp.temporal.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TemporalQueries.java */
    static class C0666g implements h<LocalTime> {
        C0666g() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalTime a(org.threeten.bp.temporal.b bVar) {
            ChronoField chronoField = ChronoField.NANO_OF_DAY;
            if (bVar.isSupported(chronoField)) {
                return LocalTime.ofNanoOfDay(bVar.getLong(chronoField));
            }
            return null;
        }
    }

    public static final h<org.threeten.bp.chrono.e> a() {
        return f86057b;
    }

    public static final h<LocalDate> b() {
        return f86061f;
    }

    public static final h<LocalTime> c() {
        return f86062g;
    }

    public static final h<ZoneOffset> d() {
        return f86060e;
    }

    public static final h<i> e() {
        return f86058c;
    }

    public static final h<ZoneId> f() {
        return f86059d;
    }

    public static final h<ZoneId> g() {
        return f86056a;
    }
}
