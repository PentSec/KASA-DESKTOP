package com.tplink.smarthome.model;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.common.Schedule;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.b;
import org.json.a;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class AntiTheftRule implements Serializable, Cloneable {
    private static final long ONE_DAY_MINS = 1440;
    public static final int OPTION_NONE = -1;
    public static final int OPTION_SUNRISE = 1;
    public static final int OPTION_SUNSET = 2;
    public static final int OPTION_TIME = 0;
    private static final String TAG = "com.tplink.smarthome.model.AntiTheftRule";
    public static final int TYPE_NO_REPEAT = 0;
    public static final int TYPE_REPEAT = 1;
    private static final String[] wdayDesc = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f71871id;
    private String name;
    private int type = 0;
    private boolean enable = false;
    private int year = 0;
    private int month = 0;
    private int day = 0;
    private boolean[] wdays = new boolean[7];
    private int startMins = 0;
    private int endMins = 0;
    private int conflict = 0;
    private int startOpt = 0;
    private int endOpt = 0;
    private Calendar currentSPTime = Calendar.getInstance();

    @Nullable
    public static AntiTheftRule fromAwayModeSchedule(Schedule schedule) {
        if (schedule == null) {
            return null;
        }
        AntiTheftRule antiTheftRule = new AntiTheftRule();
        if (TextUtils.isEmpty(schedule.getId())) {
            return null;
        }
        antiTheftRule.setId(schedule.getId());
        antiTheftRule.setName(schedule.getName());
        antiTheftRule.enable(b.d(schedule.getEnabled()));
        antiTheftRule.setOneShortDate(((Integer) ObjectUtils.a(schedule.getYear(), 0)).intValue(), ((Integer) ObjectUtils.a(schedule.getMonth(), 0)).intValue(), ((Integer) ObjectUtils.a(schedule.getDay(), 0)).intValue());
        antiTheftRule.setRepeatType(b.d(schedule.getRepeating()) ? 1 : 0);
        List<Integer> wday = schedule.getWday();
        if (wday == null) {
            wday = Collections.emptyList();
        }
        if (wday.size() == 7) {
            for (int i11 = 0; i11 < wday.size(); i11++) {
                Integer num = wday.get(i11);
                antiTheftRule.wdays[i11] = (num == null || num.intValue() == 0) ? false : true;
            }
        }
        antiTheftRule.setStartOpt(schedule.getTimeOption() != null ? schedule.getTimeOption().getValue() : -1);
        antiTheftRule.setStartMins(((Integer) ObjectUtils.a(schedule.getMin(), 0)).intValue());
        antiTheftRule.setEndOpt(schedule.getEndTimeOption() != null ? schedule.getEndTimeOption().getValue() : -1);
        antiTheftRule.setEndMins(((Integer) ObjectUtils.a(schedule.getEndMin(), 0)).intValue());
        return antiTheftRule;
    }

    public static AntiTheftRule fromJSON(org.json.b bVar) {
        if (bVar == null) {
            return null;
        }
        AntiTheftRule antiTheftRule = new AntiTheftRule();
        String strOptString = bVar.optString("id", "");
        if (strOptString.equals("")) {
            return null;
        }
        antiTheftRule.setId(strOptString);
        antiTheftRule.setName(bVar.optString(AppMeasurementSdk.ConditionalUserProperty.NAME, ""));
        antiTheftRule.enable(bVar.optInt(PreviewAudio.AUDIO_ENABLE, 0) == 1);
        antiTheftRule.setOneShortDate(bVar.optInt("year", 0), bVar.optInt("month", 0), bVar.optInt("day", 0));
        antiTheftRule.setRepeatType(bVar.optInt("repeat", 1));
        a aVarOptJSONArray = bVar.optJSONArray("wday");
        if (aVarOptJSONArray != null && aVarOptJSONArray.g() == 7) {
            for (int i11 = 0; i11 < aVarOptJSONArray.g(); i11++) {
                antiTheftRule.wdays[i11] = aVarOptJSONArray.j(i11, 0) != 0;
            }
        }
        antiTheftRule.setStartOpt(bVar.optInt("stime_opt", -1));
        antiTheftRule.setStartMins(bVar.optInt("smin", 0));
        antiTheftRule.setEndOpt(bVar.optInt("etime_opt", -1));
        antiTheftRule.setEndMins(bVar.optInt("emin", 0));
        return antiTheftRule;
    }

    private boolean timeOptionValid(int i11) {
        return i11 >= -1 && i11 <= 2;
    }

    public static Schedule toSchedule(AntiTheftRule antiTheftRule) {
        Schedule schedule = new Schedule();
        schedule.setId(antiTheftRule.getId());
        schedule.setName(antiTheftRule.getName() == null ? "" : antiTheftRule.getName());
        schedule.setEnabled(Boolean.valueOf(antiTheftRule.enable()));
        schedule.setFrequency(5);
        schedule.setDuration(2);
        schedule.setLastFor(1);
        schedule.setForce(0);
        schedule.setLongitude(0);
        schedule.setLatitude(0);
        schedule.setYear(Integer.valueOf(antiTheftRule.getOneShortYear()));
        schedule.setMonth(Integer.valueOf(antiTheftRule.getOneShortMonth()));
        schedule.setDay(Integer.valueOf(antiTheftRule.getOneShortDay()));
        schedule.setRepeating(Boolean.valueOf(antiTheftRule.getRepeatType() == 1));
        boolean[] wdays = antiTheftRule.getWdays();
        if (wdays != null && wdays.length == 7) {
            ArrayList arrayList = new ArrayList();
            schedule.setWday(arrayList);
            for (boolean z11 : wdays) {
                arrayList.add(Integer.valueOf(z11 ? 1 : 0));
            }
        }
        if (antiTheftRule.startTimeOptionValid()) {
            schedule.setTimeOption(Schedule.TimeOption.fromValue(antiTheftRule.getStartOpt()));
        }
        schedule.setMin(Integer.valueOf(antiTheftRule.getStartMins()));
        if (antiTheftRule.endTimeOptionValid()) {
            schedule.setEndTimeOption(Schedule.TimeOption.fromValue(antiTheftRule.getEndOpt()));
        }
        schedule.setEndMin(Integer.valueOf(antiTheftRule.getEndMins()));
        return schedule;
    }

    protected Object clone() {
        try {
            return (AntiTheftRule) super.clone();
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public boolean containsRepeat() {
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.wdays;
            if (i11 >= zArr.length) {
                return false;
            }
            if (zArr[i11]) {
                return true;
            }
            i11++;
        }
    }

    public boolean enable() {
        return this.enable;
    }

    public boolean endTimeOptionValid() {
        return timeOptionValid(this.endOpt);
    }

    public Calendar getCurrentSPTime() {
        return this.currentSPTime;
    }

    public int getEndMins() {
        return this.endMins;
    }

    public int getEndOpt() {
        return this.endOpt;
    }

    public String getEndStr(Context context) {
        if (context == null) {
            return "";
        }
        Resources resources = context.getResources();
        int i11 = this.endOpt;
        return i11 == 1 ? resources.getString(p.event_sunrise) : i11 == 2 ? resources.getString(p.event_sunset) : getEndTimeStr(context);
    }

    public String getEndTimeStr(Context context) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.endMins;
        if (i11 < 0) {
            this.endMins = (int) (((long) i11) + ONE_DAY_MINS);
        }
        sb2.append(TpTime.c(this.endMins, context).e(context));
        return sb2.toString();
    }

    public String getId() {
        return this.f71871id;
    }

    public String getName() {
        return this.name;
    }

    public int getOneShortDay() {
        return this.day;
    }

    public int getOneShortMonth() {
        return this.month;
    }

    public int getOneShortYear() {
        return this.year;
    }

    public int getRepeatType() {
        return this.type;
    }

    public int getStartMins() {
        return this.startMins;
    }

    public int getStartOpt() {
        return this.startOpt;
    }

    public String getStartStr(Context context) {
        if (context == null) {
            return "";
        }
        Resources resources = context.getResources();
        int i11 = this.startOpt;
        return i11 == 1 ? resources.getString(p.event_sunrise) : i11 == 2 ? resources.getString(p.event_sunset) : getStartTimeStr(context);
    }

    public String getStartTimeStr(Context context) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.startMins;
        if (i11 < 0) {
            this.startMins = (int) (((long) i11) + ONE_DAY_MINS);
        }
        sb2.append(TpTime.c(this.startMins, context).e(context));
        return sb2.toString();
    }

    public String getWDaysStr() {
        return String.format("[%d,%d,%d,%d,%d,%d,%d]", Integer.valueOf(this.wdays[0] ? 1 : 0), Integer.valueOf(this.wdays[1] ? 1 : 0), Integer.valueOf(this.wdays[2] ? 1 : 0), Integer.valueOf(this.wdays[3] ? 1 : 0), Integer.valueOf(this.wdays[4] ? 1 : 0), Integer.valueOf(this.wdays[5] ? 1 : 0), Integer.valueOf(this.wdays[6] ? 1 : 0));
    }

    public boolean[] getWdays() {
        return this.wdays;
    }

    public boolean isActive() {
        Calendar currentSPTime = getCurrentSPTime();
        int i11 = (currentSPTime.get(11) * 60) + currentSPTime.get(12);
        int i12 = currentSPTime.get(7) - 1;
        return containsRepeat() ? i12 >= 0 && i12 <= 6 && this.wdays[i12] && getStartMins() <= i11 && getEndMins() >= i11 : getStartMins() <= i11 && getEndMins() >= i11;
    }

    public void setConflict(int i11) {
        this.conflict = i11;
    }

    public void setCurrentSPTime(Calendar calendar) {
        this.currentSPTime = calendar;
    }

    public void setEndMins(int i11) {
        this.endMins = i11;
    }

    public void setEndOpt(int i11) {
        this.endOpt = i11;
    }

    public void setId(String str) {
        this.f71871id = str;
    }

    public void setIntervalTime(int i11, int i12, int i13, int i14) {
        r.e(TAG, "firstMins: " + i11 + ", firstOpt: " + i12 + ", secondMins: " + i13 + ", secondOpt: " + i14);
        this.startMins = i11;
        this.startOpt = i12;
        this.endMins = i13;
        this.endOpt = i14;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOneShortDate(int i11, int i12, int i13) {
        this.year = i11;
        this.month = i12;
        this.day = i13;
    }

    public void setOneShortIntervalTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        r.e(TAG, "setOneShortPointTime: [year=" + i11 + ", month=" + i12 + ", day=" + i13 + ", wday=" + i14 + ", startMins=" + i15 + ", startOpt=" + i16 + ", endMins=" + i15 + ", endOpt=" + i18 + "]");
        setIntervalTime(i15, i16, i17, i18);
        setOneshortTime(i11, i12, i13, i14);
    }

    public void setOneshortTime(int i11, int i12, int i13, int i14) {
        this.year = i11;
        this.month = i12;
        this.day = i13;
        int i15 = 0;
        while (true) {
            boolean[] zArr = this.wdays;
            if (i15 >= zArr.length) {
                setRepeatType(0);
                return;
            } else {
                zArr[i15] = i15 == i14;
                i15++;
            }
        }
    }

    public void setRepeatIntervalTime(int[] iArr, int i11, int i12, int i13, int i14) {
        r.e(TAG, "setRepeatPointTime: [wdays=" + iArr + ", startMins=" + i11 + ", startOpt=" + i12 + ", endMins=" + i13 + ", endOpt=" + i14 + "]");
        setIntervalTime(i11, i12, i13, i14);
        setRepeatTime(iArr);
    }

    public void setRepeatTime(int[] iArr) {
        if (iArr == null || iArr.length != this.wdays.length) {
            throw new IllegalArgumentException("wdays length must be " + this.wdays.length);
        }
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.wdays;
            boolean z11 = true;
            if (i11 >= zArr.length) {
                this.year = 0;
                this.month = 0;
                this.day = 0;
                setRepeatType(1);
                return;
            }
            if (iArr[i11] == 0) {
                z11 = false;
            }
            zArr[i11] = z11;
            i11++;
        }
    }

    public void setRepeatType(int i11) {
        this.type = i11;
    }

    public void setStartMins(int i11) {
        this.startMins = i11;
    }

    public void setStartOpt(int i11) {
        this.startOpt = i11;
    }

    public boolean startTimeOptionValid() {
        return timeOptionValid(this.startOpt);
    }

    public void enable(boolean z11) {
        this.enable = z11;
    }
}
