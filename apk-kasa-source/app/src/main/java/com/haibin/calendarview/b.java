package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: CalendarUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    static List<Calendar> A(Calendar calendar, c cVar, int i11) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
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
        d.l(calendar3);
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
            d.l(calendar4);
            calendar4.setCurrentMonth(true);
            arrayList.add(calendar4);
        }
        return arrayList;
    }

    static boolean B(Calendar calendar, int i11, int i12, int i13, int i14, int i15, int i16) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(i11, i12 - 1, i13);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(i14, i15 - 1, i16);
        long timeInMillis2 = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        long timeInMillis3 = calendar2.getTimeInMillis();
        return timeInMillis3 >= timeInMillis && timeInMillis3 <= timeInMillis2;
    }

    static boolean C(Calendar calendar, c cVar) {
        return B(calendar, cVar.x(), cVar.z(), cVar.y(), cVar.s(), cVar.u(), cVar.t());
    }

    public static boolean D(int i11) {
        return (i11 % 4 == 0 && i11 % 100 != 0) || i11 % 400 == 0;
    }

    private static boolean E(Calendar calendar, c cVar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(cVar.x(), cVar.z() - 1, cVar.y(), 12, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    static boolean F(int i11, int i12, int i13, int i14, int i15, int i16) {
        return i11 >= i13 && i11 <= i15 && (i11 != i13 || i12 >= i14) && (i11 != i15 || i12 <= i16);
    }

    public static boolean G(Calendar calendar) {
        int iT = t(calendar);
        return iT == 0 || iT == 6;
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

    public static int b(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return Integer.MIN_VALUE;
        }
        if (calendar2 == null) {
            return Integer.MAX_VALUE;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        long timeInMillis = calendar3.getTimeInMillis();
        calendar3.set(calendar2.getYear(), calendar2.getMonth() - 1, calendar2.getDay(), 12, 0, 0);
        return (int) ((timeInMillis - calendar3.getTimeInMillis()) / 86400000);
    }

    static int c(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @SuppressLint({"SimpleDateFormat"})
    static int d(String str, Date date) {
        return Integer.parseInt(new SimpleDateFormat(str).format(date));
    }

    static Calendar e(int i11, c cVar) {
        Calendar calendar = new Calendar();
        calendar.setYear((((cVar.z() + i11) - 1) / 12) + cVar.x());
        calendar.setMonth((((i11 + cVar.z()) - 1) % 12) + 1);
        if (cVar.n() != 0) {
            int iG = g(calendar.getYear(), calendar.getMonth());
            Calendar calendar2 = cVar.f9392v0;
            if (calendar2 == null || calendar2.getDay() == 0) {
                iG = 1;
            } else if (iG >= calendar2.getDay()) {
                iG = calendar2.getDay();
            }
            calendar.setDay(iG);
        } else {
            calendar.setDay(1);
        }
        if (!C(calendar, cVar)) {
            calendar = E(calendar, cVar) ? cVar.v() : cVar.q();
        }
        calendar.setCurrentMonth(calendar.getYear() == cVar.j().getYear() && calendar.getMonth() == cVar.j().getMonth());
        calendar.setCurrentDay(calendar.equals(cVar.j()));
        d.l(calendar);
        return calendar;
    }

    public static Calendar f(int i11, int i12, int i13, int i14, int i15) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i11, i12 - 1, i13, 12, 0);
        long timeInMillis = (((long) ((i14 - 1) * 7)) * 86400000) + calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        calendar.setTimeInMillis(timeInMillis - (((long) y(calendar.get(1), calendar.get(2) + 1, calendar.get(5), i15)) * 86400000));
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
        return i12 == 2 ? D(i11) ? 29 : 28 : i13;
    }

    static int h(int i11, int i12, int i13) {
        return i(i11, i12, g(i11, i12), i13);
    }

    private static int i(int i11, int i12, int i13, int i14) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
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

    public static int j(int i11, int i12, int i13, int i14) {
        java.util.Calendar.getInstance().set(i11, i12 - 1, 1, 12, 0, 0);
        int iM = m(i11, i12, i14);
        int iG = g(i11, i12);
        return (((iM + iG) + i(i11, i12, iG, i14)) / 7) * i13;
    }

    public static int k(int i11, int i12, int i13, int i14, int i15) {
        return i15 == 0 ? i13 * 6 : j(i11, i12, i13, i14);
    }

    public static int l(int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            return 6;
        }
        return ((m(i11, i12, i13) + g(i11, i12)) + h(i11, i12, i13)) / 7;
    }

    static int m(int i11, int i12, int i13) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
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

    static int n(Calendar calendar, int i11) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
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

    public static Calendar o(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        calendar2.setTimeInMillis(calendar2.getTimeInMillis() + 86400000);
        Calendar calendar3 = new Calendar();
        calendar3.setYear(calendar2.get(1));
        calendar3.setMonth(calendar2.get(2) + 1);
        calendar3.setDay(calendar2.get(5));
        return calendar3;
    }

    public static Calendar p(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        calendar2.setTimeInMillis(calendar2.getTimeInMillis() - 86400000);
        Calendar calendar3 = new Calendar();
        calendar3.setYear(calendar2.get(1));
        calendar3.setMonth(calendar2.get(2) + 1);
        calendar3.setDay(calendar2.get(5));
        return calendar3;
    }

    static Calendar q(Calendar calendar, c cVar) {
        return (!C(cVar.j(), cVar) || cVar.n() == 2) ? C(calendar, cVar) ? calendar : cVar.v().isSameMonth(calendar) ? cVar.v() : cVar.q() : cVar.d();
    }

    static List<Calendar> r(Calendar calendar, c cVar) {
        long timeInMillis = calendar.getTimeInMillis();
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        int iS = calendar2.get(7);
        if (cVar.S() == 1) {
            iS--;
        } else if (cVar.S() == 2) {
            iS = iS == 1 ? 6 : iS - cVar.S();
        } else if (iS == 7) {
            iS = 0;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.setTimeInMillis(timeInMillis - (((long) iS) * 86400000));
        Calendar calendar4 = new Calendar();
        calendar4.setYear(calendar3.get(1));
        calendar4.setMonth(calendar3.get(2) + 1);
        calendar4.setDay(calendar3.get(5));
        return A(calendar4, cVar, cVar.S());
    }

    public static int s(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i11, i12 - 1, i13);
        long timeInMillis = calendar.getTimeInMillis();
        int iY = y(i11, i12, i13, i17);
        calendar.set(i14, i15 - 1, i16);
        return ((iY + w(i14, i15, i16, i17)) + (((int) ((calendar.getTimeInMillis() - timeInMillis) / 86400000)) + 1)) / 7;
    }

    static int t(Calendar calendar) {
        java.util.Calendar.getInstance().set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        return r0.get(7) - 1;
    }

    public static int u(Calendar calendar, int i11, int i12, int i13, int i14) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(i11, i12 - 1, i13);
        long timeInMillis = calendar2.getTimeInMillis();
        int iY = y(i11, i12, i13, i14);
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, y(calendar.getYear(), calendar.getMonth(), calendar.getDay(), i14) == 0 ? calendar.getDay() + 1 : calendar.getDay());
        return ((iY + ((int) ((calendar2.getTimeInMillis() - timeInMillis) / 86400000))) / 7) + 1;
    }

    public static int v(Calendar calendar, int i11) {
        java.util.Calendar.getInstance().set(calendar.getYear(), calendar.getMonth() - 1, 1, 12, 0, 0);
        return (((calendar.getDay() + n(calendar, i11)) - 1) / 7) + 1;
    }

    public static int w(int i11, int i12, int i13, int i14) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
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

    static int x(Calendar calendar, int i11) {
        return y(calendar.getYear(), calendar.getMonth(), calendar.getDay(), i11);
    }

    private static int y(int i11, int i12, int i13, int i14) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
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

    static List<Calendar> z(int i11, int i12, Calendar calendar, int i13) {
        int iG;
        int i14;
        int i15;
        int i16;
        int i17 = i12 - 1;
        java.util.Calendar.getInstance().set(i11, i17, 1);
        int iM = m(i11, i12, i13);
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
            d.l(calendar2);
            arrayList.add(calendar2);
        }
        return arrayList;
    }
}
