package com.tplink.iot.widget.calendarView;

import android.annotation.SuppressLint;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: compiled from: CalendarUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static boolean A(int i11) {
        return (i11 % 4 == 0 && i11 % 100 != 0) || i11 % 400 == 0;
    }

    private static boolean B(Calendar calendar, c cVar, TimeZone timeZone) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(timeZone);
        calendar2.set(cVar.x(), cVar.z() - 1, cVar.y(), 12, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    static boolean C(int i11, int i12, int i13, int i14, int i15, int i16) {
        return i11 >= i13 && i11 <= i15 && (i11 != i13 || i12 >= i14) && (i11 != i15 || i12 <= i16);
    }

    public static int a(int i11, int i12, int i13, int i14, int i15, int i16) {
        Calendar calendar = new Calendar();
        calendar.setYear(i11);
        calendar.setMonth(i12);
        calendar.setDay(i13);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i14);
        calendar2.setMonth(i15);
        calendar2.setDay(i16);
        return calendar.compareTo(calendar2);
    }

    public static int b(Calendar calendar, Calendar calendar2, TimeZone timeZone) {
        if (calendar == null) {
            return Integer.MIN_VALUE;
        }
        if (calendar2 == null) {
            return Integer.MAX_VALUE;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance(timeZone);
        calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        long timeInMillis = calendar3.getTimeInMillis();
        calendar3.set(calendar2.getYear(), calendar2.getMonth() - 1, calendar2.getDay(), 12, 0, 0);
        return (int) ((timeInMillis - calendar3.getTimeInMillis()) / 86400000);
    }

    static int c(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @SuppressLint({"SimpleDateFormat"})
    static int d(String str, Date date, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        simpleDateFormat.setTimeZone(timeZone);
        return Integer.parseInt(simpleDateFormat.format(date));
    }

    static Calendar e(int i11, c cVar, TimeZone timeZone) {
        Calendar calendar = new Calendar();
        calendar.setYear((((cVar.z() + i11) - 1) / 12) + cVar.x());
        calendar.setMonth((((i11 + cVar.z()) - 1) % 12) + 1);
        if (cVar.n() != 0) {
            int iG = g(calendar.getYear(), calendar.getMonth());
            Calendar calendar2 = cVar.f63089y0;
            if (calendar2 == null || calendar2.getDay() == 0) {
                iG = 1;
            } else if (iG >= calendar2.getDay()) {
                iG = calendar2.getDay();
            }
            calendar.setDay(iG);
        } else {
            calendar.setDay(1);
        }
        if (!z(calendar, cVar, timeZone)) {
            calendar = B(calendar, cVar, timeZone) ? cVar.v() : cVar.q();
        }
        calendar.setCurrentMonth(calendar.getYear() == cVar.j().getYear() && calendar.getMonth() == cVar.j().getMonth());
        calendar.setCurrentDay(calendar.equals(cVar.j()));
        return calendar;
    }

    public static Calendar f(int i11, int i12, int i13, int i14, int i15, TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        calendar.set(i11, i12 - 1, i13, 12, 0);
        long timeInMillis = (((long) ((i14 - 1) * 7)) * 86400000) + calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        calendar.setTimeInMillis(timeInMillis - (((long) v(calendar.get(1), calendar.get(2) + 1, calendar.get(5), i15, timeZone)) * 86400000));
        Calendar calendar2 = new Calendar();
        calendar2.setYear(calendar.get(1));
        calendar2.setMonth(calendar.get(2) + 1);
        calendar2.setDay(calendar.get(5));
        return calendar2;
    }

    public static int g(int i11, int i12) {
        int i13 = (i12 == 1 || i12 == 3 || i12 == 5 || i12 == 7 || i12 == 8 || i12 == 10 || i12 == 12) ? 31 : 0;
        if (i12 == 4 || i12 == 6 || i12 == 9 || i12 == 11) {
            i13 = 30;
        }
        return i12 == 2 ? A(i11) ? 29 : 28 : i13;
    }

    private static int h(int i11, int i12, int i13, int i14, TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        calendar.set(i11, i12 - 1, i13);
        int i15 = calendar.get(7);
        if (i14 == 1) {
            return 7 - i15;
        }
        if (i14 == 2) {
            if (i15 == 1) {
                return 0;
            }
            return (7 - i15) + 1;
        }
        if (i15 == 7) {
            return 6;
        }
        return (7 - i15) - 1;
    }

    static int i(int i11, int i12, int i13, TimeZone timeZone) {
        return h(i11, i12, g(i11, i12), i13, timeZone);
    }

    public static int j(int i11, int i12, int i13, int i14, int i15, TimeZone timeZone) {
        return i15 == 0 ? i13 * 6 : k(i11, i12, i13, i14, timeZone);
    }

    public static int k(int i11, int i12, int i13, int i14, TimeZone timeZone) {
        java.util.Calendar.getInstance(timeZone).set(i11, i12 - 1, 1, 12, 0, 0);
        int iM = m(i11, i12, i14, timeZone);
        int iG = g(i11, i12);
        return (((iM + iG) + h(i11, i12, iG, i14, timeZone)) / 7) * i13;
    }

    public static int l(int i11, int i12, int i13, int i14, TimeZone timeZone) {
        if (i14 == 0) {
            return 6;
        }
        return ((m(i11, i12, i13, timeZone) + g(i11, i12)) + i(i11, i12, i13, timeZone)) / 7;
    }

    static int m(int i11, int i12, int i13, TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        calendar.set(i11, i12 - 1, 1, 12, 0, 0);
        int i14 = calendar.get(7);
        if (i13 == 1) {
            return i14 - 1;
        }
        if (i13 == 2) {
            if (i14 == 1) {
                return 6;
            }
            return i14 - i13;
        }
        if (i14 == 7) {
            return 0;
        }
        return i14;
    }

    static int n(Calendar calendar, int i11, TimeZone timeZone) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(timeZone);
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, 1, 12, 0, 0);
        int i12 = calendar2.get(7);
        if (i11 == 1) {
            return i12 - 1;
        }
        if (i11 == 2) {
            if (i12 == 1) {
                return 6;
            }
            return i12 - i11;
        }
        if (i12 == 7) {
            return 0;
        }
        return i12;
    }

    static Calendar o(Calendar calendar, c cVar, TimeZone timeZone) {
        return (!z(cVar.j(), cVar, timeZone) || cVar.n() == 2) ? z(calendar, cVar, timeZone) ? calendar : cVar.v().isSameMonth(calendar) ? cVar.v() : cVar.q() : cVar.d();
    }

    static List<Calendar> p(Calendar calendar, c cVar, TimeZone timeZone) {
        long timeInMillis = calendar.getTimeInMillis(timeZone);
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(timeZone);
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        int iR = calendar2.get(7);
        if (cVar.R() == 1) {
            iR--;
        } else if (cVar.R() == 2) {
            iR = iR == 1 ? 6 : iR - cVar.R();
        } else if (iR == 7) {
            iR = 0;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance(timeZone);
        calendar3.setTimeInMillis(timeInMillis - (((long) iR) * 86400000));
        Calendar calendar4 = new Calendar();
        calendar4.setYear(calendar3.get(1));
        calendar4.setMonth(calendar3.get(2) + 1);
        calendar4.setDay(calendar3.get(5));
        return x(calendar4, cVar, cVar.R(), timeZone);
    }

    public static int q(int i11, int i12, int i13, int i14, int i15, int i16, int i17, TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        calendar.set(i11, i12 - 1, i13);
        long timeInMillis = calendar.getTimeInMillis();
        int iV = v(i11, i12, i13, i17, timeZone);
        calendar.set(i14, i15 - 1, i16);
        return ((iV + t(i14, i15, i16, i17, timeZone)) + (((int) ((calendar.getTimeInMillis() - timeInMillis) / 86400000)) + 1)) / 7;
    }

    public static int r(Calendar calendar, int i11, int i12, int i13, int i14, TimeZone timeZone) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(timeZone);
        calendar2.set(i11, i12 - 1, i13);
        long timeInMillis = calendar2.getTimeInMillis();
        int iV = v(i11, i12, i13, i14, timeZone);
        int iV2 = v(calendar.getYear(), calendar.getMonth(), calendar.getDay(), i14, timeZone);
        int year = calendar.getYear();
        int month = calendar.getMonth() - 1;
        int day = calendar.getDay();
        if (iV2 == 0) {
            day++;
        }
        calendar2.set(year, month, day);
        return ((iV + ((int) ((calendar2.getTimeInMillis() - timeInMillis) / 86400000))) / 7) + 1;
    }

    public static int s(Calendar calendar, int i11, TimeZone timeZone) {
        java.util.Calendar.getInstance(timeZone).set(calendar.getYear(), calendar.getMonth() - 1, 1, 12, 0, 0);
        return (((calendar.getDay() + n(calendar, i11, timeZone)) - 1) / 7) + 1;
    }

    public static int t(int i11, int i12, int i13, int i14, TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        calendar.set(i11, i12 - 1, i13, 12, 0);
        int i15 = calendar.get(7);
        if (i14 == 1) {
            return 7 - i15;
        }
        if (i14 == 2) {
            if (i15 == 1) {
                return 0;
            }
            return (7 - i15) + 1;
        }
        if (i15 == 7) {
            return 6;
        }
        return (7 - i15) - 1;
    }

    static int u(Calendar calendar, int i11, TimeZone timeZone) {
        return v(calendar.getYear(), calendar.getMonth(), calendar.getDay(), i11, timeZone);
    }

    private static int v(int i11, int i12, int i13, int i14, TimeZone timeZone) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(timeZone);
        calendar.set(i11, i12 - 1, i13, 12, 0);
        int i15 = calendar.get(7);
        if (i14 == 1) {
            return i15 - 1;
        }
        if (i14 == 2) {
            if (i15 == 1) {
                return 6;
            }
            return i15 - i14;
        }
        if (i15 == 7) {
            return 0;
        }
        return i15;
    }

    static List<Calendar> w(int i11, int i12, Calendar calendar, int i13, TimeZone timeZone) {
        int iG;
        int i14;
        int i15;
        int i16;
        int i17 = i12 - 1;
        java.util.Calendar.getInstance(timeZone).set(i11, i17, 1);
        int iM = m(i11, i12, i13, timeZone);
        int iG2 = g(i11, i12);
        ArrayList arrayList = new ArrayList();
        int i18 = 12;
        if (i12 == 1) {
            i14 = i11 - 1;
            int i19 = i12 + 1;
            iG = iM == 0 ? 0 : g(i14, 12);
            i15 = i19;
            i16 = i11;
        } else if (i12 == 12) {
            i16 = i11 + 1;
            iG = iM == 0 ? 0 : g(i11, i17);
            i18 = i17;
            i15 = 1;
            i14 = i11;
        } else {
            int i21 = i12 + 1;
            i18 = i17;
            iG = iM == 0 ? 0 : g(i11, i17);
            i14 = i11;
            i15 = i21;
            i16 = i14;
        }
        int i22 = 1;
        for (int i23 = 0; i23 < 42; i23++) {
            Calendar calendar2 = new Calendar();
            if (i23 < iM) {
                calendar2.setYear(i14);
                calendar2.setMonth(i18);
                calendar2.setDay((iG - iM) + i23 + 1);
            } else if (i23 >= iG2 + iM) {
                calendar2.setYear(i16);
                calendar2.setMonth(i15);
                calendar2.setDay(i22);
                i22++;
            } else {
                calendar2.setYear(i11);
                calendar2.setMonth(i12);
                calendar2.setCurrentMonth(true);
                calendar2.setDay((i23 - iM) + 1);
            }
            if (calendar2.equals(calendar)) {
                calendar2.setCurrentDay(true);
            }
            arrayList.add(calendar2);
        }
        return arrayList;
    }

    static List<Calendar> x(Calendar calendar, c cVar, int i11, TimeZone timeZone) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(timeZone);
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        ArrayList arrayList = new ArrayList();
        calendar2.setTimeInMillis(timeInMillis);
        Calendar calendar3 = new Calendar();
        calendar3.setYear(calendar.getYear());
        calendar3.setMonth(calendar.getMonth());
        calendar3.setDay(calendar.getDay());
        if (calendar3.equals(cVar.j())) {
            calendar3.setCurrentDay(true);
        }
        calendar3.setCurrentMonth(true);
        arrayList.add(calendar3);
        for (int i12 = 1; i12 <= 6; i12++) {
            calendar2.setTimeInMillis((((long) i12) * 86400000) + timeInMillis);
            Calendar calendar4 = new Calendar();
            calendar4.setYear(calendar2.get(1));
            calendar4.setMonth(calendar2.get(2) + 1);
            calendar4.setDay(calendar2.get(5));
            if (calendar4.equals(cVar.j())) {
                calendar4.setCurrentDay(true);
            }
            calendar4.setCurrentMonth(true);
            arrayList.add(calendar4);
        }
        return arrayList;
    }

    static boolean y(Calendar calendar, int i11, int i12, int i13, int i14, int i15, int i16, TimeZone timeZone) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance(timeZone);
        calendar2.set(i11, i12 - 1, i13);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(i14, i15 - 1, i16);
        long timeInMillis2 = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        long timeInMillis3 = calendar2.getTimeInMillis();
        return timeInMillis3 >= timeInMillis && timeInMillis3 <= timeInMillis2;
    }

    static boolean z(Calendar calendar, c cVar, TimeZone timeZone) {
        return y(calendar, cVar.x(), cVar.z(), cVar.y(), cVar.s(), cVar.u(), cVar.t(), timeZone);
    }
}
