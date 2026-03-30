package org.joda.time.tz;

import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class CachedDateTimeZone extends DateTimeZone {
    private static final int cInfoCacheMask;
    private static final long serialVersionUID = 5472298452022250685L;
    private final transient a[] iInfoCache;
    private final DateTimeZone iZone;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f85769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DateTimeZone f85770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f85771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f85772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f85773e = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f85774f = Integer.MIN_VALUE;

        a(DateTimeZone dateTimeZone, long j11) {
            this.f85769a = j11;
            this.f85770b = dateTimeZone;
        }

        public String a(long j11) {
            a aVar = this.f85771c;
            if (aVar != null && j11 >= aVar.f85769a) {
                return aVar.a(j11);
            }
            if (this.f85772d == null) {
                this.f85772d = this.f85770b.getNameKey(this.f85769a);
            }
            return this.f85772d;
        }

        public int b(long j11) {
            a aVar = this.f85771c;
            if (aVar != null && j11 >= aVar.f85769a) {
                return aVar.b(j11);
            }
            if (this.f85773e == Integer.MIN_VALUE) {
                this.f85773e = this.f85770b.getOffset(this.f85769a);
            }
            return this.f85773e;
        }

        public int c(long j11) {
            a aVar = this.f85771c;
            if (aVar != null && j11 >= aVar.f85769a) {
                return aVar.c(j11);
            }
            if (this.f85774f == Integer.MIN_VALUE) {
                this.f85774f = this.f85770b.getStandardOffset(this.f85769a);
            }
            return this.f85774f;
        }
    }

    static {
        Integer integer;
        int i11;
        try {
            integer = Integer.getInteger("org.joda.time.tz.CachedDateTimeZone.size");
        } catch (SecurityException unused) {
            integer = null;
        }
        if (integer == null) {
            i11 = 512;
        } else {
            int i12 = 0;
            for (int iIntValue = integer.intValue() - 1; iIntValue > 0; iIntValue >>= 1) {
                i12++;
            }
            i11 = 1 << i12;
        }
        cInfoCacheMask = i11 - 1;
    }

    private CachedDateTimeZone(DateTimeZone dateTimeZone) {
        super(dateTimeZone.getID());
        this.iInfoCache = new a[cInfoCacheMask + 1];
        this.iZone = dateTimeZone;
    }

    private a createInfo(long j11) {
        long j12 = j11 & (-4294967296L);
        a aVar = new a(this.iZone, j12);
        long j13 = 4294967295L | j12;
        a aVar2 = aVar;
        while (true) {
            long jNextTransition = this.iZone.nextTransition(j12);
            if (jNextTransition == j12 || jNextTransition > j13) {
                break;
            }
            a aVar3 = new a(this.iZone, jNextTransition);
            aVar2.f85771c = aVar3;
            aVar2 = aVar3;
            j12 = jNextTransition;
        }
        return aVar;
    }

    public static CachedDateTimeZone forZone(DateTimeZone dateTimeZone) {
        return dateTimeZone instanceof CachedDateTimeZone ? (CachedDateTimeZone) dateTimeZone : new CachedDateTimeZone(dateTimeZone);
    }

    private a getInfo(long j11) {
        int i11 = (int) (j11 >> 32);
        a[] aVarArr = this.iInfoCache;
        int i12 = cInfoCacheMask & i11;
        a aVar = aVarArr[i12];
        if (aVar != null && ((int) (aVar.f85769a >> 32)) == i11) {
            return aVar;
        }
        a aVarCreateInfo = createInfo(j11);
        aVarArr[i12] = aVarCreateInfo;
        return aVarCreateInfo;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CachedDateTimeZone) {
            return this.iZone.equals(((CachedDateTimeZone) obj).iZone);
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j11) {
        return getInfo(j11).a(j11);
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j11) {
        return getInfo(j11).b(j11);
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j11) {
        return getInfo(j11).c(j11);
    }

    public DateTimeZone getUncachedZone() {
        return this.iZone;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return this.iZone.hashCode();
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return this.iZone.isFixed();
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j11) {
        return this.iZone.nextTransition(j11);
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j11) {
        return this.iZone.previousTransition(j11);
    }
}
