package org.threeten.bp.format;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.h;

/* JADX INFO: compiled from: DateTimeParseContext.java */
/* JADX INFO: loaded from: classes8.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Locale f86002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f86003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.threeten.bp.chrono.e f86004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ZoneId f86005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f86006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f86007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f86008g;

    /* JADX INFO: compiled from: DateTimeParseContext.java */
    final class b extends vk0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        org.threeten.bp.chrono.e f86009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ZoneId f86010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map<org.threeten.bp.temporal.f, Long> f86011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f86012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Period f86013e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        List<Object[]> f86014f;

        protected b d() {
            b bVar = c.this.new b();
            bVar.f86009a = this.f86009a;
            bVar.f86010b = this.f86010b;
            bVar.f86011c.putAll(this.f86011c);
            bVar.f86012d = this.f86012d;
            return bVar;
        }

        org.threeten.bp.format.a f() {
            org.threeten.bp.format.a aVar = new org.threeten.bp.format.a();
            aVar.f85971a.putAll(this.f86011c);
            aVar.f85972b = c.this.h();
            ZoneId zoneId = this.f86010b;
            if (zoneId != null) {
                aVar.f85973c = zoneId;
            } else {
                aVar.f85973c = c.this.f86005d;
            }
            aVar.f85976f = this.f86012d;
            aVar.f85977g = this.f86013e;
            return aVar;
        }

        @Override // vk0.c, org.threeten.bp.temporal.b
        public int get(org.threeten.bp.temporal.f fVar) {
            if (this.f86011c.containsKey(fVar)) {
                return vk0.d.p(this.f86011c.get(fVar).longValue());
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
        }

        @Override // org.threeten.bp.temporal.b
        public long getLong(org.threeten.bp.temporal.f fVar) {
            if (this.f86011c.containsKey(fVar)) {
                return this.f86011c.get(fVar).longValue();
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + fVar);
        }

        @Override // org.threeten.bp.temporal.b
        public boolean isSupported(org.threeten.bp.temporal.f fVar) {
            return this.f86011c.containsKey(fVar);
        }

        @Override // vk0.c, org.threeten.bp.temporal.b
        public <R> R query(h<R> hVar) {
            return hVar == org.threeten.bp.temporal.g.a() ? (R) this.f86009a : (hVar == org.threeten.bp.temporal.g.g() || hVar == org.threeten.bp.temporal.g.f()) ? (R) this.f86010b : (R) super.query(hVar);
        }

        public String toString() {
            return this.f86011c.toString() + SSLClient.COMMA + this.f86009a + SSLClient.COMMA + this.f86010b;
        }

        private b() {
            this.f86009a = null;
            this.f86010b = null;
            this.f86011c = new HashMap();
            this.f86013e = Period.ZERO;
        }
    }

    c(org.threeten.bp.format.b bVar) {
        this.f86006e = true;
        this.f86007f = true;
        ArrayList<b> arrayList = new ArrayList<>();
        this.f86008g = arrayList;
        this.f86002a = bVar.f();
        this.f86003b = bVar.e();
        this.f86004c = bVar.d();
        this.f86005d = bVar.g();
        arrayList.add(new b());
    }

    static boolean d(char c11, char c12) {
        return c11 == c12 || Character.toUpperCase(c11) == Character.toUpperCase(c12) || Character.toLowerCase(c11) == Character.toLowerCase(c12);
    }

    private b f() {
        return this.f86008g.get(r0.size() - 1);
    }

    void b(DateTimeFormatterBuilder.n nVar, long j11, int i11, int i12) {
        b bVarF = f();
        if (bVarF.f86014f == null) {
            bVarF.f86014f = new ArrayList(2);
        }
        bVarF.f86014f.add(new Object[]{nVar, Long.valueOf(j11), Integer.valueOf(i11), Integer.valueOf(i12)});
    }

    boolean c(char c11, char c12) {
        return l() ? c11 == c12 : d(c11, c12);
    }

    c e() {
        return new c(this);
    }

    void g(boolean z11) {
        if (z11) {
            this.f86008g.remove(r2.size() - 2);
        } else {
            this.f86008g.remove(r2.size() - 1);
        }
    }

    org.threeten.bp.chrono.e h() {
        org.threeten.bp.chrono.e eVar = f().f86009a;
        if (eVar != null) {
            return eVar;
        }
        org.threeten.bp.chrono.e eVar2 = this.f86004c;
        return eVar2 == null ? IsoChronology.INSTANCE : eVar2;
    }

    Locale i() {
        return this.f86002a;
    }

    Long j(org.threeten.bp.temporal.f fVar) {
        return f().f86011c.get(fVar);
    }

    f k() {
        return this.f86003b;
    }

    boolean l() {
        return this.f86006e;
    }

    boolean m() {
        return this.f86007f;
    }

    void n(boolean z11) {
        this.f86006e = z11;
    }

    void o(ZoneId zoneId) {
        vk0.d.h(zoneId, "zone");
        f().f86010b = zoneId;
    }

    void p(org.threeten.bp.chrono.e eVar) {
        vk0.d.h(eVar, "chrono");
        b bVarF = f();
        bVarF.f86009a = eVar;
        if (bVarF.f86014f != null) {
            ArrayList<Object[]> arrayList = new ArrayList(bVarF.f86014f);
            bVarF.f86014f.clear();
            for (Object[] objArr : arrayList) {
                ((DateTimeFormatterBuilder.n) objArr[0]).c(this, ((Long) objArr[1]).longValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
            }
        }
    }

    int q(org.threeten.bp.temporal.f fVar, long j11, int i11, int i12) {
        vk0.d.h(fVar, "field");
        Long lPut = f().f86011c.put(fVar, Long.valueOf(j11));
        return (lPut == null || lPut.longValue() == j11) ? i12 : ~i11;
    }

    void r() {
        f().f86012d = true;
    }

    void s(boolean z11) {
        this.f86007f = z11;
    }

    void t() {
        this.f86008g.add(f().d());
    }

    public String toString() {
        return f().toString();
    }

    boolean u(CharSequence charSequence, int i11, CharSequence charSequence2, int i12, int i13) {
        if (i11 + i13 > charSequence.length() || i12 + i13 > charSequence2.length()) {
            return false;
        }
        if (l()) {
            for (int i14 = 0; i14 < i13; i14++) {
                if (charSequence.charAt(i11 + i14) != charSequence2.charAt(i12 + i14)) {
                    return false;
                }
            }
            return true;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            char cCharAt = charSequence.charAt(i11 + i15);
            char cCharAt2 = charSequence2.charAt(i12 + i15);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    b v() {
        return f();
    }

    c(c cVar) {
        this.f86006e = true;
        this.f86007f = true;
        ArrayList<b> arrayList = new ArrayList<>();
        this.f86008g = arrayList;
        this.f86002a = cVar.f86002a;
        this.f86003b = cVar.f86003b;
        this.f86004c = cVar.f86004c;
        this.f86005d = cVar.f86005d;
        this.f86006e = cVar.f86006e;
        this.f86007f = cVar.f86007f;
        arrayList.add(new b());
    }
}
