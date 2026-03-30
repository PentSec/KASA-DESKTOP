package org.apache.commons.lang.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class FastDateFormat extends Format {
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static String cDefaultPattern = null;
    private static final long serialVersionUID = 1;
    private final Locale mLocale;
    private final boolean mLocaleForced;
    private transient int mMaxLengthEstimate;
    private final String mPattern;
    private transient e[] mRules;
    private final TimeZone mTimeZone;
    private final boolean mTimeZoneForced;
    private static final Map cInstanceCache = new HashMap(7);
    private static final Map cDateInstanceCache = new HashMap(7);
    private static final Map cTimeInstanceCache = new HashMap(7);
    private static final Map cDateTimeInstanceCache = new HashMap(7);
    private static final Map cTimeZoneDisplayCache = new HashMap(7);

    private static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f84671a;

        a(char c11) {
            this.f84671a = c11;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 1;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f84671a);
        }
    }

    private interface b extends e {
        void b(StringBuffer stringBuffer, int i11);
    }

    private static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84673b;

        c(int i11, int i12) {
            if (i12 < 3) {
                throw new IllegalArgumentException();
            }
            this.f84672a = i11;
            this.f84673b = i12;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 4;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public final void b(StringBuffer stringBuffer, int i11) {
            int length;
            if (i11 < 100) {
                int i12 = this.f84673b;
                while (true) {
                    i12--;
                    if (i12 < 2) {
                        stringBuffer.append((char) ((i11 / 10) + 48));
                        stringBuffer.append((char) ((i11 % 10) + 48));
                        return;
                    }
                    stringBuffer.append('0');
                }
            } else {
                if (i11 < 1000) {
                    length = 3;
                } else {
                    org.apache.commons.lang.g.b(i11 > -1, "Negative values should not be possible", i11);
                    length = Integer.toString(i11).length();
                }
                int i13 = this.f84673b;
                while (true) {
                    i13--;
                    if (i13 < length) {
                        stringBuffer.append(Integer.toString(i11));
                        return;
                    }
                    stringBuffer.append('0');
                }
            }
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            b(stringBuffer, calendar.get(this.f84672a));
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f84674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f84675b;

        public d(Object obj, Object obj2) {
            this.f84674a = obj;
            this.f84675b = obj2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            Object obj2 = this.f84674a;
            if (obj2 != null ? obj2.equals(dVar.f84674a) : dVar.f84674a == null) {
                Object obj3 = this.f84675b;
                Object obj4 = dVar.f84675b;
                if (obj3 == null) {
                    if (obj4 == null) {
                        return true;
                    }
                } else if (obj3.equals(obj4)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f84674a;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f84675b;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[");
            stringBuffer.append(this.f84674a);
            stringBuffer.append(':');
            stringBuffer.append(this.f84675b);
            stringBuffer.append(']');
            return stringBuffer.toString();
        }
    }

    private interface e {
        int a();

        void c(StringBuffer stringBuffer, Calendar calendar);
    }

    private static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f84676a;

        f(String str) {
            this.f84676a = str;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return this.f84676a.length();
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f84676a);
        }
    }

    private static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f84678b;

        g(int i11, String[] strArr) {
            this.f84677a = i11;
            this.f84678b = strArr;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            int length = this.f84678b.length;
            int i11 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return i11;
                }
                int length2 = this.f84678b[length].length();
                if (length2 > i11) {
                    i11 = length2;
                }
            }
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f84678b[calendar.get(this.f84677a)]);
        }
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeZone f84679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f84681c;

        h(TimeZone timeZone, boolean z11, int i11, Locale locale) {
            this.f84679a = timeZone;
            this.f84680b = z11 ? i11 | Integer.MIN_VALUE : i11;
            this.f84681c = locale;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f84679a.equals(hVar.f84679a) && this.f84680b == hVar.f84680b && this.f84681c.equals(hVar.f84681c);
        }

        public int hashCode() {
            return (this.f84680b * 31) + this.f84681c.hashCode();
        }
    }

    private static class i implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeZone f84682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f84683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f84684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f84685d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f84686e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f84687f;

        i(TimeZone timeZone, boolean z11, Locale locale, int i11) {
            this.f84682a = timeZone;
            this.f84683b = z11;
            this.f84684c = locale;
            this.f84685d = i11;
            if (z11) {
                this.f84686e = FastDateFormat.getTimeZoneDisplay(timeZone, false, i11, locale);
                this.f84687f = FastDateFormat.getTimeZoneDisplay(timeZone, true, i11, locale);
            } else {
                this.f84686e = null;
                this.f84687f = null;
            }
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return this.f84683b ? Math.max(this.f84686e.length(), this.f84687f.length()) : this.f84685d == 0 ? 4 : 40;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            if (this.f84683b) {
                if (!this.f84682a.useDaylightTime() || calendar.get(16) == 0) {
                    stringBuffer.append(this.f84686e);
                    return;
                } else {
                    stringBuffer.append(this.f84687f);
                    return;
                }
            }
            TimeZone timeZone = calendar.getTimeZone();
            if (!timeZone.useDaylightTime() || calendar.get(16) == 0) {
                stringBuffer.append(FastDateFormat.getTimeZoneDisplay(timeZone, false, this.f84685d, this.f84684c));
            } else {
                stringBuffer.append(FastDateFormat.getTimeZoneDisplay(timeZone, true, this.f84685d, this.f84684c));
            }
        }
    }

    private static class j implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final j f84688b = new j(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final j f84689c = new j(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f84690a;

        j(boolean z11) {
            this.f84690a = z11;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 5;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            int i11 = calendar.get(15) + calendar.get(16);
            if (i11 < 0) {
                stringBuffer.append('-');
                i11 = -i11;
            } else {
                stringBuffer.append('+');
            }
            int i12 = i11 / 3600000;
            stringBuffer.append((char) ((i12 / 10) + 48));
            stringBuffer.append((char) ((i12 % 10) + 48));
            if (this.f84690a) {
                stringBuffer.append(':');
            }
            int i13 = (i11 / 60000) - (i12 * 60);
            stringBuffer.append((char) ((i13 / 10) + 48));
            stringBuffer.append((char) ((i13 % 10) + 48));
        }
    }

    private static class k implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f84691a;

        k(b bVar) {
            this.f84691a = bVar;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return this.f84691a.a();
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public void b(StringBuffer stringBuffer, int i11) {
            this.f84691a.b(stringBuffer, i11);
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            int leastMaximum = calendar.get(10);
            if (leastMaximum == 0) {
                leastMaximum = calendar.getLeastMaximum(10) + 1;
            }
            this.f84691a.b(stringBuffer, leastMaximum);
        }
    }

    private static class l implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f84692a;

        l(b bVar) {
            this.f84692a = bVar;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return this.f84692a.a();
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public void b(StringBuffer stringBuffer, int i11) {
            this.f84692a.b(stringBuffer, i11);
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            int maximum = calendar.get(11);
            if (maximum == 0) {
                maximum = calendar.getMaximum(11) + 1;
            }
            this.f84692a.b(stringBuffer, maximum);
        }
    }

    private static class m implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f84693a = new m();

        m() {
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public final void b(StringBuffer stringBuffer, int i11) {
            stringBuffer.append((char) ((i11 / 10) + 48));
            stringBuffer.append((char) ((i11 % 10) + 48));
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            b(stringBuffer, calendar.get(2) + 1);
        }
    }

    private static class n implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84694a;

        n(int i11) {
            this.f84694a = i11;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public final void b(StringBuffer stringBuffer, int i11) {
            if (i11 >= 100) {
                stringBuffer.append(Integer.toString(i11));
            } else {
                stringBuffer.append((char) ((i11 / 10) + 48));
                stringBuffer.append((char) ((i11 % 10) + 48));
            }
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            b(stringBuffer, calendar.get(this.f84694a));
        }
    }

    private static class o implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f84695a = new o();

        o() {
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public final void b(StringBuffer stringBuffer, int i11) {
            stringBuffer.append((char) ((i11 / 10) + 48));
            stringBuffer.append((char) ((i11 % 10) + 48));
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            b(stringBuffer, calendar.get(1) % 100);
        }
    }

    private static class p implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f84696a = new p();

        p() {
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public final void b(StringBuffer stringBuffer, int i11) {
            if (i11 < 10) {
                stringBuffer.append((char) (i11 + 48));
            } else {
                stringBuffer.append((char) ((i11 / 10) + 48));
                stringBuffer.append((char) ((i11 % 10) + 48));
            }
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            b(stringBuffer, calendar.get(2) + 1);
        }
    }

    private static class q implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84697a;

        q(int i11) {
            this.f84697a = i11;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public int a() {
            return 4;
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.b
        public final void b(StringBuffer stringBuffer, int i11) {
            if (i11 < 10) {
                stringBuffer.append((char) (i11 + 48));
            } else if (i11 >= 100) {
                stringBuffer.append(Integer.toString(i11));
            } else {
                stringBuffer.append((char) ((i11 / 10) + 48));
                stringBuffer.append((char) ((i11 % 10) + 48));
            }
        }

        @Override // org.apache.commons.lang.time.FastDateFormat.e
        public void c(StringBuffer stringBuffer, Calendar calendar) {
            b(stringBuffer, calendar.get(this.f84697a));
        }
    }

    protected FastDateFormat(String str, TimeZone timeZone, Locale locale) {
        if (str == null) {
            throw new IllegalArgumentException("The pattern must not be null");
        }
        this.mPattern = str;
        this.mTimeZoneForced = timeZone != null;
        this.mTimeZone = timeZone == null ? TimeZone.getDefault() : timeZone;
        this.mLocaleForced = locale != null;
        this.mLocale = locale == null ? Locale.getDefault() : locale;
    }

    public static FastDateFormat getDateInstance(int i11) {
        return getDateInstance(i11, null, null);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12) {
        return getDateTimeInstance(i11, i12, null, null);
    }

    private static synchronized String getDefaultPattern() {
        if (cDefaultPattern == null) {
            cDefaultPattern = new SimpleDateFormat().toPattern();
        }
        return cDefaultPattern;
    }

    public static FastDateFormat getInstance() {
        return getInstance(getDefaultPattern(), null, null);
    }

    public static FastDateFormat getTimeInstance(int i11) {
        return getTimeInstance(i11, null, null);
    }

    static synchronized String getTimeZoneDisplay(TimeZone timeZone, boolean z11, int i11, Locale locale) {
        String displayName;
        h hVar = new h(timeZone, z11, i11, locale);
        Map map = cTimeZoneDisplayCache;
        displayName = (String) map.get(hVar);
        if (displayName == null) {
            displayName = timeZone.getDisplayName(z11, i11, locale);
            map.put(hVar, displayName);
        }
        return displayName;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init();
    }

    protected StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        for (e eVar : this.mRules) {
            eVar.c(stringBuffer, calendar);
        }
        return stringBuffer;
    }

    public boolean equals(Object obj) {
        TimeZone timeZone;
        TimeZone timeZone2;
        Locale locale;
        Locale locale2;
        if (!(obj instanceof FastDateFormat)) {
            return false;
        }
        FastDateFormat fastDateFormat = (FastDateFormat) obj;
        String str = this.mPattern;
        String str2 = fastDateFormat.mPattern;
        return (str == str2 || str.equals(str2)) && ((timeZone = this.mTimeZone) == (timeZone2 = fastDateFormat.mTimeZone) || timeZone.equals(timeZone2)) && (((locale = this.mLocale) == (locale2 = fastDateFormat.mLocale) || locale.equals(locale2)) && this.mTimeZoneForced == fastDateFormat.mTimeZoneForced && this.mLocaleForced == fastDateFormat.mLocaleForced);
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (obj instanceof Date) {
            return format((Date) obj, stringBuffer);
        }
        if (obj instanceof Calendar) {
            return format((Calendar) obj, stringBuffer);
        }
        if (obj instanceof Long) {
            return format(((Long) obj).longValue(), stringBuffer);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("Unknown class: ");
        stringBuffer2.append(obj == null ? "<null>" : obj.getClass().getName());
        throw new IllegalArgumentException(stringBuffer2.toString());
    }

    public Locale getLocale() {
        return this.mLocale;
    }

    public int getMaxLengthEstimate() {
        return this.mMaxLengthEstimate;
    }

    public String getPattern() {
        return this.mPattern;
    }

    public TimeZone getTimeZone() {
        return this.mTimeZone;
    }

    public boolean getTimeZoneOverridesCalendar() {
        return this.mTimeZoneForced;
    }

    public int hashCode() {
        return this.mPattern.hashCode() + 0 + this.mTimeZone.hashCode() + (this.mTimeZoneForced ? 1 : 0) + this.mLocale.hashCode() + (this.mLocaleForced ? 1 : 0);
    }

    protected void init() {
        List pattern = parsePattern();
        e[] eVarArr = (e[]) pattern.toArray(new e[pattern.size()]);
        this.mRules = eVarArr;
        int length = eVarArr.length;
        int iA = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.mMaxLengthEstimate = iA;
                return;
            }
            iA += this.mRules[length].a();
        }
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        parsePosition.setIndex(0);
        parsePosition.setErrorIndex(0);
        return null;
    }

    protected List parsePattern() {
        int i11;
        Object objSelectNumberRule;
        Object iVar;
        Object aVar;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.mLocale);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.mPattern.length();
        int[] iArr = new int[1];
        int i12 = 0;
        int i13 = 0;
        while (i13 < length) {
            iArr[i12] = i13;
            String token = parseToken(this.mPattern, iArr);
            int i14 = iArr[i12];
            int length2 = token.length();
            if (length2 == 0) {
                return arrayList;
            }
            char cCharAt = token.charAt(i12);
            if (cCharAt == 'y') {
                i11 = 0;
                objSelectNumberRule = length2 >= 4 ? selectNumberRule(1, length2) : o.f84695a;
            } else if (cCharAt != 'z') {
                switch (cCharAt) {
                    case '\'':
                        String strSubstring = token.substring(1);
                        aVar = strSubstring.length() == 1 ? new a(strSubstring.charAt(0)) : new f(strSubstring);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'K':
                        aVar = selectNumberRule(10, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'M':
                        if (length2 >= 4) {
                            objSelectNumberRule = new g(2, months);
                        } else if (length2 == 3) {
                            objSelectNumberRule = new g(2, shortMonths);
                        } else {
                            aVar = length2 == 2 ? m.f84693a : p.f84696a;
                            objSelectNumberRule = aVar;
                        }
                        i11 = 0;
                        break;
                    case 'S':
                        aVar = selectNumberRule(14, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'W':
                        aVar = selectNumberRule(4, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'Z':
                        aVar = length2 == 1 ? j.f84689c : j.f84688b;
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'a':
                        aVar = new g(9, amPmStrings);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'd':
                        aVar = selectNumberRule(5, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'h':
                        aVar = new k(selectNumberRule(10, length2));
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'k':
                        objSelectNumberRule = new l(selectNumberRule(11, length2));
                        i11 = 0;
                        break;
                    case 'm':
                        aVar = selectNumberRule(12, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 's':
                        aVar = selectNumberRule(13, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    case 'w':
                        aVar = selectNumberRule(3, length2);
                        objSelectNumberRule = aVar;
                        i11 = 0;
                        break;
                    default:
                        switch (cCharAt) {
                            case 'D':
                                aVar = selectNumberRule(6, length2);
                                objSelectNumberRule = aVar;
                                i11 = 0;
                                break;
                            case 'E':
                                aVar = new g(7, length2 < 4 ? shortWeekdays : weekdays);
                                objSelectNumberRule = aVar;
                                i11 = 0;
                                break;
                            case 'F':
                                aVar = selectNumberRule(8, length2);
                                objSelectNumberRule = aVar;
                                i11 = 0;
                                break;
                            case 'G':
                                iVar = new g(0, eras);
                                i11 = 0;
                                objSelectNumberRule = iVar;
                                break;
                            case 'H':
                                aVar = selectNumberRule(11, length2);
                                objSelectNumberRule = aVar;
                                i11 = 0;
                                break;
                            default:
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("Illegal pattern component: ");
                                stringBuffer.append(token);
                                throw new IllegalArgumentException(stringBuffer.toString());
                        }
                        break;
                }
            } else if (length2 >= 4) {
                objSelectNumberRule = new i(this.mTimeZone, this.mTimeZoneForced, this.mLocale, 1);
                i11 = 0;
            } else {
                i11 = 0;
                iVar = new i(this.mTimeZone, this.mTimeZoneForced, this.mLocale, 0);
                objSelectNumberRule = iVar;
            }
            arrayList.add(objSelectNumberRule);
            i13 = i14 + 1;
            i12 = i11;
        }
        return arrayList;
    }

    protected String parseToken(String str, int[] iArr) {
        fh0.b bVar = new fh0.b();
        int i11 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i11);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            bVar.d('\'');
            boolean z11 = false;
            while (i11 < length) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 != '\'') {
                    if (!z11 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i11--;
                        break;
                    }
                    bVar.d(cCharAt2);
                } else {
                    int i12 = i11 + 1;
                    if (i12 >= length || str.charAt(i12) != '\'') {
                        z11 = !z11;
                    } else {
                        bVar.d(cCharAt2);
                        i11 = i12;
                    }
                }
                i11++;
            }
        } else {
            bVar.d(cCharAt);
            while (true) {
                int i13 = i11 + 1;
                if (i13 >= length || str.charAt(i13) != cCharAt) {
                    break;
                }
                bVar.d(cCharAt);
                i11 = i13;
            }
        }
        iArr[0] = i11;
        return bVar.toString();
    }

    protected b selectNumberRule(int i11, int i12) {
        return i12 != 1 ? i12 != 2 ? new c(i11, i12) : new n(i11) : new q(i11);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("FastDateFormat[");
        stringBuffer.append(this.mPattern);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public static FastDateFormat getDateInstance(int i11, Locale locale) {
        return getDateInstance(i11, null, locale);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12, Locale locale) {
        return getDateTimeInstance(i11, i12, null, locale);
    }

    public static FastDateFormat getInstance(String str) {
        return getInstance(str, null, null);
    }

    public static FastDateFormat getTimeInstance(int i11, Locale locale) {
        return getTimeInstance(i11, null, locale);
    }

    public static FastDateFormat getDateInstance(int i11, TimeZone timeZone) {
        return getDateInstance(i11, timeZone, null);
    }

    public static FastDateFormat getDateTimeInstance(int i11, int i12, TimeZone timeZone) {
        return getDateTimeInstance(i11, i12, timeZone, null);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone) {
        return getInstance(str, timeZone, null);
    }

    public static FastDateFormat getTimeInstance(int i11, TimeZone timeZone) {
        return getTimeInstance(i11, timeZone, null);
    }

    public static synchronized FastDateFormat getDateInstance(int i11, TimeZone timeZone, Locale locale) {
        FastDateFormat fastDateFormat;
        Object num = new Integer(i11);
        if (timeZone != null) {
            num = new d(num, timeZone);
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        d dVar = new d(num, locale);
        Map map = cDateInstanceCache;
        fastDateFormat = (FastDateFormat) map.get(dVar);
        if (fastDateFormat == null) {
            try {
                fastDateFormat = getInstance(((SimpleDateFormat) DateFormat.getDateInstance(i11, locale)).toPattern(), timeZone, locale);
                map.put(dVar, fastDateFormat);
            } catch (ClassCastException unused) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("No date pattern for locale: ");
                stringBuffer.append(locale);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
        return fastDateFormat;
    }

    public static synchronized FastDateFormat getDateTimeInstance(int i11, int i12, TimeZone timeZone, Locale locale) {
        FastDateFormat fastDateFormat;
        d dVar = new d(new Integer(i11), new Integer(i12));
        if (timeZone != null) {
            dVar = new d(dVar, timeZone);
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        d dVar2 = new d(dVar, locale);
        Map map = cDateTimeInstanceCache;
        fastDateFormat = (FastDateFormat) map.get(dVar2);
        if (fastDateFormat == null) {
            try {
                fastDateFormat = getInstance(((SimpleDateFormat) DateFormat.getDateTimeInstance(i11, i12, locale)).toPattern(), timeZone, locale);
                map.put(dVar2, fastDateFormat);
            } catch (ClassCastException unused) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("No date time pattern for locale: ");
                stringBuffer.append(locale);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
        return fastDateFormat;
    }

    public static FastDateFormat getInstance(String str, Locale locale) {
        return getInstance(str, null, locale);
    }

    public static synchronized FastDateFormat getTimeInstance(int i11, TimeZone timeZone, Locale locale) {
        FastDateFormat fastDateFormat;
        Object num = new Integer(i11);
        if (timeZone != null) {
            num = new d(num, timeZone);
        }
        if (locale != null) {
            num = new d(num, locale);
        }
        Map map = cTimeInstanceCache;
        fastDateFormat = (FastDateFormat) map.get(num);
        if (fastDateFormat == null) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            try {
                fastDateFormat = getInstance(((SimpleDateFormat) DateFormat.getTimeInstance(i11, locale)).toPattern(), timeZone, locale);
                map.put(num, fastDateFormat);
            } catch (ClassCastException unused) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("No date pattern for locale: ");
                stringBuffer.append(locale);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
        return fastDateFormat;
    }

    public static synchronized FastDateFormat getInstance(String str, TimeZone timeZone, Locale locale) {
        FastDateFormat fastDateFormat;
        fastDateFormat = new FastDateFormat(str, timeZone, locale);
        Map map = cInstanceCache;
        FastDateFormat fastDateFormat2 = (FastDateFormat) map.get(fastDateFormat);
        if (fastDateFormat2 == null) {
            fastDateFormat.init();
            map.put(fastDateFormat, fastDateFormat);
        } else {
            fastDateFormat = fastDateFormat2;
        }
        return fastDateFormat;
    }

    public String format(long j11) {
        return format(new Date(j11));
    }

    public String format(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.mTimeZone, this.mLocale);
        gregorianCalendar.setTime(date);
        return applyRules(gregorianCalendar, new StringBuffer(this.mMaxLengthEstimate)).toString();
    }

    public String format(Calendar calendar) {
        return format(calendar, new StringBuffer(this.mMaxLengthEstimate)).toString();
    }

    public StringBuffer format(long j11, StringBuffer stringBuffer) {
        return format(new Date(j11), stringBuffer);
    }

    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.mTimeZone);
        gregorianCalendar.setTime(date);
        return applyRules(gregorianCalendar, stringBuffer);
    }

    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        if (this.mTimeZoneForced) {
            calendar.getTime();
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.mTimeZone);
        }
        return applyRules(calendar, stringBuffer);
    }
}
