package org.apache.commons.lang3.time;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.FieldPosition;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes8.dex */
public class FastDatePrinter implements Serializable {
    public static final int FULL = 0;
    public static final int LONG = 1;
    private static final int MAX_DIGITS = 10;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static final ConcurrentMap<i, String> cTimeZoneDisplayCache = new ConcurrentHashMap(7);
    private static final long serialVersionUID = 1;
    private final Locale mLocale;
    private transient int mMaxLengthEstimate;
    private final String mPattern;
    private transient f[] mRules;
    private final TimeZone mTimeZone;

    private static class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f84820a;

        a(char c11) {
            this.f84820a = c11;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f84820a);
        }
    }

    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f84821a;

        b(d dVar) {
            this.f84821a = dVar;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84821a.a();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void b(Appendable appendable, int i11) throws IOException {
            this.f84821a.b(appendable, i11);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int i11 = calendar.get(7);
            this.f84821a.b(appendable, i11 != 1 ? i11 - 1 : 7);
        }
    }

    private static class c implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final c f84822b = new c(3);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f84823c = new c(5);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f84824d = new c(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f84825a;

        c(int i11) {
            this.f84825a = i11;
        }

        static c d(int i11) {
            if (i11 == 1) {
                return f84822b;
            }
            if (i11 == 2) {
                return f84823c;
            }
            if (i11 == 3) {
                return f84824d;
            }
            throw new IllegalArgumentException("invalid number of X");
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84825a;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int i11 = calendar.get(15) + calendar.get(16);
            if (i11 == 0) {
                appendable.append("Z");
                return;
            }
            if (i11 < 0) {
                appendable.append('-');
                i11 = -i11;
            } else {
                appendable.append('+');
            }
            int i12 = i11 / 3600000;
            FastDatePrinter.appendDigits(appendable, i12);
            int i13 = this.f84825a;
            if (i13 < 5) {
                return;
            }
            if (i13 == 6) {
                appendable.append(':');
            }
            FastDatePrinter.appendDigits(appendable, (i11 / 60000) - (i12 * 60));
        }
    }

    private interface d extends f {
        void b(Appendable appendable, int i11) throws IOException;
    }

    private static class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84827b;

        e(int i11, int i12) {
            if (i12 < 3) {
                throw new IllegalArgumentException();
            }
            this.f84826a = i11;
            this.f84827b = i12;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84827b;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public final void b(Appendable appendable, int i11) throws IOException {
            FastDatePrinter.appendFullDigits(appendable, i11, this.f84827b);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            b(appendable, calendar.get(this.f84826a));
        }
    }

    private interface f {
        int a();

        void c(Appendable appendable, Calendar calendar) throws IOException;
    }

    private static class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f84828a;

        g(String str) {
            this.f84828a = str;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84828a.length();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f84828a);
        }
    }

    private static class h implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f84830b;

        h(int i11, String[] strArr) {
            this.f84829a = i11;
            this.f84830b = strArr;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            int length = this.f84830b.length;
            int i11 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return i11;
                }
                int length2 = this.f84830b[length].length();
                if (length2 > i11) {
                    i11 = length2;
                }
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            appendable.append(this.f84830b[calendar.get(this.f84829a)]);
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeZone f84831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f84833c;

        i(TimeZone timeZone, boolean z11, int i11, Locale locale) {
            this.f84831a = timeZone;
            if (z11) {
                this.f84832b = Integer.MIN_VALUE | i11;
            } else {
                this.f84832b = i11;
            }
            this.f84833c = locale;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return this.f84831a.equals(iVar.f84831a) && this.f84832b == iVar.f84832b && this.f84833c.equals(iVar.f84833c);
        }

        public int hashCode() {
            return (((this.f84832b * 31) + this.f84833c.hashCode()) * 31) + this.f84831a.hashCode();
        }
    }

    private static class j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Locale f84834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f84836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f84837d;

        j(TimeZone timeZone, Locale locale, int i11) {
            this.f84834a = locale;
            this.f84835b = i11;
            this.f84836c = FastDatePrinter.getTimeZoneDisplay(timeZone, false, i11, locale);
            this.f84837d = FastDatePrinter.getTimeZoneDisplay(timeZone, true, i11, locale);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return Math.max(this.f84836c.length(), this.f84837d.length());
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            TimeZone timeZone = calendar.getTimeZone();
            if (calendar.get(16) == 0) {
                appendable.append(FastDatePrinter.getTimeZoneDisplay(timeZone, false, this.f84835b, this.f84834a));
            } else {
                appendable.append(FastDatePrinter.getTimeZoneDisplay(timeZone, true, this.f84835b, this.f84834a));
            }
        }
    }

    private static class k implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final k f84838b = new k(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final k f84839c = new k(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f84840a;

        k(boolean z11) {
            this.f84840a = z11;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 5;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int i11 = calendar.get(15) + calendar.get(16);
            if (i11 < 0) {
                appendable.append('-');
                i11 = -i11;
            } else {
                appendable.append('+');
            }
            int i12 = i11 / 3600000;
            FastDatePrinter.appendDigits(appendable, i12);
            if (this.f84840a) {
                appendable.append(':');
            }
            FastDatePrinter.appendDigits(appendable, (i11 / 60000) - (i12 * 60));
        }
    }

    private static class l implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f84841a;

        l(d dVar) {
            this.f84841a = dVar;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84841a.a();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void b(Appendable appendable, int i11) throws IOException {
            this.f84841a.b(appendable, i11);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int leastMaximum = calendar.get(10);
            if (leastMaximum == 0) {
                leastMaximum = calendar.getLeastMaximum(10) + 1;
            }
            this.f84841a.b(appendable, leastMaximum);
        }
    }

    private static class m implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f84842a;

        m(d dVar) {
            this.f84842a = dVar;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84842a.a();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void b(Appendable appendable, int i11) throws IOException {
            this.f84842a.b(appendable, i11);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            int maximum = calendar.get(11);
            if (maximum == 0) {
                maximum = calendar.getMaximum(11) + 1;
            }
            this.f84842a.b(appendable, maximum);
        }
    }

    private static class n implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f84843a = new n();

        n() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public final void b(Appendable appendable, int i11) throws IOException {
            FastDatePrinter.appendDigits(appendable, i11);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            b(appendable, calendar.get(2) + 1);
        }
    }

    private static class o implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84844a;

        o(int i11) {
            this.f84844a = i11;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public final void b(Appendable appendable, int i11) throws IOException {
            if (i11 < 100) {
                FastDatePrinter.appendDigits(appendable, i11);
            } else {
                FastDatePrinter.appendFullDigits(appendable, i11, 2);
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            b(appendable, calendar.get(this.f84844a));
        }
    }

    private static class p implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f84845a = new p();

        p() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public final void b(Appendable appendable, int i11) throws IOException {
            FastDatePrinter.appendDigits(appendable, i11);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            b(appendable, calendar.get(1) % 100);
        }
    }

    private static class q implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f84846a = new q();

        q() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public final void b(Appendable appendable, int i11) throws IOException {
            if (i11 < 10) {
                appendable.append((char) (i11 + 48));
            } else {
                FastDatePrinter.appendDigits(appendable, i11);
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            b(appendable, calendar.get(2) + 1);
        }
    }

    private static class r implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84847a;

        r(int i11) {
            this.f84847a = i11;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return 4;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public final void b(Appendable appendable, int i11) throws IOException {
            if (i11 < 10) {
                appendable.append((char) (i11 + 48));
            } else if (i11 < 100) {
                FastDatePrinter.appendDigits(appendable, i11);
            } else {
                FastDatePrinter.appendFullDigits(appendable, i11, 1);
            }
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            b(appendable, calendar.get(this.f84847a));
        }
    }

    private static class s implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f84848a;

        s(d dVar) {
            this.f84848a = dVar;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public int a() {
            return this.f84848a.a();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void b(Appendable appendable, int i11) throws IOException {
            this.f84848a.b(appendable, i11);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.f
        public void c(Appendable appendable, Calendar calendar) throws IOException {
            this.f84848a.b(appendable, calendar.getWeekYear());
        }
    }

    protected FastDatePrinter(String str, TimeZone timeZone, Locale locale) {
        this.mPattern = str;
        this.mTimeZone = timeZone;
        this.mLocale = locale;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendDigits(Appendable appendable, int i11) throws IOException {
        appendable.append((char) ((i11 / 10) + 48));
        appendable.append((char) ((i11 % 10) + 48));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendFullDigits(Appendable appendable, int i11, int i12) throws IOException {
        if (i11 < 10000) {
            int i13 = i11 < 1000 ? i11 < 100 ? i11 < 10 ? 1 : 2 : 3 : 4;
            for (int i14 = i12 - i13; i14 > 0; i14--) {
                appendable.append('0');
            }
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            return;
                        }
                        appendable.append((char) ((i11 / 1000) + 48));
                        i11 %= 1000;
                    }
                    if (i11 >= 100) {
                        appendable.append((char) ((i11 / 100) + 48));
                        i11 %= 100;
                    } else {
                        appendable.append('0');
                    }
                }
                if (i11 >= 10) {
                    appendable.append((char) ((i11 / 10) + 48));
                    i11 %= 10;
                } else {
                    appendable.append('0');
                }
            }
            appendable.append((char) (i11 + 48));
            return;
        }
        char[] cArr = new char[10];
        int i15 = 0;
        while (i11 != 0) {
            cArr[i15] = (char) ((i11 % 10) + 48);
            i11 /= 10;
            i15++;
        }
        while (i15 < i12) {
            appendable.append('0');
            i12--;
        }
        while (true) {
            i15--;
            if (i15 < 0) {
                return;
            } else {
                appendable.append(cArr[i15]);
            }
        }
    }

    private String applyRulesToString(Calendar calendar) {
        return ((StringBuilder) applyRules(calendar, new StringBuilder(this.mMaxLengthEstimate))).toString();
    }

    static String getTimeZoneDisplay(TimeZone timeZone, boolean z11, int i11, Locale locale) {
        i iVar = new i(timeZone, z11, i11, locale);
        ConcurrentMap<i, String> concurrentMap = cTimeZoneDisplayCache;
        String str = concurrentMap.get(iVar);
        if (str != null) {
            return str;
        }
        String displayName = timeZone.getDisplayName(z11, i11, locale);
        String strPutIfAbsent = concurrentMap.putIfAbsent(iVar, displayName);
        return strPutIfAbsent != null ? strPutIfAbsent : displayName;
    }

    private void init() {
        List<f> pattern = parsePattern();
        f[] fVarArr = (f[]) pattern.toArray(new f[pattern.size()]);
        this.mRules = fVarArr;
        int length = fVarArr.length;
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

    private Calendar newCalendar() {
        return Calendar.getInstance(this.mTimeZone, this.mLocale);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init();
    }

    @Deprecated
    protected StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        return (StringBuffer) applyRules(calendar, stringBuffer);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDatePrinter)) {
            return false;
        }
        FastDatePrinter fastDatePrinter = (FastDatePrinter) obj;
        return this.mPattern.equals(fastDatePrinter.mPattern) && this.mTimeZone.equals(fastDatePrinter.mTimeZone) && this.mLocale.equals(fastDatePrinter.mLocale);
    }

    @Deprecated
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
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unknown class: ");
        sb2.append(obj == null ? "<null>" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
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

    public int hashCode() {
        return this.mPattern.hashCode() + ((this.mTimeZone.hashCode() + (this.mLocale.hashCode() * 13)) * 13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v6, types: [org.apache.commons.lang3.time.FastDatePrinter$d] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.util.List<org.apache.commons.lang3.time.FastDatePrinter.f> parsePattern() {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FastDatePrinter.parsePattern():java.util.List");
    }

    protected String parseToken(String str, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i11);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb2.append('\'');
            boolean z11 = false;
            while (i11 < length) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 != '\'') {
                    if (!z11 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i11--;
                        break;
                    }
                    sb2.append(cCharAt2);
                } else {
                    int i12 = i11 + 1;
                    if (i12 >= length || str.charAt(i12) != '\'') {
                        z11 = !z11;
                    } else {
                        sb2.append(cCharAt2);
                        i11 = i12;
                    }
                }
                i11++;
            }
        } else {
            sb2.append(cCharAt);
            while (true) {
                int i13 = i11 + 1;
                if (i13 >= length || str.charAt(i13) != cCharAt) {
                    break;
                }
                sb2.append(cCharAt);
                i11 = i13;
            }
        }
        iArr[0] = i11;
        return sb2.toString();
    }

    protected d selectNumberRule(int i11, int i12) {
        return i12 != 1 ? i12 != 2 ? new e(i11, i12) : new o(i11) : new r(i11);
    }

    public String toString() {
        return "FastDatePrinter[" + this.mPattern + SSLClient.COMMA + this.mLocale + SSLClient.COMMA + this.mTimeZone.getID() + "]";
    }

    private <B extends Appendable> B applyRules(Calendar calendar, B b11) {
        try {
            for (f fVar : this.mRules) {
                fVar.c(b11, calendar);
            }
        } catch (IOException e11) {
            gh0.b.b(e11);
        }
        return b11;
    }

    String format(Object obj) {
        if (obj instanceof Date) {
            return format((Date) obj);
        }
        if (obj instanceof Calendar) {
            return format((Calendar) obj);
        }
        if (obj instanceof Long) {
            return format(((Long) obj).longValue());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unknown class: ");
        sb2.append(obj == null ? "<null>" : obj.getClass().getName());
        throw new IllegalArgumentException(sb2.toString());
    }

    public String format(long j11) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTimeInMillis(j11);
        return applyRulesToString(calendarNewCalendar);
    }

    public String format(Date date) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTime(date);
        return applyRulesToString(calendarNewCalendar);
    }

    public String format(Calendar calendar) {
        return ((StringBuilder) format(calendar, new StringBuilder(this.mMaxLengthEstimate))).toString();
    }

    public StringBuffer format(long j11, StringBuffer stringBuffer) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTimeInMillis(j11);
        return (StringBuffer) applyRules(calendarNewCalendar, stringBuffer);
    }

    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTime(date);
        return (StringBuffer) applyRules(calendarNewCalendar, stringBuffer);
    }

    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        return format(calendar.getTime(), stringBuffer);
    }

    public <B extends Appendable> B format(long j11, B b11) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTimeInMillis(j11);
        return (B) applyRules(calendarNewCalendar, b11);
    }

    public <B extends Appendable> B format(Date date, B b11) {
        Calendar calendarNewCalendar = newCalendar();
        calendarNewCalendar.setTime(date);
        return (B) applyRules(calendarNewCalendar, b11);
    }

    public <B extends Appendable> B format(Calendar calendar, B b11) {
        if (!calendar.getTimeZone().equals(this.mTimeZone)) {
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.mTimeZone);
        }
        return (B) applyRules(calendar, b11);
    }
}
