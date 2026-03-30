package io.netty.handler.codec;

import com.google.android.exoplayer2.PlaybackException;
import io.netty.util.AsciiString;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import java.util.BitSet;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public final class DateFormatter {
    private static final String[] CALENDAR_MONTH_TO_SHORT_NAME;
    private static final String[] DAY_OF_WEEK_TO_SHORT_NAME;
    private static final BitSet DELIMITERS;
    private static final FastThreadLocal<DateFormatter> INSTANCES;
    private final GregorianCalendar cal;
    private int dayOfMonth;
    private boolean dayOfMonthFound;
    private int hours;
    private int minutes;
    private int month;
    private boolean monthFound;

    /* JADX INFO: renamed from: sb, reason: collision with root package name */
    private final StringBuilder f78724sb;
    private int seconds;
    private boolean timeFound;
    private int year;
    private boolean yearFound;

    static {
        BitSet bitSet = new BitSet();
        DELIMITERS = bitSet;
        bitSet.set(9);
        for (char c11 = ' '; c11 <= '/'; c11 = (char) (c11 + 1)) {
            DELIMITERS.set(c11);
        }
        for (char c12 = ';'; c12 <= '@'; c12 = (char) (c12 + 1)) {
            DELIMITERS.set(c12);
        }
        for (char c13 = '['; c13 <= '`'; c13 = (char) (c13 + 1)) {
            DELIMITERS.set(c13);
        }
        for (char c14 = '{'; c14 <= '~'; c14 = (char) (c14 + 1)) {
            DELIMITERS.set(c14);
        }
        DAY_OF_WEEK_TO_SHORT_NAME = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        CALENDAR_MONTH_TO_SHORT_NAME = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        INSTANCES = new FastThreadLocal<DateFormatter>() { // from class: io.netty.handler.codec.DateFormatter.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.concurrent.FastThreadLocal
            public DateFormatter initialValue() {
                return new DateFormatter();
            }
        };
    }

    public static StringBuilder append(Date date, StringBuilder sb2) {
        return formatter().append0((Date) ObjectUtil.checkNotNull(date, "date"), (StringBuilder) ObjectUtil.checkNotNull(sb2, "sb"));
    }

    private StringBuilder append0(Date date, StringBuilder sb2) {
        this.cal.setTime(date);
        sb2.append(DAY_OF_WEEK_TO_SHORT_NAME[this.cal.get(7) - 1]);
        sb2.append(", ");
        appendZeroLeftPadded(this.cal.get(5), sb2).append(' ');
        sb2.append(CALENDAR_MONTH_TO_SHORT_NAME[this.cal.get(2)]);
        sb2.append(' ');
        sb2.append(this.cal.get(1));
        sb2.append(' ');
        appendZeroLeftPadded(this.cal.get(11), sb2).append(':');
        appendZeroLeftPadded(this.cal.get(12), sb2).append(':');
        StringBuilder sbAppendZeroLeftPadded = appendZeroLeftPadded(this.cal.get(13), sb2);
        sbAppendZeroLeftPadded.append(" GMT");
        return sbAppendZeroLeftPadded;
    }

    private static StringBuilder appendZeroLeftPadded(int i11, StringBuilder sb2) {
        if (i11 < 10) {
            sb2.append('0');
        }
        sb2.append(i11);
        return sb2;
    }

    private Date computeDate() {
        this.cal.set(5, this.dayOfMonth);
        this.cal.set(2, this.month);
        this.cal.set(1, this.year);
        this.cal.set(11, this.hours);
        this.cal.set(12, this.minutes);
        this.cal.set(13, this.seconds);
        return this.cal.getTime();
    }

    public static String format(Date date) {
        return formatter().format0((Date) ObjectUtil.checkNotNull(date, "date"));
    }

    private String format0(Date date) {
        append0(date, this.f78724sb);
        return this.f78724sb.toString();
    }

    private static DateFormatter formatter() {
        DateFormatter dateFormatter = INSTANCES.get();
        dateFormatter.reset();
        return dateFormatter;
    }

    private static int getNumericalValue(char c11) {
        return c11 - '0';
    }

    private static boolean isDelim(char c11) {
        return DELIMITERS.get(c11);
    }

    private static boolean isDigit(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    private boolean normalizeAndValidate() {
        int i11 = this.dayOfMonth;
        if (i11 < 1 || i11 > 31 || this.hours > 23 || this.minutes > 59 || this.seconds > 59) {
            return false;
        }
        int i12 = this.year;
        if (i12 >= 70 && i12 <= 99) {
            this.year = i12 + 1900;
        } else if (i12 >= 0 && i12 < 70) {
            this.year = i12 + PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
        } else if (i12 < 1601) {
            return false;
        }
        return true;
    }

    private Date parse0(CharSequence charSequence, int i11, int i12) {
        if (parse1(charSequence, i11, i12) && normalizeAndValidate()) {
            return computeDate();
        }
        return null;
    }

    private boolean parse1(CharSequence charSequence, int i11, int i12) {
        int i13 = -1;
        while (i11 < i12) {
            if (isDelim(charSequence.charAt(i11))) {
                if (i13 == -1) {
                    continue;
                } else {
                    if (parseToken(charSequence, i13, i11)) {
                        return true;
                    }
                    i13 = -1;
                }
            } else if (i13 == -1) {
                i13 = i11;
            }
            i11++;
        }
        return i13 != -1 && parseToken(charSequence, i13, charSequence.length());
    }

    public static Date parseHttpDate(CharSequence charSequence) {
        return parseHttpDate(charSequence, 0, charSequence.length());
    }

    private boolean parseToken(CharSequence charSequence, int i11, int i12) {
        if (!this.timeFound) {
            boolean zTryParseTime = tryParseTime(charSequence, i11, i12);
            this.timeFound = zTryParseTime;
            if (zTryParseTime) {
                return this.dayOfMonthFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.dayOfMonthFound) {
            boolean zTryParseDayOfMonth = tryParseDayOfMonth(charSequence, i11, i12);
            this.dayOfMonthFound = zTryParseDayOfMonth;
            if (zTryParseDayOfMonth) {
                return this.timeFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.monthFound) {
            boolean zTryParseMonth = tryParseMonth(charSequence, i11, i12);
            this.monthFound = zTryParseMonth;
            if (zTryParseMonth) {
                return this.timeFound && this.dayOfMonthFound && this.yearFound;
            }
        }
        if (!this.yearFound) {
            this.yearFound = tryParseYear(charSequence, i11, i12);
        }
        return this.timeFound && this.dayOfMonthFound && this.monthFound && this.yearFound;
    }

    private boolean tryParseDayOfMonth(CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 == 1) {
            char cCharAt = charSequence.charAt(i11);
            if (!isDigit(cCharAt)) {
                return false;
            }
            this.dayOfMonth = getNumericalValue(cCharAt);
            return true;
        }
        if (i13 != 2) {
            return false;
        }
        char cCharAt2 = charSequence.charAt(i11);
        char cCharAt3 = charSequence.charAt(i11 + 1);
        if (!isDigit(cCharAt2) || !isDigit(cCharAt3)) {
            return false;
        }
        this.dayOfMonth = (getNumericalValue(cCharAt2) * 10) + getNumericalValue(cCharAt3);
        return true;
    }

    private boolean tryParseMonth(CharSequence charSequence, int i11, int i12) {
        if (i12 - i11 != 3) {
            return false;
        }
        char lowerCase = AsciiString.toLowerCase(charSequence.charAt(i11));
        char lowerCase2 = AsciiString.toLowerCase(charSequence.charAt(i11 + 1));
        char lowerCase3 = AsciiString.toLowerCase(charSequence.charAt(i11 + 2));
        if (lowerCase == 'j' && lowerCase2 == 'a' && lowerCase3 == 'n') {
            this.month = 0;
        } else if (lowerCase == 'f' && lowerCase2 == 'e' && lowerCase3 == 'b') {
            this.month = 1;
        } else if (lowerCase == 'm' && lowerCase2 == 'a' && lowerCase3 == 'r') {
            this.month = 2;
        } else if (lowerCase == 'a' && lowerCase2 == 'p' && lowerCase3 == 'r') {
            this.month = 3;
        } else if (lowerCase == 'm' && lowerCase2 == 'a' && lowerCase3 == 'y') {
            this.month = 4;
        } else if (lowerCase == 'j' && lowerCase2 == 'u' && lowerCase3 == 'n') {
            this.month = 5;
        } else if (lowerCase == 'j' && lowerCase2 == 'u' && lowerCase3 == 'l') {
            this.month = 6;
        } else if (lowerCase == 'a' && lowerCase2 == 'u' && lowerCase3 == 'g') {
            this.month = 7;
        } else if (lowerCase == 's' && lowerCase2 == 'e' && lowerCase3 == 'p') {
            this.month = 8;
        } else if (lowerCase == 'o' && lowerCase2 == 'c' && lowerCase3 == 't') {
            this.month = 9;
        } else if (lowerCase == 'n' && lowerCase2 == 'o' && lowerCase3 == 'v') {
            this.month = 10;
        } else {
            if (lowerCase != 'd' || lowerCase2 != 'e' || lowerCase3 != 'c') {
                return false;
            }
            this.month = 11;
        }
        return true;
    }

    private boolean tryParseTime(CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 >= 5 && i13 <= 8) {
            int i14 = -1;
            int i15 = -1;
            int i16 = 0;
            int numericalValue = 0;
            int i17 = 0;
            while (i11 < i12) {
                char cCharAt = charSequence.charAt(i11);
                if (isDigit(cCharAt)) {
                    numericalValue = (numericalValue * 10) + getNumericalValue(cCharAt);
                    i16++;
                    if (i16 > 2) {
                        return false;
                    }
                } else {
                    if (cCharAt != ':' || i16 == 0) {
                        return false;
                    }
                    if (i17 != 0) {
                        if (i17 != 1) {
                            return false;
                        }
                        i15 = numericalValue;
                        numericalValue = i14;
                    }
                    i17++;
                    i16 = 0;
                    i14 = numericalValue;
                    numericalValue = 0;
                }
                i11++;
            }
            int i18 = i16 > 0 ? numericalValue : -1;
            if (i14 >= 0 && i15 >= 0 && i18 >= 0) {
                this.hours = i14;
                this.minutes = i15;
                this.seconds = i18;
                return true;
            }
        }
        return false;
    }

    private boolean tryParseYear(CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 == 2) {
            char cCharAt = charSequence.charAt(i11);
            char cCharAt2 = charSequence.charAt(i11 + 1);
            if (!isDigit(cCharAt) || !isDigit(cCharAt2)) {
                return false;
            }
            this.year = (getNumericalValue(cCharAt) * 10) + getNumericalValue(cCharAt2);
            return true;
        }
        if (i13 != 4) {
            return false;
        }
        char cCharAt3 = charSequence.charAt(i11);
        char cCharAt4 = charSequence.charAt(i11 + 1);
        char cCharAt5 = charSequence.charAt(i11 + 2);
        char cCharAt6 = charSequence.charAt(i11 + 3);
        if (!isDigit(cCharAt3) || !isDigit(cCharAt4) || !isDigit(cCharAt5) || !isDigit(cCharAt6)) {
            return false;
        }
        this.year = (getNumericalValue(cCharAt3) * 1000) + (getNumericalValue(cCharAt4) * 100) + (getNumericalValue(cCharAt5) * 10) + getNumericalValue(cCharAt6);
        return true;
    }

    public void reset() {
        this.timeFound = false;
        this.hours = -1;
        this.minutes = -1;
        this.seconds = -1;
        this.dayOfMonthFound = false;
        this.dayOfMonth = -1;
        this.monthFound = false;
        this.month = -1;
        this.yearFound = false;
        this.year = -1;
        this.cal.clear();
        this.f78724sb.setLength(0);
    }

    private DateFormatter() {
        this.cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        this.f78724sb = new StringBuilder(29);
        reset();
    }

    public static Date parseHttpDate(CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 == 0) {
            return null;
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Can't have end < start");
        }
        if (i13 <= 64) {
            return formatter().parse0((CharSequence) ObjectUtil.checkNotNull(charSequence, "txt"), i11, i12);
        }
        throw new IllegalArgumentException("Can't parse more than 64 chars,looks like a user error or a malformed header");
    }
}
