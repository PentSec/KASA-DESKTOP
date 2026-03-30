package org.threeten.bp.format;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalDateTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.format.g;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.IsoFields;
import org.threeten.bp.temporal.ValueRange;

/* JADX INFO: loaded from: classes8.dex */
public final class DateTimeFormatterBuilder {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final org.threeten.bp.temporal.h<ZoneId> f85919h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<Character, org.threeten.bp.temporal.f> f85920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Comparator<String> f85921j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DateTimeFormatterBuilder f85922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DateTimeFormatterBuilder f85923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<h> f85924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f85925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f85926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private char f85927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f85928g;

    enum SettingsParser implements h {
        SENSITIVE,
        INSENSITIVE,
        STRICT,
        LENIENT;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                cVar.n(true);
            } else if (iOrdinal == 1) {
                cVar.n(false);
            } else if (iOrdinal == 2) {
                cVar.s(true);
            } else if (iOrdinal == 3) {
                cVar.s(false);
            }
            return i11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return "ParseCaseSensitive(true)";
            }
            if (iOrdinal == 1) {
                return "ParseCaseSensitive(false)";
            }
            if (iOrdinal == 2) {
                return "ParseStrict(true)";
            }
            if (iOrdinal == 3) {
                return "ParseStrict(false)";
            }
            throw new IllegalStateException("Unreachable");
        }
    }

    static class a implements org.threeten.bp.temporal.h<ZoneId> {
        a() {
        }

        @Override // org.threeten.bp.temporal.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneId a(org.threeten.bp.temporal.b bVar) {
            ZoneId zoneId = (ZoneId) bVar.query(org.threeten.bp.temporal.g.g());
            if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                return null;
            }
            return zoneId;
        }
    }

    class b extends org.threeten.bp.format.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.b f85930a;

        b(g.b bVar) {
            this.f85930a = bVar;
        }

        @Override // org.threeten.bp.format.e
        public String b(org.threeten.bp.temporal.f fVar, long j11, TextStyle textStyle, Locale locale) {
            return this.f85930a.a(j11, textStyle);
        }

        @Override // org.threeten.bp.format.e
        public Iterator<Map.Entry<String, Long>> c(org.threeten.bp.temporal.f fVar, TextStyle textStyle, Locale locale) {
            return this.f85930a.b(textStyle);
        }
    }

    static class c implements Comparator<String> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.length() == str2.length() ? str.compareTo(str2) : str.length() - str2.length();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85932a;

        static {
            int[] iArr = new int[SignStyle.values().length];
            f85932a = iArr;
            try {
                iArr[SignStyle.EXCEEDS_PAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85932a[SignStyle.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85932a[SignStyle.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85932a[SignStyle.NOT_NEGATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class e implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f85933a;

        e(char c11) {
            this.f85933a = c11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            if (i11 == charSequence.length()) {
                return ~i11;
            }
            return !cVar.c(this.f85933a, charSequence.charAt(i11)) ? ~i11 : i11 + 1;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            sb2.append(this.f85933a);
            return true;
        }

        public String toString() {
            if (this.f85933a == '\'') {
                return "''";
            }
            return "'" + this.f85933a + "'";
        }
    }

    static final class f implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextStyle f85934a;

        f(TextStyle textStyle) {
            this.f85934a = textStyle;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            if (i11 < 0 || i11 > charSequence.length()) {
                throw new IndexOutOfBoundsException();
            }
            org.threeten.bp.chrono.e eVar = null;
            int i12 = -1;
            for (org.threeten.bp.chrono.e eVar2 : org.threeten.bp.chrono.e.getAvailableChronologies()) {
                String id2 = eVar2.getId();
                int length = id2.length();
                if (length > i12 && cVar.u(charSequence, i11, id2, 0, length)) {
                    eVar = eVar2;
                    i12 = length;
                }
            }
            if (eVar == null) {
                return ~i11;
            }
            cVar.p(eVar);
            return i11 + i12;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            org.threeten.bp.chrono.e eVar = (org.threeten.bp.chrono.e) dVar.g(org.threeten.bp.temporal.g.a());
            if (eVar == null) {
                return false;
            }
            if (this.f85934a == null) {
                sb2.append(eVar.getId());
                return true;
            }
            try {
                sb2.append(ResourceBundle.getBundle("org.threeten.bp.format.ChronologyText", dVar.c(), DateTimeFormatterBuilder.class.getClassLoader()).getString(eVar.getId()));
                return true;
            } catch (MissingResourceException unused) {
                sb2.append(eVar.getId());
                return true;
            }
        }
    }

    static final class g implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h[] f85935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f85936b;

        g(List<h> list, boolean z11) {
            this((h[]) list.toArray(new h[list.size()]), z11);
        }

        public g a(boolean z11) {
            return z11 == this.f85936b ? this : new g(this.f85935a, z11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            if (!this.f85936b) {
                for (h hVar : this.f85935a) {
                    i11 = hVar.parse(cVar, charSequence, i11);
                    if (i11 < 0) {
                        break;
                    }
                }
                return i11;
            }
            cVar.t();
            int i12 = i11;
            for (h hVar2 : this.f85935a) {
                i12 = hVar2.parse(cVar, charSequence, i12);
                if (i12 < 0) {
                    cVar.g(false);
                    return i11;
                }
            }
            cVar.g(true);
            return i12;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            int length = sb2.length();
            if (this.f85936b) {
                dVar.h();
            }
            try {
                for (h hVar : this.f85935a) {
                    if (!hVar.print(dVar, sb2)) {
                        sb2.setLength(length);
                        return true;
                    }
                }
                if (this.f85936b) {
                    dVar.b();
                }
                return true;
            } finally {
                if (this.f85936b) {
                    dVar.b();
                }
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.f85935a != null) {
                sb2.append(this.f85936b ? "[" : "(");
                for (h hVar : this.f85935a) {
                    sb2.append(hVar);
                }
                sb2.append(this.f85936b ? "]" : ")");
            }
            return sb2.toString();
        }

        g(h[] hVarArr, boolean z11) {
            this.f85935a = hVarArr;
            this.f85936b = z11;
        }
    }

    interface h {
        int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11);

        boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2);
    }

    static final class i implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.threeten.bp.temporal.f f85937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f85939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f85940d;

        i(org.threeten.bp.temporal.f fVar, int i11, int i12, boolean z11) {
            vk0.d.h(fVar, "field");
            if (!fVar.range().isFixed()) {
                throw new IllegalArgumentException("Field must have a fixed set of values: " + fVar);
            }
            if (i11 < 0 || i11 > 9) {
                throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i11);
            }
            if (i12 < 1 || i12 > 9) {
                throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i12);
            }
            if (i12 >= i11) {
                this.f85937a = fVar;
                this.f85938b = i11;
                this.f85939c = i12;
                this.f85940d = z11;
                return;
            }
            throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
        }

        private long a(BigDecimal bigDecimal) {
            ValueRange valueRangeRange = this.f85937a.range();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
            return bigDecimal.multiply(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact();
        }

        private BigDecimal b(long j11) {
            ValueRange valueRangeRange = this.f85937a.range();
            valueRangeRange.checkValidValue(j11, this.f85937a);
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
            BigDecimal bigDecimalDivide = BigDecimal.valueOf(j11).subtract(bigDecimalValueOf).divide(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE), 9, RoundingMode.FLOOR);
            return bigDecimalDivide.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : bigDecimalDivide.stripTrailingZeros();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            int i12;
            int i13 = 0;
            int i14 = cVar.m() ? this.f85938b : 0;
            int i15 = cVar.m() ? this.f85939c : 9;
            int length = charSequence.length();
            if (i11 == length) {
                return i14 > 0 ? ~i11 : i11;
            }
            if (this.f85940d) {
                if (charSequence.charAt(i11) != cVar.k().c()) {
                    return i14 > 0 ? ~i11 : i11;
                }
                i11++;
            }
            int i16 = i11;
            int i17 = i14 + i16;
            if (i17 > length) {
                return ~i16;
            }
            int iMin = Math.min(i15 + i16, length);
            int i18 = i16;
            while (true) {
                if (i18 >= iMin) {
                    i12 = i18;
                    break;
                }
                int i19 = i18 + 1;
                int iB = cVar.k().b(charSequence.charAt(i18));
                if (iB >= 0) {
                    i13 = (i13 * 10) + iB;
                    i18 = i19;
                } else {
                    if (i19 < i17) {
                        return ~i16;
                    }
                    i12 = i19 - 1;
                }
            }
            return cVar.q(this.f85937a, a(new BigDecimal(i13).movePointLeft(i12 - i16)), i16, i12);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            Long lF = dVar.f(this.f85937a);
            if (lF == null) {
                return false;
            }
            org.threeten.bp.format.f fVarD = dVar.d();
            BigDecimal bigDecimalB = b(lF.longValue());
            if (bigDecimalB.scale() != 0) {
                String strA = fVarD.a(bigDecimalB.setScale(Math.min(Math.max(bigDecimalB.scale(), this.f85938b), this.f85939c), RoundingMode.FLOOR).toPlainString().substring(2));
                if (this.f85940d) {
                    sb2.append(fVarD.c());
                }
                sb2.append(strA);
                return true;
            }
            if (this.f85938b <= 0) {
                return true;
            }
            if (this.f85940d) {
                sb2.append(fVarD.c());
            }
            for (int i11 = 0; i11 < this.f85938b; i11++) {
                sb2.append(fVarD.f());
            }
            return true;
        }

        public String toString() {
            return "Fraction(" + this.f85937a + SSLClient.COMMA + this.f85938b + SSLClient.COMMA + this.f85939c + (this.f85940d ? ",DecimalPoint" : "") + ")";
        }
    }

    static final class j implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85941a;

        j(int i11) {
            this.f85941a = i11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            int i12;
            int i13;
            org.threeten.bp.format.c cVarE = cVar.e();
            int i14 = this.f85941a;
            int i15 = 0;
            int i16 = i14 < 0 ? 0 : i14;
            if (i14 < 0) {
                i14 = 9;
            }
            DateTimeFormatterBuilder dateTimeFormatterBuilderF = new DateTimeFormatterBuilder().a(org.threeten.bp.format.b.f85978h).f('T');
            ChronoField chronoField = ChronoField.HOUR_OF_DAY;
            DateTimeFormatterBuilder dateTimeFormatterBuilderF2 = dateTimeFormatterBuilderF.m(chronoField, 2).f(':');
            ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
            DateTimeFormatterBuilder dateTimeFormatterBuilderF3 = dateTimeFormatterBuilderF2.m(chronoField2, 2).f(':');
            ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
            DateTimeFormatterBuilder dateTimeFormatterBuilderM = dateTimeFormatterBuilderF3.m(chronoField3, 2);
            ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
            int i17 = dateTimeFormatterBuilderM.c(chronoField4, i16, i14, true).f('Z').v().k(false).parse(cVarE, charSequence, i11);
            if (i17 < 0) {
                return i17;
            }
            long jLongValue = cVarE.j(ChronoField.YEAR).longValue();
            int iIntValue = cVarE.j(ChronoField.MONTH_OF_YEAR).intValue();
            int iIntValue2 = cVarE.j(ChronoField.DAY_OF_MONTH).intValue();
            int iIntValue3 = cVarE.j(chronoField).intValue();
            int iIntValue4 = cVarE.j(chronoField2).intValue();
            Long lJ = cVarE.j(chronoField3);
            Long lJ2 = cVarE.j(chronoField4);
            int iIntValue5 = lJ != null ? lJ.intValue() : 0;
            int iIntValue6 = lJ2 != null ? lJ2.intValue() : 0;
            int i18 = ((int) jLongValue) % 10000;
            if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
                i12 = 0;
                i13 = iIntValue5;
                i15 = 1;
            } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
                cVar.r();
                i13 = 59;
                i12 = iIntValue3;
            } else {
                i12 = iIntValue3;
                i13 = iIntValue5;
            }
            try {
                return cVar.q(chronoField4, iIntValue6, i11, cVar.q(ChronoField.INSTANT_SECONDS, vk0.d.m(jLongValue / WorkRequest.MIN_BACKOFF_MILLIS, 315569520000L) + LocalDateTime.of(i18, iIntValue, iIntValue2, i12, iIntValue4, i13, 0).plusDays(i15).toEpochSecond(ZoneOffset.UTC), i11, i17));
            } catch (RuntimeException unused) {
                return ~i11;
            }
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            Long lF = dVar.f(ChronoField.INSTANT_SECONDS);
            org.threeten.bp.temporal.b bVarE = dVar.e();
            ChronoField chronoField = ChronoField.NANO_OF_SECOND;
            Long lValueOf = bVarE.isSupported(chronoField) ? Long.valueOf(dVar.e().getLong(chronoField)) : 0L;
            int i11 = 0;
            if (lF == null) {
                return false;
            }
            long jLongValue = lF.longValue();
            int iCheckValidIntValue = chronoField.checkValidIntValue(lValueOf.longValue());
            if (jLongValue >= -62167219200L) {
                long j11 = (jLongValue - 315569520000L) + 62167219200L;
                long jD = 1 + vk0.d.d(j11, 315569520000L);
                LocalDateTime localDateTimeOfEpochSecond = LocalDateTime.ofEpochSecond(vk0.d.g(j11, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
                if (jD > 0) {
                    sb2.append('+');
                    sb2.append(jD);
                }
                sb2.append(localDateTimeOfEpochSecond);
                if (localDateTimeOfEpochSecond.getSecond() == 0) {
                    sb2.append(":00");
                }
            } else {
                long j12 = jLongValue + 62167219200L;
                long j13 = j12 / 315569520000L;
                long j14 = j12 % 315569520000L;
                LocalDateTime localDateTimeOfEpochSecond2 = LocalDateTime.ofEpochSecond(j14 - 62167219200L, 0, ZoneOffset.UTC);
                int length = sb2.length();
                sb2.append(localDateTimeOfEpochSecond2);
                if (localDateTimeOfEpochSecond2.getSecond() == 0) {
                    sb2.append(":00");
                }
                if (j13 < 0) {
                    if (localDateTimeOfEpochSecond2.getYear() == -10000) {
                        sb2.replace(length, length + 2, Long.toString(j13 - 1));
                    } else if (j14 == 0) {
                        sb2.insert(length, j13);
                    } else {
                        sb2.insert(length + 1, Math.abs(j13));
                    }
                }
            }
            int i12 = this.f85941a;
            if (i12 == -2) {
                if (iCheckValidIntValue != 0) {
                    sb2.append('.');
                    if (iCheckValidIntValue % PlaybackException.CUSTOM_ERROR_CODE_BASE == 0) {
                        sb2.append(Integer.toString((iCheckValidIntValue / PlaybackException.CUSTOM_ERROR_CODE_BASE) + 1000).substring(1));
                    } else if (iCheckValidIntValue % 1000 == 0) {
                        sb2.append(Integer.toString((iCheckValidIntValue / 1000) + PlaybackException.CUSTOM_ERROR_CODE_BASE).substring(1));
                    } else {
                        sb2.append(Integer.toString(iCheckValidIntValue + 1000000000).substring(1));
                    }
                }
            } else if (i12 > 0 || (i12 == -1 && iCheckValidIntValue > 0)) {
                sb2.append('.');
                int i13 = 100000000;
                while (true) {
                    int i14 = this.f85941a;
                    if ((i14 != -1 || iCheckValidIntValue <= 0) && i11 >= i14) {
                        break;
                    }
                    int i15 = iCheckValidIntValue / i13;
                    sb2.append((char) (i15 + 48));
                    iCheckValidIntValue -= i15 * i13;
                    i13 /= 10;
                    i11++;
                }
            }
            sb2.append('Z');
            return true;
        }

        public String toString() {
            return "Instant()";
        }
    }

    static class k implements h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int[] f85942f = {0, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, 1000000000};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.threeten.bp.temporal.f f85943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f85944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f85945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final SignStyle f85946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f85947e;

        /* synthetic */ k(org.threeten.bp.temporal.f fVar, int i11, int i12, SignStyle signStyle, int i13, a aVar) {
            this(fVar, i11, i12, signStyle, i13);
        }

        boolean b(org.threeten.bp.format.c cVar) {
            int i11 = this.f85947e;
            return i11 == -1 || (i11 > 0 && this.f85944b == this.f85945c && this.f85946d == SignStyle.NOT_NEGATIVE);
        }

        int c(org.threeten.bp.format.c cVar, long j11, int i11, int i12) {
            return cVar.q(this.f85943a, j11, i11, i12);
        }

        k d() {
            return this.f85947e == -1 ? this : new k(this.f85943a, this.f85944b, this.f85945c, this.f85946d, -1);
        }

        k e(int i11) {
            return new k(this.f85943a, this.f85944b, this.f85945c, this.f85946d, this.f85947e + i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:101:0x014f, code lost:
        
            if (r0 > r19.f85944b) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x0154, code lost:
        
            return ~(r7 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0157, code lost:
        
            if (r0 <= r19.f85944b) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x015a, code lost:
        
            return ~r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x015b, code lost:
        
            r2 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x015c, code lost:
        
            if (r13 == null) goto L115;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x0164, code lost:
        
            if (r13.bitLength() <= 63) goto L113;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x0166, code lost:
        
            r13 = r13.divide(java.math.BigInteger.TEN);
            r5 = r5 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x017b, code lost:
        
            return c(r20, r13.longValue(), r7, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x0185, code lost:
        
            return c(r20, r2, r7, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x010a, code lost:
        
            r5 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x010f, code lost:
        
            if (r0 == false) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0111, code lost:
        
            if (r13 == null) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0119, code lost:
        
            if (r13.equals(java.math.BigInteger.ZERO) == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x011f, code lost:
        
            if (r20.m() == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0124, code lost:
        
            return ~(r7 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0125, code lost:
        
            r13 = r13.negate();
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x012f, code lost:
        
            if (r14 != 0) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0135, code lost:
        
            if (r20.m() == false) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x0139, code lost:
        
            return ~(r7 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x013a, code lost:
        
            r2 = -r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0141, code lost:
        
            if (r19.f85946d != org.threeten.bp.format.SignStyle.EXCEEDS_PAD) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0147, code lost:
        
            if (r20.m() == false) goto L108;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x0149, code lost:
        
            r0 = r5 - r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x014b, code lost:
        
            if (r2 == false) goto L104;
         */
        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int parse(org.threeten.bp.format.c r20, java.lang.CharSequence r21, int r22) {
            /*
                Method dump skipped, instruction units count: 390
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.threeten.bp.format.DateTimeFormatterBuilder.k.parse(org.threeten.bp.format.c, java.lang.CharSequence, int):int");
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            Long lF = dVar.f(this.f85943a);
            if (lF == null) {
                return false;
            }
            long jA = a(dVar, lF.longValue());
            org.threeten.bp.format.f fVarD = dVar.d();
            String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
            if (string.length() > this.f85945c) {
                throw new DateTimeException("Field " + this.f85943a + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + this.f85945c);
            }
            String strA = fVarD.a(string);
            if (jA >= 0) {
                int i11 = d.f85932a[this.f85946d.ordinal()];
                if (i11 == 1) {
                    if (this.f85944b < 19 && jA >= f85942f[r4]) {
                        sb2.append(fVarD.e());
                    }
                } else if (i11 == 2) {
                    sb2.append(fVarD.e());
                }
            } else {
                int i12 = d.f85932a[this.f85946d.ordinal()];
                if (i12 == 1 || i12 == 2 || i12 == 3) {
                    sb2.append(fVarD.d());
                } else if (i12 == 4) {
                    throw new DateTimeException("Field " + this.f85943a + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
                }
            }
            for (int i13 = 0; i13 < this.f85944b - strA.length(); i13++) {
                sb2.append(fVarD.f());
            }
            sb2.append(strA);
            return true;
        }

        public String toString() {
            int i11 = this.f85944b;
            if (i11 == 1 && this.f85945c == 19 && this.f85946d == SignStyle.NORMAL) {
                return "Value(" + this.f85943a + ")";
            }
            if (i11 == this.f85945c && this.f85946d == SignStyle.NOT_NEGATIVE) {
                return "Value(" + this.f85943a + SSLClient.COMMA + this.f85944b + ")";
            }
            return "Value(" + this.f85943a + SSLClient.COMMA + this.f85944b + SSLClient.COMMA + this.f85945c + SSLClient.COMMA + this.f85946d + ")";
        }

        k(org.threeten.bp.temporal.f fVar, int i11, int i12, SignStyle signStyle) {
            this.f85943a = fVar;
            this.f85944b = i11;
            this.f85945c = i12;
            this.f85946d = signStyle;
            this.f85947e = 0;
        }

        private k(org.threeten.bp.temporal.f fVar, int i11, int i12, SignStyle signStyle, int i13) {
            this.f85943a = fVar;
            this.f85944b = i11;
            this.f85945c = i12;
            this.f85946d = signStyle;
            this.f85947e = i13;
        }

        long a(org.threeten.bp.format.d dVar, long j11) {
            return j11;
        }
    }

    static final class l implements h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String[] f85948c = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS"};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final l f85949d = new l("Z", "+HH:MM:ss");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85951b;

        l(String str, String str2) {
            vk0.d.h(str, "noOffsetText");
            vk0.d.h(str2, "pattern");
            this.f85950a = str;
            this.f85951b = a(str2);
        }

        private int a(String str) {
            int i11 = 0;
            while (true) {
                String[] strArr = f85948c;
                if (i11 >= strArr.length) {
                    throw new IllegalArgumentException("Invalid zone offset pattern: " + str);
                }
                if (strArr[i11].equals(str)) {
                    return i11;
                }
                i11++;
            }
        }

        private boolean b(int[] iArr, int i11, CharSequence charSequence, boolean z11) {
            int i12;
            int i13 = this.f85951b;
            if ((i13 + 3) / 2 < i11) {
                return false;
            }
            int i14 = iArr[0];
            if (i13 % 2 == 0 && i11 > 1) {
                int i15 = i14 + 1;
                if (i15 > charSequence.length() || charSequence.charAt(i14) != ':') {
                    return z11;
                }
                i14 = i15;
            }
            if (i14 + 2 > charSequence.length()) {
                return z11;
            }
            int i16 = i14 + 1;
            char cCharAt = charSequence.charAt(i14);
            int i17 = i16 + 1;
            char cCharAt2 = charSequence.charAt(i16);
            if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || (i12 = ((cCharAt - '0') * 10) + (cCharAt2 - '0')) < 0 || i12 > 59) {
                return z11;
            }
            iArr[i11] = i12;
            iArr[0] = i17;
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int parse(org.threeten.bp.format.c r16, java.lang.CharSequence r17, int r18) {
            /*
                r15 = this;
                r0 = r15
                r7 = r17
                r8 = r18
                int r1 = r17.length()
                java.lang.String r2 = r0.f85950a
                int r9 = r2.length()
                if (r9 != 0) goto L22
                if (r8 != r1) goto L45
                org.threeten.bp.temporal.ChronoField r2 = org.threeten.bp.temporal.ChronoField.OFFSET_SECONDS
                r3 = 0
                r1 = r16
                r5 = r18
                r6 = r18
                int r1 = r1.q(r2, r3, r5, r6)
                return r1
            L22:
                if (r8 != r1) goto L26
                int r1 = ~r8
                return r1
            L26:
                java.lang.String r4 = r0.f85950a
                r5 = 0
                r1 = r16
                r2 = r17
                r3 = r18
                r6 = r9
                boolean r1 = r1.u(r2, r3, r4, r5, r6)
                if (r1 == 0) goto L45
                org.threeten.bp.temporal.ChronoField r2 = org.threeten.bp.temporal.ChronoField.OFFSET_SECONDS
                r3 = 0
                int r6 = r8 + r9
                r1 = r16
                r5 = r18
                int r1 = r1.q(r2, r3, r5, r6)
                return r1
            L45:
                char r1 = r17.charAt(r18)
                r2 = 43
                r3 = 45
                if (r1 == r2) goto L51
                if (r1 != r3) goto La3
            L51:
                r2 = 1
                if (r1 != r3) goto L56
                r1 = -1
                goto L57
            L56:
                r1 = r2
            L57:
                r3 = 4
                int[] r3 = new int[r3]
                int r4 = r8 + 1
                r5 = 0
                r3[r5] = r4
                boolean r4 = r15.b(r3, r2, r7, r2)
                r6 = 2
                r10 = 3
                if (r4 != 0) goto L7d
                int r4 = r0.f85951b
                if (r4 < r10) goto L6d
                r4 = r2
                goto L6e
            L6d:
                r4 = r5
            L6e:
                boolean r4 = r15.b(r3, r6, r7, r4)
                if (r4 != 0) goto L7d
                boolean r4 = r15.b(r3, r10, r7, r5)
                if (r4 == 0) goto L7b
                goto L7d
            L7b:
                r4 = r5
                goto L7e
            L7d:
                r4 = r2
            L7e:
                if (r4 != 0) goto La3
                long r11 = (long) r1
                r1 = r3[r2]
                long r1 = (long) r1
                r13 = 3600(0xe10, double:1.7786E-320)
                long r1 = r1 * r13
                r4 = r3[r6]
                long r6 = (long) r4
                r13 = 60
                long r6 = r6 * r13
                long r1 = r1 + r6
                r4 = r3[r10]
                long r6 = (long) r4
                long r1 = r1 + r6
                long r6 = r11 * r1
                org.threeten.bp.temporal.ChronoField r2 = org.threeten.bp.temporal.ChronoField.OFFSET_SECONDS
                r9 = r3[r5]
                r1 = r16
                r3 = r6
                r5 = r18
                r6 = r9
                int r1 = r1.q(r2, r3, r5, r6)
                return r1
            La3:
                if (r9 != 0) goto Lb4
                org.threeten.bp.temporal.ChronoField r2 = org.threeten.bp.temporal.ChronoField.OFFSET_SECONDS
                r3 = 0
                int r6 = r8 + r9
                r1 = r16
                r5 = r18
                int r1 = r1.q(r2, r3, r5, r6)
                return r1
            Lb4:
                int r1 = ~r8
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.threeten.bp.format.DateTimeFormatterBuilder.l.parse(org.threeten.bp.format.c, java.lang.CharSequence, int):int");
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            Long lF = dVar.f(ChronoField.OFFSET_SECONDS);
            if (lF == null) {
                return false;
            }
            int iP = vk0.d.p(lF.longValue());
            if (iP == 0) {
                sb2.append(this.f85950a);
            } else {
                int iAbs = Math.abs((iP / 3600) % 100);
                int iAbs2 = Math.abs((iP / 60) % 60);
                int iAbs3 = Math.abs(iP % 60);
                int length = sb2.length();
                sb2.append(iP < 0 ? "-" : "+");
                sb2.append((char) ((iAbs / 10) + 48));
                sb2.append((char) ((iAbs % 10) + 48));
                int i11 = this.f85951b;
                if (i11 >= 3 || (i11 >= 1 && iAbs2 > 0)) {
                    int i12 = i11 % 2;
                    String str = SSLClient.COLON;
                    sb2.append(i12 == 0 ? SSLClient.COLON : "");
                    sb2.append((char) ((iAbs2 / 10) + 48));
                    sb2.append((char) ((iAbs2 % 10) + 48));
                    iAbs += iAbs2;
                    int i13 = this.f85951b;
                    if (i13 >= 7 || (i13 >= 5 && iAbs3 > 0)) {
                        if (i13 % 2 != 0) {
                            str = "";
                        }
                        sb2.append(str);
                        sb2.append((char) ((iAbs3 / 10) + 48));
                        sb2.append((char) ((iAbs3 % 10) + 48));
                        iAbs += iAbs3;
                    }
                }
                if (iAbs == 0) {
                    sb2.setLength(length);
                    sb2.append(this.f85950a);
                }
            }
            return true;
        }

        public String toString() {
            return "Offset(" + f85948c[this.f85951b] + ",'" + this.f85950a.replace("'", "''") + "')";
        }
    }

    static final class m implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f85952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char f85954c;

        m(h hVar, int i11, char c11) {
            this.f85952a = hVar;
            this.f85953b = i11;
            this.f85954c = c11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            boolean zM = cVar.m();
            boolean zL = cVar.l();
            if (i11 > charSequence.length()) {
                throw new IndexOutOfBoundsException();
            }
            if (i11 == charSequence.length()) {
                return ~i11;
            }
            int length = this.f85953b + i11;
            if (length > charSequence.length()) {
                if (zM) {
                    return ~i11;
                }
                length = charSequence.length();
            }
            int i12 = i11;
            while (i12 < length) {
                char cCharAt = charSequence.charAt(i12);
                char c11 = this.f85954c;
                if (!zL) {
                    if (!cVar.c(cCharAt, c11)) {
                        break;
                    }
                    i12++;
                } else {
                    if (cCharAt != c11) {
                        break;
                    }
                    i12++;
                }
            }
            int i13 = this.f85952a.parse(cVar, charSequence.subSequence(0, length), i12);
            return (i13 == length || !zM) ? i13 : ~(i11 + i12);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            int length = sb2.length();
            if (!this.f85952a.print(dVar, sb2)) {
                return false;
            }
            int length2 = sb2.length() - length;
            if (length2 <= this.f85953b) {
                for (int i11 = 0; i11 < this.f85953b - length2; i11++) {
                    sb2.insert(length, this.f85954c);
                }
                return true;
            }
            throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + this.f85953b);
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Pad(");
            sb2.append(this.f85952a);
            sb2.append(SSLClient.COMMA);
            sb2.append(this.f85953b);
            if (this.f85954c == ' ') {
                str = ")";
            } else {
                str = ",'" + this.f85954c + "')";
            }
            sb2.append(str);
            return sb2.toString();
        }
    }

    static final class n extends k {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final LocalDate f85955k = LocalDate.of(PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 1, 1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f85956g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final org.threeten.bp.chrono.a f85957i;

        private n(org.threeten.bp.temporal.f fVar, int i11, int i12, int i13, org.threeten.bp.chrono.a aVar, int i14) {
            super(fVar, i11, i12, SignStyle.NOT_NEGATIVE, i14, null);
            this.f85956g = i13;
            this.f85957i = aVar;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        long a(org.threeten.bp.format.d dVar, long j11) {
            long jAbs = Math.abs(j11);
            int i11 = this.f85956g;
            if (this.f85957i != null) {
                i11 = org.threeten.bp.chrono.e.from(dVar.e()).date(this.f85957i).get(this.f85943a);
            }
            if (j11 >= i11) {
                int i12 = k.f85942f[this.f85944b];
                if (j11 < i11 + i12) {
                    return jAbs % ((long) i12);
                }
            }
            return jAbs % ((long) k.f85942f[this.f85945c]);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        boolean b(org.threeten.bp.format.c cVar) {
            if (cVar.m()) {
                return super.b(cVar);
            }
            return false;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        int c(org.threeten.bp.format.c cVar, long j11, int i11, int i12) {
            int i13 = this.f85956g;
            if (this.f85957i != null) {
                i13 = cVar.h().date(this.f85957i).get(this.f85943a);
                cVar.b(this, j11, i11, i12);
            }
            int i14 = i12 - i11;
            int i15 = this.f85944b;
            if (i14 == i15 && j11 >= 0) {
                long j12 = k.f85942f[i15];
                long j13 = i13;
                long j14 = j13 - (j13 % j12);
                j11 = i13 > 0 ? j14 + j11 : j14 - j11;
                if (j11 < j13) {
                    j11 += j12;
                }
            }
            return cVar.q(this.f85943a, j11, i11, i12);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        k d() {
            return this.f85947e == -1 ? this : new n(this.f85943a, this.f85944b, this.f85945c, this.f85956g, this.f85957i, -1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public n e(int i11) {
            return new n(this.f85943a, this.f85944b, this.f85945c, this.f85956g, this.f85957i, this.f85947e + i11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ReducedValue(");
            sb2.append(this.f85943a);
            sb2.append(SSLClient.COMMA);
            sb2.append(this.f85944b);
            sb2.append(SSLClient.COMMA);
            sb2.append(this.f85945c);
            sb2.append(SSLClient.COMMA);
            Object objValueOf = this.f85957i;
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.f85956g);
            }
            sb2.append(objValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    static final class o implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85958a;

        o(String str) {
            this.f85958a = str;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            if (i11 > charSequence.length() || i11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            String str = this.f85958a;
            return !cVar.u(charSequence, i11, str, 0, str.length()) ? ~i11 : i11 + this.f85958a.length();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            sb2.append(this.f85958a);
            return true;
        }

        public String toString() {
            return "'" + this.f85958a.replace("'", "''") + "'";
        }
    }

    static final class p implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.threeten.bp.temporal.f f85959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextStyle f85960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final org.threeten.bp.format.e f85961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile k f85962d;

        p(org.threeten.bp.temporal.f fVar, TextStyle textStyle, org.threeten.bp.format.e eVar) {
            this.f85959a = fVar;
            this.f85960b = textStyle;
            this.f85961c = eVar;
        }

        private k a() {
            if (this.f85962d == null) {
                this.f85962d = new k(this.f85959a, 1, 19, SignStyle.NORMAL);
            }
            return this.f85962d;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            int length = charSequence.length();
            if (i11 < 0 || i11 > length) {
                throw new IndexOutOfBoundsException();
            }
            Iterator<Map.Entry<String, Long>> itC = this.f85961c.c(this.f85959a, cVar.m() ? this.f85960b : null, cVar.i());
            if (itC != null) {
                while (itC.hasNext()) {
                    Map.Entry<String, Long> next = itC.next();
                    String key = next.getKey();
                    if (cVar.u(key, 0, charSequence, i11, key.length())) {
                        return cVar.q(this.f85959a, next.getValue().longValue(), i11, i11 + key.length());
                    }
                }
                if (cVar.m()) {
                    return ~i11;
                }
            }
            return a().parse(cVar, charSequence, i11);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            Long lF = dVar.f(this.f85959a);
            if (lF == null) {
                return false;
            }
            String strB = this.f85961c.b(this.f85959a, lF.longValue(), this.f85960b, dVar.c());
            if (strB == null) {
                return a().print(dVar, sb2);
            }
            sb2.append(strB);
            return true;
        }

        public String toString() {
            if (this.f85960b == TextStyle.FULL) {
                return "Text(" + this.f85959a + ")";
            }
            return "Text(" + this.f85959a + SSLClient.COMMA + this.f85960b + ")";
        }
    }

    static final class q implements h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static volatile Map.Entry<Integer, a> f85963c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.threeten.bp.temporal.h<ZoneId> f85964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f85965b;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final int f85966a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Map<CharSequence, a> f85967b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Map<String, a> f85968c;

            /* synthetic */ a(int i11, a aVar) {
                this(i11);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c(String str) {
                int length = str.length();
                int i11 = this.f85966a;
                if (length == i11) {
                    this.f85967b.put(str, null);
                    this.f85968c.put(str.toLowerCase(Locale.ENGLISH), null);
                } else if (length > i11) {
                    String strSubstring = str.substring(0, i11);
                    a aVar = this.f85967b.get(strSubstring);
                    if (aVar == null) {
                        aVar = new a(length);
                        this.f85967b.put(strSubstring, aVar);
                        this.f85968c.put(strSubstring.toLowerCase(Locale.ENGLISH), aVar);
                    }
                    aVar.c(str);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public a d(CharSequence charSequence, boolean z11) {
                return z11 ? this.f85967b.get(charSequence) : this.f85968c.get(charSequence.toString().toLowerCase(Locale.ENGLISH));
            }

            private a(int i11) {
                this.f85967b = new HashMap();
                this.f85968c = new HashMap();
                this.f85966a = i11;
            }
        }

        q(org.threeten.bp.temporal.h<ZoneId> hVar, String str) {
            this.f85964a = hVar;
            this.f85965b = str;
        }

        private ZoneId a(Set<String> set, String str, boolean z11) {
            if (str == null) {
                return null;
            }
            if (z11) {
                if (set.contains(str)) {
                    return ZoneId.of(str);
                }
                return null;
            }
            for (String str2 : set) {
                if (str2.equalsIgnoreCase(str)) {
                    return ZoneId.of(str2);
                }
            }
            return null;
        }

        private int b(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11, int i12) {
            String upperCase = charSequence.subSequence(i11, i12).toString().toUpperCase();
            org.threeten.bp.format.c cVarE = cVar.e();
            if (i12 < charSequence.length() && cVar.c(charSequence.charAt(i12), 'Z')) {
                cVar.o(ZoneId.ofOffset(upperCase, ZoneOffset.UTC));
                return i12;
            }
            int i13 = l.f85949d.parse(cVarE, charSequence, i12);
            if (i13 < 0) {
                cVar.o(ZoneId.ofOffset(upperCase, ZoneOffset.UTC));
                return i12;
            }
            cVar.o(ZoneId.ofOffset(upperCase, ZoneOffset.ofTotalSeconds((int) cVarE.j(ChronoField.OFFSET_SECONDS).longValue())));
            return i13;
        }

        private static a c(Set<String> set) {
            ArrayList arrayList = new ArrayList(set);
            Collections.sort(arrayList, DateTimeFormatterBuilder.f85921j);
            a aVar = new a(((String) arrayList.get(0)).length(), null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aVar.c((String) it.next());
            }
            return aVar;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            int i12;
            int length = charSequence.length();
            if (i11 > length) {
                throw new IndexOutOfBoundsException();
            }
            if (i11 == length) {
                return ~i11;
            }
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '+' || cCharAt == '-') {
                org.threeten.bp.format.c cVarE = cVar.e();
                int i13 = l.f85949d.parse(cVarE, charSequence, i11);
                if (i13 < 0) {
                    return i13;
                }
                cVar.o(ZoneOffset.ofTotalSeconds((int) cVarE.j(ChronoField.OFFSET_SECONDS).longValue()));
                return i13;
            }
            int i14 = i11 + 2;
            if (length >= i14) {
                char cCharAt2 = charSequence.charAt(i11 + 1);
                if (cVar.c(cCharAt, 'U') && cVar.c(cCharAt2, 'T')) {
                    int i15 = i11 + 3;
                    return (length < i15 || !cVar.c(charSequence.charAt(i14), 'C')) ? b(cVar, charSequence, i11, i14) : b(cVar, charSequence, i11, i15);
                }
                if (cVar.c(cCharAt, 'G') && length >= (i12 = i11 + 3) && cVar.c(cCharAt2, 'M') && cVar.c(charSequence.charAt(i14), 'T')) {
                    return b(cVar, charSequence, i11, i12);
                }
            }
            Set<String> setA = org.threeten.bp.zone.a.a();
            int size = setA.size();
            Map.Entry<Integer, a> simpleImmutableEntry = f85963c;
            if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                synchronized (this) {
                    simpleImmutableEntry = f85963c;
                    if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry<>(Integer.valueOf(size), c(setA));
                        f85963c = simpleImmutableEntry;
                    }
                }
            }
            a value = simpleImmutableEntry.getValue();
            String str = null;
            String str2 = null;
            while (value != null) {
                int i16 = value.f85966a + i11;
                if (i16 > length) {
                    break;
                }
                String string = charSequence.subSequence(i11, i16).toString();
                value = value.d(string, cVar.l());
                str2 = str;
                str = string;
            }
            ZoneId zoneIdA = a(setA, str, cVar.l());
            if (zoneIdA == null) {
                zoneIdA = a(setA, str2, cVar.l());
                if (zoneIdA == null) {
                    if (!cVar.c(cCharAt, 'Z')) {
                        return ~i11;
                    }
                    cVar.o(ZoneOffset.UTC);
                    return i11 + 1;
                }
                str = str2;
            }
            cVar.o(zoneIdA);
            return i11 + str.length();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            ZoneId zoneId = (ZoneId) dVar.g(this.f85964a);
            if (zoneId == null) {
                return false;
            }
            sb2.append(zoneId.getId());
            return true;
        }

        public String toString() {
            return this.f85965b;
        }
    }

    static final class r implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Comparator<String> f85969b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextStyle f85970a;

        static class a implements Comparator<String> {
            a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(String str, String str2) {
                int length = str2.length() - str.length();
                return length == 0 ? str.compareTo(str2) : length;
            }
        }

        r(TextStyle textStyle) {
            this.f85970a = (TextStyle) vk0.d.h(textStyle, "textStyle");
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.c cVar, CharSequence charSequence, int i11) {
            TreeMap treeMap = new TreeMap(f85969b);
            for (String str : ZoneId.getAvailableZoneIds()) {
                treeMap.put(str, str);
                TimeZone timeZone = TimeZone.getTimeZone(str);
                int i12 = this.f85970a.asNormal() == TextStyle.FULL ? 1 : 0;
                treeMap.put(timeZone.getDisplayName(false, i12, cVar.i()), str);
                treeMap.put(timeZone.getDisplayName(true, i12, cVar.i()), str);
            }
            for (Map.Entry entry : treeMap.entrySet()) {
                String str2 = (String) entry.getKey();
                if (cVar.u(charSequence, i11, str2, 0, str2.length())) {
                    cVar.o(ZoneId.of((String) entry.getValue()));
                    return i11 + str2.length();
                }
            }
            return ~i11;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(org.threeten.bp.format.d dVar, StringBuilder sb2) {
            ZoneId zoneId = (ZoneId) dVar.g(org.threeten.bp.temporal.g.g());
            if (zoneId == null) {
                return false;
            }
            if (zoneId.normalized() instanceof ZoneOffset) {
                sb2.append(zoneId.getId());
                return true;
            }
            org.threeten.bp.temporal.b bVarE = dVar.e();
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            sb2.append(TimeZone.getTimeZone(zoneId.getId()).getDisplayName(bVarE.isSupported(chronoField) ? zoneId.getRules().isDaylightSavings(Instant.ofEpochSecond(bVarE.getLong(chronoField))) : false, this.f85970a.asNormal() == TextStyle.FULL ? 1 : 0, dVar.c()));
            return true;
        }

        public String toString() {
            return "ZoneText(" + this.f85970a + ")";
        }
    }

    static {
        HashMap map = new HashMap();
        f85920i = map;
        map.put('G', ChronoField.ERA);
        map.put('y', ChronoField.YEAR_OF_ERA);
        map.put('u', ChronoField.YEAR);
        org.threeten.bp.temporal.f fVar = IsoFields.f86035b;
        map.put('Q', fVar);
        map.put('q', fVar);
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        map.put('M', chronoField);
        map.put('L', chronoField);
        map.put('D', ChronoField.DAY_OF_YEAR);
        map.put('d', ChronoField.DAY_OF_MONTH);
        map.put('F', ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        map.put('E', chronoField2);
        map.put('c', chronoField2);
        map.put('e', chronoField2);
        map.put('a', ChronoField.AMPM_OF_DAY);
        map.put('H', ChronoField.HOUR_OF_DAY);
        map.put('k', ChronoField.CLOCK_HOUR_OF_DAY);
        map.put('K', ChronoField.HOUR_OF_AMPM);
        map.put('h', ChronoField.CLOCK_HOUR_OF_AMPM);
        map.put('m', ChronoField.MINUTE_OF_HOUR);
        map.put('s', ChronoField.SECOND_OF_MINUTE);
        ChronoField chronoField3 = ChronoField.NANO_OF_SECOND;
        map.put('S', chronoField3);
        map.put('A', ChronoField.MILLI_OF_DAY);
        map.put('n', chronoField3);
        map.put('N', ChronoField.NANO_OF_DAY);
        f85921j = new c();
    }

    public DateTimeFormatterBuilder() {
        this.f85922a = this;
        this.f85924c = new ArrayList();
        this.f85928g = -1;
        this.f85923b = null;
        this.f85925d = false;
    }

    private int e(h hVar) {
        vk0.d.h(hVar, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f85922a;
        int i11 = dateTimeFormatterBuilder.f85926e;
        if (i11 > 0) {
            if (hVar != null) {
                hVar = new m(hVar, i11, dateTimeFormatterBuilder.f85927f);
            }
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f85922a;
            dateTimeFormatterBuilder2.f85926e = 0;
            dateTimeFormatterBuilder2.f85927f = (char) 0;
        }
        this.f85922a.f85924c.add(hVar);
        this.f85922a.f85928g = -1;
        return r4.f85924c.size() - 1;
    }

    private DateTimeFormatterBuilder l(k kVar) {
        k kVarD;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f85922a;
        int i11 = dateTimeFormatterBuilder.f85928g;
        if (i11 < 0 || !(dateTimeFormatterBuilder.f85924c.get(i11) instanceof k)) {
            this.f85922a.f85928g = e(kVar);
        } else {
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f85922a;
            int i12 = dateTimeFormatterBuilder2.f85928g;
            k kVar2 = (k) dateTimeFormatterBuilder2.f85924c.get(i12);
            int i13 = kVar.f85944b;
            int i14 = kVar.f85945c;
            if (i13 == i14 && kVar.f85946d == SignStyle.NOT_NEGATIVE) {
                kVarD = kVar2.e(i14);
                e(kVar.d());
                this.f85922a.f85928g = i12;
            } else {
                kVarD = kVar2.d();
                this.f85922a.f85928g = e(kVar);
            }
            this.f85922a.f85924c.set(i12, kVarD);
        }
        return this;
    }

    public DateTimeFormatterBuilder a(org.threeten.bp.format.b bVar) {
        vk0.d.h(bVar, "formatter");
        e(bVar.k(false));
        return this;
    }

    public DateTimeFormatterBuilder b(TextStyle textStyle) {
        vk0.d.h(textStyle, "textStyle");
        e(new f(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder c(org.threeten.bp.temporal.f fVar, int i11, int i12, boolean z11) {
        e(new i(fVar, i11, i12, z11));
        return this;
    }

    public DateTimeFormatterBuilder d() {
        e(new j(-2));
        return this;
    }

    public DateTimeFormatterBuilder f(char c11) {
        e(new e(c11));
        return this;
    }

    public DateTimeFormatterBuilder g(String str) {
        vk0.d.h(str, "literal");
        if (str.length() > 0) {
            if (str.length() == 1) {
                e(new e(str.charAt(0)));
            } else {
                e(new o(str));
            }
        }
        return this;
    }

    public DateTimeFormatterBuilder h(String str, String str2) {
        e(new l(str2, str));
        return this;
    }

    public DateTimeFormatterBuilder i() {
        e(l.f85949d);
        return this;
    }

    public DateTimeFormatterBuilder j(org.threeten.bp.temporal.f fVar, Map<Long, String> map) {
        vk0.d.h(fVar, "field");
        vk0.d.h(map, "textLookup");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        TextStyle textStyle = TextStyle.FULL;
        e(new p(fVar, textStyle, new b(new g.b(Collections.singletonMap(textStyle, linkedHashMap)))));
        return this;
    }

    public DateTimeFormatterBuilder k(org.threeten.bp.temporal.f fVar, TextStyle textStyle) {
        vk0.d.h(fVar, "field");
        vk0.d.h(textStyle, "textStyle");
        e(new p(fVar, textStyle, org.threeten.bp.format.e.a()));
        return this;
    }

    public DateTimeFormatterBuilder m(org.threeten.bp.temporal.f fVar, int i11) {
        vk0.d.h(fVar, "field");
        if (i11 >= 1 && i11 <= 19) {
            l(new k(fVar, i11, i11, SignStyle.NOT_NEGATIVE));
            return this;
        }
        throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i11);
    }

    public DateTimeFormatterBuilder n(org.threeten.bp.temporal.f fVar, int i11, int i12, SignStyle signStyle) {
        if (i11 == i12 && signStyle == SignStyle.NOT_NEGATIVE) {
            return m(fVar, i12);
        }
        vk0.d.h(fVar, "field");
        vk0.d.h(signStyle, "signStyle");
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i11);
        }
        if (i12 < 1 || i12 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i12);
        }
        if (i12 >= i11) {
            l(new k(fVar, i11, i12, signStyle));
            return this;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
    }

    public DateTimeFormatterBuilder o() {
        e(new q(f85919h, "ZoneRegionId()"));
        return this;
    }

    public DateTimeFormatterBuilder p(TextStyle textStyle) {
        e(new r(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder q() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f85922a;
        if (dateTimeFormatterBuilder.f85923b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (dateTimeFormatterBuilder.f85924c.size() > 0) {
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f85922a;
            g gVar = new g(dateTimeFormatterBuilder2.f85924c, dateTimeFormatterBuilder2.f85925d);
            this.f85922a = this.f85922a.f85923b;
            e(gVar);
        } else {
            this.f85922a = this.f85922a.f85923b;
        }
        return this;
    }

    public DateTimeFormatterBuilder r() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f85922a;
        dateTimeFormatterBuilder.f85928g = -1;
        this.f85922a = new DateTimeFormatterBuilder(dateTimeFormatterBuilder, true);
        return this;
    }

    public DateTimeFormatterBuilder s() {
        e(SettingsParser.INSENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder t() {
        e(SettingsParser.SENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder u() {
        e(SettingsParser.LENIENT);
        return this;
    }

    public org.threeten.bp.format.b v() {
        return w(Locale.getDefault());
    }

    public org.threeten.bp.format.b w(Locale locale) {
        vk0.d.h(locale, AuthenticationConstants.FACET_LOCALE);
        while (this.f85922a.f85923b != null) {
            q();
        }
        return new org.threeten.bp.format.b(new g(this.f85924c, false), locale, org.threeten.bp.format.f.f86024e, ResolverStyle.SMART, null, null, null);
    }

    org.threeten.bp.format.b x(ResolverStyle resolverStyle) {
        return v().m(resolverStyle);
    }

    private DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder, boolean z11) {
        this.f85922a = this;
        this.f85924c = new ArrayList();
        this.f85928g = -1;
        this.f85923b = dateTimeFormatterBuilder;
        this.f85925d = z11;
    }
}
