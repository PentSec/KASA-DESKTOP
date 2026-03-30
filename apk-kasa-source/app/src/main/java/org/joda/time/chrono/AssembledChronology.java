package org.joda.time.chrono;

import java.io.IOException;
import java.io.ObjectInputStream;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AssembledChronology extends BaseChronology {
    private static final long serialVersionUID = -6728465968995518215L;
    private final org.joda.time.a iBase;
    private transient int iBaseFlags;
    private transient org.joda.time.d iCenturies;
    private transient org.joda.time.b iCenturyOfEra;
    private transient org.joda.time.b iClockhourOfDay;
    private transient org.joda.time.b iClockhourOfHalfday;
    private transient org.joda.time.b iDayOfMonth;
    private transient org.joda.time.b iDayOfWeek;
    private transient org.joda.time.b iDayOfYear;
    private transient org.joda.time.d iDays;
    private transient org.joda.time.b iEra;
    private transient org.joda.time.d iEras;
    private transient org.joda.time.b iHalfdayOfDay;
    private transient org.joda.time.d iHalfdays;
    private transient org.joda.time.b iHourOfDay;
    private transient org.joda.time.b iHourOfHalfday;
    private transient org.joda.time.d iHours;
    private transient org.joda.time.d iMillis;
    private transient org.joda.time.b iMillisOfDay;
    private transient org.joda.time.b iMillisOfSecond;
    private transient org.joda.time.b iMinuteOfDay;
    private transient org.joda.time.b iMinuteOfHour;
    private transient org.joda.time.d iMinutes;
    private transient org.joda.time.b iMonthOfYear;
    private transient org.joda.time.d iMonths;
    private final Object iParam;
    private transient org.joda.time.b iSecondOfDay;
    private transient org.joda.time.b iSecondOfMinute;
    private transient org.joda.time.d iSeconds;
    private transient org.joda.time.b iWeekOfWeekyear;
    private transient org.joda.time.d iWeeks;
    private transient org.joda.time.b iWeekyear;
    private transient org.joda.time.b iWeekyearOfCentury;
    private transient org.joda.time.d iWeekyears;
    private transient org.joda.time.b iYear;
    private transient org.joda.time.b iYearOfCentury;
    private transient org.joda.time.b iYearOfEra;
    private transient org.joda.time.d iYears;

    public static final class a {
        public org.joda.time.b A;
        public org.joda.time.b B;
        public org.joda.time.b C;
        public org.joda.time.b D;
        public org.joda.time.b E;
        public org.joda.time.b F;
        public org.joda.time.b G;
        public org.joda.time.b H;
        public org.joda.time.b I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public org.joda.time.d f85522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public org.joda.time.d f85523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public org.joda.time.d f85524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public org.joda.time.d f85525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public org.joda.time.d f85526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public org.joda.time.d f85527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public org.joda.time.d f85528g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public org.joda.time.d f85529h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public org.joda.time.d f85530i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public org.joda.time.d f85531j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public org.joda.time.d f85532k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public org.joda.time.d f85533l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public org.joda.time.b f85534m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public org.joda.time.b f85535n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public org.joda.time.b f85536o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public org.joda.time.b f85537p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public org.joda.time.b f85538q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public org.joda.time.b f85539r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public org.joda.time.b f85540s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public org.joda.time.b f85541t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public org.joda.time.b f85542u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public org.joda.time.b f85543v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public org.joda.time.b f85544w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public org.joda.time.b f85545x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public org.joda.time.b f85546y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public org.joda.time.b f85547z;

        a() {
        }

        private static boolean b(org.joda.time.b bVar) {
            if (bVar == null) {
                return false;
            }
            return bVar.isSupported();
        }

        private static boolean c(org.joda.time.d dVar) {
            if (dVar == null) {
                return false;
            }
            return dVar.isSupported();
        }

        public void a(org.joda.time.a aVar) {
            org.joda.time.d dVarMillis = aVar.millis();
            if (c(dVarMillis)) {
                this.f85522a = dVarMillis;
            }
            org.joda.time.d dVarSeconds = aVar.seconds();
            if (c(dVarSeconds)) {
                this.f85523b = dVarSeconds;
            }
            org.joda.time.d dVarMinutes = aVar.minutes();
            if (c(dVarMinutes)) {
                this.f85524c = dVarMinutes;
            }
            org.joda.time.d dVarHours = aVar.hours();
            if (c(dVarHours)) {
                this.f85525d = dVarHours;
            }
            org.joda.time.d dVarHalfdays = aVar.halfdays();
            if (c(dVarHalfdays)) {
                this.f85526e = dVarHalfdays;
            }
            org.joda.time.d dVarDays = aVar.days();
            if (c(dVarDays)) {
                this.f85527f = dVarDays;
            }
            org.joda.time.d dVarWeeks = aVar.weeks();
            if (c(dVarWeeks)) {
                this.f85528g = dVarWeeks;
            }
            org.joda.time.d dVarWeekyears = aVar.weekyears();
            if (c(dVarWeekyears)) {
                this.f85529h = dVarWeekyears;
            }
            org.joda.time.d dVarMonths = aVar.months();
            if (c(dVarMonths)) {
                this.f85530i = dVarMonths;
            }
            org.joda.time.d dVarYears = aVar.years();
            if (c(dVarYears)) {
                this.f85531j = dVarYears;
            }
            org.joda.time.d dVarCenturies = aVar.centuries();
            if (c(dVarCenturies)) {
                this.f85532k = dVarCenturies;
            }
            org.joda.time.d dVarEras = aVar.eras();
            if (c(dVarEras)) {
                this.f85533l = dVarEras;
            }
            org.joda.time.b bVarMillisOfSecond = aVar.millisOfSecond();
            if (b(bVarMillisOfSecond)) {
                this.f85534m = bVarMillisOfSecond;
            }
            org.joda.time.b bVarMillisOfDay = aVar.millisOfDay();
            if (b(bVarMillisOfDay)) {
                this.f85535n = bVarMillisOfDay;
            }
            org.joda.time.b bVarSecondOfMinute = aVar.secondOfMinute();
            if (b(bVarSecondOfMinute)) {
                this.f85536o = bVarSecondOfMinute;
            }
            org.joda.time.b bVarSecondOfDay = aVar.secondOfDay();
            if (b(bVarSecondOfDay)) {
                this.f85537p = bVarSecondOfDay;
            }
            org.joda.time.b bVarMinuteOfHour = aVar.minuteOfHour();
            if (b(bVarMinuteOfHour)) {
                this.f85538q = bVarMinuteOfHour;
            }
            org.joda.time.b bVarMinuteOfDay = aVar.minuteOfDay();
            if (b(bVarMinuteOfDay)) {
                this.f85539r = bVarMinuteOfDay;
            }
            org.joda.time.b bVarHourOfDay = aVar.hourOfDay();
            if (b(bVarHourOfDay)) {
                this.f85540s = bVarHourOfDay;
            }
            org.joda.time.b bVarClockhourOfDay = aVar.clockhourOfDay();
            if (b(bVarClockhourOfDay)) {
                this.f85541t = bVarClockhourOfDay;
            }
            org.joda.time.b bVarHourOfHalfday = aVar.hourOfHalfday();
            if (b(bVarHourOfHalfday)) {
                this.f85542u = bVarHourOfHalfday;
            }
            org.joda.time.b bVarClockhourOfHalfday = aVar.clockhourOfHalfday();
            if (b(bVarClockhourOfHalfday)) {
                this.f85543v = bVarClockhourOfHalfday;
            }
            org.joda.time.b bVarHalfdayOfDay = aVar.halfdayOfDay();
            if (b(bVarHalfdayOfDay)) {
                this.f85544w = bVarHalfdayOfDay;
            }
            org.joda.time.b bVarDayOfWeek = aVar.dayOfWeek();
            if (b(bVarDayOfWeek)) {
                this.f85545x = bVarDayOfWeek;
            }
            org.joda.time.b bVarDayOfMonth = aVar.dayOfMonth();
            if (b(bVarDayOfMonth)) {
                this.f85546y = bVarDayOfMonth;
            }
            org.joda.time.b bVarDayOfYear = aVar.dayOfYear();
            if (b(bVarDayOfYear)) {
                this.f85547z = bVarDayOfYear;
            }
            org.joda.time.b bVarWeekOfWeekyear = aVar.weekOfWeekyear();
            if (b(bVarWeekOfWeekyear)) {
                this.A = bVarWeekOfWeekyear;
            }
            org.joda.time.b bVarWeekyear = aVar.weekyear();
            if (b(bVarWeekyear)) {
                this.B = bVarWeekyear;
            }
            org.joda.time.b bVarWeekyearOfCentury = aVar.weekyearOfCentury();
            if (b(bVarWeekyearOfCentury)) {
                this.C = bVarWeekyearOfCentury;
            }
            org.joda.time.b bVarMonthOfYear = aVar.monthOfYear();
            if (b(bVarMonthOfYear)) {
                this.D = bVarMonthOfYear;
            }
            org.joda.time.b bVarYear = aVar.year();
            if (b(bVarYear)) {
                this.E = bVarYear;
            }
            org.joda.time.b bVarYearOfEra = aVar.yearOfEra();
            if (b(bVarYearOfEra)) {
                this.F = bVarYearOfEra;
            }
            org.joda.time.b bVarYearOfCentury = aVar.yearOfCentury();
            if (b(bVarYearOfCentury)) {
                this.G = bVarYearOfCentury;
            }
            org.joda.time.b bVarCenturyOfEra = aVar.centuryOfEra();
            if (b(bVarCenturyOfEra)) {
                this.H = bVarCenturyOfEra;
            }
            org.joda.time.b bVarEra = aVar.era();
            if (b(bVarEra)) {
                this.I = bVarEra;
            }
        }
    }

    protected AssembledChronology(org.joda.time.a aVar, Object obj) {
        this.iBase = aVar;
        this.iParam = obj;
        setFields();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        setFields();
    }

    private void setFields() {
        a aVar = new a();
        org.joda.time.a aVar2 = this.iBase;
        if (aVar2 != null) {
            aVar.a(aVar2);
        }
        assemble(aVar);
        org.joda.time.d dVarMillis = aVar.f85522a;
        if (dVarMillis == null) {
            dVarMillis = super.millis();
        }
        this.iMillis = dVarMillis;
        org.joda.time.d dVarSeconds = aVar.f85523b;
        if (dVarSeconds == null) {
            dVarSeconds = super.seconds();
        }
        this.iSeconds = dVarSeconds;
        org.joda.time.d dVarMinutes = aVar.f85524c;
        if (dVarMinutes == null) {
            dVarMinutes = super.minutes();
        }
        this.iMinutes = dVarMinutes;
        org.joda.time.d dVarHours = aVar.f85525d;
        if (dVarHours == null) {
            dVarHours = super.hours();
        }
        this.iHours = dVarHours;
        org.joda.time.d dVarHalfdays = aVar.f85526e;
        if (dVarHalfdays == null) {
            dVarHalfdays = super.halfdays();
        }
        this.iHalfdays = dVarHalfdays;
        org.joda.time.d dVarDays = aVar.f85527f;
        if (dVarDays == null) {
            dVarDays = super.days();
        }
        this.iDays = dVarDays;
        org.joda.time.d dVarWeeks = aVar.f85528g;
        if (dVarWeeks == null) {
            dVarWeeks = super.weeks();
        }
        this.iWeeks = dVarWeeks;
        org.joda.time.d dVarWeekyears = aVar.f85529h;
        if (dVarWeekyears == null) {
            dVarWeekyears = super.weekyears();
        }
        this.iWeekyears = dVarWeekyears;
        org.joda.time.d dVarMonths = aVar.f85530i;
        if (dVarMonths == null) {
            dVarMonths = super.months();
        }
        this.iMonths = dVarMonths;
        org.joda.time.d dVarYears = aVar.f85531j;
        if (dVarYears == null) {
            dVarYears = super.years();
        }
        this.iYears = dVarYears;
        org.joda.time.d dVarCenturies = aVar.f85532k;
        if (dVarCenturies == null) {
            dVarCenturies = super.centuries();
        }
        this.iCenturies = dVarCenturies;
        org.joda.time.d dVarEras = aVar.f85533l;
        if (dVarEras == null) {
            dVarEras = super.eras();
        }
        this.iEras = dVarEras;
        org.joda.time.b bVarMillisOfSecond = aVar.f85534m;
        if (bVarMillisOfSecond == null) {
            bVarMillisOfSecond = super.millisOfSecond();
        }
        this.iMillisOfSecond = bVarMillisOfSecond;
        org.joda.time.b bVarMillisOfDay = aVar.f85535n;
        if (bVarMillisOfDay == null) {
            bVarMillisOfDay = super.millisOfDay();
        }
        this.iMillisOfDay = bVarMillisOfDay;
        org.joda.time.b bVarSecondOfMinute = aVar.f85536o;
        if (bVarSecondOfMinute == null) {
            bVarSecondOfMinute = super.secondOfMinute();
        }
        this.iSecondOfMinute = bVarSecondOfMinute;
        org.joda.time.b bVarSecondOfDay = aVar.f85537p;
        if (bVarSecondOfDay == null) {
            bVarSecondOfDay = super.secondOfDay();
        }
        this.iSecondOfDay = bVarSecondOfDay;
        org.joda.time.b bVarMinuteOfHour = aVar.f85538q;
        if (bVarMinuteOfHour == null) {
            bVarMinuteOfHour = super.minuteOfHour();
        }
        this.iMinuteOfHour = bVarMinuteOfHour;
        org.joda.time.b bVarMinuteOfDay = aVar.f85539r;
        if (bVarMinuteOfDay == null) {
            bVarMinuteOfDay = super.minuteOfDay();
        }
        this.iMinuteOfDay = bVarMinuteOfDay;
        org.joda.time.b bVarHourOfDay = aVar.f85540s;
        if (bVarHourOfDay == null) {
            bVarHourOfDay = super.hourOfDay();
        }
        this.iHourOfDay = bVarHourOfDay;
        org.joda.time.b bVarClockhourOfDay = aVar.f85541t;
        if (bVarClockhourOfDay == null) {
            bVarClockhourOfDay = super.clockhourOfDay();
        }
        this.iClockhourOfDay = bVarClockhourOfDay;
        org.joda.time.b bVarHourOfHalfday = aVar.f85542u;
        if (bVarHourOfHalfday == null) {
            bVarHourOfHalfday = super.hourOfHalfday();
        }
        this.iHourOfHalfday = bVarHourOfHalfday;
        org.joda.time.b bVarClockhourOfHalfday = aVar.f85543v;
        if (bVarClockhourOfHalfday == null) {
            bVarClockhourOfHalfday = super.clockhourOfHalfday();
        }
        this.iClockhourOfHalfday = bVarClockhourOfHalfday;
        org.joda.time.b bVarHalfdayOfDay = aVar.f85544w;
        if (bVarHalfdayOfDay == null) {
            bVarHalfdayOfDay = super.halfdayOfDay();
        }
        this.iHalfdayOfDay = bVarHalfdayOfDay;
        org.joda.time.b bVarDayOfWeek = aVar.f85545x;
        if (bVarDayOfWeek == null) {
            bVarDayOfWeek = super.dayOfWeek();
        }
        this.iDayOfWeek = bVarDayOfWeek;
        org.joda.time.b bVarDayOfMonth = aVar.f85546y;
        if (bVarDayOfMonth == null) {
            bVarDayOfMonth = super.dayOfMonth();
        }
        this.iDayOfMonth = bVarDayOfMonth;
        org.joda.time.b bVarDayOfYear = aVar.f85547z;
        if (bVarDayOfYear == null) {
            bVarDayOfYear = super.dayOfYear();
        }
        this.iDayOfYear = bVarDayOfYear;
        org.joda.time.b bVarWeekOfWeekyear = aVar.A;
        if (bVarWeekOfWeekyear == null) {
            bVarWeekOfWeekyear = super.weekOfWeekyear();
        }
        this.iWeekOfWeekyear = bVarWeekOfWeekyear;
        org.joda.time.b bVarWeekyear = aVar.B;
        if (bVarWeekyear == null) {
            bVarWeekyear = super.weekyear();
        }
        this.iWeekyear = bVarWeekyear;
        org.joda.time.b bVarWeekyearOfCentury = aVar.C;
        if (bVarWeekyearOfCentury == null) {
            bVarWeekyearOfCentury = super.weekyearOfCentury();
        }
        this.iWeekyearOfCentury = bVarWeekyearOfCentury;
        org.joda.time.b bVarMonthOfYear = aVar.D;
        if (bVarMonthOfYear == null) {
            bVarMonthOfYear = super.monthOfYear();
        }
        this.iMonthOfYear = bVarMonthOfYear;
        org.joda.time.b bVarYear = aVar.E;
        if (bVarYear == null) {
            bVarYear = super.year();
        }
        this.iYear = bVarYear;
        org.joda.time.b bVarYearOfEra = aVar.F;
        if (bVarYearOfEra == null) {
            bVarYearOfEra = super.yearOfEra();
        }
        this.iYearOfEra = bVarYearOfEra;
        org.joda.time.b bVarYearOfCentury = aVar.G;
        if (bVarYearOfCentury == null) {
            bVarYearOfCentury = super.yearOfCentury();
        }
        this.iYearOfCentury = bVarYearOfCentury;
        org.joda.time.b bVarCenturyOfEra = aVar.H;
        if (bVarCenturyOfEra == null) {
            bVarCenturyOfEra = super.centuryOfEra();
        }
        this.iCenturyOfEra = bVarCenturyOfEra;
        org.joda.time.b bVarEra = aVar.I;
        if (bVarEra == null) {
            bVarEra = super.era();
        }
        this.iEra = bVarEra;
        org.joda.time.a aVar3 = this.iBase;
        int i11 = 0;
        if (aVar3 != null) {
            int i12 = ((this.iHourOfDay == aVar3.hourOfDay() && this.iMinuteOfHour == this.iBase.minuteOfHour() && this.iSecondOfMinute == this.iBase.secondOfMinute() && this.iMillisOfSecond == this.iBase.millisOfSecond()) ? 1 : 0) | (this.iMillisOfDay == this.iBase.millisOfDay() ? 2 : 0);
            if (this.iYear == this.iBase.year() && this.iMonthOfYear == this.iBase.monthOfYear() && this.iDayOfMonth == this.iBase.dayOfMonth()) {
                i11 = 4;
            }
            i11 |= i12;
        }
        this.iBaseFlags = i11;
    }

    protected abstract void assemble(a aVar);

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d centuries() {
        return this.iCenturies;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b centuryOfEra() {
        return this.iCenturyOfEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b clockhourOfDay() {
        return this.iClockhourOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b clockhourOfHalfday() {
        return this.iClockhourOfHalfday;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b dayOfMonth() {
        return this.iDayOfMonth;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b dayOfWeek() {
        return this.iDayOfWeek;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b dayOfYear() {
        return this.iDayOfYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d days() {
        return this.iDays;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b era() {
        return this.iEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d eras() {
        return this.iEras;
    }

    protected final org.joda.time.a getBase() {
        return this.iBase;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        org.joda.time.a aVar = this.iBase;
        return (aVar == null || (this.iBaseFlags & 6) != 6) ? super.getDateTimeMillis(i11, i12, i13, i14) : aVar.getDateTimeMillis(i11, i12, i13, i14);
    }

    protected final Object getParam() {
        return this.iParam;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public DateTimeZone getZone() {
        org.joda.time.a aVar = this.iBase;
        if (aVar != null) {
            return aVar.getZone();
        }
        return null;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b halfdayOfDay() {
        return this.iHalfdayOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d halfdays() {
        return this.iHalfdays;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b hourOfDay() {
        return this.iHourOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b hourOfHalfday() {
        return this.iHourOfHalfday;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d hours() {
        return this.iHours;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d millis() {
        return this.iMillis;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b millisOfDay() {
        return this.iMillisOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b millisOfSecond() {
        return this.iMillisOfSecond;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b minuteOfDay() {
        return this.iMinuteOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b minuteOfHour() {
        return this.iMinuteOfHour;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d minutes() {
        return this.iMinutes;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b monthOfYear() {
        return this.iMonthOfYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d months() {
        return this.iMonths;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b secondOfDay() {
        return this.iSecondOfDay;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b secondOfMinute() {
        return this.iSecondOfMinute;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d seconds() {
        return this.iSeconds;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b weekOfWeekyear() {
        return this.iWeekOfWeekyear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d weeks() {
        return this.iWeeks;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b weekyear() {
        return this.iWeekyear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b weekyearOfCentury() {
        return this.iWeekyearOfCentury;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d weekyears() {
        return this.iWeekyears;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b year() {
        return this.iYear;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b yearOfCentury() {
        return this.iYearOfCentury;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.b yearOfEra() {
        return this.iYearOfEra;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public final org.joda.time.d years() {
        return this.iYears;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(int i11, int i12, int i13, int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        org.joda.time.a aVar = this.iBase;
        if (aVar != null && (this.iBaseFlags & 5) == 5) {
            return aVar.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        }
        return super.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
    public long getDateTimeMillis(long j11, int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        org.joda.time.a aVar = this.iBase;
        if (aVar != null && (this.iBaseFlags & 1) == 1) {
            return aVar.getDateTimeMillis(j11, i11, i12, i13, i14);
        }
        return super.getDateTimeMillis(j11, i11, i12, i13, i14);
    }
}
