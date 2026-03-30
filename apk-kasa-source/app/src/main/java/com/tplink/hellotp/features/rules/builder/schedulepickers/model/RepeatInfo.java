package com.tplink.hellotp.features.rules.builder.schedulepickers.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.date.DayOfWeek;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RepeatInfo implements Serializable {
    private static final long serialVersionUID = 6876762293908795666L;
    public static final String[] wdayDesc = {ExifInterface.LATITUDE_SOUTH, "M", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_DIRECTION_TRUE, "F", ExifInterface.LATITUDE_SOUTH};
    private boolean[] info = new boolean[7];

    public static List<Integer> getRepeatInfoAsIntegerList(RepeatInfo repeatInfo) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < repeatInfo.getRepeatInfo().length; i11++) {
            if (repeatInfo.getSingleDayRepeatInfo(i11)) {
                arrayList.add(1);
            } else {
                arrayList.add(0);
            }
        }
        return arrayList;
    }

    public static RepeatInfo getRepeatInfoFromArrayList(List<DayOfWeek> list) {
        RepeatInfo repeatInfo = new RepeatInfo();
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                repeatInfo.setSingleDayRepeatInfo(list.get(i11).getId() - 1, true);
            }
        }
        return repeatInfo;
    }

    public static RepeatInfo getRepeatInfoFromRepetitionIntegerList(List<Integer> list) {
        RepeatInfo repeatInfo = new RepeatInfo();
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (list.get(i11).intValue() == 1) {
                    repeatInfo.setSingleDayRepeatInfo(i11, true);
                } else {
                    repeatInfo.setSingleDayRepeatInfo(i11, false);
                }
            }
        }
        return repeatInfo;
    }

    private int weekdaysStringIdResolver(int i11) {
        switch (i11) {
            case 0:
                return p.weekdays_sun;
            case 1:
                return p.weekdays_mon;
            case 2:
                return p.weekdays_tue;
            case 3:
                return p.weekdays_wed;
            case 4:
                return p.weekdays_thur;
            case 5:
                return p.weekdays_fri;
            case 6:
                return p.weekdays_sat;
            default:
                return -1;
        }
    }

    public boolean[] getRepeatInfo() {
        return this.info;
    }

    public String getRuleScheduleString(Resources resources) {
        if (isEveryDay()) {
            return resources.getString(p.smart_action_every_day);
        }
        if (isOnlyWeekdays()) {
            return resources.getString(p.smart_action_every_weekdays);
        }
        if (isOnlyWeekend()) {
            return resources.getString(p.smart_action_every_weekends);
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 7; i11++) {
            if (this.info[i11] && weekdaysStringIdResolver(i11) != -1) {
                sb2.append(resources.getString(weekdaysStringIdResolver(i11)) + SSLClient.WHITE_SPACE);
            }
        }
        return sb2.toString();
    }

    public boolean getSingleDayRepeatInfo(int i11) {
        boolean[] zArr = this.info;
        if (i11 < zArr.length) {
            return zArr[i11];
        }
        return false;
    }

    public boolean isEveryDay() {
        boolean[] zArr = this.info;
        int length = zArr.length;
        int i11 = 0;
        for (boolean z11 : zArr) {
            if (z11) {
                i11++;
            }
        }
        return i11 == length;
    }

    public boolean isOneTimeSchedule() {
        for (boolean z11 : this.info) {
            if (z11) {
                return false;
            }
        }
        return true;
    }

    public boolean isOnlyWeekdays() {
        boolean[] zArr = this.info;
        return (!zArr[0] && !zArr[6]) && (zArr[1] && zArr[2] && zArr[3] && zArr[4] && zArr[5]);
    }

    public boolean isOnlyWeekend() {
        boolean[] zArr = this.info;
        return (zArr[0] && zArr[6]) && (!zArr[1] && !zArr[2] && !zArr[3] && !zArr[4] && !zArr[5]);
    }

    public void setRepeatString(Context context, TextView textView) {
        textView.setText("");
        for (int i11 = 0; i11 < this.info.length; i11++) {
            SpannableString spannableString = new SpannableString(wdayDesc[i11] + "  ");
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "Roboto/Roboto-Light.ttf");
            Typeface typefaceCreateFromAsset2 = Typeface.createFromAsset(context.getAssets(), "Roboto/Roboto-Medium.ttf");
            if (this.info[i11]) {
                spannableString.setSpan(new CustomTypefaceSpan("", typefaceCreateFromAsset2), 0, 1, 34);
            } else {
                spannableString.setSpan(new CustomTypefaceSpan("", typefaceCreateFromAsset), 0, 1, 34);
            }
            textView.append(spannableString);
        }
    }

    public void setSingleDayRepeatInfo(int i11, boolean z11) {
        boolean[] zArr = this.info;
        if (i11 < zArr.length) {
            zArr[i11] = z11;
        }
    }

    public String toString() {
        return String.format("[%d,%d,%d,%d,%d,%d,%d]", Integer.valueOf(this.info[0] ? 1 : 0), Integer.valueOf(this.info[1] ? 1 : 0), Integer.valueOf(this.info[2] ? 1 : 0), Integer.valueOf(this.info[3] ? 1 : 0), Integer.valueOf(this.info[4] ? 1 : 0), Integer.valueOf(this.info[5] ? 1 : 0), Integer.valueOf(this.info[6] ? 1 : 0));
    }
}
