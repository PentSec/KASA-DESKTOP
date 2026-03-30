package org.joda.time.format;

import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: DateTimeFormatter.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f85662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f85663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f85664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f85665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final org.joda.time.a f85666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DateTimeZone f85667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f85668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f85669h;

    b(m mVar, k kVar) {
        this.f85662a = mVar;
        this.f85663b = kVar;
        this.f85664c = null;
        this.f85665d = false;
        this.f85666e = null;
        this.f85667f = null;
        this.f85668g = null;
        this.f85669h = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
    }

    private void n(Appendable appendable, long j11, org.joda.time.a aVar) throws IOException {
        m mVarS = s();
        org.joda.time.a aVarT = t(aVar);
        DateTimeZone zone = aVarT.getZone();
        int offset = zone.getOffset(j11);
        long j12 = offset;
        long j13 = j11 + j12;
        if ((j11 ^ j13) < 0 && (j12 ^ j11) >= 0) {
            zone = DateTimeZone.UTC;
            offset = 0;
            j13 = j11;
        }
        mVarS.printTo(appendable, j13, aVarT.withUTC(), offset, zone, this.f85664c);
    }

    private k r() {
        k kVar = this.f85663b;
        if (kVar != null) {
            return kVar;
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    private m s() {
        m mVar = this.f85662a;
        if (mVar != null) {
            return mVar;
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    private org.joda.time.a t(org.joda.time.a aVar) {
        org.joda.time.a aVarC = org.joda.time.c.c(aVar);
        org.joda.time.a aVar2 = this.f85666e;
        if (aVar2 != null) {
            aVarC = aVar2;
        }
        DateTimeZone dateTimeZone = this.f85667f;
        return dateTimeZone != null ? aVarC.withZone(dateTimeZone) : aVarC;
    }

    public Locale a() {
        return this.f85664c;
    }

    public c b() {
        return l.b(this.f85663b);
    }

    k c() {
        return this.f85663b;
    }

    m d() {
        return this.f85662a;
    }

    public DateTimeZone e() {
        return this.f85667f;
    }

    public DateTime f(String str) {
        k kVarR = r();
        org.joda.time.a aVarT = t(null);
        d dVar = new d(0L, aVarT, this.f85664c, this.f85668g, this.f85669h);
        int into = kVarR.parseInto(dVar, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            long jL = dVar.l(true, str);
            if (this.f85665d && dVar.p() != null) {
                aVarT = aVarT.withZone(DateTimeZone.forOffsetMillis(dVar.p().intValue()));
            } else if (dVar.r() != null) {
                aVarT = aVarT.withZone(dVar.r());
            }
            DateTime dateTime = new DateTime(jL, aVarT);
            DateTimeZone dateTimeZone = this.f85667f;
            return dateTimeZone != null ? dateTime.withZone(dateTimeZone) : dateTime;
        }
        throw new IllegalArgumentException(h.h(str, into));
    }

    public LocalDate g(String str) {
        return h(str).toLocalDate();
    }

    public LocalDateTime h(String str) {
        k kVarR = r();
        org.joda.time.a aVarWithUTC = t(null).withUTC();
        d dVar = new d(0L, aVarWithUTC, this.f85664c, this.f85668g, this.f85669h);
        int into = kVarR.parseInto(dVar, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            long jL = dVar.l(true, str);
            if (dVar.p() != null) {
                aVarWithUTC = aVarWithUTC.withZone(DateTimeZone.forOffsetMillis(dVar.p().intValue()));
            } else if (dVar.r() != null) {
                aVarWithUTC = aVarWithUTC.withZone(dVar.r());
            }
            return new LocalDateTime(jL, aVarWithUTC);
        }
        throw new IllegalArgumentException(h.h(str, into));
    }

    public LocalTime i(String str) {
        return h(str).toLocalTime();
    }

    public long j(String str) {
        return new d(0L, t(this.f85666e), this.f85664c, this.f85668g, this.f85669h).m(r(), str);
    }

    public String k(org.joda.time.i iVar) {
        StringBuilder sb2 = new StringBuilder(s().estimatePrintedLength());
        try {
            o(sb2, iVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public String l(org.joda.time.k kVar) {
        StringBuilder sb2 = new StringBuilder(s().estimatePrintedLength());
        try {
            p(sb2, kVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public void m(Appendable appendable, long j11) throws IOException {
        n(appendable, j11, null);
    }

    public void o(Appendable appendable, org.joda.time.i iVar) throws IOException {
        n(appendable, org.joda.time.c.h(iVar), org.joda.time.c.g(iVar));
    }

    public void p(Appendable appendable, org.joda.time.k kVar) throws IOException {
        m mVarS = s();
        if (kVar == null) {
            throw new IllegalArgumentException("The partial must not be null");
        }
        mVarS.printTo(appendable, kVar, this.f85664c);
    }

    public void q(StringBuffer stringBuffer, long j11) {
        try {
            m(stringBuffer, j11);
        } catch (IOException unused) {
        }
    }

    public b u(org.joda.time.a aVar) {
        return this.f85666e == aVar ? this : new b(this.f85662a, this.f85663b, this.f85664c, this.f85665d, aVar, this.f85667f, this.f85668g, this.f85669h);
    }

    public b v(Locale locale) {
        return (locale == a() || (locale != null && locale.equals(a()))) ? this : new b(this.f85662a, this.f85663b, locale, this.f85665d, this.f85666e, this.f85667f, this.f85668g, this.f85669h);
    }

    public b w() {
        return this.f85665d ? this : new b(this.f85662a, this.f85663b, this.f85664c, true, this.f85666e, null, this.f85668g, this.f85669h);
    }

    public b x(DateTimeZone dateTimeZone) {
        return this.f85667f == dateTimeZone ? this : new b(this.f85662a, this.f85663b, this.f85664c, false, this.f85666e, dateTimeZone, this.f85668g, this.f85669h);
    }

    public b y() {
        return x(DateTimeZone.UTC);
    }

    private b(m mVar, k kVar, Locale locale, boolean z11, org.joda.time.a aVar, DateTimeZone dateTimeZone, Integer num, int i11) {
        this.f85662a = mVar;
        this.f85663b = kVar;
        this.f85664c = locale;
        this.f85665d = z11;
        this.f85666e = aVar;
        this.f85667f = dateTimeZone;
        this.f85668g = num;
        this.f85669h = i11;
    }
}
