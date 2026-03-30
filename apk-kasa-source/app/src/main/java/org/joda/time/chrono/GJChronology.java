package org.joda.time.chrono;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.chrono.AssembledChronology;
import org.joda.time.field.DecoratedDurationField;

/* JADX INFO: loaded from: classes8.dex */
public final class GJChronology extends AssembledChronology {
    static final Instant DEFAULT_CUTOVER = new Instant(-12219292800000L);
    private static final ConcurrentHashMap<h, GJChronology> cCache = new ConcurrentHashMap<>();
    private static final long serialVersionUID = -2545574827706931671L;
    private Instant iCutoverInstant;
    private long iCutoverMillis;
    private long iGapDuration;
    private GregorianChronology iGregorianChronology;
    private JulianChronology iJulianChronology;

    private static class LinkedDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 4097975388007713084L;
        private final b iField;

        LinkedDurationField(org.joda.time.d dVar, b bVar) {
            super(dVar, dVar.getType());
            this.iField = bVar;
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j11, int i11) {
            return this.iField.add(j11, i11);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.d
        public int getDifference(long j11, long j12) {
            return this.iField.getDifference(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long getDifferenceAsLong(long j11, long j12) {
            return this.iField.getDifferenceAsLong(j11, j12);
        }

        @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.d
        public long add(long j11, long j12) {
            return this.iField.add(j11, j12);
        }
    }

    private class a extends org.joda.time.field.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.joda.time.b f85550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.joda.time.b f85551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f85552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f85553e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected org.joda.time.d f85554f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected org.joda.time.d f85555g;

        a(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, long j11) {
            this(gJChronology, bVar, bVar2, j11, false);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long add(long j11, int i11) {
            return this.f85551c.add(j11, i11);
        }

        protected long b(long j11) {
            return this.f85553e ? GJChronology.this.gregorianToJulianByWeekyear(j11) : GJChronology.this.gregorianToJulianByYear(j11);
        }

        protected long c(long j11) {
            return this.f85553e ? GJChronology.this.julianToGregorianByWeekyear(j11) : GJChronology.this.julianToGregorianByYear(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int get(long j11) {
            return j11 >= this.f85552d ? this.f85551c.get(j11) : this.f85550b.get(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsShortText(long j11, Locale locale) {
            return j11 >= this.f85552d ? this.f85551c.getAsShortText(j11, locale) : this.f85550b.getAsShortText(j11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsText(long j11, Locale locale) {
            return j11 >= this.f85552d ? this.f85551c.getAsText(j11, locale) : this.f85550b.getAsText(j11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getDifference(long j11, long j12) {
            return this.f85551c.getDifference(j11, j12);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long getDifferenceAsLong(long j11, long j12) {
            return this.f85551c.getDifferenceAsLong(j11, j12);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public org.joda.time.d getDurationField() {
            return this.f85554f;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getLeapAmount(long j11) {
            return j11 >= this.f85552d ? this.f85551c.getLeapAmount(j11) : this.f85550b.getLeapAmount(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public org.joda.time.d getLeapDurationField() {
            return this.f85551c.getLeapDurationField();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumShortTextLength(Locale locale) {
            return Math.max(this.f85550b.getMaximumShortTextLength(locale), this.f85551c.getMaximumShortTextLength(locale));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumTextLength(Locale locale) {
            return Math.max(this.f85550b.getMaximumTextLength(locale), this.f85551c.getMaximumTextLength(locale));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue() {
            return this.f85551c.getMaximumValue();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue() {
            return this.f85550b.getMinimumValue();
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public org.joda.time.d getRangeDurationField() {
            return this.f85555g;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public boolean isLeap(long j11) {
            return j11 >= this.f85552d ? this.f85551c.isLeap(j11) : this.f85550b.isLeap(j11);
        }

        @Override // org.joda.time.b
        public boolean isLenient() {
            return false;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundCeiling(long j11) {
            if (j11 >= this.f85552d) {
                return this.f85551c.roundCeiling(j11);
            }
            long jRoundCeiling = this.f85550b.roundCeiling(j11);
            return (jRoundCeiling < this.f85552d || jRoundCeiling - GJChronology.this.iGapDuration < this.f85552d) ? jRoundCeiling : c(jRoundCeiling);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long roundFloor(long j11) {
            if (j11 < this.f85552d) {
                return this.f85550b.roundFloor(j11);
            }
            long jRoundFloor = this.f85551c.roundFloor(j11);
            return (jRoundFloor >= this.f85552d || GJChronology.this.iGapDuration + jRoundFloor >= this.f85552d) ? jRoundFloor : b(jRoundFloor);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long set(long j11, int i11) {
            long jC;
            if (j11 >= this.f85552d) {
                jC = this.f85551c.set(j11, i11);
                if (jC < this.f85552d) {
                    if (GJChronology.this.iGapDuration + jC < this.f85552d) {
                        jC = b(jC);
                    }
                    if (get(jC) != i11) {
                        throw new IllegalFieldValueException(this.f85551c.getType(), Integer.valueOf(i11), (Number) null, (Number) null);
                    }
                }
            } else {
                jC = this.f85550b.set(j11, i11);
                if (jC >= this.f85552d) {
                    if (jC - GJChronology.this.iGapDuration >= this.f85552d) {
                        jC = c(jC);
                    }
                    if (get(jC) != i11) {
                        throw new IllegalFieldValueException(this.f85550b.getType(), Integer.valueOf(i11), (Number) null, (Number) null);
                    }
                }
            }
            return jC;
        }

        a(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, long j11, boolean z11) {
            this(bVar, bVar2, null, j11, z11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long add(long j11, long j12) {
            return this.f85551c.add(j11, j12);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(long j11) {
            if (j11 >= this.f85552d) {
                return this.f85551c.getMaximumValue(j11);
            }
            int maximumValue = this.f85550b.getMaximumValue(j11);
            long j12 = this.f85550b.set(j11, maximumValue);
            long j13 = this.f85552d;
            if (j12 < j13) {
                return maximumValue;
            }
            org.joda.time.b bVar = this.f85550b;
            return bVar.get(bVar.add(j13, -1));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(org.joda.time.k kVar) {
            return this.f85550b.getMinimumValue(kVar);
        }

        a(org.joda.time.b bVar, org.joda.time.b bVar2, org.joda.time.d dVar, long j11, boolean z11) {
            super(bVar2.getType());
            this.f85550b = bVar;
            this.f85551c = bVar2;
            this.f85552d = j11;
            this.f85553e = z11;
            this.f85554f = bVar2.getDurationField();
            if (dVar == null && (dVar = bVar2.getRangeDurationField()) == null) {
                dVar = bVar.getRangeDurationField();
            }
            this.f85555g = dVar;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int[] add(org.joda.time.k kVar, int i11, int[] iArr, int i12) {
            if (i12 == 0) {
                return iArr;
            }
            if (org.joda.time.c.n(kVar)) {
                int size = kVar.size();
                long j11 = 0;
                for (int i13 = 0; i13 < size; i13++) {
                    j11 = kVar.getFieldType(i13).getField(GJChronology.this).set(j11, iArr[i13]);
                }
                return GJChronology.this.get(kVar, add(j11, i12));
            }
            return super.add(kVar, i11, iArr, i12);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(org.joda.time.k kVar, int[] iArr) {
            return this.f85550b.getMinimumValue(kVar, iArr);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsShortText(int i11, Locale locale) {
            return this.f85551c.getAsShortText(i11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public String getAsText(int i11, Locale locale) {
            return this.f85551c.getAsText(i11, locale);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(long j11) {
            if (j11 < this.f85552d) {
                return this.f85550b.getMinimumValue(j11);
            }
            int minimumValue = this.f85551c.getMinimumValue(j11);
            long j12 = this.f85551c.set(j11, minimumValue);
            long j13 = this.f85552d;
            return j12 < j13 ? this.f85551c.get(j13) : minimumValue;
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(org.joda.time.k kVar) {
            return getMaximumValue(GJChronology.getInstanceUTC().set(kVar, 0L));
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(org.joda.time.k kVar, int[] iArr) {
            GJChronology instanceUTC = GJChronology.getInstanceUTC();
            int size = kVar.size();
            long j11 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                org.joda.time.b field = kVar.getFieldType(i11).getField(instanceUTC);
                if (iArr[i11] <= field.getMaximumValue(j11)) {
                    j11 = field.set(j11, iArr[i11]);
                }
            }
            return getMaximumValue(j11);
        }

        @Override // org.joda.time.field.b, org.joda.time.b
        public long set(long j11, String str, Locale locale) {
            if (j11 >= this.f85552d) {
                long j12 = this.f85551c.set(j11, str, locale);
                return (j12 >= this.f85552d || GJChronology.this.iGapDuration + j12 >= this.f85552d) ? j12 : b(j12);
            }
            long j13 = this.f85550b.set(j11, str, locale);
            return (j13 < this.f85552d || j13 - GJChronology.this.iGapDuration < this.f85552d) ? j13 : c(j13);
        }
    }

    private final class b extends a {
        b(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, long j11) {
            this(bVar, bVar2, (org.joda.time.d) null, j11, false);
        }

        @Override // org.joda.time.chrono.GJChronology.a, org.joda.time.field.b, org.joda.time.b
        public long add(long j11, int i11) {
            if (j11 < this.f85552d) {
                long jAdd = this.f85550b.add(j11, i11);
                return (jAdd < this.f85552d || jAdd - GJChronology.this.iGapDuration < this.f85552d) ? jAdd : c(jAdd);
            }
            long jAdd2 = this.f85551c.add(j11, i11);
            if (jAdd2 >= this.f85552d || GJChronology.this.iGapDuration + jAdd2 >= this.f85552d) {
                return jAdd2;
            }
            if (this.f85553e) {
                if (GJChronology.this.iGregorianChronology.weekyear().get(jAdd2) <= 0) {
                    jAdd2 = GJChronology.this.iGregorianChronology.weekyear().add(jAdd2, -1);
                }
            } else if (GJChronology.this.iGregorianChronology.year().get(jAdd2) <= 0) {
                jAdd2 = GJChronology.this.iGregorianChronology.year().add(jAdd2, -1);
            }
            return b(jAdd2);
        }

        @Override // org.joda.time.chrono.GJChronology.a, org.joda.time.field.b, org.joda.time.b
        public int getDifference(long j11, long j12) {
            long j13 = this.f85552d;
            if (j11 >= j13) {
                if (j12 >= j13) {
                    return this.f85551c.getDifference(j11, j12);
                }
                return this.f85550b.getDifference(b(j11), j12);
            }
            if (j12 < j13) {
                return this.f85550b.getDifference(j11, j12);
            }
            return this.f85551c.getDifference(c(j11), j12);
        }

        @Override // org.joda.time.chrono.GJChronology.a, org.joda.time.field.b, org.joda.time.b
        public long getDifferenceAsLong(long j11, long j12) {
            long j13 = this.f85552d;
            if (j11 >= j13) {
                if (j12 >= j13) {
                    return this.f85551c.getDifferenceAsLong(j11, j12);
                }
                return this.f85550b.getDifferenceAsLong(b(j11), j12);
            }
            if (j12 < j13) {
                return this.f85550b.getDifferenceAsLong(j11, j12);
            }
            return this.f85551c.getDifferenceAsLong(c(j11), j12);
        }

        @Override // org.joda.time.chrono.GJChronology.a, org.joda.time.field.b, org.joda.time.b
        public int getMaximumValue(long j11) {
            return j11 >= this.f85552d ? this.f85551c.getMaximumValue(j11) : this.f85550b.getMaximumValue(j11);
        }

        @Override // org.joda.time.chrono.GJChronology.a, org.joda.time.field.b, org.joda.time.b
        public int getMinimumValue(long j11) {
            return j11 >= this.f85552d ? this.f85551c.getMinimumValue(j11) : this.f85550b.getMinimumValue(j11);
        }

        b(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, org.joda.time.d dVar, long j11) {
            this(bVar, bVar2, dVar, j11, false);
        }

        b(GJChronology gJChronology, org.joda.time.b bVar, org.joda.time.b bVar2, org.joda.time.d dVar, org.joda.time.d dVar2, long j11) {
            this(bVar, bVar2, dVar, j11, false);
            this.f85555g = dVar2;
        }

        b(org.joda.time.b bVar, org.joda.time.b bVar2, org.joda.time.d dVar, long j11, boolean z11) {
            super(GJChronology.this, bVar, bVar2, j11, z11);
            this.f85554f = dVar == null ? new LinkedDurationField(this.f85554f, this) : dVar;
        }

        @Override // org.joda.time.chrono.GJChronology.a, org.joda.time.field.b, org.joda.time.b
        public long add(long j11, long j12) {
            if (j11 >= this.f85552d) {
                long jAdd = this.f85551c.add(j11, j12);
                if (jAdd >= this.f85552d || GJChronology.this.iGapDuration + jAdd >= this.f85552d) {
                    return jAdd;
                }
                if (this.f85553e) {
                    if (GJChronology.this.iGregorianChronology.weekyear().get(jAdd) <= 0) {
                        jAdd = GJChronology.this.iGregorianChronology.weekyear().add(jAdd, -1);
                    }
                } else if (GJChronology.this.iGregorianChronology.year().get(jAdd) <= 0) {
                    jAdd = GJChronology.this.iGregorianChronology.year().add(jAdd, -1);
                }
                return b(jAdd);
            }
            long jAdd2 = this.f85550b.add(j11, j12);
            return (jAdd2 < this.f85552d || jAdd2 - GJChronology.this.iGapDuration < this.f85552d) ? jAdd2 : c(jAdd2);
        }
    }

    private GJChronology(JulianChronology julianChronology, GregorianChronology gregorianChronology, Instant instant) {
        super(null, new Object[]{julianChronology, gregorianChronology, instant});
    }

    private static long convertByWeekyear(long j11, org.joda.time.a aVar, org.joda.time.a aVar2) {
        return aVar2.millisOfDay().set(aVar2.dayOfWeek().set(aVar2.weekOfWeekyear().set(aVar2.weekyear().set(0L, aVar.weekyear().get(j11)), aVar.weekOfWeekyear().get(j11)), aVar.dayOfWeek().get(j11)), aVar.millisOfDay().get(j11));
    }

    private static long convertByYear(long j11, org.joda.time.a aVar, org.joda.time.a aVar2) {
        return aVar2.getDateTimeMillis(aVar.year().get(j11), aVar.monthOfYear().get(j11), aVar.dayOfMonth().get(j11), aVar.millisOfDay().get(j11));
    }

    public static GJChronology getInstance() {
        return getInstance(DateTimeZone.getDefault(), DEFAULT_CUTOVER, 4);
    }

    public static GJChronology getInstanceUTC() {
        return getInstance(DateTimeZone.UTC, DEFAULT_CUTOVER, 4);
    }

    private Object readResolve() {
        return getInstance(getZone(), this.iCutoverInstant, getMinimumDaysInFirstWeek());
    }

    @Override // org.joda.time.chrono.AssembledChronology
    protected void assemble(AssembledChronology.a aVar) {
        Object[] objArr = (Object[]) getParam();
        JulianChronology julianChronology = (JulianChronology) objArr[0];
        GregorianChronology gregorianChronology = (GregorianChronology) objArr[1];
        Instant instant = (Instant) objArr[2];
        this.iCutoverMillis = instant.getMillis();
        this.iJulianChronology = julianChronology;
        this.iGregorianChronology = gregorianChronology;
        this.iCutoverInstant = instant;
        if (getBase() != null) {
            return;
        }
        if (julianChronology.getMinimumDaysInFirstWeek() != gregorianChronology.getMinimumDaysInFirstWeek()) {
            throw new IllegalArgumentException();
        }
        long j11 = this.iCutoverMillis;
        this.iGapDuration = j11 - julianToGregorianByYear(j11);
        aVar.a(gregorianChronology);
        if (gregorianChronology.millisOfDay().get(this.iCutoverMillis) == 0) {
            aVar.f85534m = new a(this, julianChronology.millisOfSecond(), aVar.f85534m, this.iCutoverMillis);
            aVar.f85535n = new a(this, julianChronology.millisOfDay(), aVar.f85535n, this.iCutoverMillis);
            aVar.f85536o = new a(this, julianChronology.secondOfMinute(), aVar.f85536o, this.iCutoverMillis);
            aVar.f85537p = new a(this, julianChronology.secondOfDay(), aVar.f85537p, this.iCutoverMillis);
            aVar.f85538q = new a(this, julianChronology.minuteOfHour(), aVar.f85538q, this.iCutoverMillis);
            aVar.f85539r = new a(this, julianChronology.minuteOfDay(), aVar.f85539r, this.iCutoverMillis);
            aVar.f85540s = new a(this, julianChronology.hourOfDay(), aVar.f85540s, this.iCutoverMillis);
            aVar.f85542u = new a(this, julianChronology.hourOfHalfday(), aVar.f85542u, this.iCutoverMillis);
            aVar.f85541t = new a(this, julianChronology.clockhourOfDay(), aVar.f85541t, this.iCutoverMillis);
            aVar.f85543v = new a(this, julianChronology.clockhourOfHalfday(), aVar.f85543v, this.iCutoverMillis);
            aVar.f85544w = new a(this, julianChronology.halfdayOfDay(), aVar.f85544w, this.iCutoverMillis);
        }
        aVar.I = new a(this, julianChronology.era(), aVar.I, this.iCutoverMillis);
        b bVar = new b(this, julianChronology.year(), aVar.E, this.iCutoverMillis);
        aVar.E = bVar;
        aVar.f85531j = bVar.getDurationField();
        aVar.F = new b(this, julianChronology.yearOfEra(), aVar.F, aVar.f85531j, this.iCutoverMillis);
        b bVar2 = new b(this, julianChronology.centuryOfEra(), aVar.H, this.iCutoverMillis);
        aVar.H = bVar2;
        aVar.f85532k = bVar2.getDurationField();
        aVar.G = new b(this, julianChronology.yearOfCentury(), aVar.G, aVar.f85531j, aVar.f85532k, this.iCutoverMillis);
        b bVar3 = new b(this, julianChronology.monthOfYear(), aVar.D, (org.joda.time.d) null, aVar.f85531j, this.iCutoverMillis);
        aVar.D = bVar3;
        aVar.f85530i = bVar3.getDurationField();
        b bVar4 = new b(julianChronology.weekyear(), aVar.B, (org.joda.time.d) null, this.iCutoverMillis, true);
        aVar.B = bVar4;
        aVar.f85529h = bVar4.getDurationField();
        aVar.C = new b(this, julianChronology.weekyearOfCentury(), aVar.C, aVar.f85529h, aVar.f85532k, this.iCutoverMillis);
        aVar.f85547z = new a(julianChronology.dayOfYear(), aVar.f85547z, aVar.f85531j, gregorianChronology.year().roundCeiling(this.iCutoverMillis), false);
        aVar.A = new a(julianChronology.weekOfWeekyear(), aVar.A, aVar.f85529h, gregorianChronology.weekyear().roundCeiling(this.iCutoverMillis), true);
        a aVar2 = new a(this, julianChronology.dayOfMonth(), aVar.f85546y, this.iCutoverMillis);
        aVar2.f85555g = aVar.f85530i;
        aVar.f85546y = aVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GJChronology)) {
            return false;
        }
        GJChronology gJChronology = (GJChronology) obj;
        return this.iCutoverMillis == gJChronology.iCutoverMillis && getMinimumDaysInFirstWeek() == gJChronology.getMinimumDaysInFirstWeek() && getZone().equals(gJChronology.getZone());
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i11, i12, i13, i14);
        }
        long dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i11, i12, i13, i14);
        if (dateTimeMillis < this.iCutoverMillis) {
            dateTimeMillis = this.iJulianChronology.getDateTimeMillis(i11, i12, i13, i14);
            if (dateTimeMillis >= this.iCutoverMillis) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return dateTimeMillis;
    }

    public Instant getGregorianCutover() {
        return this.iCutoverInstant;
    }

    public int getMinimumDaysInFirstWeek() {
        return this.iGregorianChronology.getMinimumDaysInFirstWeek();
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        org.joda.time.a base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    long gregorianToJulianByWeekyear(long j11) {
        return convertByWeekyear(j11, this.iGregorianChronology, this.iJulianChronology);
    }

    long gregorianToJulianByYear(long j11) {
        return convertByYear(j11, this.iGregorianChronology, this.iJulianChronology);
    }

    public int hashCode() {
        return 25025 + getZone().hashCode() + getMinimumDaysInFirstWeek() + this.iCutoverInstant.hashCode();
    }

    long julianToGregorianByWeekyear(long j11) {
        return convertByWeekyear(j11, this.iJulianChronology, this.iGregorianChronology);
    }

    long julianToGregorianByYear(long j11) {
        return convertByYear(j11, this.iJulianChronology, this.iGregorianChronology);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(60);
        stringBuffer.append("GJChronology");
        stringBuffer.append('[');
        stringBuffer.append(getZone().getID());
        if (this.iCutoverMillis != DEFAULT_CUTOVER.getMillis()) {
            stringBuffer.append(",cutover=");
            (withUTC().dayOfYear().remainder(this.iCutoverMillis) == 0 ? org.joda.time.format.i.c() : org.joda.time.format.i.h()).u(withUTC()).q(stringBuffer, this.iCutoverMillis);
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            stringBuffer.append(",mdfw=");
            stringBuffer.append(getMinimumDaysInFirstWeek());
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withUTC() {
        return withZone(DateTimeZone.UTC);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public org.joda.time.a withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == getZone() ? this : getInstance(dateTimeZone, this.iCutoverInstant, getMinimumDaysInFirstWeek());
    }

    private GJChronology(org.joda.time.a aVar, JulianChronology julianChronology, GregorianChronology gregorianChronology, Instant instant) {
        super(aVar, new Object[]{julianChronology, gregorianChronology, instant});
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone) {
        return getInstance(dateTimeZone, DEFAULT_CUTOVER, 4);
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, org.joda.time.i iVar) {
        return getInstance(dateTimeZone, iVar, 4);
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, org.joda.time.i iVar, int i11) {
        Instant instant;
        GJChronology gJChronology;
        DateTimeZone dateTimeZoneM = org.joda.time.c.m(dateTimeZone);
        if (iVar == null) {
            instant = DEFAULT_CUTOVER;
        } else {
            instant = iVar.toInstant();
            if (new LocalDate(instant.getMillis(), GregorianChronology.getInstance(dateTimeZoneM)).getYear() <= 0) {
                throw new IllegalArgumentException("Cutover too early. Must be on or after 0001-01-01.");
            }
        }
        h hVar = new h(dateTimeZoneM, instant, i11);
        ConcurrentHashMap<h, GJChronology> concurrentHashMap = cCache;
        GJChronology gJChronology2 = concurrentHashMap.get(hVar);
        if (gJChronology2 != null) {
            return gJChronology2;
        }
        DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
        if (dateTimeZoneM == dateTimeZone2) {
            gJChronology = new GJChronology(JulianChronology.getInstance(dateTimeZoneM, i11), GregorianChronology.getInstance(dateTimeZoneM, i11), instant);
        } else {
            GJChronology gJChronology3 = getInstance(dateTimeZone2, instant, i11);
            gJChronology = new GJChronology(ZonedChronology.getInstance(gJChronology3, dateTimeZoneM), gJChronology3.iJulianChronology, gJChronology3.iGregorianChronology, gJChronology3.iCutoverInstant);
        }
        GJChronology gJChronologyPutIfAbsent = concurrentHashMap.putIfAbsent(hVar, gJChronology);
        return gJChronologyPutIfAbsent != null ? gJChronologyPutIfAbsent : gJChronology;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        long dateTimeMillis;
        org.joda.time.a base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        }
        try {
            dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        } catch (IllegalFieldValueException e11) {
            if (i12 == 2 && i13 == 29) {
                dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i11, i12, 28, i14, i15, i16, i17);
                if (dateTimeMillis >= this.iCutoverMillis) {
                    throw e11;
                }
            } else {
                throw e11;
            }
        }
        if (dateTimeMillis < this.iCutoverMillis) {
            dateTimeMillis = this.iJulianChronology.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
            if (dateTimeMillis >= this.iCutoverMillis) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return dateTimeMillis;
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, long j11, int i11) {
        return getInstance(dateTimeZone, j11 == DEFAULT_CUTOVER.getMillis() ? null : new Instant(j11), i11);
    }
}
