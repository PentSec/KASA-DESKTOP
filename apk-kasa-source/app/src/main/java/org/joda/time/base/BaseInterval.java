package org.joda.time.base;

import java.io.Serializable;
import org.joda.time.MutableInterval;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.h;
import org.joda.time.i;
import org.joda.time.j;
import org.joda.time.l;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseInterval extends d implements Serializable {
    private static final long serialVersionUID = 576586928732749278L;
    private volatile org.joda.time.a iChronology;
    private volatile long iEndMillis;
    private volatile long iStartMillis;

    protected BaseInterval(long j11, long j12, org.joda.time.a aVar) {
        this.iChronology = org.joda.time.c.c(aVar);
        checkInterval(j11, j12);
        this.iStartMillis = j11;
        this.iEndMillis = j12;
    }

    @Override // org.joda.time.j
    public org.joda.time.a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.j
    public long getEndMillis() {
        return this.iEndMillis;
    }

    @Override // org.joda.time.j
    public long getStartMillis() {
        return this.iStartMillis;
    }

    protected void setInterval(long j11, long j12, org.joda.time.a aVar) {
        checkInterval(j11, j12);
        this.iStartMillis = j11;
        this.iEndMillis = j12;
        this.iChronology = org.joda.time.c.c(aVar);
    }

    protected BaseInterval(i iVar, i iVar2) {
        if (iVar == null && iVar2 == null) {
            long jB = org.joda.time.c.b();
            this.iEndMillis = jB;
            this.iStartMillis = jB;
            this.iChronology = ISOChronology.getInstance();
            return;
        }
        this.iChronology = org.joda.time.c.g(iVar);
        this.iStartMillis = org.joda.time.c.h(iVar);
        this.iEndMillis = org.joda.time.c.h(iVar2);
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    protected BaseInterval(i iVar, h hVar) {
        this.iChronology = org.joda.time.c.g(iVar);
        this.iStartMillis = org.joda.time.c.h(iVar);
        this.iEndMillis = org.joda.time.field.e.e(this.iStartMillis, org.joda.time.c.f(hVar));
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    protected BaseInterval(h hVar, i iVar) {
        this.iChronology = org.joda.time.c.g(iVar);
        this.iEndMillis = org.joda.time.c.h(iVar);
        this.iStartMillis = org.joda.time.field.e.e(this.iEndMillis, -org.joda.time.c.f(hVar));
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    protected BaseInterval(i iVar, l lVar) {
        org.joda.time.a aVarG = org.joda.time.c.g(iVar);
        this.iChronology = aVarG;
        this.iStartMillis = org.joda.time.c.h(iVar);
        if (lVar == null) {
            this.iEndMillis = this.iStartMillis;
        } else {
            this.iEndMillis = aVarG.add(lVar, this.iStartMillis, 1);
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    protected BaseInterval(l lVar, i iVar) {
        org.joda.time.a aVarG = org.joda.time.c.g(iVar);
        this.iChronology = aVarG;
        this.iEndMillis = org.joda.time.c.h(iVar);
        if (lVar == null) {
            this.iStartMillis = this.iEndMillis;
        } else {
            this.iStartMillis = aVarG.add(lVar, this.iEndMillis, -1);
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected BaseInterval(Object obj, org.joda.time.a aVar) {
        nk0.i iVarD = nk0.d.b().d(obj);
        if (iVarD.c(obj, aVar)) {
            j jVar = (j) obj;
            this.iChronology = aVar == null ? jVar.getChronology() : aVar;
            this.iStartMillis = jVar.getStartMillis();
            this.iEndMillis = jVar.getEndMillis();
        } else if (this instanceof org.joda.time.e) {
            iVarD.j((org.joda.time.e) this, obj, aVar);
        } else {
            MutableInterval mutableInterval = new MutableInterval();
            iVarD.j(mutableInterval, obj, aVar);
            this.iChronology = mutableInterval.getChronology();
            this.iStartMillis = mutableInterval.getStartMillis();
            this.iEndMillis = mutableInterval.getEndMillis();
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }
}
