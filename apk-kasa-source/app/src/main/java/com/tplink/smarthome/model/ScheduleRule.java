package com.tplink.smarthome.model;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.format.DateFormat;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.o;
import com.tplink.hellotp.util.n;
import com.tplink.hellotp.util.r;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.Schedule;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.a;
import org.json.b;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleRule implements Serializable, Cloneable {
    public static final int ACTION_DIMMER = 3;
    public static final int ACTION_LIGHT = 2;
    public static final int ACTION_NONE = -1;
    public static final int ACTION_OFF = 0;
    public static final int ACTION_ON = 1;
    public static final int OPTION_NONE = -1;
    public static final int OPTION_SUNRISE = 1;
    public static final int OPTION_SUNSET = 2;
    public static final int OPTION_TIME = 0;
    private static final String TAG = "com.tplink.smarthome.model.ScheduleRule";
    public static final int TYPE_NONE = -1;
    public static final int TYPE_ONESHORT = 0;
    public static final int TYPE_REPEAT = 1;
    private boolean enable;
    private int endAction;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f71889id;
    private int startAction;
    private int startOffset;
    private int type;
    private boolean[] wdays;
    LightState sLightState = new LightState();
    LightState eLightState = new LightState();
    private String name = "";
    private int year = 0;
    private int month = 0;
    private int day = 0;
    private int startOpt = -1;
    private int startMins = 0;
    private int endOpt = -1;
    private int endMins = 0;
    private int conflict = 0;

    public ScheduleRule() {
        this.wdays = new boolean[7];
        this.wdays = new boolean[7];
    }

    public static ScheduleRule fromJSON(b bVar) {
        String str;
        String str2;
        String str3;
        String str4;
        if (bVar == null) {
            return null;
        }
        ScheduleRule scheduleRule = new ScheduleRule();
        String strOptString = bVar.optString("id", "");
        if (strOptString.equals("")) {
            return null;
        }
        scheduleRule.setId(strOptString);
        scheduleRule.setName(bVar.optString(AppMeasurementSdk.ConditionalUserProperty.NAME, ""));
        scheduleRule.enable(bVar.optInt(PreviewAudio.AUDIO_ENABLE, 0) != 0);
        scheduleRule.setOneShortDate(bVar.optInt("year", 0), bVar.optInt("month", 0), bVar.optInt("day", 0));
        scheduleRule.setRepeatType(bVar.optInt("repeat", 1));
        a aVarOptJSONArray = bVar.optJSONArray("wday");
        if (aVarOptJSONArray != null && aVarOptJSONArray.g() == 7) {
            for (int i11 = 0; i11 < aVarOptJSONArray.g(); i11++) {
                scheduleRule.wdays[i11] = aVarOptJSONArray.j(i11, 0) != 0;
            }
        }
        scheduleRule.setStartOpt(bVar.optInt("stime_opt", -1));
        scheduleRule.setStartMins(bVar.optInt("smin", 0));
        scheduleRule.setStartAction(bVar.optInt("sact", -1));
        b bVarOptJSONObject = bVar.optJSONObject("s_light");
        if (bVarOptJSONObject != null) {
            String strOptString2 = bVarOptJSONObject.optString(RtspHeaders.Values.MODE);
            int iOptInt = bVarOptJSONObject.optInt("on_off");
            int iOptInt2 = bVarOptJSONObject.optInt("hue");
            int iOptInt3 = bVarOptJSONObject.optInt("saturation");
            int iOptInt4 = bVarOptJSONObject.optInt(DefaultStatesBean.KEY_BRIGHTNESS);
            int iOptInt5 = bVarOptJSONObject.optInt("color_temp");
            str = RtspHeaders.Values.MODE;
            str2 = "on_off";
            str3 = "color_temp";
            str4 = DefaultStatesBean.KEY_BRIGHTNESS;
            scheduleRule.setSLightState(strOptString2, iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5);
            r.e("datarerule", bVarOptJSONObject.optString(str));
        } else {
            str = RtspHeaders.Values.MODE;
            str2 = "on_off";
            str3 = "color_temp";
            str4 = DefaultStatesBean.KEY_BRIGHTNESS;
        }
        b bVarOptJSONObject2 = bVar.optJSONObject("s_dimmer");
        if (bVarOptJSONObject2 != null) {
            scheduleRule.setSLightState(LightState.MODE_CUSTOMIZE_PRESET, bVarOptJSONObject2.optInt(str2), 0, 0, bVarOptJSONObject2.optInt(str4), 0);
            r.e("datarerule", LightState.MODE_CUSTOMIZE_PRESET);
        }
        scheduleRule.setEndOpt(bVar.optInt("etime_opt", -1));
        scheduleRule.setEndMins(bVar.optInt("emin", 0));
        scheduleRule.setEndAction(bVar.optInt("eact", -1));
        b bVarOptJSONObject3 = bVar.optJSONObject("e_light");
        if (bVarOptJSONObject3 != null) {
            scheduleRule.setELightState(bVarOptJSONObject3.optString(str), bVarOptJSONObject3.optInt(str2), bVarOptJSONObject3.optInt("hue"), bVarOptJSONObject3.optInt("saturation"), bVarOptJSONObject3.optInt(str4), bVarOptJSONObject3.optInt(str3));
        }
        return scheduleRule;
    }

    public static ScheduleRule getScheduleRule(Schedule schedule) {
        ScheduleRule scheduleRule = new ScheduleRule();
        scheduleRule.setId(schedule.getId());
        scheduleRule.setName(schedule.getName());
        if (schedule.getRepeating() == null) {
            scheduleRule.setRepeatType(-1);
        } else {
            scheduleRule.setRepeatType(schedule.getRepeating().booleanValue() ? 1 : 0);
        }
        scheduleRule.enable(schedule.getEnabled() != null && schedule.getEnabled().booleanValue());
        scheduleRule.setOneShortDate(schedule.getYear() != null ? schedule.getYear().intValue() : 0, schedule.getMonth() != null ? schedule.getMonth().intValue() : 0, schedule.getDay() != null ? schedule.getDay().intValue() : 0);
        if (schedule.getWday() != null) {
            scheduleRule.setRepeatTime(sanitizeRepeatDays(org.apache.commons.lang.a.e((Integer[]) schedule.getWday().toArray(new Integer[schedule.getWday().size()]))));
        }
        if (schedule.getTimeOption() != null) {
            scheduleRule.setStartOpt(schedule.getTimeOption().getValue());
        } else {
            scheduleRule.setStartOpt(-1);
        }
        scheduleRule.setStartMins(schedule.getMin().intValue());
        if (schedule.getAction() != null) {
            scheduleRule.setStartAction(schedule.getAction().getValue());
        } else {
            scheduleRule.setStartAction(-1);
        }
        scheduleRule.setEndOpt(-1);
        scheduleRule.setEndMins(0);
        scheduleRule.setEndAction(-1);
        com.tplinkra.iot.devices.common.LightState lightState = schedule.getLightState();
        if (lightState != null) {
            scheduleRule.setSLightState(lightState.getMode() != null ? lightState.getMode().getValue() : LightState.MODE_CUSTOMIZE_PRESET, Utils.J(lightState.getRelayState(), 0), Utils.J(lightState.getHue(), 0), Utils.J(lightState.getSaturation(), 0), Utils.J(lightState.getBrightness(), 1), Utils.J(lightState.getColorTemperature(), 0), Utils.J(lightState.getTransitionPeriod(), 0));
        }
        scheduleRule.setStartOffset(Utils.J(schedule.getSoffset(), 0));
        return scheduleRule;
    }

    private String[] getWdayDesc(Context context) {
        return new String[]{context.getString(p.event_sunday), context.getString(p.event_monday), context.getString(p.event_tuesday), context.getString(p.event_wednesday), context.getString(p.event_thursday), context.getString(p.event_friday), context.getString(p.event_saturday)};
    }

    private static int[] sanitizeRepeatDays(int[] iArr) {
        if (iArr.length < 8) {
            return iArr;
        }
        int[] iArr2 = new int[7];
        for (int i11 = 0; i11 < 7; i11++) {
            iArr2[i11] = iArr[i11];
        }
        return iArr2;
    }

    public static Schedule toSchedule(ScheduleRule scheduleRule) {
        Schedule schedule = new Schedule();
        schedule.setId(scheduleRule.getId());
        schedule.setName(scheduleRule.getName());
        schedule.setEnabled(Boolean.valueOf(scheduleRule.enable()));
        schedule.setRepeating(Boolean.valueOf(scheduleRule.getRepeatType() == 1));
        schedule.setMin(Integer.valueOf(scheduleRule.getStartMins()));
        schedule.setYear(Integer.valueOf(scheduleRule.getOneShortYear()));
        schedule.setMonth(Integer.valueOf(scheduleRule.getOneShortMonth()));
        schedule.setDay(Integer.valueOf(scheduleRule.getOneShortDay()));
        schedule.setTimeOption(Schedule.TimeOption.fromValue(scheduleRule.getStartOpt()));
        boolean[] wdays = scheduleRule.getWdays();
        if (wdays != null && wdays.length == 7) {
            ArrayList arrayList = new ArrayList();
            schedule.setWday(arrayList);
            for (boolean z11 : wdays) {
                arrayList.add(Integer.valueOf(z11 ? 1 : 0));
            }
        }
        schedule.setAction(Action.fromValue(scheduleRule.getStartAction()));
        LightState sLightState = scheduleRule.getSLightState();
        if (sLightState != null && !LightState.MODE_UNKOWN.equalsIgnoreCase(sLightState.getMode())) {
            com.tplinkra.iot.devices.common.LightState lightState = new com.tplinkra.iot.devices.common.LightState();
            schedule.setLightState(lightState);
            lightState.setMode(LightMode.fromValue(sLightState.getMode()));
            lightState.setRelayState(Integer.valueOf(sLightState.getOnOff()));
            lightState.setHue(Integer.valueOf(sLightState.getHue()));
            lightState.setSaturation(Integer.valueOf(sLightState.getSaturation()));
            lightState.setColorTemperature(Integer.valueOf(sLightState.getColorTemp()));
            lightState.setBrightness(Integer.valueOf(sLightState.getBrightness()));
            lightState.setTransitionPeriod(Integer.valueOf(sLightState.getTransitionPeriod()));
        }
        schedule.setSoffset(Integer.valueOf(scheduleRule.getStartOffset()));
        return schedule;
    }

    protected Object clone() {
        try {
            return (ScheduleRule) super.clone();
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public boolean enable() {
        return this.enable;
    }

    public LightState getELightState() {
        return this.eLightState;
    }

    public int getEndAction() {
        return this.endAction;
    }

    public int getEndMins() {
        return this.endMins;
    }

    public int getEndOpt() {
        return this.endOpt;
    }

    public String getId() {
        return this.f71889id;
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

    @JsonIgnore
    public TextView getRepeatString(Context context, TextView textView) {
        int i11 = this.type;
        if (i11 != -1) {
            if (i11 == 0) {
                textView.setText(p.schedule_one_time_only);
                n.b(textView, context);
            } else if (1 == i11) {
                textView.setText("");
                for (int i12 = 0; i12 < this.wdays.length; i12++) {
                    String[] wdayDesc = getWdayDesc(context);
                    SpannableString spannableString = new SpannableString(wdayDesc[i12] + "  ");
                    Typeface typefaceA = o.a(context, "NotoSans/NotoSans-Bold.ttf");
                    if (this.wdays[i12]) {
                        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, f.dark_gray)), 0, wdayDesc[i12].length(), 34);
                        spannableString.setSpan(new CustomTypefaceSpan("", typefaceA), 0, wdayDesc[i12].length(), 34);
                    } else {
                        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, f.warm_grey)), 0, wdayDesc[i12].length(), 34);
                    }
                    textView.append(spannableString);
                }
            }
        }
        return textView;
    }

    public int getRepeatType() {
        return this.type;
    }

    @JsonIgnore
    public String getRuleDesc(Context context) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.startOpt;
        if (i11 == 1) {
            sb2.append(context.getString(p.event_sunrise));
        } else if (i11 == 2) {
            sb2.append(context.getString(p.event_sunset));
        } else {
            sb2.append(TpTime.c(this.startMins, context).e(context).split(SSLClient.WHITE_SPACE)[0]);
        }
        return sb2.toString();
    }

    @JsonIgnore
    public String getRuleDesc2(Context context) {
        return (this.startOpt != 0 || DateFormat.is24HourFormat(context)) ? "" : TpTime.c((long) this.startMins, context).f71900c == 2 ? "pm" : "am";
    }

    public LightState getSLightState() {
        return this.sLightState;
    }

    public int getStartAction() {
        return this.startAction;
    }

    public int getStartMins() {
        return this.startMins;
    }

    public int getStartOffset() {
        return this.startOffset;
    }

    public int getStartOpt() {
        return this.startOpt;
    }

    @JsonIgnore
    public String getTimeStr(Context context) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.startOpt;
        if (i11 == 1) {
            sb2.append(context.getString(p.event_sunrise_uppercase));
        } else if (i11 == 2) {
            sb2.append(context.getString(p.event_sunset_uppercase));
        } else {
            sb2.append(TpTime.c(this.startMins, context).e(context));
        }
        return sb2.toString();
    }

    public String getTmInfo() {
        return toInfoString();
    }

    @JsonIgnore
    public a getWDaysJSONArray() {
        a aVar = new a();
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.wdays;
            if (i11 >= zArr.length) {
                return aVar;
            }
            aVar.p(zArr[i11] ? 1 : 0);
            i11++;
        }
    }

    public boolean[] getWdays() {
        return this.wdays;
    }

    @JsonIgnore
    public boolean isEverydayRepeat() {
        if (this.type != 1) {
            return false;
        }
        for (boolean z11 : getWdays()) {
            if (!z11) {
                return false;
            }
        }
        return true;
    }

    public boolean isStartBulbOn() {
        int startAction = getStartAction();
        if (startAction != 1) {
            return (startAction == 2 || startAction == 3) && getSLightState().getOnOff() == 1;
        }
        return true;
    }

    public void setConflict(int i11) {
        this.conflict = i11;
    }

    public void setELightState(String str, int i11, int i12, int i13, int i14, int i15) {
        this.eLightState.setMode(str);
        this.eLightState.setOnOff(i11);
        this.eLightState.setHue(i12);
        this.eLightState.setSaturation(i13);
        this.eLightState.setBrightness(i14);
        this.eLightState.setColorTemp(i15);
    }

    public void setEndAction(int i11) {
        this.endAction = i11;
    }

    public void setEndMins(int i11) {
        this.endMins = i11;
    }

    public void setEndOpt(int i11) {
        this.endOpt = i11;
    }

    public void setId(String str) {
        this.f71889id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOneShortDate(int i11, int i12, int i13) {
        this.year = i11;
        this.month = i12;
        this.day = i13;
    }

    public void setOneShortPointTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        r.e(TAG, "setOneShortPointTime: [year=" + i11 + ", month=" + i12 + ", day=" + i13 + ", wday=" + i14 + ", mins=" + i15 + ", action=" + i16 + ", option=" + i17 + "]");
        setRepeatType(0);
        setOneshortTime(i11, i12, i13, i14);
        setPointTime(i15, i16, i17);
    }

    public void setOneshortTime(int i11, int i12, int i13, int i14) {
        this.year = i11;
        this.month = i12;
        this.day = i13;
        int i15 = 0;
        while (true) {
            boolean[] zArr = this.wdays;
            if (i15 >= zArr.length) {
                return;
            }
            zArr[i15] = i15 == i14;
            i15++;
        }
    }

    public void setPointTime(int i11, int i12, int i13) {
        this.startOpt = i13;
        this.startMins = i11;
        this.startAction = i12;
        this.endOpt = -1;
        this.endAction = -1;
    }

    public void setRepeatPointTime(int[] iArr, int i11, int i12, int i13) {
        r.e(TAG, "setRepeatPointTime: [wdays=" + iArr + ", mins=" + i11 + ", action=" + i12 + ", option=" + i13 + "]");
        setRepeatType(1);
        setPointTime(i11, i12, i13);
        setRepeatTime(sanitizeRepeatDays(iArr));
        this.year = 0;
        this.month = 0;
        this.day = 0;
    }

    public void setRepeatTime(int[] iArr) {
        if (iArr == null || iArr.length != this.wdays.length) {
            throw new IllegalArgumentException("wdays length must be " + this.wdays.length);
        }
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.wdays;
            if (i11 >= zArr.length) {
                return;
            }
            zArr[i11] = iArr[i11] != 0;
            i11++;
        }
    }

    public void setRepeatType(int i11) {
        this.type = i11;
    }

    public void setSLightState(String str, int i11, int i12, int i13, int i14, int i15) {
        this.sLightState.setMode(str);
        this.sLightState.setOnOff(i11);
        this.sLightState.setHue(i12);
        this.sLightState.setSaturation(i13);
        this.sLightState.setBrightness(i14);
        this.sLightState.setColorTemp(i15);
    }

    public void setStartAction(int i11) {
        this.startAction = i11;
    }

    public void setStartMins(int i11) {
        this.startMins = i11;
    }

    public void setStartOffset(int i11) {
        this.startOffset = i11;
    }

    public void setStartOpt(int i11) {
        this.startOpt = i11;
    }

    @JsonIgnore
    public String toInfoString() {
        return String.format("%d,%d,%d,%d:%d:%d:%d:%d:%d:%d,%d,%d,%d,%d", Integer.valueOf(this.year), Integer.valueOf(this.month), Integer.valueOf(this.day), Integer.valueOf(this.wdays[0] ? 1 : 0), Integer.valueOf(this.wdays[1] ? 1 : 0), Integer.valueOf(this.wdays[2] ? 1 : 0), Integer.valueOf(this.wdays[3] ? 1 : 0), Integer.valueOf(this.wdays[4] ? 1 : 0), Integer.valueOf(this.wdays[5] ? 1 : 0), Integer.valueOf(this.wdays[6] ? 1 : 0), Integer.valueOf(this.startMins), Integer.valueOf(this.startAction), Integer.valueOf(this.endMins), Integer.valueOf(this.endAction));
    }

    public void enable(boolean z11) {
        this.enable = z11;
    }

    public void setSLightState(String str, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.sLightState.setMode(str);
        this.sLightState.setOnOff(i11);
        this.sLightState.setHue(i12);
        this.sLightState.setSaturation(i13);
        this.sLightState.setBrightness(i14);
        this.sLightState.setColorTemp(i15);
        this.sLightState.setTransitionPeriod(i16);
    }
}
