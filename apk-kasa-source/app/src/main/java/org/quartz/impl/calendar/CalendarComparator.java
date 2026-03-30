package org.quartz.impl.calendar;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Comparator;

/* JADX INFO: compiled from: AnnualCalendar.java */
/* JADX INFO: loaded from: classes8.dex */
class CalendarComparator implements Comparator<Calendar>, Serializable {
    private static final long serialVersionUID = 7346867105876610961L;

    @Override // java.util.Comparator
    public int compare(Calendar calendar, Calendar calendar2) {
        int i11 = calendar.get(2);
        int i12 = calendar2.get(2);
        int i13 = calendar.get(5);
        int i14 = calendar2.get(5);
        if (i11 < i12) {
            return -1;
        }
        if (i11 > i12) {
            return 1;
        }
        if (i13 < i14) {
            return -1;
        }
        return i13 > i14 ? 1 : 0;
    }
}
