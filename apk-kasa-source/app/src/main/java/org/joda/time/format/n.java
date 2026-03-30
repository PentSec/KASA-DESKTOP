package org.joda.time.format;

import java.util.Locale;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: PeriodFormatter.java */
/* JADX INFO: loaded from: classes8.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f85729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f85730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f85731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PeriodType f85732d;

    public n(q qVar, p pVar) {
        this.f85729a = qVar;
        this.f85730b = pVar;
        this.f85731c = null;
        this.f85732d = null;
    }

    private void a() {
        if (this.f85730b == null) {
            throw new UnsupportedOperationException("Parsing not supported");
        }
    }

    private void b(org.joda.time.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("Period must not be null");
        }
    }

    private void c() {
        if (this.f85729a == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
    }

    public p d() {
        return this.f85730b;
    }

    public q e() {
        return this.f85729a;
    }

    public int f(org.joda.time.f fVar, String str, int i11) {
        a();
        b(fVar);
        return d().c(fVar, str, i11, this.f85731c);
    }

    public MutablePeriod g(String str) {
        a();
        MutablePeriod mutablePeriod = new MutablePeriod(0L, this.f85732d);
        int iC = d().c(mutablePeriod, str, 0, this.f85731c);
        if (iC < 0) {
            iC = ~iC;
        } else if (iC >= str.length()) {
            return mutablePeriod;
        }
        throw new IllegalArgumentException(h.h(str, iC));
    }

    public Period h(String str) {
        a();
        return g(str).toPeriod();
    }

    public String i(org.joda.time.l lVar) {
        c();
        b(lVar);
        q qVarE = e();
        StringBuffer stringBuffer = new StringBuffer(qVarE.d(lVar, this.f85731c));
        qVarE.b(stringBuffer, lVar, this.f85731c);
        return stringBuffer.toString();
    }

    public n j(PeriodType periodType) {
        return periodType == this.f85732d ? this : new n(this.f85729a, this.f85730b, this.f85731c, periodType);
    }

    n(q qVar, p pVar, Locale locale, PeriodType periodType) {
        this.f85729a = qVar;
        this.f85730b = pVar;
        this.f85731c = locale;
        this.f85732d = periodType;
    }
}
