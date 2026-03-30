package com.tplink.hellotp.features.device.schedule.builder.ui;

import android.content.Context;
import android.content.res.Resources;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: compiled from: ScheduleUIHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ScheduleUIHelper.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0018\u0010\u0011\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\u0018\u0010\u0017\u001a\u00020\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0014J\u0018\u0010\u0019\u001a\u00020\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u001a\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u0004J\u001a\u0010 \u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u0004J\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001c0!2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014J\u0012\u0010%\u001a\u00020\u001c2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030#J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010'\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aR\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/a$a;", "", "Ljava/util/Calendar;", "calendar", "", "f", "(Ljava/util/Calendar;)Ljava/lang/Integer;", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "", "Lcom/tplinkra/common/date/DayOfWeek;", "c", "daysOfWeek", "g", "Landroid/content/res/Resources;", "resources", "", "b", "fadeRateInSecond", "a", "Landroid/content/Context;", "context", "Lcom/tplink/smarthome/model/TpTime;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/ScheduleRuleBean;", "d", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "j", LocalDBAbstractLightingEffect.VERSION, "i", "k", "Lkotlin/Pair;", "n", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "h", "l", "m", "FW_VERSION_SCHEDULE_ENHANCED", "I", "FW_VERSION_SCHEDULE_LEGACY", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.ui.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScheduleUIHelper.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0282a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f15553a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f15554b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final /* synthetic */ int[] f15555c;

            static {
                int[] iArr = new int[DayOfWeek.values().length];
                try {
                    iArr[DayOfWeek.SUNDAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DayOfWeek.MONDAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DayOfWeek.TUESDAY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DayOfWeek.WEDNESDAY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DayOfWeek.THURSDAY.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DayOfWeek.FRIDAY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DayOfWeek.SATURDAY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f15553a = iArr;
                int[] iArr2 = new int[DeviceType.values().length];
                try {
                    iArr2[DeviceType.IP_CAMERA.ordinal()] = 1;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[DeviceType.SMART_DIMMER.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[DeviceType.SMART_BULB.ordinal()] = 3;
                } catch (NoSuchFieldError unused10) {
                }
                f15554b = iArr2;
                int[] iArr3 = new int[Schedule.TimeOption.values().length];
                try {
                    iArr3[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr3[Schedule.TimeOption.SUNSET.ordinal()] = 2;
                } catch (NoSuchFieldError unused12) {
                }
                f15555c = iArr3;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final Integer f(Calendar calendar) {
            if (calendar == null) {
                return null;
            }
            return Integer.valueOf((calendar.get(11) * 60) + calendar.get(12));
        }

        public final String a(int fadeRateInSecond, Resources resources) {
            j.h(resources, "resources");
            if (fadeRateInSecond == 0) {
                String string = resources.getString(p.schedule_instant);
                j.g(string, "resources.getString(R.string.schedule_instant)");
                return string;
            }
            if (5 <= fadeRateInSecond && fadeRateInSecond < 31) {
                return fadeRateInSecond + ' ' + resources.getString(p.text_seconds);
            }
            if (fadeRateInSecond == 60) {
                return "1 " + resources.getString(p.text_minute);
            }
            if (300 <= fadeRateInSecond && fadeRateInSecond < 3601) {
                String string2 = resources.getString(p.smart_action_settings_minutes, String.valueOf(fadeRateInSecond / 60));
                j.g(string2, "{\n                    va…s, min)\n                }");
                return string2;
            }
            String string3 = resources.getString(p.schedule_instant);
            j.g(string3, "resources.getString(R.string.schedule_instant)");
            return string3;
        }

        public final String b(Schedule schedule, Resources resources) {
            LightState lightState;
            Integer transitionPeriod;
            j.h(resources, "resources");
            if (schedule != null && (lightState = schedule.getLightState()) != null && (transitionPeriod = lightState.getTransitionPeriod()) != null) {
                return a.INSTANCE.a((int) TimeUnit.MILLISECONDS.toSeconds(transitionPeriod.intValue()), resources);
            }
            String string = resources.getString(p.schedule_instant);
            j.g(string, "resources.getString(R.string.schedule_instant)");
            return string;
        }

        public final List<DayOfWeek> c(Schedule schedule) {
            List<Integer> wday;
            ArrayList arrayList = new ArrayList();
            if (schedule != null) {
                Boolean repeating = schedule.getRepeating();
                j.g(repeating, "schedule.repeating");
                if (repeating.booleanValue() && (wday = schedule.getWday()) != null) {
                    j.g(wday, "wday");
                    int size = wday.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        Integer num = wday.get(i11);
                        if (num != null && num.intValue() == 1) {
                            switch (i11) {
                                case 0:
                                    arrayList.add(DayOfWeek.SUNDAY);
                                    break;
                                case 1:
                                    arrayList.add(DayOfWeek.MONDAY);
                                    break;
                                case 2:
                                    arrayList.add(DayOfWeek.TUESDAY);
                                    break;
                                case 3:
                                    arrayList.add(DayOfWeek.WEDNESDAY);
                                    break;
                                case 4:
                                    arrayList.add(DayOfWeek.THURSDAY);
                                    break;
                                case 5:
                                    arrayList.add(DayOfWeek.FRIDAY);
                                    break;
                                case 6:
                                    arrayList.add(DayOfWeek.SATURDAY);
                                    break;
                            }
                        }
                    }
                }
            } else {
                arrayList.add(DayOfWeek.SUNDAY);
                arrayList.add(DayOfWeek.MONDAY);
                arrayList.add(DayOfWeek.TUESDAY);
                arrayList.add(DayOfWeek.WEDNESDAY);
                arrayList.add(DayOfWeek.THURSDAY);
                arrayList.add(DayOfWeek.FRIDAY);
                arrayList.add(DayOfWeek.SATURDAY);
            }
            return arrayList;
        }

        public final TpTime d(ScheduleRuleBean schedule, Context context) {
            j.h(context, "context");
            if (schedule != null) {
                TpTime tpTimeC = TpTime.c(schedule.getStartTimeMin(), context);
                j.g(tpTimeC, "getTimeFromMin(it.startTimeMin.toLong(), context)");
                return tpTimeC;
            }
            TimeZoneInfo timeZoneInfo = new TimeZoneInfo(context);
            TpTime tpTimeC2 = TpTime.c((timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin() + 2, context);
            j.g(tpTimeC2, "getTimeFromMin((mins + 2).toLong(), context)");
            return tpTimeC2;
        }

        public final TpTime e(Schedule schedule, Context context) {
            j.h(context, "context");
            if (schedule != null) {
                TpTime tpTimeC = TpTime.c(schedule.getMin().intValue(), context);
                j.g(tpTimeC, "getTimeFromMin(it.min.toLong(), context)");
                return tpTimeC;
            }
            TimeZoneInfo timeZoneInfo = new TimeZoneInfo(context);
            TpTime tpTimeC2 = TpTime.c((timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin() + 2, context);
            j.g(tpTimeC2, "getTimeFromMin((mins + 2).toLong(), context)");
            return tpTimeC2;
        }

        public final List<Integer> g(List<? extends DayOfWeek> daysOfWeek) {
            List<Integer> listN = r.n(0, 0, 0, 0, 0, 0, 0);
            if (daysOfWeek != null) {
                int size = daysOfWeek.size();
                for (int i11 = 0; i11 < size; i11++) {
                    switch (C0282a.f15553a[daysOfWeek.get(i11).ordinal()]) {
                        case 1:
                            listN.set(0, 1);
                            break;
                        case 2:
                            listN.set(1, 1);
                            break;
                        case 3:
                            listN.set(2, 1);
                            break;
                        case 4:
                            listN.set(3, 1);
                            break;
                        case 5:
                            listN.set(4, 1);
                            break;
                        case 6:
                            listN.set(5, 1);
                            break;
                        case 7:
                            listN.set(6, 1);
                            break;
                    }
                }
            }
            return listN;
        }

        public final boolean h(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            return (iotResponse.getException() instanceof UnknownHostException) || (iotResponse.getException() instanceof SocketTimeoutException) || (iotResponse.getException() instanceof IOException);
        }

        public final boolean i(DeviceContext deviceContext, int version) {
            DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
            j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
            if (version == 2) {
                return DeviceType.SMART_BULB == deviceTypeFrom || DeviceType.SMART_PLUG == deviceTypeFrom || DeviceType.SMART_PLUG_MINI == deviceTypeFrom || DeviceType.SMART_SWITCH == deviceTypeFrom || DeviceType.SMART_DIMMER == deviceTypeFrom;
            }
            return false;
        }

        public final boolean j(DeviceContext deviceContext) {
            return C0282a.f15554b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] != 1;
        }

        public final boolean k(DeviceContext deviceContext, int version) {
            if (deviceContext == null) {
                return false;
            }
            DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
            j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
            if (version == 2) {
                return DeviceType.SMART_BULB == deviceTypeFrom || DeviceType.SMART_DIMMER == deviceTypeFrom || j.c(deviceContext.getModel(), DeviceRegistry.SmartPlug.KP405);
            }
            return false;
        }

        public final int l(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            int i11 = C0282a.f15554b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
            if (i11 != 1) {
                return (i11 == 2 || i11 != 3 || j.c(DeviceRegistry.Light.KL430, deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL400L5, deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL400L10, deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL420L5, deviceContext.getModel())) ? -12 : -12000;
            }
            return -41115;
        }

        public final int m(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            int i11 = C0282a.f15554b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
            if (i11 != 1) {
                return (i11 == 2 || i11 != 3 || j.c(DeviceRegistry.Light.KL430, deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL400L5, deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL400L10, deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL420L5, deviceContext.getModel())) ? -10 : -11000;
            }
            return -41114;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final kotlin.Pair<com.tplinkra.iot.devices.common.Schedule, java.lang.Boolean> n(com.tplinkra.iot.devices.common.Schedule r18, android.content.Context r19) {
            /*
                Method dump skipped, instruction units count: 294
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.schedule.builder.ui.a.Companion.n(com.tplinkra.iot.devices.common.Schedule, android.content.Context):kotlin.Pair");
        }

        private Companion() {
        }
    }
}
