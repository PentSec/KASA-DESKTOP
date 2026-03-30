package org.joda.time;

import androidx.core.location.LocationRequestCompat;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.BaseChronology;
import org.joda.time.format.DateTimeFormatterBuilder;
import org.joda.time.tz.FixedDateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DateTimeZone implements Serializable {
    public static final String DEFAULT_TZ_DATA_PATH = "org/joda/time/tz/data";
    private static final int MAX_MILLIS = 86399999;
    private static final long serialVersionUID = 5546345482340108586L;
    private final String iID;
    public static final DateTimeZone UTC = UTCDateTimeZone.INSTANCE;
    private static final AtomicReference<org.joda.time.tz.c> cProvider = new AtomicReference<>();
    private static final AtomicReference<org.joda.time.tz.b> cNameProvider = new AtomicReference<>();
    private static final AtomicReference<DateTimeZone> cDefault = new AtomicReference<>();

    static final class LazyInit {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Map<String, String> f85516a = b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final org.joda.time.format.b f85517b = a();

        private static org.joda.time.format.b a() {
            return new DateTimeFormatterBuilder().N(null, true, 2, 4).f0().u(new BaseChronology() { // from class: org.joda.time.DateTimeZone.LazyInit.1
                private static final long serialVersionUID = -3128740902654445468L;

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
                public DateTimeZone getZone() {
                    return null;
                }

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
                public String toString() {
                    return AnonymousClass1.class.getName();
                }

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
                public a withUTC() {
                    return this;
                }

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.a
                public a withZone(DateTimeZone dateTimeZone) {
                    return this;
                }
            });
        }

        private static Map<String, String> b() {
            HashMap map = new HashMap();
            map.put("GMT", "UTC");
            map.put("WET", "WET");
            map.put("CET", "CET");
            map.put("MET", "CET");
            map.put("ECT", "CET");
            map.put("EET", "EET");
            map.put("MIT", "Pacific/Apia");
            map.put("HST", "Pacific/Honolulu");
            map.put("AST", "America/Anchorage");
            map.put("PST", "America/Los_Angeles");
            map.put("MST", "America/Denver");
            map.put("PNT", "America/Phoenix");
            map.put("CST", "America/Chicago");
            map.put("EST", "America/New_York");
            map.put("IET", "America/Indiana/Indianapolis");
            map.put("PRT", "America/Puerto_Rico");
            map.put("CNT", "America/St_Johns");
            map.put("AGT", "America/Argentina/Buenos_Aires");
            map.put("BET", "America/Sao_Paulo");
            map.put("ART", "Africa/Cairo");
            map.put("CAT", "Africa/Harare");
            map.put("EAT", "Africa/Addis_Ababa");
            map.put("NET", "Asia/Yerevan");
            map.put("PLT", "Asia/Karachi");
            map.put("IST", "Asia/Kolkata");
            map.put("BST", "Asia/Dhaka");
            map.put("VST", "Asia/Ho_Chi_Minh");
            map.put("CTT", "Asia/Shanghai");
            map.put("JST", "Asia/Tokyo");
            map.put("ACT", "Australia/Darwin");
            map.put("AET", "Australia/Sydney");
            map.put("SST", "Pacific/Guadalcanal");
            map.put("NST", "Pacific/Auckland");
            return Collections.unmodifiableMap(map);
        }
    }

    private static final class Stub implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient String f85518a;

        Stub(String str) {
            this.f85518a = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            this.f85518a = objectInputStream.readUTF();
        }

        private Object readResolve() throws ObjectStreamException {
            return DateTimeZone.forID(this.f85518a);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeUTF(this.f85518a);
        }
    }

    protected DateTimeZone(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        this.iID = str;
    }

    private static String convertToAsciiNumber(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        for (int i11 = 0; i11 < sb2.length(); i11++) {
            int iDigit = Character.digit(sb2.charAt(i11), 10);
            if (iDigit >= 0) {
                sb2.setCharAt(i11, (char) (iDigit + 48));
            }
        }
        return sb2.toString();
    }

    private static DateTimeZone fixedOffsetZone(String str, int i11) {
        return i11 == 0 ? UTC : new FixedDateTimeZone(str, null, i11, i11);
    }

    @FromString
    public static DateTimeZone forID(String str) {
        if (str == null) {
            return getDefault();
        }
        if (str.equals("UTC")) {
            return UTC;
        }
        DateTimeZone dateTimeZoneA = getProvider().a(str);
        if (dateTimeZoneA != null) {
            return dateTimeZoneA;
        }
        if (str.startsWith("+") || str.startsWith("-")) {
            int offset = parseOffset(str);
            return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
        }
        throw new IllegalArgumentException("The datetime zone id '" + str + "' is not recognised");
    }

    public static DateTimeZone forOffsetHours(int i11) throws IllegalArgumentException {
        return forOffsetHoursMinutes(i11, 0);
    }

    public static DateTimeZone forOffsetHoursMinutes(int i11, int i12) throws IllegalArgumentException {
        if (i11 == 0 && i12 == 0) {
            return UTC;
        }
        if (i11 < -23 || i11 > 23) {
            throw new IllegalArgumentException("Hours out of range: " + i11);
        }
        if (i12 < -59 || i12 > 59) {
            throw new IllegalArgumentException("Minutes out of range: " + i12);
        }
        if (i11 <= 0 || i12 >= 0) {
            int i13 = i11 * 60;
            try {
                return forOffsetMillis(org.joda.time.field.e.h(i13 < 0 ? i13 - Math.abs(i12) : i13 + i12, 60000));
            } catch (ArithmeticException unused) {
                throw new IllegalArgumentException("Offset is too large");
            }
        }
        throw new IllegalArgumentException("Positive hours must not have negative minutes: " + i12);
    }

    public static DateTimeZone forOffsetMillis(int i11) {
        if (i11 >= -86399999 && i11 <= MAX_MILLIS) {
            return fixedOffsetZone(printOffset(i11), i11);
        }
        throw new IllegalArgumentException("Millis out of range: " + i11);
    }

    public static DateTimeZone forTimeZone(TimeZone timeZone) {
        char cCharAt;
        if (timeZone == null) {
            return getDefault();
        }
        String id2 = timeZone.getID();
        if (id2 == null) {
            throw new IllegalArgumentException("The TimeZone id must not be null");
        }
        if (id2.equals("UTC")) {
            return UTC;
        }
        String convertedId = getConvertedId(id2);
        org.joda.time.tz.c provider = getProvider();
        DateTimeZone dateTimeZoneA = convertedId != null ? provider.a(convertedId) : null;
        if (dateTimeZoneA == null) {
            dateTimeZoneA = provider.a(id2);
        }
        if (dateTimeZoneA != null) {
            return dateTimeZoneA;
        }
        if (convertedId != null || (!id2.startsWith("GMT+") && !id2.startsWith("GMT-"))) {
            throw new IllegalArgumentException("The datetime zone id '" + id2 + "' is not recognised");
        }
        String strSubstring = id2.substring(3);
        if (strSubstring.length() > 2 && (cCharAt = strSubstring.charAt(1)) > '9' && Character.isDigit(cCharAt)) {
            strSubstring = convertToAsciiNumber(strSubstring);
        }
        int offset = parseOffset(strSubstring);
        return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
    }

    public static Set<String> getAvailableIDs() {
        return getProvider().b();
    }

    private static String getConvertedId(String str) {
        return LazyInit.f85516a.get(str);
    }

    public static DateTimeZone getDefault() {
        DateTimeZone dateTimeZoneForTimeZone = cDefault.get();
        if (dateTimeZoneForTimeZone != null) {
            return dateTimeZoneForTimeZone;
        }
        try {
            String property = System.getProperty("user.timezone");
            if (property != null) {
                dateTimeZoneForTimeZone = forID(property);
            }
        } catch (RuntimeException unused) {
        }
        if (dateTimeZoneForTimeZone == null) {
            try {
                dateTimeZoneForTimeZone = forTimeZone(TimeZone.getDefault());
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (dateTimeZoneForTimeZone == null) {
            dateTimeZoneForTimeZone = UTC;
        }
        AtomicReference<DateTimeZone> atomicReference = cDefault;
        return !androidx.lifecycle.c.a(atomicReference, null, dateTimeZoneForTimeZone) ? atomicReference.get() : dateTimeZoneForTimeZone;
    }

    private static org.joda.time.tz.b getDefaultNameProvider() {
        org.joda.time.tz.b bVar = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (!org.joda.time.tz.b.class.isAssignableFrom(cls)) {
                        throw new IllegalArgumentException("System property referred to class that does not implement " + org.joda.time.tz.b.class);
                    }
                    bVar = (org.joda.time.tz.b) cls.asSubclass(org.joda.time.tz.b.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
        } catch (SecurityException unused) {
        }
        return bVar == null ? new org.joda.time.tz.a() : bVar;
    }

    private static org.joda.time.tz.c getDefaultProvider() {
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Provider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (org.joda.time.tz.c.class.isAssignableFrom(cls)) {
                        return validateProvider((org.joda.time.tz.c) cls.asSubclass(org.joda.time.tz.c.class).getConstructor(new Class[0]).newInstance(new Object[0]));
                    }
                    throw new IllegalArgumentException("System property referred to class that does not implement " + org.joda.time.tz.c.class);
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
        } catch (SecurityException unused) {
        }
        try {
            String property2 = System.getProperty("org.joda.time.DateTimeZone.Folder");
            if (property2 != null) {
                try {
                    return validateProvider(new org.joda.time.tz.f(new File(property2)));
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            }
        } catch (SecurityException unused2) {
        }
        try {
            return validateProvider(new org.joda.time.tz.f(DEFAULT_TZ_DATA_PATH));
        } catch (Exception e13) {
            e13.printStackTrace();
            return new org.joda.time.tz.d();
        }
    }

    public static org.joda.time.tz.b getNameProvider() {
        AtomicReference<org.joda.time.tz.b> atomicReference = cNameProvider;
        org.joda.time.tz.b bVar = atomicReference.get();
        if (bVar != null) {
            return bVar;
        }
        org.joda.time.tz.b defaultNameProvider = getDefaultNameProvider();
        return !androidx.lifecycle.c.a(atomicReference, null, defaultNameProvider) ? atomicReference.get() : defaultNameProvider;
    }

    public static org.joda.time.tz.c getProvider() {
        AtomicReference<org.joda.time.tz.c> atomicReference = cProvider;
        org.joda.time.tz.c cVar = atomicReference.get();
        if (cVar != null) {
            return cVar;
        }
        org.joda.time.tz.c defaultProvider = getDefaultProvider();
        return !androidx.lifecycle.c.a(atomicReference, null, defaultProvider) ? atomicReference.get() : defaultProvider;
    }

    private static int parseOffset(String str) {
        return -((int) LazyInit.f85517b.j(str));
    }

    private static String printOffset(int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i11 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i11 = -i11;
        }
        int i12 = i11 / 3600000;
        org.joda.time.format.h.b(stringBuffer, i12, 2);
        int i13 = i11 - (i12 * 3600000);
        int i14 = i13 / 60000;
        stringBuffer.append(':');
        org.joda.time.format.h.b(stringBuffer, i14, 2);
        int i15 = i13 - (i14 * 60000);
        if (i15 == 0) {
            return stringBuffer.toString();
        }
        int i16 = i15 / 1000;
        stringBuffer.append(':');
        org.joda.time.format.h.b(stringBuffer, i16, 2);
        int i17 = i15 - (i16 * 1000);
        if (i17 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        org.joda.time.format.h.b(stringBuffer, i17, 3);
        return stringBuffer.toString();
    }

    public static void setDefault(DateTimeZone dateTimeZone) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setDefault"));
        }
        if (dateTimeZone == null) {
            throw new IllegalArgumentException("The datetime zone must not be null");
        }
        cDefault.set(dateTimeZone);
    }

    public static void setNameProvider(org.joda.time.tz.b bVar) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setNameProvider"));
        }
        if (bVar == null) {
            bVar = getDefaultNameProvider();
        }
        cNameProvider.set(bVar);
    }

    public static void setProvider(org.joda.time.tz.c cVar) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setProvider"));
        }
        if (cVar == null) {
            cVar = getDefaultProvider();
        } else {
            validateProvider(cVar);
        }
        cProvider.set(cVar);
    }

    private static org.joda.time.tz.c validateProvider(org.joda.time.tz.c cVar) {
        Set<String> setB = cVar.b();
        if (setB == null || setB.size() == 0) {
            throw new IllegalArgumentException("The provider doesn't have any available ids");
        }
        if (!setB.contains("UTC")) {
            throw new IllegalArgumentException("The provider doesn't support UTC");
        }
        if (UTC.equals(cVar.a("UTC"))) {
            return cVar;
        }
        throw new IllegalArgumentException("Invalid UTC zone provided");
    }

    public long adjustOffset(long j11, boolean z11) {
        long j12 = j11 - 10800000;
        long offset = getOffset(j12);
        long offset2 = getOffset(10800000 + j11);
        if (offset <= offset2) {
            return j11;
        }
        long j13 = offset - offset2;
        long jNextTransition = nextTransition(j12);
        long j14 = jNextTransition - j13;
        return (j11 < j14 || j11 >= jNextTransition + j13) ? j11 : j11 - j14 >= j13 ? z11 ? j11 : j11 - j13 : z11 ? j11 + j13 : j11;
    }

    public long convertLocalToUTC(long j11, boolean z11, long j12) {
        int offset = getOffset(j12);
        long j13 = j11 - ((long) offset);
        return getOffset(j13) == offset ? j13 : convertLocalToUTC(j11, z11);
    }

    public long convertUTCToLocal(long j11) {
        long offset = getOffset(j11);
        long j12 = j11 + offset;
        if ((j11 ^ j12) >= 0 || (j11 ^ offset) < 0) {
            return j12;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract boolean equals(Object obj);

    @ToString
    public final String getID() {
        return this.iID;
    }

    public long getMillisKeepLocal(DateTimeZone dateTimeZone, long j11) {
        if (dateTimeZone == null) {
            dateTimeZone = getDefault();
        }
        DateTimeZone dateTimeZone2 = dateTimeZone;
        return dateTimeZone2 == this ? j11 : dateTimeZone2.convertLocalToUTC(convertUTCToLocal(j11), false, j11);
    }

    public final String getName(long j11) {
        return getName(j11, null);
    }

    public abstract String getNameKey(long j11);

    public abstract int getOffset(long j11);

    public final int getOffset(i iVar) {
        return iVar == null ? getOffset(c.b()) : getOffset(iVar.getMillis());
    }

    public int getOffsetFromLocal(long j11) {
        int offset = getOffset(j11);
        long j12 = j11 - ((long) offset);
        int offset2 = getOffset(j12);
        if (offset != offset2) {
            if (offset - offset2 < 0) {
                long jNextTransition = nextTransition(j12);
                long j13 = LocationRequestCompat.PASSIVE_INTERVAL;
                if (jNextTransition == j12) {
                    jNextTransition = Long.MAX_VALUE;
                }
                long j14 = j11 - ((long) offset2);
                long jNextTransition2 = nextTransition(j14);
                if (jNextTransition2 != j14) {
                    j13 = jNextTransition2;
                }
                if (jNextTransition != j13) {
                    return offset;
                }
            }
        } else if (offset >= 0) {
            long jPreviousTransition = previousTransition(j12);
            if (jPreviousTransition < j12) {
                int offset3 = getOffset(jPreviousTransition);
                if (j12 - jPreviousTransition <= offset3 - offset) {
                    return offset3;
                }
            }
        }
        return offset2;
    }

    public final String getShortName(long j11) {
        return getShortName(j11, null);
    }

    public abstract int getStandardOffset(long j11);

    public int hashCode() {
        return getID().hashCode() + 57;
    }

    public abstract boolean isFixed();

    public boolean isLocalDateTimeGap(LocalDateTime localDateTime) {
        if (isFixed()) {
            return false;
        }
        try {
            localDateTime.toDateTime(this);
            return false;
        } catch (IllegalInstantException unused) {
            return true;
        }
    }

    public boolean isStandardOffset(long j11) {
        return getOffset(j11) == getStandardOffset(j11);
    }

    public abstract long nextTransition(long j11);

    public abstract long previousTransition(long j11);

    public String toString() {
        return getID();
    }

    public TimeZone toTimeZone() {
        return TimeZone.getTimeZone(this.iID);
    }

    protected Object writeReplace() throws ObjectStreamException {
        return new Stub(this.iID);
    }

    public String getName(long j11, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j11);
        if (nameKey == null) {
            return this.iID;
        }
        org.joda.time.tz.b nameProvider = getNameProvider();
        String strD = nameProvider instanceof org.joda.time.tz.a ? ((org.joda.time.tz.a) nameProvider).d(locale, this.iID, nameKey, isStandardOffset(j11)) : nameProvider.b(locale, this.iID, nameKey);
        return strD != null ? strD : printOffset(getOffset(j11));
    }

    public String getShortName(long j11, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j11);
        if (nameKey == null) {
            return this.iID;
        }
        org.joda.time.tz.b nameProvider = getNameProvider();
        String strG = nameProvider instanceof org.joda.time.tz.a ? ((org.joda.time.tz.a) nameProvider).g(locale, this.iID, nameKey, isStandardOffset(j11)) : nameProvider.a(locale, this.iID, nameKey);
        return strG != null ? strG : printOffset(getOffset(j11));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long convertLocalToUTC(long r11, boolean r13) {
        /*
            r10 = this;
            int r0 = r10.getOffset(r11)
            long r1 = (long) r0
            long r1 = r11 - r1
            int r3 = r10.getOffset(r1)
            if (r0 == r3) goto L3d
            if (r13 != 0) goto L11
            if (r0 >= 0) goto L3d
        L11:
            long r4 = r10.nextTransition(r1)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 != 0) goto L1f
            r4 = r6
        L1f:
            long r1 = (long) r3
            long r1 = r11 - r1
            long r8 = r10.nextTransition(r1)
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 != 0) goto L2b
            goto L2c
        L2b:
            r6 = r8
        L2c:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L3d
            if (r13 != 0) goto L33
            goto L3e
        L33:
            org.joda.time.IllegalInstantException r13 = new org.joda.time.IllegalInstantException
            java.lang.String r0 = r10.getID()
            r13.<init>(r11, r0)
            throw r13
        L3d:
            r0 = r3
        L3e:
            long r0 = (long) r0
            long r2 = r11 - r0
            long r4 = r11 ^ r2
            r6 = 0
            int r13 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r13 >= 0) goto L57
            long r11 = r11 ^ r0
            int r11 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r11 < 0) goto L4f
            goto L57
        L4f:
            java.lang.ArithmeticException r11 = new java.lang.ArithmeticException
            java.lang.String r12 = "Subtracting time zone offset caused overflow"
            r11.<init>(r12)
            throw r11
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.DateTimeZone.convertLocalToUTC(long, boolean):long");
    }
}
