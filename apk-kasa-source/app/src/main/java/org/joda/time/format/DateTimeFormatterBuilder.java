package org.joda.time.format;

import androidx.work.WorkRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;
import org.joda.time.field.MillisDurationField;

/* JADX INFO: loaded from: classes8.dex */
public class DateTimeFormatterBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<Object> f85620a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f85621b;

    enum TimeZoneId implements org.joda.time.format.m, org.joda.time.format.k {
        INSTANCE;

        static final int MAX_LENGTH;
        static final int MAX_PREFIX_LENGTH;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final List<String> f85622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Map<String, List<String>> f85623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final List<String> f85624c = new ArrayList();

        static {
            ArrayList<String> arrayList = new ArrayList(DateTimeZone.getAvailableIDs());
            f85622a = arrayList;
            Collections.sort(arrayList);
            f85623b = new HashMap();
            int iMax = 0;
            int iMax2 = 0;
            for (String str : arrayList) {
                int iIndexOf = str.indexOf(47);
                if (iIndexOf >= 0) {
                    iIndexOf = iIndexOf < str.length() ? iIndexOf + 1 : iIndexOf;
                    iMax2 = Math.max(iMax2, iIndexOf);
                    String strSubstring = str.substring(0, iIndexOf + 1);
                    String strSubstring2 = str.substring(iIndexOf);
                    Map<String, List<String>> map = f85623b;
                    if (!map.containsKey(strSubstring)) {
                        map.put(strSubstring, new ArrayList());
                    }
                    map.get(strSubstring).add(strSubstring2);
                } else {
                    f85624c.add(str);
                }
                iMax = Math.max(iMax, str.length());
            }
            MAX_LENGTH = iMax;
            MAX_PREFIX_LENGTH = iMax2;
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            String string;
            int length;
            List<String> list = f85624c;
            int length2 = charSequence.length();
            int iMin = Math.min(length2, MAX_PREFIX_LENGTH + i11);
            int i12 = i11;
            while (true) {
                if (i12 >= iMin) {
                    string = "";
                    length = i11;
                    break;
                }
                if (charSequence.charAt(i12) == '/') {
                    int i13 = i12 + 1;
                    string = charSequence.subSequence(i11, i13).toString();
                    length = string.length() + i11;
                    list = f85623b.get(i12 < length2 ? string + charSequence.charAt(i13) : string);
                    if (list == null) {
                        return ~i11;
                    }
                } else {
                    i12++;
                }
            }
            String str = null;
            for (int i14 = 0; i14 < list.size(); i14++) {
                String str2 = list.get(i14);
                if (DateTimeFormatterBuilder.Z(charSequence, length, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i11;
            }
            dVar.z(DateTimeZone.forID(string + str));
            return length + str.length();
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(dateTimeZone != null ? dateTimeZone.getID() : "");
        }
    }

    static class a implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f85626a;

        a(char c11) {
            this.f85626a = c11;
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return 1;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return 1;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            char upperCase;
            char upperCase2;
            if (i11 >= charSequence.length()) {
                return ~i11;
            }
            char cCharAt = charSequence.charAt(i11);
            char c11 = this.f85626a;
            return (cCharAt == c11 || (upperCase = Character.toUpperCase(cCharAt)) == (upperCase2 = Character.toUpperCase(c11)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) ? i11 + 1 : ~i11;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.f85626a);
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            appendable.append(this.f85626a);
        }
    }

    static class c extends g {
        protected c(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            super(dateTimeFieldType, i11, z11, i11);
        }

        @Override // org.joda.time.format.DateTimeFormatterBuilder.f, org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            int i12;
            char cCharAt;
            int into = super.parseInto(dVar, charSequence, i11);
            if (into < 0 || into == (i12 = this.f85637b + i11)) {
                return into;
            }
            if (this.f85638c && ((cCharAt = charSequence.charAt(i11)) == '-' || cCharAt == '+')) {
                i12++;
            }
            return into > i12 ? ~(i12 + 1) : into < i12 ? ~into : into;
        }
    }

    static class d implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DateTimeFieldType f85631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f85632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f85633c;

        protected d(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
            this.f85631a = dateTimeFieldType;
            i12 = i12 > 18 ? 18 : i12;
            this.f85632b = i11;
            this.f85633c = i12;
        }

        private long[] a(long j11, org.joda.time.b bVar) {
            long j12;
            long unitMillis = bVar.getDurationField().getUnitMillis();
            int i11 = this.f85633c;
            while (true) {
                switch (i11) {
                    case 1:
                        j12 = 10;
                        break;
                    case 2:
                        j12 = 100;
                        break;
                    case 3:
                        j12 = 1000;
                        break;
                    case 4:
                        j12 = WorkRequest.MIN_BACKOFF_MILLIS;
                        break;
                    case 5:
                        j12 = 100000;
                        break;
                    case 6:
                        j12 = 1000000;
                        break;
                    case 7:
                        j12 = 10000000;
                        break;
                    case 8:
                        j12 = 100000000;
                        break;
                    case 9:
                        j12 = 1000000000;
                        break;
                    case 10:
                        j12 = 10000000000L;
                        break;
                    case 11:
                        j12 = 100000000000L;
                        break;
                    case 12:
                        j12 = 1000000000000L;
                        break;
                    case 13:
                        j12 = 10000000000000L;
                        break;
                    case 14:
                        j12 = 100000000000000L;
                        break;
                    case 15:
                        j12 = 1000000000000000L;
                        break;
                    case 16:
                        j12 = 10000000000000000L;
                        break;
                    case 17:
                        j12 = 100000000000000000L;
                        break;
                    case 18:
                        j12 = 1000000000000000000L;
                        break;
                    default:
                        j12 = 1;
                        break;
                }
                if ((unitMillis * j12) / j12 == unitMillis) {
                    return new long[]{(j11 * j12) / unitMillis, i11};
                }
                i11--;
            }
        }

        protected void b(Appendable appendable, long j11, org.joda.time.a aVar) throws IOException {
            org.joda.time.b field = this.f85631a.getField(aVar);
            int i11 = this.f85632b;
            try {
                long jRemainder = field.remainder(j11);
                if (jRemainder != 0) {
                    long[] jArrA = a(jRemainder, field);
                    long j12 = jArrA[0];
                    int i12 = (int) jArrA[1];
                    String string = (2147483647L & j12) == j12 ? Integer.toString((int) j12) : Long.toString(j12);
                    int length = string.length();
                    while (length < i12) {
                        appendable.append('0');
                        i11--;
                        i12--;
                    }
                    if (i11 < i12) {
                        while (i11 < i12 && length > 1 && string.charAt(length - 1) == '0') {
                            i12--;
                            length--;
                        }
                        if (length < string.length()) {
                            for (int i13 = 0; i13 < length; i13++) {
                                appendable.append(string.charAt(i13));
                            }
                            return;
                        }
                    }
                    appendable.append(string);
                    return;
                }
                while (true) {
                    i11--;
                    if (i11 < 0) {
                        return;
                    } else {
                        appendable.append('0');
                    }
                }
            } catch (RuntimeException unused) {
                DateTimeFormatterBuilder.R(appendable, i11);
            }
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85633c;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85633c;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            org.joda.time.b field = this.f85631a.getField(dVar.n());
            int iMin = Math.min(this.f85633c, charSequence.length() - i11);
            long unitMillis = field.getDurationField().getUnitMillis() * 10;
            long j11 = 0;
            int i12 = 0;
            while (i12 < iMin) {
                char cCharAt = charSequence.charAt(i11 + i12);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i12++;
                unitMillis /= 10;
                j11 += ((long) (cCharAt - '0')) * unitMillis;
            }
            long j12 = j11 / 10;
            if (i12 == 0) {
                return ~i11;
            }
            if (j12 > 2147483647L) {
                return ~i11;
            }
            dVar.u(new org.joda.time.field.g(DateTimeFieldType.millisOfSecond(), MillisDurationField.INSTANCE, field.getDurationField()), (int) j12);
            return i11 + i12;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            b(appendable, j11, aVar);
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            b(appendable, kVar.getChronology().set(kVar, 0L), kVar.getChronology());
        }
    }

    static class e implements org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.joda.time.format.k[] f85634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85635b;

        e(org.joda.time.format.k[] kVarArr) {
            int iEstimateParsedLength;
            this.f85634a = kVarArr;
            int length = kVarArr.length;
            int i11 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    this.f85635b = i11;
                    return;
                }
                org.joda.time.format.k kVar = kVarArr[length];
                if (kVar != null && (iEstimateParsedLength = kVar.estimateParsedLength()) > i11) {
                    i11 = iEstimateParsedLength;
                }
            }
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85635b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        
            if (r6 > r12) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
        
            if (r6 != r12) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
        
            if (r3 == false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
        
            return ~r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
        
            if (r4 == null) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
        
            r10.t(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x004f, code lost:
        
            return r6;
         */
        @Override // org.joda.time.format.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int parseInto(org.joda.time.format.d r10, java.lang.CharSequence r11, int r12) {
            /*
                r9 = this;
                org.joda.time.format.k[] r0 = r9.f85634a
                int r1 = r0.length
                java.lang.Object r2 = r10.x()
                r3 = 0
                r4 = 0
                r6 = r12
                r7 = r6
                r5 = r3
            Lc:
                if (r5 >= r1) goto L41
                r8 = r0[r5]
                if (r8 != 0) goto L17
                if (r6 > r12) goto L15
                return r12
            L15:
                r3 = 1
                goto L41
            L17:
                int r8 = r8.parseInto(r10, r11, r12)
                if (r8 < r12) goto L35
                if (r8 <= r6) goto L3b
                int r4 = r11.length()
                if (r8 >= r4) goto L34
                int r4 = r5 + 1
                if (r4 >= r1) goto L34
                r4 = r0[r4]
                if (r4 != 0) goto L2e
                goto L34
            L2e:
                java.lang.Object r4 = r10.x()
                r6 = r8
                goto L3b
            L34:
                return r8
            L35:
                if (r8 >= 0) goto L3b
                int r8 = ~r8
                if (r8 <= r7) goto L3b
                r7 = r8
            L3b:
                r10.t(r2)
                int r5 = r5 + 1
                goto Lc
            L41:
                if (r6 > r12) goto L4a
                if (r6 != r12) goto L48
                if (r3 == 0) goto L48
                goto L4a
            L48:
                int r10 = ~r7
                return r10
            L4a:
                if (r4 == 0) goto L4f
                r10.t(r4)
            L4f:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.DateTimeFormatterBuilder.e.parseInto(org.joda.time.format.d, java.lang.CharSequence, int):int");
        }
    }

    static abstract class f implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final DateTimeFieldType f85636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f85637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final boolean f85638c;

        f(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            this.f85636a = dateTimeFieldType;
            this.f85637b = i11;
            this.f85638c = z11;
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85637b;
        }

        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            int i12;
            int i13;
            char cCharAt;
            int iMin = Math.min(this.f85637b, charSequence.length() - i11);
            int i14 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (i14 < iMin) {
                int i15 = i11 + i14;
                char cCharAt2 = charSequence.charAt(i15);
                if (i14 == 0 && ((cCharAt2 == '-' || cCharAt2 == '+') && this.f85638c)) {
                    boolean z13 = cCharAt2 == '-';
                    boolean z14 = cCharAt2 == '+';
                    int i16 = i14 + 1;
                    if (i16 >= iMin || (cCharAt = charSequence.charAt(i15 + 1)) < '0' || cCharAt > '9') {
                        boolean z15 = z13;
                        z12 = z14;
                        z11 = z15;
                        break;
                    }
                    iMin = Math.min(iMin + 1, charSequence.length() - i11);
                    i14 = i16;
                    boolean z16 = z13;
                    z12 = z14;
                    z11 = z16;
                } else {
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    i14++;
                }
            }
            if (i14 == 0) {
                return ~i11;
            }
            if (i14 < 9) {
                int i17 = (z11 || z12) ? i11 + 1 : i11;
                int i18 = i17 + 1;
                try {
                    int iCharAt = charSequence.charAt(i17) - '0';
                    i12 = i11 + i14;
                    while (i18 < i12) {
                        int i19 = (iCharAt << 3) + (iCharAt << 1);
                        int i21 = i18 + 1;
                        int iCharAt2 = (i19 + charSequence.charAt(i18)) - 48;
                        i18 = i21;
                        iCharAt = iCharAt2;
                    }
                    i13 = z11 ? -iCharAt : iCharAt;
                } catch (StringIndexOutOfBoundsException unused) {
                    return ~i11;
                }
            } else if (z12) {
                i12 = i11 + i14;
                i13 = Integer.parseInt(charSequence.subSequence(i11 + 1, i12).toString());
            } else {
                int i22 = i11 + i14;
                i13 = Integer.parseInt(charSequence.subSequence(i11, i22).toString());
                i12 = i22;
            }
            dVar.v(this.f85636a, i13);
            return i12;
        }
    }

    static class h implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85640a;

        h(String str) {
            this.f85640a = str;
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85640a.length();
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85640a.length();
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            return DateTimeFormatterBuilder.a0(charSequence, i11, this.f85640a) ? i11 + this.f85640a.length() : ~i11;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.f85640a);
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            appendable.append(this.f85640a);
        }
    }

    static class j implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, DateTimeZone> f85644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85645b;

        j(int i11, Map<String, DateTimeZone> map) {
            this.f85645b = i11;
            this.f85644a = map;
        }

        private String a(long j11, DateTimeZone dateTimeZone, Locale locale) {
            if (dateTimeZone == null) {
                return "";
            }
            int i11 = this.f85645b;
            return i11 != 0 ? i11 != 1 ? "" : dateTimeZone.getShortName(j11, locale) : dateTimeZone.getName(j11, locale);
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85645b == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85645b == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            Map<String, DateTimeZone> mapE = this.f85644a;
            if (mapE == null) {
                mapE = org.joda.time.c.e();
            }
            String str = null;
            for (String str2 : mapE.keySet()) {
                if (DateTimeFormatterBuilder.Z(charSequence, i11, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i11;
            }
            dVar.z(mapE.get(str));
            return i11 + str.length();
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(a(j11 - ((long) i11), dateTimeZone, locale));
        }
    }

    static class k implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f85647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f85648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f85649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f85650e;

        k(String str, String str2, boolean z11, int i11, int i12) {
            this.f85646a = str;
            this.f85647b = str2;
            this.f85648c = z11;
            if (i11 <= 0 || i12 < i11) {
                throw new IllegalArgumentException();
            }
            if (i11 > 4) {
                i11 = 4;
                i12 = 4;
            }
            this.f85649d = i11;
            this.f85650e = i12;
        }

        private int a(CharSequence charSequence, int i11, int i12) {
            int i13 = 0;
            for (int iMin = Math.min(charSequence.length() - i11, i12); iMin > 0; iMin--) {
                char cCharAt = charSequence.charAt(i11 + i13);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i13++;
            }
            return i13;
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            int i11 = this.f85649d;
            int i12 = (i11 + 1) << 1;
            if (this.f85648c) {
                i12 += i11 - 1;
            }
            String str = this.f85646a;
            return (str == null || str.length() <= i12) ? i12 : this.f85646a.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
        @Override // org.joda.time.format.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int parseInto(org.joda.time.format.d r12, java.lang.CharSequence r13, int r14) {
            /*
                Method dump skipped, instruction units count: 294
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.DateTimeFormatterBuilder.k.parseInto(org.joda.time.format.d, java.lang.CharSequence, int):int");
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            String str;
            if (dateTimeZone == null) {
                return;
            }
            if (i11 == 0 && (str = this.f85646a) != null) {
                appendable.append(str);
                return;
            }
            if (i11 >= 0) {
                appendable.append('+');
            } else {
                appendable.append('-');
                i11 = -i11;
            }
            int i12 = i11 / 3600000;
            org.joda.time.format.h.a(appendable, i12, 2);
            if (this.f85650e == 1) {
                return;
            }
            int i13 = i11 - (i12 * 3600000);
            if (i13 != 0 || this.f85649d > 1) {
                int i14 = i13 / 60000;
                if (this.f85648c) {
                    appendable.append(':');
                }
                org.joda.time.format.h.a(appendable, i14, 2);
                if (this.f85650e == 2) {
                    return;
                }
                int i15 = i13 - (i14 * 60000);
                if (i15 != 0 || this.f85649d > 2) {
                    int i16 = i15 / 1000;
                    if (this.f85648c) {
                        appendable.append(':');
                    }
                    org.joda.time.format.h.a(appendable, i16, 2);
                    if (this.f85650e == 3) {
                        return;
                    }
                    int i17 = i15 - (i16 * 1000);
                    if (i17 != 0 || this.f85649d > 3) {
                        if (this.f85648c) {
                            appendable.append('.');
                        }
                        org.joda.time.format.h.a(appendable, i17, 3);
                    }
                }
            }
        }
    }

    static void R(Appendable appendable, int i11) throws IOException {
        while (true) {
            i11--;
            if (i11 < 0) {
                return;
            } else {
                appendable.append((char) 65533);
            }
        }
    }

    private void X(org.joda.time.format.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("No parser supplied");
        }
    }

    private void Y(org.joda.time.format.f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("No printer supplied");
        }
    }

    static boolean Z(CharSequence charSequence, int i11, String str) {
        int length = str.length();
        if (charSequence.length() - i11 < length) {
            return false;
        }
        for (int i12 = 0; i12 < length; i12++) {
            if (charSequence.charAt(i11 + i12) != str.charAt(i12)) {
                return false;
            }
        }
        return true;
    }

    static boolean a0(CharSequence charSequence, int i11, String str) {
        char upperCase;
        char upperCase2;
        int length = str.length();
        if (charSequence.length() - i11 < length) {
            return false;
        }
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = charSequence.charAt(i11 + i12);
            char cCharAt2 = str.charAt(i12);
            if (cCharAt != cCharAt2 && (upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    private Object b0() {
        Object bVar = this.f85621b;
        if (bVar == null) {
            if (this.f85620a.size() == 2) {
                Object obj = this.f85620a.get(0);
                Object obj2 = this.f85620a.get(1);
                if (obj == null) {
                    bVar = obj2;
                } else if (obj == obj2 || obj2 == null) {
                    bVar = obj;
                }
            }
            if (bVar == null) {
                bVar = new b(this.f85620a);
            }
            this.f85621b = bVar;
        }
        return bVar;
    }

    private boolean c0(Object obj) {
        return e0(obj) || d0(obj);
    }

    private DateTimeFormatterBuilder d(Object obj) {
        this.f85621b = null;
        this.f85620a.add(obj);
        this.f85620a.add(obj);
        return this;
    }

    private boolean d0(Object obj) {
        if (!(obj instanceof org.joda.time.format.k)) {
            return false;
        }
        if (obj instanceof b) {
            return ((b) obj).c();
        }
        return true;
    }

    private DateTimeFormatterBuilder e(org.joda.time.format.m mVar, org.joda.time.format.k kVar) {
        this.f85621b = null;
        this.f85620a.add(mVar);
        this.f85620a.add(kVar);
        return this;
    }

    private boolean e0(Object obj) {
        if (!(obj instanceof org.joda.time.format.m)) {
            return false;
        }
        if (obj instanceof b) {
            return ((b) obj).d();
        }
        return true;
    }

    public DateTimeFormatterBuilder A(int i11) {
        return n(DateTimeFieldType.minuteOfHour(), i11, 2);
    }

    public DateTimeFormatterBuilder B(int i11) {
        return n(DateTimeFieldType.monthOfYear(), i11, 2);
    }

    public DateTimeFormatterBuilder C() {
        return H(DateTimeFieldType.monthOfYear());
    }

    public DateTimeFormatterBuilder D() {
        return J(DateTimeFieldType.monthOfYear());
    }

    public DateTimeFormatterBuilder E(org.joda.time.format.c cVar) {
        X(cVar);
        return e(null, new e(new org.joda.time.format.k[]{org.joda.time.format.e.b(cVar), null}));
    }

    public DateTimeFormatterBuilder F(String str) {
        org.joda.time.format.a.a(this, str);
        return this;
    }

    public DateTimeFormatterBuilder G(int i11) {
        return n(DateTimeFieldType.secondOfMinute(), i11, 2);
    }

    public DateTimeFormatterBuilder H(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return d(new i(dateTimeFieldType, true));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public DateTimeFormatterBuilder I(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i12 < i11) {
            i12 = i11;
        }
        if (i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        return i11 <= 1 ? d(new m(dateTimeFieldType, i12, true)) : d(new g(dateTimeFieldType, i12, true, i11));
    }

    public DateTimeFormatterBuilder J(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return d(new i(dateTimeFieldType, false));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public DateTimeFormatterBuilder K() {
        TimeZoneId timeZoneId = TimeZoneId.INSTANCE;
        return e(timeZoneId, timeZoneId);
    }

    public DateTimeFormatterBuilder L() {
        return e(new j(0, null), null);
    }

    public DateTimeFormatterBuilder M(String str, String str2, boolean z11, int i11, int i12) {
        return d(new k(str, str2, z11, i11, i12));
    }

    public DateTimeFormatterBuilder N(String str, boolean z11, int i11, int i12) {
        return d(new k(str, str, z11, i11, i12));
    }

    public DateTimeFormatterBuilder O(Map<String, DateTimeZone> map) {
        j jVar = new j(1, map);
        return e(jVar, jVar);
    }

    public DateTimeFormatterBuilder P(int i11, boolean z11) {
        return d(new l(DateTimeFieldType.weekyear(), i11, z11));
    }

    public DateTimeFormatterBuilder Q(int i11, boolean z11) {
        return d(new l(DateTimeFieldType.year(), i11, z11));
    }

    public DateTimeFormatterBuilder S(int i11) {
        return n(DateTimeFieldType.weekOfWeekyear(), i11, 2);
    }

    public DateTimeFormatterBuilder T(int i11, int i12) {
        return I(DateTimeFieldType.weekyear(), i11, i12);
    }

    public DateTimeFormatterBuilder U(int i11, int i12) {
        return I(DateTimeFieldType.year(), i11, i12);
    }

    public DateTimeFormatterBuilder V(int i11, int i12) {
        return n(DateTimeFieldType.yearOfEra(), i11, i12);
    }

    public boolean W() {
        return c0(b0());
    }

    public DateTimeFormatterBuilder a(org.joda.time.format.b bVar) {
        if (bVar != null) {
            return e(bVar.d(), bVar.c());
        }
        throw new IllegalArgumentException("No formatter supplied");
    }

    public DateTimeFormatterBuilder b(org.joda.time.format.c cVar) {
        X(cVar);
        return e(null, org.joda.time.format.e.b(cVar));
    }

    public DateTimeFormatterBuilder c(org.joda.time.format.f fVar, org.joda.time.format.c[] cVarArr) {
        if (fVar != null) {
            Y(fVar);
        }
        if (cVarArr == null) {
            throw new IllegalArgumentException("No parsers supplied");
        }
        int length = cVarArr.length;
        int i11 = 0;
        if (length == 1) {
            if (cVarArr[0] != null) {
                return e(org.joda.time.format.g.a(fVar), org.joda.time.format.e.b(cVarArr[0]));
            }
            throw new IllegalArgumentException("No parser supplied");
        }
        org.joda.time.format.k[] kVarArr = new org.joda.time.format.k[length];
        while (i11 < length - 1) {
            org.joda.time.format.k kVarB = org.joda.time.format.e.b(cVarArr[i11]);
            kVarArr[i11] = kVarB;
            if (kVarB == null) {
                throw new IllegalArgumentException("Incomplete parser array");
            }
            i11++;
        }
        kVarArr[i11] = org.joda.time.format.e.b(cVarArr[i11]);
        return e(org.joda.time.format.g.a(fVar), new e(kVarArr));
    }

    public DateTimeFormatterBuilder f(int i11, int i12) {
        return I(DateTimeFieldType.centuryOfEra(), i11, i12);
    }

    public org.joda.time.format.b f0() {
        Object objB0 = b0();
        org.joda.time.format.m mVar = e0(objB0) ? (org.joda.time.format.m) objB0 : null;
        org.joda.time.format.k kVar = d0(objB0) ? (org.joda.time.format.k) objB0 : null;
        if (mVar == null && kVar == null) {
            throw new UnsupportedOperationException("Both printing and parsing not supported");
        }
        return new org.joda.time.format.b(mVar, kVar);
    }

    public DateTimeFormatterBuilder g(int i11) {
        return n(DateTimeFieldType.clockhourOfDay(), i11, 2);
    }

    public org.joda.time.format.c g0() {
        Object objB0 = b0();
        if (d0(objB0)) {
            return org.joda.time.format.l.b((org.joda.time.format.k) objB0);
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public DateTimeFormatterBuilder h(int i11) {
        return n(DateTimeFieldType.clockhourOfHalfday(), i11, 2);
    }

    public DateTimeFormatterBuilder i(int i11) {
        return n(DateTimeFieldType.dayOfMonth(), i11, 2);
    }

    public DateTimeFormatterBuilder j(int i11) {
        return n(DateTimeFieldType.dayOfWeek(), i11, 1);
    }

    public DateTimeFormatterBuilder k() {
        return H(DateTimeFieldType.dayOfWeek());
    }

    public DateTimeFormatterBuilder l() {
        return J(DateTimeFieldType.dayOfWeek());
    }

    public DateTimeFormatterBuilder m(int i11) {
        return n(DateTimeFieldType.dayOfYear(), i11, 3);
    }

    public DateTimeFormatterBuilder n(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i12 < i11) {
            i12 = i11;
        }
        if (i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        return i11 <= 1 ? d(new m(dateTimeFieldType, i12, false)) : d(new g(dateTimeFieldType, i12, false, i11));
    }

    public DateTimeFormatterBuilder o() {
        return J(DateTimeFieldType.era());
    }

    public DateTimeFormatterBuilder p(DateTimeFieldType dateTimeFieldType, int i11) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i11 > 0) {
            return d(new c(dateTimeFieldType, i11, false));
        }
        throw new IllegalArgumentException("Illegal number of digits: " + i11);
    }

    public DateTimeFormatterBuilder q(DateTimeFieldType dateTimeFieldType, int i11, int i12) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i12 < i11) {
            i12 = i11;
        }
        if (i11 < 0 || i12 <= 0) {
            throw new IllegalArgumentException();
        }
        return d(new d(dateTimeFieldType, i11, i12));
    }

    public DateTimeFormatterBuilder r(int i11, int i12) {
        return q(DateTimeFieldType.hourOfDay(), i11, i12);
    }

    public DateTimeFormatterBuilder s(int i11, int i12) {
        return q(DateTimeFieldType.minuteOfDay(), i11, i12);
    }

    public DateTimeFormatterBuilder t(int i11, int i12) {
        return q(DateTimeFieldType.secondOfDay(), i11, i12);
    }

    public DateTimeFormatterBuilder u() {
        return J(DateTimeFieldType.halfdayOfDay());
    }

    public DateTimeFormatterBuilder v(int i11) {
        return n(DateTimeFieldType.hourOfDay(), i11, 2);
    }

    public DateTimeFormatterBuilder w(int i11) {
        return n(DateTimeFieldType.hourOfHalfday(), i11, 2);
    }

    public DateTimeFormatterBuilder x(char c11) {
        return d(new a(c11));
    }

    public DateTimeFormatterBuilder y(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        int length = str.length();
        return length != 0 ? length != 1 ? d(new h(str)) : d(new a(str.charAt(0))) : this;
    }

    public DateTimeFormatterBuilder z(int i11) {
        return n(DateTimeFieldType.millisOfSecond(), i11, 3);
    }

    static class i implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Map<Locale, Map<DateTimeFieldType, Object[]>> f85641c = new ConcurrentHashMap();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DateTimeFieldType f85642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f85643b;

        i(DateTimeFieldType dateTimeFieldType, boolean z11) {
            this.f85642a = dateTimeFieldType;
            this.f85643b = z11;
        }

        private String a(long j11, org.joda.time.a aVar, Locale locale) {
            org.joda.time.b field = this.f85642a.getField(aVar);
            return this.f85643b ? field.getAsShortText(j11, locale) : field.getAsText(j11, locale);
        }

        private String b(org.joda.time.k kVar, Locale locale) {
            if (!kVar.isSupported(this.f85642a)) {
                return "�";
            }
            org.joda.time.b field = this.f85642a.getField(kVar.getChronology());
            return this.f85643b ? field.getAsShortText(kVar, locale) : field.getAsText(kVar, locale);
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85643b ? 6 : 20;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            int iIntValue;
            Map concurrentHashMap;
            Locale localeO = dVar.o();
            Map<DateTimeFieldType, Object[]> concurrentHashMap2 = f85641c.get(localeO);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap<>();
                f85641c.put(localeO, concurrentHashMap2);
            }
            Object[] objArr = concurrentHashMap2.get(this.f85642a);
            if (objArr == null) {
                concurrentHashMap = new ConcurrentHashMap(32);
                MutableDateTime.Property property = new MutableDateTime(0L, DateTimeZone.UTC).property(this.f85642a);
                int minimumValueOverall = property.getMinimumValueOverall();
                int maximumValueOverall = property.getMaximumValueOverall();
                if (maximumValueOverall - minimumValueOverall > 32) {
                    return ~i11;
                }
                iIntValue = property.getMaximumTextLength(localeO);
                while (minimumValueOverall <= maximumValueOverall) {
                    property.set(minimumValueOverall);
                    String asShortText = property.getAsShortText(localeO);
                    Boolean bool = Boolean.TRUE;
                    concurrentHashMap.put(asShortText, bool);
                    concurrentHashMap.put(property.getAsShortText(localeO).toLowerCase(localeO), bool);
                    concurrentHashMap.put(property.getAsShortText(localeO).toUpperCase(localeO), bool);
                    concurrentHashMap.put(property.getAsText(localeO), bool);
                    concurrentHashMap.put(property.getAsText(localeO).toLowerCase(localeO), bool);
                    concurrentHashMap.put(property.getAsText(localeO).toUpperCase(localeO), bool);
                    minimumValueOverall++;
                }
                if ("en".equals(localeO.getLanguage()) && this.f85642a == DateTimeFieldType.era()) {
                    Boolean bool2 = Boolean.TRUE;
                    concurrentHashMap.put("BCE", bool2);
                    concurrentHashMap.put("bce", bool2);
                    concurrentHashMap.put("CE", bool2);
                    concurrentHashMap.put("ce", bool2);
                    iIntValue = 3;
                }
                concurrentHashMap2.put(this.f85642a, new Object[]{concurrentHashMap, Integer.valueOf(iIntValue)});
            } else {
                Map map = (Map) objArr[0];
                iIntValue = ((Integer) objArr[1]).intValue();
                concurrentHashMap = map;
            }
            for (int iMin = Math.min(charSequence.length(), iIntValue + i11); iMin > i11; iMin--) {
                String string = charSequence.subSequence(i11, iMin).toString();
                if (concurrentHashMap.containsKey(string)) {
                    dVar.w(this.f85642a, string, localeO);
                    return iMin;
                }
            }
            return ~i11;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                appendable.append(a(j11, aVar, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            try {
                appendable.append(b(kVar, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }
    }

    static class g extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final int f85639d;

        protected g(DateTimeFieldType dateTimeFieldType, int i11, boolean z11, int i12) {
            super(dateTimeFieldType, i11, z11);
            this.f85639d = i12;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85637b;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                org.joda.time.format.h.a(appendable, this.f85636a.getField(aVar).get(j11), this.f85639d);
            } catch (RuntimeException unused) {
                DateTimeFormatterBuilder.R(appendable, this.f85639d);
            }
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            if (kVar.isSupported(this.f85636a)) {
                try {
                    org.joda.time.format.h.a(appendable, kVar.get(this.f85636a), this.f85639d);
                    return;
                } catch (RuntimeException unused) {
                    DateTimeFormatterBuilder.R(appendable, this.f85639d);
                    return;
                }
            }
            DateTimeFormatterBuilder.R(appendable, this.f85639d);
        }
    }

    static class m extends f {
        protected m(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            super(dateTimeFieldType, i11, z11);
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85637b;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                org.joda.time.format.h.c(appendable, this.f85636a.getField(aVar).get(j11));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            if (kVar.isSupported(this.f85636a)) {
                try {
                    org.joda.time.format.h.c(appendable, kVar.get(this.f85636a));
                    return;
                } catch (RuntimeException unused) {
                    appendable.append((char) 65533);
                    return;
                }
            }
            appendable.append((char) 65533);
        }
    }

    static class l implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DateTimeFieldType f85651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f85653c;

        l(DateTimeFieldType dateTimeFieldType, int i11, boolean z11) {
            this.f85651a = dateTimeFieldType;
            this.f85652b = i11;
            this.f85653c = z11;
        }

        private int a(long j11, org.joda.time.a aVar) {
            try {
                int i11 = this.f85651a.getField(aVar).get(j11);
                if (i11 < 0) {
                    i11 = -i11;
                }
                return i11 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        private int b(org.joda.time.k kVar) {
            if (!kVar.isSupported(this.f85651a)) {
                return -1;
            }
            try {
                int i11 = kVar.get(this.f85651a);
                if (i11 < 0) {
                    i11 = -i11;
                }
                return i11 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85653c ? 4 : 2;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return 2;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            int i12;
            int i13;
            int length = charSequence.length() - i11;
            if (this.f85653c) {
                int i14 = 0;
                boolean z11 = false;
                boolean z12 = false;
                while (i14 < length) {
                    char cCharAt = charSequence.charAt(i11 + i14);
                    if (i14 == 0 && (cCharAt == '-' || cCharAt == '+')) {
                        z12 = cCharAt == '-';
                        if (z12) {
                            i14++;
                        } else {
                            i11++;
                            length--;
                        }
                        z11 = true;
                    } else {
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                        i14++;
                    }
                }
                if (i14 == 0) {
                    return ~i11;
                }
                if (z11 || i14 != 2) {
                    if (i14 >= 9) {
                        i12 = i14 + i11;
                        i13 = Integer.parseInt(charSequence.subSequence(i11, i12).toString());
                    } else {
                        int i15 = z12 ? i11 + 1 : i11;
                        int i16 = i15 + 1;
                        try {
                            int iCharAt = charSequence.charAt(i15) - '0';
                            i12 = i14 + i11;
                            while (i16 < i12) {
                                int iCharAt2 = (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i16)) - 48;
                                i16++;
                                iCharAt = iCharAt2;
                            }
                            i13 = z12 ? -iCharAt : iCharAt;
                        } catch (StringIndexOutOfBoundsException unused) {
                            return ~i11;
                        }
                    }
                    dVar.v(this.f85651a, i13);
                    return i12;
                }
            } else if (Math.min(2, length) < 2) {
                return ~i11;
            }
            char cCharAt2 = charSequence.charAt(i11);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                return ~i11;
            }
            int i17 = cCharAt2 - '0';
            char cCharAt3 = charSequence.charAt(i11 + 1);
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                return ~i11;
            }
            int i18 = (((i17 << 3) + (i17 << 1)) + cCharAt3) - 48;
            int iIntValue = this.f85652b;
            if (dVar.q() != null) {
                iIntValue = dVar.q().intValue();
            }
            int i19 = iIntValue - 50;
            int i21 = i19 >= 0 ? i19 % 100 : ((i19 + 1) % 100) + 99;
            dVar.v(this.f85651a, i18 + ((i19 + (i18 < i21 ? 100 : 0)) - i21));
            return i11 + 2;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            int iA = a(j11, aVar);
            if (iA >= 0) {
                org.joda.time.format.h.a(appendable, iA, 2);
            } else {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            int iB = b(kVar);
            if (iB < 0) {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            } else {
                org.joda.time.format.h.a(appendable, iB, 2);
            }
        }
    }

    static class b implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.joda.time.format.m[] f85627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.joda.time.format.k[] f85628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f85629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f85630d;

        b(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            b(list, arrayList, arrayList2);
            if (arrayList.contains(null) || arrayList.isEmpty()) {
                this.f85627a = null;
                this.f85629c = 0;
            } else {
                int size = arrayList.size();
                this.f85627a = new org.joda.time.format.m[size];
                int iEstimatePrintedLength = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    org.joda.time.format.m mVar = (org.joda.time.format.m) arrayList.get(i11);
                    iEstimatePrintedLength += mVar.estimatePrintedLength();
                    this.f85627a[i11] = mVar;
                }
                this.f85629c = iEstimatePrintedLength;
            }
            if (arrayList2.contains(null) || arrayList2.isEmpty()) {
                this.f85628b = null;
                this.f85630d = 0;
                return;
            }
            int size2 = arrayList2.size();
            this.f85628b = new org.joda.time.format.k[size2];
            int iEstimateParsedLength = 0;
            for (int i12 = 0; i12 < size2; i12++) {
                org.joda.time.format.k kVar = (org.joda.time.format.k) arrayList2.get(i12);
                iEstimateParsedLength += kVar.estimateParsedLength();
                this.f85628b[i12] = kVar;
            }
            this.f85630d = iEstimateParsedLength;
        }

        private void a(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        private void b(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11 += 2) {
                Object obj = list.get(i11);
                if (obj instanceof b) {
                    a(list2, ((b) obj).f85627a);
                } else {
                    list2.add(obj);
                }
                Object obj2 = list.get(i11 + 1);
                if (obj2 instanceof b) {
                    a(list3, ((b) obj2).f85628b);
                } else {
                    list3.add(obj2);
                }
            }
        }

        boolean c() {
            return this.f85628b != null;
        }

        boolean d() {
            return this.f85627a != null;
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return this.f85630d;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return this.f85629c;
        }

        @Override // org.joda.time.format.k
        public int parseInto(org.joda.time.format.d dVar, CharSequence charSequence, int i11) {
            org.joda.time.format.k[] kVarArr = this.f85628b;
            if (kVarArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = kVarArr.length;
            for (int i12 = 0; i12 < length && i11 >= 0; i12++) {
                i11 = kVarArr[i12].parseInto(dVar, charSequence, i11);
            }
            return i11;
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            org.joda.time.format.m[] mVarArr = this.f85627a;
            if (mVarArr == null) {
                throw new UnsupportedOperationException();
            }
            Locale locale2 = locale == null ? Locale.getDefault() : locale;
            for (org.joda.time.format.m mVar : mVarArr) {
                mVar.printTo(appendable, j11, aVar, i11, dateTimeZone, locale2);
            }
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            org.joda.time.format.m[] mVarArr = this.f85627a;
            if (mVarArr != null) {
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                for (org.joda.time.format.m mVar : mVarArr) {
                    mVar.printTo(appendable, kVar, locale);
                }
                return;
            }
            throw new UnsupportedOperationException();
        }
    }
}
