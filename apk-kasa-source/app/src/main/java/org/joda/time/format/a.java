package org.joda.time.format;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: DateTimeFormat.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, org.joda.time.format.b> f85654a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceArray<org.joda.time.format.b> f85655b = new AtomicReferenceArray<>(25);

    /* JADX INFO: compiled from: DateTimeFormat.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Locale f85661b;

        public b(int i11, int i12, int i13, Locale locale) {
            this.f85661b = locale;
            this.f85660a = i11 + (i12 << 4) + (i13 << 8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f85660a != bVar.f85660a) {
                return false;
            }
            Locale locale = this.f85661b;
            if (locale == null) {
                if (bVar.f85661b != null) {
                    return false;
                }
            } else if (!locale.equals(bVar.f85661b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i11 = (this.f85660a + 31) * 31;
            Locale locale = this.f85661b;
            return i11 + (locale == null ? 0 : locale.hashCode());
        }
    }

    static void a(DateTimeFormatterBuilder dateTimeFormatterBuilder, String str) {
        h(dateTimeFormatterBuilder, str);
    }

    private static org.joda.time.format.b b(int i11, int i12) {
        C0662a c0662a = new C0662a(i11, i12, i11 == 4 ? 1 : i12 == 4 ? 0 : 2);
        return new org.joda.time.format.b(c0662a, c0662a);
    }

    private static org.joda.time.format.b c(String str) {
        org.joda.time.format.b bVarPutIfAbsent;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Invalid pattern specification");
        }
        ConcurrentHashMap<String, org.joda.time.format.b> concurrentHashMap = f85654a;
        org.joda.time.format.b bVar = concurrentHashMap.get(str);
        if (bVar != null) {
            return bVar;
        }
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        h(dateTimeFormatterBuilder, str);
        org.joda.time.format.b bVarF0 = dateTimeFormatterBuilder.f0();
        return (concurrentHashMap.size() >= 500 || (bVarPutIfAbsent = concurrentHashMap.putIfAbsent(str, bVarF0)) == null) ? bVarF0 : bVarPutIfAbsent;
    }

    private static org.joda.time.format.b d(int i11, int i12) {
        int i13 = (i11 << 2) + i11 + i12;
        AtomicReferenceArray<org.joda.time.format.b> atomicReferenceArray = f85655b;
        if (i13 >= atomicReferenceArray.length()) {
            return b(i11, i12);
        }
        org.joda.time.format.b bVar = atomicReferenceArray.get(i13);
        if (bVar != null) {
            return bVar;
        }
        org.joda.time.format.b bVarB = b(i11, i12);
        return !io.netty.util.a.a(atomicReferenceArray, i13, null, bVarB) ? atomicReferenceArray.get(i13) : bVarB;
    }

    public static org.joda.time.format.b e(String str) {
        return c(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean f(java.lang.String r3) {
        /*
            int r0 = r3.length()
            r1 = 0
            if (r0 <= 0) goto L14
            char r3 = r3.charAt(r1)
            r2 = 1
            switch(r3) {
                case 67: goto L13;
                case 68: goto L13;
                case 70: goto L13;
                case 72: goto L13;
                case 75: goto L13;
                case 77: goto L10;
                case 83: goto L13;
                case 87: goto L13;
                case 89: goto L13;
                case 99: goto L13;
                case 100: goto L13;
                case 101: goto L13;
                case 104: goto L13;
                case 107: goto L13;
                case 109: goto L13;
                case 115: goto L13;
                case 119: goto L13;
                case 120: goto L13;
                case 121: goto L13;
                default: goto Lf;
            }
        Lf:
            goto L14
        L10:
            r3 = 2
            if (r0 > r3) goto L14
        L13:
            return r2
        L14:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.a.f(java.lang.String):boolean");
    }

    public static org.joda.time.format.b g() {
        return d(2, 2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private static void h(org.joda.time.format.DateTimeFormatterBuilder r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.a.h(org.joda.time.format.DateTimeFormatterBuilder, java.lang.String):void");
    }

    private static String i(String str, int[] iArr) {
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

    /* JADX INFO: renamed from: org.joda.time.format.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DateTimeFormat.java */
    static class C0662a implements m, k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ConcurrentHashMap<b, org.joda.time.format.b> f85656d = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f85659c;

        C0662a(int i11, int i12, int i13) {
            this.f85657a = i11;
            this.f85658b = i12;
            this.f85659c = i13;
        }

        private org.joda.time.format.b a(Locale locale) {
            if (locale == null) {
                locale = Locale.getDefault();
            }
            b bVar = new b(this.f85659c, this.f85657a, this.f85658b, locale);
            ConcurrentHashMap<b, org.joda.time.format.b> concurrentHashMap = f85656d;
            org.joda.time.format.b bVar2 = concurrentHashMap.get(bVar);
            if (bVar2 != null) {
                return bVar2;
            }
            org.joda.time.format.b bVarE = a.e(b(locale));
            org.joda.time.format.b bVarPutIfAbsent = concurrentHashMap.putIfAbsent(bVar, bVarE);
            return bVarPutIfAbsent != null ? bVarPutIfAbsent : bVarE;
        }

        String b(Locale locale) {
            int i11 = this.f85659c;
            DateFormat dateTimeInstance = i11 != 0 ? i11 != 1 ? i11 != 2 ? null : DateFormat.getDateTimeInstance(this.f85657a, this.f85658b, locale) : DateFormat.getTimeInstance(this.f85658b, locale) : DateFormat.getDateInstance(this.f85657a, locale);
            if (dateTimeInstance instanceof SimpleDateFormat) {
                return ((SimpleDateFormat) dateTimeInstance).toPattern();
            }
            throw new IllegalArgumentException("No datetime pattern for locale: " + locale);
        }

        @Override // org.joda.time.format.k
        public int estimateParsedLength() {
            return 40;
        }

        @Override // org.joda.time.format.m
        public int estimatePrintedLength() {
            return 40;
        }

        @Override // org.joda.time.format.k
        public int parseInto(d dVar, CharSequence charSequence, int i11) {
            return a(dVar.o()).c().parseInto(dVar, charSequence, i11);
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            a(locale).d().printTo(appendable, j11, aVar, i11, dateTimeZone, locale);
        }

        @Override // org.joda.time.format.m
        public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
            a(locale).d().printTo(appendable, kVar, locale);
        }
    }
}
