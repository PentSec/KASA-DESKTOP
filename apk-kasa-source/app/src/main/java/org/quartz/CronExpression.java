package org.quartz;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
public final class CronExpression implements Serializable, Cloneable {
    protected static final int ALL_SPEC_INT = 99;
    protected static final int DAY_OF_MONTH = 3;
    protected static final int DAY_OF_WEEK = 5;
    protected static final int HOUR = 2;
    public static final int MAX_YEAR;
    protected static final int MINUTE = 1;
    protected static final int MONTH = 4;
    protected static final int NO_SPEC_INT = 98;
    protected static final int SECOND = 0;
    protected static final int YEAR = 6;
    protected static final Map<String, Integer> dayMap;
    protected static final Map<String, Integer> monthMap;
    private static final long serialVersionUID = 12423409423L;
    private final String cronExpression;
    protected transient TreeSet<Integer> daysOfMonth;
    protected transient TreeSet<Integer> daysOfWeek;
    protected transient TreeSet<Integer> hours;
    protected transient TreeSet<Integer> minutes;
    protected transient TreeSet<Integer> months;
    protected transient TreeSet<Integer> seconds;
    protected transient TreeSet<Integer> years;
    protected static final Integer ALL_SPEC = 99;
    protected static final Integer NO_SPEC = 98;
    private TimeZone timeZone = null;
    protected transient boolean lastdayOfWeek = false;
    protected transient int nthdayOfWeek = 0;
    protected transient boolean lastdayOfMonth = false;
    protected transient boolean nearestWeekday = false;
    protected transient int lastdayOffset = 0;
    protected transient boolean expressionParsed = false;

    static {
        HashMap map = new HashMap(20);
        monthMap = map;
        HashMap map2 = new HashMap(60);
        dayMap = map2;
        map.put("JAN", 0);
        map.put("FEB", 1);
        map.put("MAR", 2);
        map.put("APR", 3);
        map.put("MAY", 4);
        map.put("JUN", 5);
        map.put("JUL", 6);
        map.put("AUG", 7);
        map.put("SEP", 8);
        map.put("OCT", 9);
        map.put("NOV", 10);
        map.put("DEC", 11);
        map2.put("SUN", 1);
        map2.put("MON", 2);
        map2.put("TUE", 3);
        map2.put("WED", 4);
        map2.put("THU", 5);
        map2.put("FRI", 6);
        map2.put("SAT", 7);
        MAX_YEAR = java.util.Calendar.getInstance().get(1) + 100;
    }

    public CronExpression(String str) throws ParseException {
        if (str == null) {
            throw new IllegalArgumentException("cronExpression cannot be null");
        }
        String upperCase = str.toUpperCase(Locale.US);
        this.cronExpression = upperCase;
        buildExpression(upperCase);
    }

    private void checkIncrementRange(int i11, int i12, int i13) throws ParseException {
        if (i11 > 59 && (i12 == 0 || i12 == 1)) {
            throw new ParseException("Increment > 60 : " + i11, i13);
        }
        if (i11 > 23 && i12 == 2) {
            throw new ParseException("Increment > 24 : " + i11, i13);
        }
        if (i11 > 31 && i12 == 3) {
            throw new ParseException("Increment > 31 : " + i11, i13);
        }
        if (i11 > 7 && i12 == 5) {
            throw new ParseException("Increment > 7 : " + i11, i13);
        }
        if (i11 <= 12 || i12 != 4) {
            return;
        }
        throw new ParseException("Increment > 12 : " + i11, i13);
    }

    public static boolean isValidExpression(String str) {
        try {
            new CronExpression(str);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            buildExpression(this.cronExpression);
        } catch (Exception unused) {
        }
    }

    public static void validateExpression(String str) throws ParseException {
        new CronExpression(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0 A[PHI: r1
  0x00c0: PHI (r1v16 int) = (r1v12 int), (r1v12 int), (r1v14 int), (r1v14 int), (r1v17 int), (r1v17 int) binds: [B:83:0x00d2, B:84:0x00d4, B:77:0x00c8, B:78:0x00ca, B:71:0x00bc, B:72:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ec A[PHI: r1
  0x00ec: PHI (r1v4 int) = (r1v2 int), (r1v2 int), (r1v19 int), (r1v19 int) binds: [B:95:0x00e8, B:96:0x00ea, B:65:0x00b2, B:66:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void addToSet(int r18, int r19, int r20, int r21) throws java.text.ParseException {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.quartz.CronExpression.addToSet(int, int, int, int):void");
    }

    protected void buildExpression(String str) throws ParseException {
        this.expressionParsed = true;
        try {
            if (this.seconds == null) {
                this.seconds = new TreeSet<>();
            }
            if (this.minutes == null) {
                this.minutes = new TreeSet<>();
            }
            if (this.hours == null) {
                this.hours = new TreeSet<>();
            }
            if (this.daysOfMonth == null) {
                this.daysOfMonth = new TreeSet<>();
            }
            if (this.months == null) {
                this.months = new TreeSet<>();
            }
            if (this.daysOfWeek == null) {
                this.daysOfWeek = new TreeSet<>();
            }
            if (this.years == null) {
                this.years = new TreeSet<>();
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, " \t", false);
            int i11 = 0;
            while (stringTokenizer.hasMoreTokens() && i11 <= 6) {
                String strTrim = stringTokenizer.nextToken().trim();
                if (i11 == 3 && strTrim.indexOf(76) != -1 && strTrim.length() > 1 && strTrim.contains(SSLClient.COMMA)) {
                    throw new ParseException("Support for specifying 'L' and 'LW' with other days of the month is not implemented", -1);
                }
                if (i11 == 5 && strTrim.indexOf(76) != -1 && strTrim.length() > 1 && strTrim.contains(SSLClient.COMMA)) {
                    throw new ParseException("Support for specifying 'L' with other days of the week is not implemented", -1);
                }
                if (i11 == 5 && strTrim.indexOf(35) != -1 && strTrim.indexOf(35, strTrim.indexOf(35) + 1) != -1) {
                    throw new ParseException("Support for specifying multiple \"nth\" days is not implemented.", -1);
                }
                StringTokenizer stringTokenizer2 = new StringTokenizer(strTrim, SSLClient.COMMA);
                while (stringTokenizer2.hasMoreTokens()) {
                    storeExpressionVals(0, stringTokenizer2.nextToken(), i11);
                }
                i11++;
            }
            if (i11 <= 5) {
                throw new ParseException("Unexpected end of expression.", str.length());
            }
            if (i11 <= 6) {
                storeExpressionVals(0, "*", 6);
            }
            TreeSet<Integer> set = getSet(5);
            TreeSet<Integer> set2 = getSet(3);
            Integer num = NO_SPEC;
            boolean z11 = !set2.contains(num);
            boolean z12 = !set.contains(num);
            if (!z11 || z12) {
                if (!z12 || z11) {
                    throw new ParseException("Support for specifying both a day-of-week AND a day-of-month parameter is not implemented.", 0);
                }
            }
        } catch (ParseException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new ParseException("Illegal cron expression format (" + e12.toString() + ")", 0);
        }
    }

    protected int checkNext(int i11, String str, int i12, int i13) throws ParseException {
        if (i11 >= str.length()) {
            addToSet(i12, -1, -1, i13);
            return i11;
        }
        char cCharAt = str.charAt(i11);
        if (cCharAt == 'L') {
            if (i13 != 5) {
                throw new ParseException("'L' option is not valid here. (pos=" + i11 + ")", i11);
            }
            if (i12 < 1 || i12 > 7) {
                throw new ParseException("Day-of-Week values must be between 1 and 7", -1);
            }
            this.lastdayOfWeek = true;
            getSet(i13).add(Integer.valueOf(i12));
            return i11 + 1;
        }
        if (cCharAt == 'W') {
            if (i13 == 3) {
                this.nearestWeekday = true;
                if (i12 > 31) {
                    throw new ParseException("The 'W' option does not make sense with values larger than 31 (max number of days in a month)", i11);
                }
                getSet(i13).add(Integer.valueOf(i12));
                return i11 + 1;
            }
            throw new ParseException("'W' option is not valid here. (pos=" + i11 + ")", i11);
        }
        if (cCharAt == '#') {
            if (i13 != 5) {
                throw new ParseException("'#' option is not valid here. (pos=" + i11 + ")", i11);
            }
            int i14 = i11 + 1;
            try {
                int i15 = Integer.parseInt(str.substring(i14));
                this.nthdayOfWeek = i15;
                if (i15 < 1 || i15 > 5) {
                    throw new Exception();
                }
                getSet(i13).add(Integer.valueOf(i12));
                return i14 + 1;
            } catch (Exception unused) {
                throw new ParseException("A numeric value between 1 and 5 must follow the '#' option", i14);
            }
        }
        if (cCharAt != '-') {
            if (cCharAt != '/') {
                addToSet(i12, -1, 0, i13);
                return i11 + 1;
            }
            int i16 = i11 + 1;
            if (i16 >= str.length() || str.charAt(i16) == ' ' || str.charAt(i16) == '\t') {
                throw new ParseException("'/' must be followed by an integer.", i11);
            }
            int i17 = Integer.parseInt(String.valueOf(str.charAt(i16)));
            int i18 = i16 + 1;
            if (i18 >= str.length()) {
                checkIncrementRange(i17, i13, i18);
                addToSet(i12, -1, i17, i13);
                return i18;
            }
            char cCharAt2 = str.charAt(i18);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                throw new ParseException("Unexpected character '" + cCharAt2 + "' after '/'", i18);
            }
            m value = getValue(i17, str, i18);
            int i19 = value.f85874a;
            checkIncrementRange(i19, i13, i18);
            addToSet(i12, -1, i19, i13);
            return value.f85875b;
        }
        int i21 = i11 + 1;
        int i22 = Integer.parseInt(String.valueOf(str.charAt(i21)));
        int i23 = i21 + 1;
        if (i23 >= str.length()) {
            addToSet(i12, i22, 1, i13);
            return i23;
        }
        char cCharAt3 = str.charAt(i23);
        if (cCharAt3 >= '0' && cCharAt3 <= '9') {
            m value2 = getValue(i22, str, i23);
            i22 = value2.f85874a;
            i23 = value2.f85875b;
        }
        if (i23 >= str.length() || str.charAt(i23) != '/') {
            addToSet(i12, i22, 1, i13);
            return i23;
        }
        int i24 = i23 + 1;
        int i25 = Integer.parseInt(String.valueOf(str.charAt(i24)));
        int i26 = i24 + 1;
        if (i26 >= str.length()) {
            addToSet(i12, i22, i25, i13);
            return i26;
        }
        char cCharAt4 = str.charAt(i26);
        if (cCharAt4 < '0' || cCharAt4 > '9') {
            addToSet(i12, i22, i25, i13);
            return i26;
        }
        m value3 = getValue(i25, str, i26);
        addToSet(i12, i22, value3.f85874a, i13);
        return value3.f85875b;
    }

    @Deprecated
    public Object clone() {
        return new CronExpression(this);
    }

    protected int findNextWhiteSpace(int i11, String str) {
        while (i11 < str.length() && (str.charAt(i11) != ' ' || str.charAt(i11) != '\t')) {
            i11++;
        }
        return i11;
    }

    public String getCronExpression() {
        return this.cronExpression;
    }

    protected int getDayOfWeekNumber(String str) {
        Integer num = dayMap.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    protected String getExpressionSetSummary(Set<Integer> set) {
        if (set.contains(NO_SPEC)) {
            return "?";
        }
        if (set.contains(ALL_SPEC)) {
            return "*";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<Integer> it = set.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            String string = it.next().toString();
            if (!z11) {
                sb2.append(SSLClient.COMMA);
            }
            sb2.append(string);
            z11 = false;
        }
        return sb2.toString();
    }

    public String getExpressionSummary() {
        return "seconds: " + getExpressionSetSummary(this.seconds) + "\nminutes: " + getExpressionSetSummary(this.minutes) + "\nhours: " + getExpressionSetSummary(this.hours) + "\ndaysOfMonth: " + getExpressionSetSummary(this.daysOfMonth) + "\nmonths: " + getExpressionSetSummary(this.months) + "\ndaysOfWeek: " + getExpressionSetSummary(this.daysOfWeek) + "\nlastdayOfWeek: " + this.lastdayOfWeek + "\nnearestWeekday: " + this.nearestWeekday + "\nNthDayOfWeek: " + this.nthdayOfWeek + "\nlastdayOfMonth: " + this.lastdayOfMonth + "\nyears: " + getExpressionSetSummary(this.years) + "\n";
    }

    public Date getFinalFireTime() {
        return null;
    }

    protected int getLastDayOfMonth(int i11, int i12) {
        switch (i11) {
            case 1:
                return 31;
            case 2:
                return isLeapYear(i12) ? 29 : 28;
            case 3:
                return 31;
            case 4:
                return 30;
            case 5:
                return 31;
            case 6:
                return 30;
            case 7:
            case 8:
                return 31;
            case 9:
                return 30;
            case 10:
                return 31;
            case 11:
                return 30;
            case 12:
                return 31;
            default:
                throw new IllegalArgumentException("Illegal month number: " + i11);
        }
    }

    protected int getMonthNumber(String str) {
        Integer num = monthMap.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Date getNextInvalidTimeAfter(Date date) {
        Date timeAfter;
        java.util.Calendar calendar = java.util.Calendar.getInstance(getTimeZone());
        calendar.setTime(date);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        long j11 = 1000;
        while (j11 == 1000 && (timeAfter = getTimeAfter(time)) != null) {
            long time2 = timeAfter.getTime() - time.getTime();
            if (time2 == 1000) {
                time = timeAfter;
            }
            j11 = time2;
        }
        return new Date(time.getTime() + 1000);
    }

    public Date getNextValidTimeAfter(Date date) {
        return getTimeAfter(date);
    }

    protected int getNumericValue(String str, int i11) {
        return Integer.parseInt(str.substring(i11, findNextWhiteSpace(i11, str)));
    }

    TreeSet<Integer> getSet(int i11) {
        switch (i11) {
            case 0:
                return this.seconds;
            case 1:
                return this.minutes;
            case 2:
                return this.hours;
            case 3:
                return this.daysOfMonth;
            case 4:
                return this.months;
            case 5:
                return this.daysOfWeek;
            case 6:
                return this.years;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x043f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Date getTimeAfter(java.util.Date r18) {
        /*
            Method dump skipped, instruction units count: 1258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.quartz.CronExpression.getTimeAfter(java.util.Date):java.util.Date");
    }

    public Date getTimeBefore(Date date) {
        return null;
    }

    public TimeZone getTimeZone() {
        if (this.timeZone == null) {
            this.timeZone = TimeZone.getDefault();
        }
        return this.timeZone;
    }

    protected m getValue(int i11, String str, int i12) {
        char cCharAt = str.charAt(i12);
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11));
        while (cCharAt >= '0' && cCharAt <= '9') {
            sb2.append(cCharAt);
            i12++;
            if (i12 >= str.length()) {
                break;
            }
            cCharAt = str.charAt(i12);
        }
        m mVar = new m();
        if (i12 >= str.length()) {
            i12++;
        }
        mVar.f85875b = i12;
        mVar.f85874a = Integer.parseInt(sb2.toString());
        return mVar;
    }

    protected boolean isLeapYear(int i11) {
        return (i11 % 4 == 0 && i11 % 100 != 0) || i11 % 400 == 0;
    }

    public boolean isSatisfiedBy(Date date) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(getTimeZone());
        calendar.setTime(date);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        calendar.add(13, -1);
        Date timeAfter = getTimeAfter(calendar.getTime());
        return timeAfter != null && timeAfter.equals(time);
    }

    protected void setCalendarHour(java.util.Calendar calendar, int i11) {
        calendar.set(11, i11);
        if (calendar.get(11) == i11 || i11 == 24) {
            return;
        }
        calendar.set(11, i11 + 1);
    }

    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    protected int skipWhiteSpace(int i11, String str) {
        while (i11 < str.length() && (str.charAt(i11) == ' ' || str.charAt(i11) == '\t')) {
            i11++;
        }
        return i11;
    }

    protected int storeExpressionVals(int i11, String str, int i12) throws ParseException {
        int i13;
        int i14;
        int dayOfWeekNumber;
        int monthNumber;
        int iSkipWhiteSpace = skipWhiteSpace(i11, str);
        if (iSkipWhiteSpace >= str.length()) {
            return iSkipWhiteSpace;
        }
        char cCharAt = str.charAt(iSkipWhiteSpace);
        if (cCharAt >= 'A' && cCharAt <= 'Z' && !str.equals("L") && !str.equals("LW") && !str.matches("^L-[0-9]*[W]?")) {
            int i15 = iSkipWhiteSpace + 3;
            String strSubstring = str.substring(iSkipWhiteSpace, i15);
            if (i12 == 4) {
                monthNumber = getMonthNumber(strSubstring) + 1;
                if (monthNumber <= 0) {
                    throw new ParseException("Invalid Month value: '" + strSubstring + "'", iSkipWhiteSpace);
                }
                if (str.length() <= i15 || str.charAt(i15) != '-') {
                    dayOfWeekNumber = -1;
                } else {
                    iSkipWhiteSpace += 4;
                    String strSubstring2 = str.substring(iSkipWhiteSpace, iSkipWhiteSpace + 3);
                    dayOfWeekNumber = getMonthNumber(strSubstring2) + 1;
                    if (dayOfWeekNumber <= 0) {
                        throw new ParseException("Invalid Month value: '" + strSubstring2 + "'", iSkipWhiteSpace);
                    }
                }
            } else {
                if (i12 != 5) {
                    throw new ParseException("Illegal characters for this position: '" + strSubstring + "'", iSkipWhiteSpace);
                }
                int dayOfWeekNumber2 = getDayOfWeekNumber(strSubstring);
                if (dayOfWeekNumber2 < 0) {
                    throw new ParseException("Invalid Day-of-Week value: '" + strSubstring + "'", iSkipWhiteSpace);
                }
                if (str.length() <= i15) {
                    dayOfWeekNumber = -1;
                    monthNumber = dayOfWeekNumber2;
                } else {
                    char cCharAt2 = str.charAt(i15);
                    if (cCharAt2 == '-') {
                        iSkipWhiteSpace += 4;
                        String strSubstring3 = str.substring(iSkipWhiteSpace, iSkipWhiteSpace + 3);
                        dayOfWeekNumber = getDayOfWeekNumber(strSubstring3);
                        if (dayOfWeekNumber < 0) {
                            throw new ParseException("Invalid Day-of-Week value: '" + strSubstring3 + "'", iSkipWhiteSpace);
                        }
                        monthNumber = dayOfWeekNumber2;
                    } else {
                        if (cCharAt2 == '#') {
                            iSkipWhiteSpace += 4;
                            try {
                                int i16 = Integer.parseInt(str.substring(iSkipWhiteSpace));
                                this.nthdayOfWeek = i16;
                                if (i16 < 1 || i16 > 5) {
                                    throw new Exception();
                                }
                            } catch (Exception unused) {
                                throw new ParseException("A numeric value between 1 and 5 must follow the '#' option", iSkipWhiteSpace);
                            }
                        } else if (cCharAt2 == 'L') {
                            this.lastdayOfWeek = true;
                            iSkipWhiteSpace++;
                        }
                        dayOfWeekNumber = -1;
                        monthNumber = dayOfWeekNumber2;
                    }
                }
            }
            addToSet(monthNumber, dayOfWeekNumber, dayOfWeekNumber == -1 ? 0 : 1, i12);
            return iSkipWhiteSpace + 3;
        }
        if (cCharAt == '?') {
            int i17 = iSkipWhiteSpace + 1;
            int i18 = i17 + 1;
            if (i18 < str.length() && str.charAt(i17) != ' ' && str.charAt(i18) != '\t') {
                throw new ParseException("Illegal character after '?': " + str.charAt(i17), i17);
            }
            if (i12 != 5 && i12 != 3) {
                throw new ParseException("'?' can only be specified for Day-of-Month or Day-of-Week.", i17);
            }
            if (i12 == 5 && !this.lastdayOfMonth && this.daysOfMonth.last().intValue() == 98) {
                throw new ParseException("'?' can only be specified for Day-of-Month -OR- Day-of-Week.", i17);
            }
            addToSet(98, -1, 0, i12);
            return i17;
        }
        if (cCharAt == '*' || cCharAt == '/') {
            if (cCharAt == '*' && (i14 = iSkipWhiteSpace + 1) >= str.length()) {
                addToSet(99, -1, 0, i12);
                return i14;
            }
            if (cCharAt == '/' && ((i13 = iSkipWhiteSpace + 1) >= str.length() || str.charAt(i13) == ' ' || str.charAt(i13) == '\t')) {
                throw new ParseException("'/' must be followed by an integer.", iSkipWhiteSpace);
            }
            if (cCharAt == '*') {
                iSkipWhiteSpace++;
            }
            if (str.charAt(iSkipWhiteSpace) == '/') {
                int i19 = iSkipWhiteSpace + 1;
                if (i19 >= str.length()) {
                    throw new ParseException("Unexpected end of string.", i19);
                }
                int numericValue = getNumericValue(str, i19);
                iSkipWhiteSpace = i19 + 1;
                if (numericValue > 10) {
                    iSkipWhiteSpace++;
                }
                checkIncrementRange(numericValue, i12, iSkipWhiteSpace);
                i = numericValue;
            }
            addToSet(99, -1, i, i12);
            return iSkipWhiteSpace;
        }
        if (cCharAt != 'L') {
            if (cCharAt < '0' || cCharAt > '9') {
                throw new ParseException("Unexpected character: " + cCharAt, iSkipWhiteSpace);
            }
            int i21 = Integer.parseInt(String.valueOf(cCharAt));
            int i22 = iSkipWhiteSpace + 1;
            if (i22 >= str.length()) {
                addToSet(i21, -1, -1, i12);
                return i22;
            }
            char cCharAt3 = str.charAt(i22);
            if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                m value = getValue(i21, str, i22);
                i21 = value.f85874a;
                i22 = value.f85875b;
            }
            return checkNext(i22, str, i21, i12);
        }
        int i23 = iSkipWhiteSpace + 1;
        if (i12 == 3) {
            this.lastdayOfMonth = true;
        }
        if (i12 == 5) {
            addToSet(7, 7, 0, i12);
        }
        if (i12 != 3 || str.length() <= i23) {
            return i23;
        }
        if (str.charAt(i23) == '-') {
            int i24 = i23 + 1;
            m value2 = getValue(0, str, i24);
            int i25 = value2.f85874a;
            this.lastdayOffset = i25;
            if (i25 > 30) {
                throw new ParseException("Offset from last day must be <= 30", i24);
            }
            i23 = value2.f85875b;
        }
        if (str.length() <= i23 || str.charAt(i23) != 'W') {
            return i23;
        }
        this.nearestWeekday = true;
        return i23 + 1;
    }

    public String toString() {
        return this.cronExpression;
    }

    protected String getExpressionSetSummary(ArrayList<Integer> arrayList) {
        if (arrayList.contains(NO_SPEC)) {
            return "?";
        }
        if (arrayList.contains(ALL_SPEC)) {
            return "*";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<Integer> it = arrayList.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            String string = it.next().toString();
            if (!z11) {
                sb2.append(SSLClient.COMMA);
            }
            sb2.append(string);
            z11 = false;
        }
        return sb2.toString();
    }

    public CronExpression(CronExpression cronExpression) {
        String cronExpression2 = cronExpression.getCronExpression();
        this.cronExpression = cronExpression2;
        try {
            buildExpression(cronExpression2);
            if (cronExpression.getTimeZone() != null) {
                setTimeZone((TimeZone) cronExpression.getTimeZone().clone());
            }
        } catch (ParseException unused) {
            throw new AssertionError();
        }
    }
}
