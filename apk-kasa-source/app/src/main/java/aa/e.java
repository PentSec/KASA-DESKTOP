package aa;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.rules.builder.schedulepickers.model.RepeatInfo;
import com.tplink.hellotp.model.AppManager;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingSchedule;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: SettingUIHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AppManager f193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeviceImageResolver f194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f195c;

    public e(AppManager appManager, DeviceImageResolver deviceImageResolver, Context context) {
        this.f193a = appManager;
        this.f194b = deviceImageResolver;
        this.f195c = context;
    }

    private String a(Integer num) {
        StringBuilder sb2 = new StringBuilder();
        TpTime tpTimeA = TpTime.a(num.intValue());
        String string = tpTimeA.f71900c == 2 ? this.f195c.getResources().getString(p.device_list_time_pm_uppercase) : this.f195c.getResources().getString(p.device_list_time_am_uppercase);
        sb2.append(tpTimeA);
        sb2.append(string);
        return sb2.toString();
    }

    @NonNull
    private String b(Integer num, Integer num2) {
        return a(num) + " - " + a(num2);
    }

    @NonNull
    private String c(Integer num, Integer num2) {
        return b(Integer.valueOf((((num.intValue() - (num.intValue() % 100)) / 100) * 60) + (num.intValue() % 100)), Integer.valueOf((((num2.intValue() - (num2.intValue() % 100)) / 100) * 60) + (num2.intValue() % 100)));
    }

    private boolean d(NotificationSetting notificationSetting) {
        if (notificationSetting.getMeta() == null || TextUtils.isEmpty(notificationSetting.getMeta().getKey())) {
            return false;
        }
        return notificationSetting.getMeta().getKey().equalsIgnoreCase("key.low-battery") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.tampered") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.device-offline") || notificationSetting.getMeta().getKey().equalsIgnoreCase("key.firmware-updates");
    }

    public Schedule[] e(NotificationSettingSchedule notificationSettingSchedule) {
        List<DayOfWeek> dayOfWeeks = notificationSettingSchedule.getDayOfWeeks();
        int iJ = Utils.J(notificationSettingSchedule.getStart(), 0);
        int iJ2 = Utils.J(notificationSettingSchedule.getEnd(), 0);
        Schedule schedule = new Schedule();
        schedule.setMin(Integer.valueOf(((iJ / 100) * 60) + (iJ % 100)));
        Schedule schedule2 = new Schedule();
        schedule2.setMin(Integer.valueOf(((iJ2 / 100) * 60) + (iJ2 % 100)));
        Integer[] numArr = new Integer[7];
        Arrays.fill((Object[]) numArr, (Object) 0);
        Iterator<DayOfWeek> it = dayOfWeeks.iterator();
        while (it.hasNext()) {
            numArr[it.next().getId() - 1] = 1;
        }
        List<Integer> listAsList = Arrays.asList(numArr);
        schedule.setWday(listAsList);
        schedule2.setWday(listAsList);
        Schedule.TimeOption timeOption = Schedule.TimeOption.TIME;
        schedule.setTimeOption(timeOption);
        schedule2.setTimeOption(timeOption);
        return new Schedule[]{schedule, schedule2};
    }

    public String f(Schedule schedule, Schedule schedule2) {
        return (schedule == null || schedule2 == null) ? "" : b(schedule.getMin(), schedule2.getMin());
    }

    public Drawable g(NotificationSetting notificationSetting) {
        if (notificationSetting.getDevice() == null) {
            return null;
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        if (notificationSetting.getDevice().getDeviceIds() != null && !notificationSetting.getDevice().getDeviceIds().isEmpty()) {
            deviceContextImpl = (DeviceContextImpl) this.f193a.z(notificationSetting.getDevice().getDeviceIds().get(0));
        }
        if (deviceContextImpl != null) {
            return this.f194b.a(deviceContextImpl);
        }
        return null;
    }

    public String h(NotificationSetting notificationSetting) {
        StringBuilder sb2 = new StringBuilder();
        if (notificationSetting.getSchedule() == null || notificationSetting.getSchedule().isEmpty() || !Utils.O(notificationSetting.getSchedule().get(0).getEnabled(), false)) {
            sb2.append(this.f195c.getString(p.notification_always));
            return sb2.toString();
        }
        NotificationSettingSchedule notificationSettingSchedule = notificationSetting.getSchedule().get(0);
        sb2.append(c(notificationSettingSchedule.getStart(), notificationSettingSchedule.getEnd()));
        sb2.append(", ");
        sb2.append(RepeatInfo.getRepeatInfoFromArrayList(notificationSettingSchedule.getDayOfWeeks()).getRuleScheduleString(this.f195c.getResources()));
        return sb2.toString();
    }

    public String i(NotificationSetting notificationSetting) {
        return d(notificationSetting) ? notificationSetting.getMeta().getKey().equalsIgnoreCase("key.low-battery") ? this.f195c.getString(p.notification_setting_low_battery) : notificationSetting.getMeta().getKey().equalsIgnoreCase("key.tampered") ? this.f195c.getString(p.notification_setting_tamper) : notificationSetting.getMeta().getKey().equalsIgnoreCase("key.device-offline") ? this.f195c.getString(p.notification_setting_device_offline) : this.f195c.getString(p.notification_setting_firmware_update) : (notificationSetting == null || notificationSetting.getMeta() == null || TextUtils.isEmpty(notificationSetting.getMeta().getAlias())) ? "" : notificationSetting.getMeta().getAlias();
    }
}
