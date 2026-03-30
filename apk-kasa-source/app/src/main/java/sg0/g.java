package sg0;

import com.google.android.exoplayer2.PlaybackException;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TreeMap;

/* JADX INFO: compiled from: ConvertDate.java */
/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static TreeMap<String, Integer> f88960a = new TreeMap<>(new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static TreeMap<String, Integer> f88961b = new TreeMap<>(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashSet<String> f88962c;

    /* JADX INFO: compiled from: ConvertDate.java */
    public static class a implements Comparator<String> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f88962c = hashSet;
        hashSet.add("CET");
        f88962c.add("MEZ");
        f88962c.add("Uhr");
        f88962c.add("h");
        f88962c.add("pm");
        f88962c.add("PM");
        f88962c.add("o'clock");
        for (Locale locale : DateFormatSymbols.getAvailableLocales()) {
            if (!"ja".equals(locale.getLanguage()) && !"ko".equals(locale.getLanguage()) && !"zh".equals(locale.getLanguage())) {
                DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
                String[] months = dateFormatSymbols.getMonths();
                for (int i11 = 0; i11 < months.length; i11++) {
                    if (months[i11].length() != 0) {
                        c(f88960a, months[i11], Integer.valueOf(i11));
                    }
                }
                String[] shortMonths = dateFormatSymbols.getShortMonths();
                for (int i12 = 0; i12 < shortMonths.length; i12++) {
                    String str = shortMonths[i12];
                    if (str.length() != 0 && !Character.isDigit(str.charAt(str.length() - 1))) {
                        c(f88960a, shortMonths[i12], Integer.valueOf(i12));
                        c(f88960a, shortMonths[i12].replace(".", ""), Integer.valueOf(i12));
                    }
                }
                String[] weekdays = dateFormatSymbols.getWeekdays();
                for (int i13 = 0; i13 < weekdays.length; i13++) {
                    String str2 = weekdays[i13];
                    if (str2.length() != 0) {
                        c(f88961b, str2, Integer.valueOf(i13));
                        c(f88961b, str2.replace(".", ""), Integer.valueOf(i13));
                    }
                }
                String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
                for (int i14 = 0; i14 < shortWeekdays.length; i14++) {
                    String str3 = shortWeekdays[i14];
                    if (str3.length() != 0) {
                        c(f88961b, str3, Integer.valueOf(i14));
                        c(f88961b, str3.replace(".", ""), Integer.valueOf(i14));
                    }
                }
            }
        }
    }

    private static Date a(StringTokenizer stringTokenizer, Calendar calendar, String str) {
        if (str == null) {
            if (!stringTokenizer.hasMoreTokens()) {
                return calendar.getTime();
            }
            str = stringTokenizer.nextToken();
        }
        calendar.set(11, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strI = i(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strI == null) {
            return calendar.getTime();
        }
        calendar.set(12, Integer.parseInt(strI));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strI2 = i(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strI2 == null) {
            return calendar.getTime();
        }
        calendar.set(13, Integer.parseInt(strI2));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strI3 = i(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strI3 == null) {
            return calendar.getTime();
        }
        i(stringTokenizer, strI3, calendar);
        return calendar.getTime();
    }

    public static Date b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (!(obj instanceof String)) {
            throw new RuntimeException("Primitive: Can not convert " + obj.getClass().getName() + " to int");
        }
        StringTokenizer stringTokenizer = new StringTokenizer((String) obj, " -/:,.+");
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (strNextToken.length() == 4 && Character.isDigit(strNextToken.charAt(0))) {
            return f(stringTokenizer, strNextToken);
        }
        if (f88961b.containsKey(strNextToken)) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        if (f88960a.containsKey(strNextToken)) {
            return e(stringTokenizer, strNextToken);
        }
        if (Character.isDigit(strNextToken.charAt(0))) {
            return d(stringTokenizer, strNextToken);
        }
        return null;
    }

    private static void c(TreeMap<String, Integer> treeMap, String str, Integer num) {
        treeMap.put(str, num);
        treeMap.put(str.replace("é", "e").replace("û", "u"), num);
    }

    private static Date d(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 0, 0, 0, 0, 0);
        gregorianCalendar.set(5, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar.set(2, h(stringTokenizer.nextToken()).intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar.set(1, g(stringTokenizer.nextToken()));
        return a(stringTokenizer, gregorianCalendar, null);
    }

    private static Date e(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 0, 0, 0, 0, 0);
        Integer num = f88960a.get(str);
        if (num == null) {
            throw new NullPointerException("can not parse " + str + " as month");
        }
        gregorianCalendar.set(2, num.intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar.set(5, Integer.parseInt(stringTokenizer.nextToken()));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (Character.isLetter(strNextToken.charAt(0))) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        gregorianCalendar.set(1, g(strNextToken));
        return a(stringTokenizer, gregorianCalendar, null);
    }

    private static Date f(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 0, 0, 0, 0, 0);
        gregorianCalendar.setTimeInMillis(0L);
        gregorianCalendar.set(1, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        gregorianCalendar.set(2, h(stringTokenizer.nextToken()).intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        String strNextToken = stringTokenizer.nextToken();
        if (!Character.isDigit(strNextToken.charAt(0))) {
            return gregorianCalendar.getTime();
        }
        if (strNextToken.length() == 5 && strNextToken.charAt(2) == 'T') {
            gregorianCalendar.set(5, Integer.parseInt(strNextToken.substring(0, 2)));
            return a(stringTokenizer, gregorianCalendar, strNextToken.substring(3));
        }
        gregorianCalendar.set(5, Integer.parseInt(strNextToken));
        return a(stringTokenizer, gregorianCalendar, null);
    }

    private static int g(String str) {
        int i11 = Integer.parseInt(str);
        return i11 < 100 ? i11 > 23 ? i11 + PlaybackException.ERROR_CODE_IO_UNSPECIFIED : i11 + 1900 : i11;
    }

    private static Integer h(String str) {
        if (Character.isDigit(str.charAt(0))) {
            return Integer.valueOf(Integer.parseInt(str) - 1);
        }
        Integer num = f88960a.get(str);
        if (num != null) {
            return Integer.valueOf(num.intValue());
        }
        throw new NullPointerException("can not parse " + str + " as month");
    }

    private static String i(StringTokenizer stringTokenizer, String str, Calendar calendar) {
        while (f88962c.contains(str)) {
            if (str.equalsIgnoreCase("pm")) {
                calendar.add(11, 12);
            }
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            str = stringTokenizer.nextToken();
        }
        return str;
    }
}
