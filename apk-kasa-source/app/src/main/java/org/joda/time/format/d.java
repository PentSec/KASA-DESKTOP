package org.joda.time.format;

import io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.IllegalInstantException;

/* JADX INFO: compiled from: DateTimeParserBucket.java */
/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.joda.time.a f85670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f85671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f85672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateTimeZone f85674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f85675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DateTimeZone f85676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f85677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f85678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a[] f85679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f85680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f85681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f85682m;

    /* JADX INFO: compiled from: DateTimeParserBucket.java */
    static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        org.joda.time.b f85683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f85684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f85685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Locale f85686d;

        a() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            org.joda.time.b bVar = aVar.f85683a;
            int iJ = d.j(this.f85683a.getRangeDurationField(), bVar.getRangeDurationField());
            return iJ != 0 ? iJ : d.j(this.f85683a.getDurationField(), bVar.getDurationField());
        }

        void b(org.joda.time.b bVar, int i11) {
            this.f85683a = bVar;
            this.f85684b = i11;
            this.f85685c = null;
            this.f85686d = null;
        }

        void c(org.joda.time.b bVar, String str, Locale locale) {
            this.f85683a = bVar;
            this.f85684b = 0;
            this.f85685c = str;
            this.f85686d = locale;
        }

        long d(long j11, boolean z11) {
            String str = this.f85685c;
            long extended = str == null ? this.f85683a.setExtended(j11, this.f85684b) : this.f85683a.set(j11, str, this.f85686d);
            return z11 ? this.f85683a.roundFloor(extended) : extended;
        }
    }

    /* JADX INFO: compiled from: DateTimeParserBucket.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DateTimeZone f85687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Integer f85688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a[] f85689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f85690d;

        b() {
            this.f85687a = d.this.f85676g;
            this.f85688b = d.this.f85677h;
            this.f85689c = d.this.f85679j;
            this.f85690d = d.this.f85680k;
        }

        boolean a(d dVar) {
            if (dVar != d.this) {
                return false;
            }
            dVar.f85676g = this.f85687a;
            dVar.f85677h = this.f85688b;
            dVar.f85679j = this.f85689c;
            if (this.f85690d < dVar.f85680k) {
                dVar.f85681l = true;
            }
            dVar.f85680k = this.f85690d;
            return true;
        }
    }

    public d(long j11, org.joda.time.a aVar, Locale locale, Integer num, int i11) {
        org.joda.time.a aVarC = org.joda.time.c.c(aVar);
        this.f85671b = j11;
        DateTimeZone zone = aVarC.getZone();
        this.f85674e = zone;
        this.f85670a = aVarC.withUTC();
        this.f85672c = locale == null ? Locale.getDefault() : locale;
        this.f85673d = i11;
        this.f85675f = num;
        this.f85676g = zone;
        this.f85678i = num;
        this.f85679j = new a[8];
    }

    private static void A(a[] aVarArr, int i11) {
        if (i11 > 10) {
            Arrays.sort(aVarArr, 0, i11);
            return;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = i12; i13 > 0; i13--) {
                int i14 = i13 - 1;
                if (aVarArr[i14].compareTo(aVarArr[i13]) > 0) {
                    a aVar = aVarArr[i13];
                    aVarArr[i13] = aVarArr[i14];
                    aVarArr[i14] = aVar;
                }
            }
        }
    }

    static int j(org.joda.time.d dVar, org.joda.time.d dVar2) {
        if (dVar == null || !dVar.isSupported()) {
            return (dVar2 == null || !dVar2.isSupported()) ? 0 : -1;
        }
        if (dVar2 == null || !dVar2.isSupported()) {
            return 1;
        }
        return -dVar.compareTo(dVar2);
    }

    private a s() {
        a[] aVarArr = this.f85679j;
        int i11 = this.f85680k;
        if (i11 == aVarArr.length || this.f85681l) {
            a[] aVarArr2 = new a[i11 == aVarArr.length ? i11 * 2 : aVarArr.length];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, i11);
            this.f85679j = aVarArr2;
            this.f85681l = false;
            aVarArr = aVarArr2;
        }
        this.f85682m = null;
        a aVar = aVarArr[i11];
        if (aVar == null) {
            aVar = new a();
            aVarArr[i11] = aVar;
        }
        this.f85680k = i11 + 1;
        return aVar;
    }

    public long k(boolean z11, CharSequence charSequence) {
        a[] aVarArr = this.f85679j;
        int i11 = this.f85680k;
        if (this.f85681l) {
            aVarArr = (a[]) aVarArr.clone();
            this.f85679j = aVarArr;
            this.f85681l = false;
        }
        A(aVarArr, i11);
        if (i11 > 0) {
            org.joda.time.d field = DurationFieldType.months().getField(this.f85670a);
            org.joda.time.d field2 = DurationFieldType.days().getField(this.f85670a);
            org.joda.time.d durationField = aVarArr[0].f85683a.getDurationField();
            if (j(durationField, field) >= 0 && j(durationField, field2) <= 0) {
                v(DateTimeFieldType.year(), this.f85673d);
                return k(z11, charSequence);
            }
        }
        long jD = this.f85671b;
        for (int i12 = 0; i12 < i11; i12++) {
            try {
                jD = aVarArr[i12].d(jD, z11);
            } catch (IllegalFieldValueException e11) {
                if (charSequence != null) {
                    e11.prependMessage("Cannot parse \"" + ((Object) charSequence) + StringUtil.DOUBLE_QUOTE);
                }
                throw e11;
            }
        }
        if (z11) {
            int i13 = 0;
            while (i13 < i11) {
                if (!aVarArr[i13].f85683a.isLenient()) {
                    jD = aVarArr[i13].d(jD, i13 == i11 + (-1));
                }
                i13++;
            }
        }
        Integer num = this.f85677h;
        if (num != null) {
            return jD - ((long) num.intValue());
        }
        DateTimeZone dateTimeZone = this.f85676g;
        if (dateTimeZone == null) {
            return jD;
        }
        int offsetFromLocal = dateTimeZone.getOffsetFromLocal(jD);
        long j11 = jD - ((long) offsetFromLocal);
        if (offsetFromLocal == this.f85676g.getOffset(j11)) {
            return j11;
        }
        String str = "Illegal instant due to time zone offset transition (" + this.f85676g + ')';
        if (charSequence != null) {
            str = "Cannot parse \"" + ((Object) charSequence) + "\": " + str;
        }
        throw new IllegalInstantException(str);
    }

    public long l(boolean z11, String str) {
        return k(z11, str);
    }

    long m(k kVar, CharSequence charSequence) {
        int into = kVar.parseInto(this, charSequence, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= charSequence.length()) {
            return k(true, charSequence);
        }
        throw new IllegalArgumentException(h.h(charSequence.toString(), into));
    }

    public org.joda.time.a n() {
        return this.f85670a;
    }

    public Locale o() {
        return this.f85672c;
    }

    public Integer p() {
        return this.f85677h;
    }

    public Integer q() {
        return this.f85678i;
    }

    public DateTimeZone r() {
        return this.f85676g;
    }

    public boolean t(Object obj) {
        if (!(obj instanceof b) || !((b) obj).a(this)) {
            return false;
        }
        this.f85682m = obj;
        return true;
    }

    public void u(org.joda.time.b bVar, int i11) {
        s().b(bVar, i11);
    }

    public void v(DateTimeFieldType dateTimeFieldType, int i11) {
        s().b(dateTimeFieldType.getField(this.f85670a), i11);
    }

    public void w(DateTimeFieldType dateTimeFieldType, String str, Locale locale) {
        s().c(dateTimeFieldType.getField(this.f85670a), str, locale);
    }

    public Object x() {
        if (this.f85682m == null) {
            this.f85682m = new b();
        }
        return this.f85682m;
    }

    public void y(Integer num) {
        this.f85682m = null;
        this.f85677h = num;
    }

    public void z(DateTimeZone dateTimeZone) {
        this.f85682m = null;
        this.f85676g = dateTimeZone;
    }
}
