package com.tplink.iot.view.smart.utils;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.u0;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.smart.model.EnumDeviceSmartClassifyType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0016\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u001a\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f\u001a\f\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000f\u001a(\u0010\u0016\u001a\u00020\u0010*\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014H\u0007¨\u0006\u0017"}, d2 = {"Landroid/content/Context;", "context", "Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "triggerTime", "", "d", "c", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTriggers", "", "a", "Lcom/tplink/iot/view/smart/model/EnumDeviceSmartClassifyType;", "classifyType", "b", "Landroidx/fragment/app/Fragment;", "Lpf0/j;", "h", "Landroid/app/Activity;", "errorCode", "Lkotlin/Function0;", "commonFailAction", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class i {

    /* JADX INFO: compiled from: SmartUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57772a;

        static {
            int[] iArr = new int[EnumDeviceSmartClassifyType.values().length];
            try {
                iArr[EnumDeviceSmartClassifyType.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.LIGHT_STRIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.CAMERA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.DOORBELL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.BUTTON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.MOTION_SENSOR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.CONTACT_SENSOR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.WATER_LEAK_SENSOR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.TEMP_HMDT_SENSOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.TRV.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumDeviceSmartClassifyType.ROBOT_VAC.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f57772a = iArr;
        }
    }

    public static final int a(List<? extends SmartThingTrigger> list) {
        List<? extends SmartThingTrigger> list2 = list;
        int size = 0;
        if (list2 == null || list2.isEmpty()) {
            return 0;
        }
        Iterator<ay.g> it = f.a(list).values().iterator();
        while (it.hasNext()) {
            size += it.next().b().size();
        }
        return size;
    }

    public static final String b(Context context, EnumDeviceSmartClassifyType classifyType) {
        j.h(context, "context");
        j.h(classifyType, "classifyType");
        switch (a.f57772a[classifyType.ordinal()]) {
            case 1:
                String string = context.getString(R.string.iot_bulbs);
                j.g(string, "context.getString(R.string.iot_bulbs)");
                return string;
            case 2:
                String string2 = context.getString(R.string.iot_light_strips);
                j.g(string2, "context.getString(R.string.iot_light_strips)");
                return string2;
            case 3:
                String string3 = context.getString(R.string.iot_plugs);
                j.g(string3, "context.getString(R.string.iot_plugs)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.iot_switches);
                j.g(string4, "context.getString(R.string.iot_switches)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.iot_hubs);
                j.g(string5, "context.getString(R.string.iot_hubs)");
                return string5;
            case 6:
                String string6 = context.getString(R.string.iot_cameras);
                j.g(string6, "context.getString(R.string.iot_cameras)");
                return string6;
            case 7:
                String string7 = context.getString(R.string.iot_doorbells);
                j.g(string7, "context.getString(R.string.iot_doorbells)");
                return string7;
            case 8:
                String string8 = context.getString(R.string.iot_buttons);
                j.g(string8, "context.getString(R.string.iot_buttons)");
                return string8;
            case 9:
                String string9 = context.getString(R.string.iot_motion_sensors);
                j.g(string9, "context.getString(R.string.iot_motion_sensors)");
                return string9;
            case 10:
                String string10 = context.getString(R.string.iot_contact_sensors);
                j.g(string10, "context.getString(R.string.iot_contact_sensors)");
                return string10;
            case 11:
                String string11 = context.getString(R.string.iot_water_leak_sensors);
                j.g(string11, "context.getString(R.string.iot_water_leak_sensors)");
                return string11;
            case 12:
                String string12 = context.getString(R.string.iot_temperature_humidity_sensors);
                j.g(string12, "context.getString(R.stri…erature_humidity_sensors)");
                return string12;
            case 13:
                String string13 = context.getString(R.string.iot_thermostats);
                j.g(string13, "context.getString(R.string.iot_thermostats)");
                return string13;
            case 14:
                String string14 = context.getString(R.string.iot_robot_vacuums);
                j.g(string14, "context.getString(R.string.iot_robot_vacuums)");
                return string14;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String c(Context context, SmartScheduleSetting triggerTime) {
        j.h(context, "context");
        j.h(triggerTime, "triggerTime");
        String strA = u0.a(context, triggerTime.getDaysOfWeek());
        j.g(strA, "getScheduleText(context, daysOfWeek)");
        return strA;
    }

    public static final String d(Context context, SmartScheduleSetting triggerTime) {
        String string;
        String strS;
        j.h(context, "context");
        j.h(triggerTime, "triggerTime");
        int mode = triggerTime.getMode();
        if (mode == 1) {
            string = context.getResources().getString(R.string.sunrise);
        } else if (mode != 2) {
            Integer time = triggerTime.getTime();
            j.g(time, "triggerTime.time");
            string = y.a(context, time.intValue());
        } else {
            string = context.getResources().getString(R.string.sunset);
        }
        if (triggerTime.getMode() == 0 || triggerTime.getOffsetMins() == null) {
            strS = "";
        } else {
            Integer offsetMins = triggerTime.getOffsetMins();
            j.g(offsetMins, "triggerTime.offsetMins");
            strS = y.s(context, offsetMins.intValue());
        }
        return string + ' ' + strS;
    }

    public static final void e(Activity activity, int i11) {
        g(activity, i11, null, 2, null);
    }

    public static final void f(Activity activity, int i11, yf0.a<pf0.j> aVar) {
        pf0.j jVar;
        if (activity == null) {
        }
        if (i11 == 400) {
            l.s(activity, R.string.smart_error_include_invalid_parameters, null, 2, null);
            return;
        }
        if (i11 == 403) {
            l.s(activity, R.string.smart_error_include_unauthorized_kasa_devices, null, 2, null);
            return;
        }
        if (i11 == 15005) {
            l.s(activity, R.string.smart_error_include_deleted_devices, null, 2, null);
            return;
        }
        if (i11 == 15007) {
            l.s(activity, R.string.smart_error_conflicts_with_other_tasks, null, 2, null);
            return;
        }
        switch (i11) {
            case 15013:
                l.s(activity, R.string.smart_error_action_limit_reached, null, 2, null);
                break;
            case 15014:
                l.s(activity, R.string.smart_error_trigger_limit_reached, null, 2, null);
                break;
            case 15015:
                l.s(activity, R.string.smart_error_smart_actions_limit_reached, null, 2, null);
                break;
            default:
                if (aVar != null) {
                    aVar.invoke();
                    jVar = pf0.j.f86523a;
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    l.l(activity, null, 1, null);
                }
                break;
        }
    }

    public static /* synthetic */ void g(Activity activity, int i11, yf0.a aVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            aVar = null;
        }
        f(activity, i11, aVar);
    }

    public static final void h(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        TSnackbar.B(fragment, R.string.smart_action_device_offline_and_unable_to_edit, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
    }
}
