package org.apache.commons.lang3.time;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public class FastDateParser implements Serializable {
    private static final long serialVersionUID = 3;
    private final int century;
    private final Locale locale;
    private final String pattern;
    private transient List<m> patterns;
    private final int startYear;
    private final TimeZone timeZone;
    static final Locale JAPANESE_IMPERIAL = new Locale("ja", "JP", "JP");
    private static final Comparator<String> LONGER_FIRST_LOWERCASE = new a();
    private static final ConcurrentMap<Locale, l>[] caches = new ConcurrentMap[17];
    private static final l ABBREVIATED_YEAR_STRATEGY = new b(1);
    private static final l NUMBER_MONTH_STRATEGY = new c(2);
    private static final l LITERAL_YEAR_STRATEGY = new j(1);
    private static final l WEEK_OF_YEAR_STRATEGY = new j(3);
    private static final l WEEK_OF_MONTH_STRATEGY = new j(4);
    private static final l DAY_OF_YEAR_STRATEGY = new j(6);
    private static final l DAY_OF_MONTH_STRATEGY = new j(5);
    private static final l DAY_OF_WEEK_STRATEGY = new d(7);
    private static final l DAY_OF_WEEK_IN_MONTH_STRATEGY = new j(8);
    private static final l HOUR_OF_DAY_STRATEGY = new j(11);
    private static final l HOUR24_OF_DAY_STRATEGY = new e(11);
    private static final l HOUR12_STRATEGY = new f(10);
    private static final l HOUR_STRATEGY = new j(10);
    private static final l MINUTE_STRATEGY = new j(12);
    private static final l SECOND_STRATEGY = new j(13);
    private static final l MILLISECOND_STRATEGY = new j(14);

    class a implements Comparator<String> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str2.compareTo(str);
        }
    }

    class b extends j {
        b(int i11) {
            super(i11);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.j
        int c(FastDateParser fastDateParser, int i11) {
            return i11 < 100 ? fastDateParser.adjustYear(i11) : i11;
        }
    }

    class c extends j {
        c(int i11) {
            super(i11);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.j
        int c(FastDateParser fastDateParser, int i11) {
            return i11 - 1;
        }
    }

    class d extends j {
        d(int i11) {
            super(i11);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.j
        int c(FastDateParser fastDateParser, int i11) {
            if (i11 == 7) {
                return 1;
            }
            return 1 + i11;
        }
    }

    class e extends j {
        e(int i11) {
            super(i11);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.j
        int c(FastDateParser fastDateParser, int i11) {
            if (i11 == 24) {
                return 0;
            }
            return i11;
        }
    }

    class f extends j {
        f(int i11) {
            super(i11);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.j
        int c(FastDateParser fastDateParser, int i11) {
            if (i11 == 12) {
                return 0;
            }
            return i11;
        }
    }

    private static class g extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Locale f84803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<String, Integer> f84804d;

        g(int i11, Calendar calendar, Locale locale) {
            super(null);
            this.f84802b = i11;
            this.f84803c = locale;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("((?iu)");
            this.f84804d = FastDateParser.appendDisplayNames(calendar, locale, i11, sb2);
            sb2.setLength(sb2.length() - 1);
            sb2.append(")");
            d(sb2);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.k
        void e(FastDateParser fastDateParser, Calendar calendar, String str) {
            String lowerCase = str.toLowerCase(this.f84803c);
            Integer num = this.f84804d.get(lowerCase);
            if (num == null) {
                num = this.f84804d.get(lowerCase + '.');
            }
            calendar.set(this.f84802b, num.intValue());
        }
    }

    private static class h extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f84805a;

        h(String str) {
            super(null);
            this.f84805a = str;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.l
        boolean a() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.l
        boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i11) {
            for (int i12 = 0; i12 < this.f84805a.length(); i12++) {
                int index = parsePosition.getIndex() + i12;
                if (index == str.length()) {
                    parsePosition.setErrorIndex(index);
                    return false;
                }
                if (this.f84805a.charAt(i12) != str.charAt(index)) {
                    parsePosition.setErrorIndex(index);
                    return false;
                }
            }
            parsePosition.setIndex(this.f84805a.length() + parsePosition.getIndex());
            return true;
        }
    }

    private static class i extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final l f84806b = new i("(Z|(?:[+-]\\d{2}))");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final l f84807c = new i("(Z|(?:[+-]\\d{2}\\d{2}))");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final l f84808d = new i("(Z|(?:[+-]\\d{2}(?::)\\d{2}))");

        i(String str) {
            super(null);
            c(str);
        }

        static l g(int i11) {
            if (i11 == 1) {
                return f84806b;
            }
            if (i11 == 2) {
                return f84807c;
            }
            if (i11 == 3) {
                return f84808d;
            }
            throw new IllegalArgumentException("invalid number of X");
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.k
        void e(FastDateParser fastDateParser, Calendar calendar, String str) {
            calendar.setTimeZone(org.apache.commons.lang3.time.a.a(str));
        }
    }

    private static abstract class k extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Pattern f84810a;

        private k() {
            super(null);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.l
        boolean a() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.l
        boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i11) {
            Matcher matcher = this.f84810a.matcher(str.substring(parsePosition.getIndex()));
            if (!matcher.lookingAt()) {
                parsePosition.setErrorIndex(parsePosition.getIndex());
                return false;
            }
            parsePosition.setIndex(parsePosition.getIndex() + matcher.end(1));
            e(fastDateParser, calendar, matcher.group(1));
            return true;
        }

        void c(String str) {
            this.f84810a = Pattern.compile(str);
        }

        void d(StringBuilder sb2) {
            c(sb2.toString());
        }

        abstract void e(FastDateParser fastDateParser, Calendar calendar, String str);

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    private static abstract class l {
        private l() {
        }

        boolean a() {
            return false;
        }

        abstract boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i11);

        /* synthetic */ l(a aVar) {
            this();
        }
    }

    private static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l f84811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84812b;

        m(l lVar, int i11) {
            this.f84811a = lVar;
            this.f84812b = i11;
        }

        int a(ListIterator<m> listIterator) {
            if (!this.f84811a.a() || !listIterator.hasNext()) {
                return 0;
            }
            l lVar = listIterator.next().f84811a;
            listIterator.previous();
            if (lVar.a()) {
                return this.f84812b;
            }
            return 0;
        }
    }

    private class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f84813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84814b;

        n(Calendar calendar) {
            this.f84813a = calendar;
        }

        private m b(char c11) {
            int i11 = this.f84814b;
            do {
                int i12 = this.f84814b + 1;
                this.f84814b = i12;
                if (i12 >= FastDateParser.this.pattern.length()) {
                    break;
                }
            } while (FastDateParser.this.pattern.charAt(this.f84814b) == c11);
            int i13 = this.f84814b - i11;
            return new m(FastDateParser.this.getStrategy(c11, i13, this.f84813a), i13);
        }

        private m c() {
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = false;
            while (this.f84814b < FastDateParser.this.pattern.length()) {
                char cCharAt = FastDateParser.this.pattern.charAt(this.f84814b);
                if (!z11 && FastDateParser.isFormatLetter(cCharAt)) {
                    break;
                }
                if (cCharAt == '\'') {
                    int i11 = this.f84814b + 1;
                    this.f84814b = i11;
                    if (i11 == FastDateParser.this.pattern.length() || FastDateParser.this.pattern.charAt(this.f84814b) != '\'') {
                        z11 = !z11;
                    }
                }
                this.f84814b++;
                sb2.append(cCharAt);
            }
            if (z11) {
                throw new IllegalArgumentException("Unterminated quote");
            }
            String string = sb2.toString();
            return new m(new h(string), string.length());
        }

        m a() {
            if (this.f84814b >= FastDateParser.this.pattern.length()) {
                return null;
            }
            char cCharAt = FastDateParser.this.pattern.charAt(this.f84814b);
            return FastDateParser.isFormatLetter(cCharAt) ? b(cCharAt) : c();
        }
    }

    static class o extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Locale f84816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<String, a> f84817c;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TimeZone f84818a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f84819b;

            a(TimeZone timeZone, boolean z11) {
                this.f84818a = timeZone;
                this.f84819b = z11 ? timeZone.getDSTSavings() : 0;
            }
        }

        o(Locale locale) {
            super(null);
            this.f84817c = new HashMap();
            this.f84816b = locale;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("((?iu)[+-]\\d{4}|GMT[+-]\\d{1,2}:\\d{2}");
            TreeSet<String> treeSet = new TreeSet(FastDateParser.LONGER_FIRST_LOWERCASE);
            for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
                String str = strArr[0];
                if (!str.equalsIgnoreCase("GMT")) {
                    TimeZone timeZone = TimeZone.getTimeZone(str);
                    a aVar = new a(timeZone, false);
                    a aVar2 = aVar;
                    for (int i11 = 1; i11 < strArr.length; i11++) {
                        if (i11 == 3) {
                            aVar2 = new a(timeZone, true);
                        } else if (i11 == 5) {
                            aVar2 = aVar;
                        }
                        String str2 = strArr[i11];
                        if (str2 != null) {
                            String lowerCase = str2.toLowerCase(locale);
                            if (treeSet.add(lowerCase)) {
                                this.f84817c.put(lowerCase, aVar2);
                            }
                        }
                    }
                }
            }
            for (String str3 : treeSet) {
                sb2.append('|');
                FastDateParser.simpleQuote(sb2, str3);
            }
            sb2.append(")");
            d(sb2);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.k
        void e(FastDateParser fastDateParser, Calendar calendar, String str) {
            TimeZone timeZoneA = org.apache.commons.lang3.time.a.a(str);
            if (timeZoneA != null) {
                calendar.setTimeZone(timeZoneA);
                return;
            }
            String lowerCase = str.toLowerCase(this.f84816b);
            a aVar = this.f84817c.get(lowerCase);
            if (aVar == null) {
                aVar = this.f84817c.get(lowerCase + '.');
            }
            calendar.set(16, aVar.f84819b);
            calendar.set(15, aVar.f84818a.getRawOffset());
        }
    }

    protected FastDateParser(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int adjustYear(int i11) {
        int i12 = this.century + i11;
        return i11 >= this.startYear ? i12 : i12 + 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Integer> appendDisplayNames(Calendar calendar, Locale locale, int i11, StringBuilder sb2) {
        HashMap map = new HashMap();
        Map<String, Integer> displayNames = calendar.getDisplayNames(i11, 0, locale);
        TreeSet treeSet = new TreeSet(LONGER_FIRST_LOWERCASE);
        for (Map.Entry<String, Integer> entry : displayNames.entrySet()) {
            String lowerCase = entry.getKey().toLowerCase(locale);
            if (treeSet.add(lowerCase)) {
                map.put(lowerCase, entry.getValue());
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            simpleQuote(sb2, (String) it.next()).append('|');
        }
        return map;
    }

    private static ConcurrentMap<Locale, l> getCache(int i11) {
        ConcurrentMap<Locale, l> concurrentMap;
        ConcurrentMap<Locale, l>[] concurrentMapArr = caches;
        synchronized (concurrentMapArr) {
            if (concurrentMapArr[i11] == null) {
                concurrentMapArr[i11] = new ConcurrentHashMap(3);
            }
            concurrentMap = concurrentMapArr[i11];
        }
        return concurrentMap;
    }

    private l getLocaleSpecificStrategy(int i11, Calendar calendar) {
        ConcurrentMap<Locale, l> cache = getCache(i11);
        l oVar = cache.get(this.locale);
        if (oVar == null) {
            oVar = i11 == 15 ? new o(this.locale) : new g(i11, calendar, this.locale);
            l lVarPutIfAbsent = cache.putIfAbsent(this.locale, oVar);
            if (lVarPutIfAbsent != null) {
                return lVarPutIfAbsent;
            }
        }
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l getStrategy(char c11, int i11, Calendar calendar) {
        if (c11 != 'y') {
            if (c11 != 'z') {
                switch (c11) {
                    case 'D':
                        return DAY_OF_YEAR_STRATEGY;
                    case 'E':
                        return getLocaleSpecificStrategy(7, calendar);
                    case 'F':
                        return DAY_OF_WEEK_IN_MONTH_STRATEGY;
                    case 'G':
                        return getLocaleSpecificStrategy(0, calendar);
                    case 'H':
                        return HOUR_OF_DAY_STRATEGY;
                    default:
                        switch (c11) {
                            case 'K':
                                return HOUR_STRATEGY;
                            case 'M':
                                return i11 >= 3 ? getLocaleSpecificStrategy(2, calendar) : NUMBER_MONTH_STRATEGY;
                            case 'S':
                                return MILLISECOND_STRATEGY;
                            case 'a':
                                return getLocaleSpecificStrategy(9, calendar);
                            case 'd':
                                return DAY_OF_MONTH_STRATEGY;
                            case 'h':
                                return HOUR12_STRATEGY;
                            case 'k':
                                return HOUR24_OF_DAY_STRATEGY;
                            case 'm':
                                return MINUTE_STRATEGY;
                            case 's':
                                return SECOND_STRATEGY;
                            case 'u':
                                return DAY_OF_WEEK_STRATEGY;
                            case 'w':
                                return WEEK_OF_YEAR_STRATEGY;
                            default:
                                switch (c11) {
                                    case 'W':
                                        return WEEK_OF_MONTH_STRATEGY;
                                    case 'X':
                                        return i.g(i11);
                                    case 'Y':
                                        break;
                                    case 'Z':
                                        if (i11 == 2) {
                                            return i.f84808d;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Format '" + c11 + "' not supported");
                                }
                                break;
                        }
                        break;
                }
            }
            return getLocaleSpecificStrategy(15, calendar);
        }
        return i11 > 2 ? LITERAL_YEAR_STRATEGY : ABBREVIATED_YEAR_STRATEGY;
    }

    private void init(Calendar calendar) {
        this.patterns = new ArrayList();
        n nVar = new n(calendar);
        while (true) {
            m mVarA = nVar.a();
            if (mVarA == null) {
                return;
            } else {
                this.patterns.add(mVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isFormatLetter(char c11) {
        return (c11 >= 'A' && c11 <= 'Z') || (c11 >= 'a' && c11 <= 'z');
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(Calendar.getInstance(this.timeZone, this.locale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.StringBuilder simpleQuote(java.lang.StringBuilder r6, java.lang.String r7) {
        /*
            r0 = 0
        L1:
            int r1 = r7.length()
            r2 = 63
            r3 = 46
            if (r0 >= r1) goto L38
            char r1 = r7.charAt(r0)
            r4 = 36
            r5 = 92
            if (r1 == r4) goto L2f
            if (r1 == r3) goto L2f
            if (r1 == r2) goto L2f
            r2 = 94
            if (r1 == r2) goto L2f
            r2 = 91
            if (r1 == r2) goto L2f
            if (r1 == r5) goto L2f
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L2f
            r2 = 124(0x7c, float:1.74E-43)
            if (r1 == r2) goto L2f
            switch(r1) {
                case 40: goto L2f;
                case 41: goto L2f;
                case 42: goto L2f;
                case 43: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L32
        L2f:
            r6.append(r5)
        L32:
            r6.append(r1)
            int r0 = r0 + 1
            goto L1
        L38:
            int r7 = r6.length()
            int r7 = r7 + (-1)
            char r7 = r6.charAt(r7)
            if (r7 != r3) goto L47
            r6.append(r2)
        L47:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDateParser.simpleQuote(java.lang.StringBuilder, java.lang.String):java.lang.StringBuilder");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDateParser)) {
            return false;
        }
        FastDateParser fastDateParser = (FastDateParser) obj;
        return this.pattern.equals(fastDateParser.pattern) && this.timeZone.equals(fastDateParser.timeZone) && this.locale.equals(fastDateParser.locale);
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getPattern() {
        return this.pattern;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public int hashCode() {
        return this.pattern.hashCode() + ((this.timeZone.hashCode() + (this.locale.hashCode() * 13)) * 13);
    }

    public Date parse(String str) throws ParseException {
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = parse(str, parsePosition);
        if (date != null) {
            return date;
        }
        if (!this.locale.equals(JAPANESE_IMPERIAL)) {
            throw new ParseException("Unparseable date: " + str, parsePosition.getErrorIndex());
        }
        throw new ParseException("(The " + this.locale + " locale does not support dates before 1868 AD)\nUnparseable date: \"" + str, parsePosition.getErrorIndex());
    }

    public Object parseObject(String str) throws ParseException {
        return parse(str);
    }

    public String toString() {
        return "FastDateParser[" + this.pattern + SSLClient.COMMA + this.locale + SSLClient.COMMA + this.timeZone.getID() + "]";
    }

    protected FastDateParser(String str, TimeZone timeZone, Locale locale, Date date) {
        int i11;
        this.pattern = str;
        this.timeZone = timeZone;
        this.locale = locale;
        Calendar calendar = Calendar.getInstance(timeZone, locale);
        if (date != null) {
            calendar.setTime(date);
            i11 = calendar.get(1);
        } else if (locale.equals(JAPANESE_IMPERIAL)) {
            i11 = 0;
        } else {
            calendar.setTime(new Date());
            i11 = calendar.get(1) - 80;
        }
        int i12 = (i11 / 100) * 100;
        this.century = i12;
        this.startYear = i11 - i12;
        init(calendar);
    }

    public Object parseObject(String str, ParsePosition parsePosition) {
        return parse(str, parsePosition);
    }

    public Date parse(String str, ParsePosition parsePosition) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        calendar.clear();
        if (parse(str, parsePosition, calendar)) {
            return calendar.getTime();
        }
        return null;
    }

    public boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        ListIterator<m> listIterator = this.patterns.listIterator();
        while (listIterator.hasNext()) {
            m next = listIterator.next();
            if (!next.f84811a.b(this, calendar, str, parsePosition, next.a(listIterator))) {
                return false;
            }
        }
        return true;
    }

    private static class j extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84809a;

        j(int i11) {
            super(null);
            this.f84809a = i11;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.l
        boolean a() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.l
        boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i11) {
            int index = parsePosition.getIndex();
            int length = str.length();
            if (i11 == 0) {
                while (index < length && Character.isWhitespace(str.charAt(index))) {
                    index++;
                }
                parsePosition.setIndex(index);
            } else {
                int i12 = i11 + index;
                if (length > i12) {
                    length = i12;
                }
            }
            while (index < length && Character.isDigit(str.charAt(index))) {
                index++;
            }
            if (parsePosition.getIndex() == index) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            int i13 = Integer.parseInt(str.substring(parsePosition.getIndex(), index));
            parsePosition.setIndex(index);
            calendar.set(this.f84809a, c(fastDateParser, i13));
            return true;
        }

        int c(FastDateParser fastDateParser, int i11) {
            return i11;
        }
    }
}
