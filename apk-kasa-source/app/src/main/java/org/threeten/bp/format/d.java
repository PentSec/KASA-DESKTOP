package org.threeten.bp.format;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Locale;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.h;

/* JADX INFO: compiled from: DateTimePrintContext.java */
/* JADX INFO: loaded from: classes8.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.threeten.bp.temporal.b f86016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Locale f86017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f86018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86019d;

    /* JADX INFO: compiled from: DateTimePrintContext.java */
    static class a extends vk0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ org.threeten.bp.chrono.a f86020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ org.threeten.bp.temporal.b f86021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ org.threeten.bp.chrono.e f86022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZoneId f86023d;

        a(org.threeten.bp.chrono.a aVar, org.threeten.bp.temporal.b bVar, org.threeten.bp.chrono.e eVar, ZoneId zoneId) {
            this.f86020a = aVar;
            this.f86021b = bVar;
            this.f86022c = eVar;
            this.f86023d = zoneId;
        }

        @Override // org.threeten.bp.temporal.b
        public long getLong(org.threeten.bp.temporal.f fVar) {
            return (this.f86020a == null || !fVar.isDateBased()) ? this.f86021b.getLong(fVar) : this.f86020a.getLong(fVar);
        }

        @Override // org.threeten.bp.temporal.b
        public boolean isSupported(org.threeten.bp.temporal.f fVar) {
            return (this.f86020a == null || !fVar.isDateBased()) ? this.f86021b.isSupported(fVar) : this.f86020a.isSupported(fVar);
        }

        @Override // vk0.c, org.threeten.bp.temporal.b
        public <R> R query(h<R> hVar) {
            return hVar == org.threeten.bp.temporal.g.a() ? (R) this.f86022c : hVar == org.threeten.bp.temporal.g.g() ? (R) this.f86023d : hVar == org.threeten.bp.temporal.g.e() ? (R) this.f86021b.query(hVar) : hVar.a(this);
        }

        @Override // vk0.c, org.threeten.bp.temporal.b
        public ValueRange range(org.threeten.bp.temporal.f fVar) {
            return (this.f86020a == null || !fVar.isDateBased()) ? this.f86021b.range(fVar) : this.f86020a.range(fVar);
        }
    }

    d(org.threeten.bp.temporal.b bVar, b bVar2) {
        this.f86016a = a(bVar, bVar2);
        this.f86017b = bVar2.f();
        this.f86018c = bVar2.e();
    }

    private static org.threeten.bp.temporal.b a(org.threeten.bp.temporal.b bVar, b bVar2) {
        org.threeten.bp.chrono.e eVarD = bVar2.d();
        ZoneId zoneIdG = bVar2.g();
        if (eVarD == null && zoneIdG == null) {
            return bVar;
        }
        org.threeten.bp.chrono.e eVar = (org.threeten.bp.chrono.e) bVar.query(org.threeten.bp.temporal.g.a());
        ZoneId zoneId = (ZoneId) bVar.query(org.threeten.bp.temporal.g.g());
        org.threeten.bp.chrono.a aVarDate = null;
        if (vk0.d.c(eVar, eVarD)) {
            eVarD = null;
        }
        if (vk0.d.c(zoneId, zoneIdG)) {
            zoneIdG = null;
        }
        if (eVarD == null && zoneIdG == null) {
            return bVar;
        }
        org.threeten.bp.chrono.e eVar2 = eVarD != null ? eVarD : eVar;
        if (zoneIdG != null) {
            zoneId = zoneIdG;
        }
        if (zoneIdG != null) {
            if (bVar.isSupported(ChronoField.INSTANT_SECONDS)) {
                if (eVar2 == null) {
                    eVar2 = IsoChronology.INSTANCE;
                }
                return eVar2.zonedDateTime(Instant.from(bVar), zoneIdG);
            }
            ZoneId zoneIdNormalized = zoneIdG.normalized();
            ZoneOffset zoneOffset = (ZoneOffset) bVar.query(org.threeten.bp.temporal.g.d());
            if ((zoneIdNormalized instanceof ZoneOffset) && zoneOffset != null && !zoneIdNormalized.equals(zoneOffset)) {
                throw new DateTimeException("Invalid override zone for temporal: " + zoneIdG + SSLClient.WHITE_SPACE + bVar);
            }
        }
        if (eVarD != null) {
            if (bVar.isSupported(ChronoField.EPOCH_DAY)) {
                aVarDate = eVar2.date(bVar);
            } else if (eVarD != IsoChronology.INSTANCE || eVar != null) {
                for (ChronoField chronoField : ChronoField.values()) {
                    if (chronoField.isDateBased() && bVar.isSupported(chronoField)) {
                        throw new DateTimeException("Invalid override chronology for temporal: " + eVarD + SSLClient.WHITE_SPACE + bVar);
                    }
                }
            }
        }
        return new a(aVarDate, bVar, eVar2, zoneId);
    }

    void b() {
        this.f86019d--;
    }

    Locale c() {
        return this.f86017b;
    }

    f d() {
        return this.f86018c;
    }

    org.threeten.bp.temporal.b e() {
        return this.f86016a;
    }

    Long f(org.threeten.bp.temporal.f fVar) {
        try {
            return Long.valueOf(this.f86016a.getLong(fVar));
        } catch (DateTimeException e11) {
            if (this.f86019d > 0) {
                return null;
            }
            throw e11;
        }
    }

    <R> R g(h<R> hVar) {
        R r11 = (R) this.f86016a.query(hVar);
        if (r11 != null || this.f86019d != 0) {
            return r11;
        }
        throw new DateTimeException("Unable to extract value: " + this.f86016a.getClass());
    }

    void h() {
        this.f86019d++;
    }

    public String toString() {
        return this.f86016a.toString();
    }
}
