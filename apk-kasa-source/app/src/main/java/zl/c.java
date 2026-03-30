package zl;

import android.content.Context;
import com.tplink.hellotp.features.rules.builder.schedulepickers.model.RepeatInfo;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: RuleDisplayHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static String a(Context context, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 > 1) {
            sb2.append(context.getString(p.timer_rule_after_minutes, Integer.valueOf(i11)));
        } else {
            sb2.append(context.getString(p.timer_rule_after_minute, Integer.valueOf(i11)));
        }
        return sb2.toString();
    }

    public static String b(Context context, int i11) {
        return i11 > 1 ? context.getString(p.text_devices, String.valueOf(i11)) : context.getString(p.text_device, String.valueOf(i11));
    }

    public static String c(Context context, Schedule schedule) {
        if (schedule.getTimeOption() == Schedule.TimeOption.SUNSET) {
            return context.getResources().getString(p.event_sunset);
        }
        if (schedule.getTimeOption() == Schedule.TimeOption.SUNRISE) {
            return context.getResources().getString(p.event_sunrise);
        }
        Integer min = schedule.getMin();
        StringBuilder sb2 = new StringBuilder();
        TpTime tpTimeC = TpTime.c(min.intValue(), context);
        sb2.append(context.getString(p.at_some_time, tpTimeC));
        sb2.append(SSLClient.WHITE_SPACE);
        String string = context.getResources().getString(p.device_list_time_am_uppercase);
        if (tpTimeC.f71900c == 2) {
            string = context.getResources().getString(p.device_list_time_pm_uppercase);
        }
        sb2.append(string);
        return sb2.toString();
    }

    public static String d(Context context, List<Integer> list) {
        return RepeatInfo.getRepeatInfoFromRepetitionIntegerList(list).getRuleScheduleString(context.getResources());
    }
}
