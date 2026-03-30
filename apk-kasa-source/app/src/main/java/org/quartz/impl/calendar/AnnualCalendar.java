package org.quartz.impl.calendar;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class AnnualCalendar extends BaseCalendar {
    static final long serialVersionUID = 7346867105876610961L;
    private boolean dataSorted;
    private ArrayList<Calendar> excludeDays;

    public AnnualCalendar() {
        this.excludeDays = new ArrayList<>();
        this.dataSorted = false;
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public Object clone() {
        AnnualCalendar annualCalendar = (AnnualCalendar) super.clone();
        annualCalendar.excludeDays = new ArrayList<>(this.excludeDays);
        return annualCalendar;
    }

    public ArrayList<Calendar> getDaysExcluded() {
        return this.excludeDays;
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public long getNextIncludedTime(long j11) {
        long nextIncludedTime = super.getNextIncludedTime(j11);
        if (nextIncludedTime > 0 && nextIncludedTime > j11) {
            j11 = nextIncludedTime;
        }
        Calendar startOfDayJavaCalendar = getStartOfDayJavaCalendar(j11);
        if (!isDayExcluded(startOfDayJavaCalendar)) {
            return j11;
        }
        while (isDayExcluded(startOfDayJavaCalendar)) {
            startOfDayJavaCalendar.add(5, 1);
        }
        return startOfDayJavaCalendar.getTime().getTime();
    }

    public boolean isDayExcluded(Calendar calendar) {
        if (calendar == null) {
            throw new IllegalArgumentException("Parameter day must not be null");
        }
        if (!super.isTimeIncluded(calendar.getTime().getTime())) {
            return true;
        }
        int i11 = calendar.get(2);
        int i12 = calendar.get(5);
        if (!this.dataSorted) {
            Collections.sort(this.excludeDays, new CalendarComparator());
            this.dataSorted = true;
        }
        for (Calendar calendar2 : this.excludeDays) {
            if (i11 < calendar2.get(2)) {
                return false;
            }
            if (i12 == calendar2.get(5) && i11 == calendar2.get(2)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.quartz.impl.calendar.BaseCalendar, org.quartz.Calendar
    public boolean isTimeIncluded(long j11) {
        if (super.isTimeIncluded(j11)) {
            return !isDayExcluded(createJavaCalendar(j11));
        }
        return false;
    }

    public void removeExcludedDay(Calendar calendar) {
        removeExcludedDay(calendar, false);
    }

    public void setDayExcluded(Calendar calendar, boolean z11) {
        if (!z11) {
            if (isDayExcluded(calendar)) {
                removeExcludedDay(calendar, true);
            }
        } else {
            if (isDayExcluded(calendar)) {
                return;
            }
            this.excludeDays.add(calendar);
            this.dataSorted = false;
        }
    }

    public void setDaysExcluded(ArrayList<Calendar> arrayList) {
        if (arrayList == null) {
            this.excludeDays = new ArrayList<>();
        } else {
            this.excludeDays = arrayList;
        }
        this.dataSorted = false;
    }

    private void removeExcludedDay(Calendar calendar, boolean z11) {
        if ((z11 || isDayExcluded(calendar)) && !this.excludeDays.remove(calendar)) {
            int i11 = calendar.get(2);
            int i12 = calendar.get(5);
            Iterator<Calendar> it = this.excludeDays.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Calendar next = it.next();
                if (i11 == next.get(2) && i12 == next.get(5)) {
                    calendar = next;
                    break;
                }
            }
            this.excludeDays.remove(calendar);
        }
    }

    public AnnualCalendar(org.quartz.Calendar calendar) {
        super(calendar);
        this.excludeDays = new ArrayList<>();
        this.dataSorted = false;
    }

    public AnnualCalendar(TimeZone timeZone) {
        super(timeZone);
        this.excludeDays = new ArrayList<>();
        this.dataSorted = false;
    }

    public AnnualCalendar(org.quartz.Calendar calendar, TimeZone timeZone) {
        super(calendar, timeZone);
        this.excludeDays = new ArrayList<>();
        this.dataSorted = false;
    }
}
