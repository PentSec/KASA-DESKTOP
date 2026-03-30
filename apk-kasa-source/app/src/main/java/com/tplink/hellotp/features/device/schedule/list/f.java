package com.tplink.hellotp.features.device.schedule.list;

import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.h;
import re.DeviceScheduleListViewModel;
import u7.p;

/* JADX INFO: compiled from: DeviceScheduleListUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/f;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<DeviceType, Integer> f15730b = i0.g(h.a(DeviceType.SMART_PLUG_MINI, 31), h.a(DeviceType.SMART_SWITCH, 31), h.a(DeviceType.SMART_DIMMER, 31), h.a(DeviceType.SMART_BULB, 31), h.a(DeviceType.SMART_PLUG, 31), h.a(DeviceType.IP_CAMERA, 16));

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.list.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceScheduleListUtils.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0014\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0011`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001b¨\u0006%"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/f$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "f", "d", "g", "c", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedules", "", "Lre/c;", "b", "schedule", "a", "", "currentCount", "e", "h", "Ljava/util/HashMap;", "Lcom/tplink/hellotp/model/DeviceType;", "Lkotlin/collections/HashMap;", "MAX_SCHEDULE_MAP", "Ljava/util/HashMap;", "VIEW_TYPE_REGULAR_CAM", "I", "VIEW_TYPE_REGULAR_DIMMER", "VIEW_TYPE_REGULAR_LIGHT", "VIEW_TYPE_REGULAR_PLUG", "VIEW_TYPE_SUNSET_SUNRISE_CAM", "VIEW_TYPE_SUNSET_SUNRISE_DIMMER", "VIEW_TYPE_SUNSET_SUNRISE_LIGHT", "VIEW_TYPE_SUNSET_SUNRISE_PLUG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.list.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeviceScheduleListUtils.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0283a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f15731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f15732b;

            static {
                int[] iArr = new int[Schedule.TimeOption.values().length];
                try {
                    iArr[Schedule.TimeOption.TIME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Schedule.TimeOption.SUNSET.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Schedule.TimeOption.NONE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f15731a = iArr;
                int[] iArr2 = new int[DeviceType.values().length];
                try {
                    iArr2[DeviceType.SMART_BULB.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[DeviceType.SMART_DIMMER.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[DeviceType.SMART_PLUG.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[DeviceType.SMART_PLUG_MINI.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[DeviceType.SMART_SWITCH.ordinal()] = 5;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[DeviceType.IP_CAMERA.ordinal()] = 6;
                } catch (NoSuchFieldError unused10) {
                }
                f15732b = iArr2;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final boolean c(DeviceContext deviceContext) {
            return C0283a.f15732b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] == 6;
        }

        private final boolean d(DeviceContext deviceContext) {
            return (C0283a.f15732b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] == 2) || j.c(DeviceRegistry.SmartPlug.KP405, deviceContext.getModel());
        }

        private final boolean f(DeviceContext deviceContext) {
            return C0283a.f15732b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] == 1;
        }

        private final boolean g(DeviceContext deviceContext) {
            int i11 = C0283a.f15732b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
            return i11 == 3 || i11 == 4 || i11 == 5;
        }

        public final DeviceScheduleListViewModel a(Schedule schedule, DeviceContext deviceContext) {
            DeviceScheduleListViewModel deviceScheduleListViewModel;
            j.h(schedule, "schedule");
            Schedule.TimeOption timeOption = schedule.getTimeOption();
            int i11 = timeOption == null ? -1 : C0283a.f15731a[timeOption.ordinal()];
            if (i11 != 1) {
                if ((i11 != 2 && i11 != 3) || deviceContext == null) {
                    return null;
                }
                Companion companion = f.INSTANCE;
                if (companion.f(deviceContext)) {
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 11);
                } else if (companion.d(deviceContext)) {
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 41);
                } else if (companion.g(deviceContext)) {
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 21);
                } else {
                    if (!companion.c(deviceContext)) {
                        return null;
                    }
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 31);
                }
            } else {
                if (deviceContext == null) {
                    return null;
                }
                Companion companion2 = f.INSTANCE;
                if (companion2.f(deviceContext)) {
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 10);
                } else if (companion2.d(deviceContext)) {
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 40);
                } else if (companion2.g(deviceContext)) {
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 20);
                } else {
                    if (!companion2.c(deviceContext)) {
                        return null;
                    }
                    deviceScheduleListViewModel = new DeviceScheduleListViewModel(schedule, deviceContext, 30);
                }
            }
            return deviceScheduleListViewModel;
        }

        public final List<DeviceScheduleListViewModel> b(List<? extends Schedule> schedules, DeviceContext deviceContext) {
            j.h(schedules, "schedules");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = schedules.iterator();
            while (it.hasNext()) {
                DeviceScheduleListViewModel deviceScheduleListViewModelA = f.INSTANCE.a((Schedule) it.next(), deviceContext);
                if (deviceScheduleListViewModelA != null) {
                    arrayList.add(deviceScheduleListViewModelA);
                }
            }
            return arrayList;
        }

        public final boolean e(DeviceContext deviceContext, int currentCount) {
            if (!j.c(deviceContext != null ? deviceContext.getModel() : null, DeviceRegistry.Light.KL400L5)) {
                if (!j.c(deviceContext != null ? deviceContext.getModel() : null, DeviceRegistry.Light.KL400L10)) {
                    if (!j.c(deviceContext != null ? deviceContext.getModel() : null, DeviceRegistry.Light.KL400L20)) {
                        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
                        j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
                        Integer num = (Integer) f.f15730b.get(deviceTypeFrom);
                        if (num == null) {
                            num = 31;
                        }
                        return currentCount - num.intValue() >= 0;
                    }
                }
            }
            return currentCount + (-16) >= 0;
        }

        public final int h(DeviceContext deviceContext) {
            if (C0283a.f15732b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] == 6) {
                return p.error_event_exceed_maximum_number_16;
            }
            if (!j.c(DeviceRegistry.Light.KL400L5, deviceContext != null ? deviceContext.getModel() : null)) {
                if (!j.c(DeviceRegistry.Light.KL400L10, deviceContext != null ? deviceContext.getModel() : null)) {
                    if (!j.c(DeviceRegistry.Light.KL400L20, deviceContext != null ? deviceContext.getModel() : null)) {
                        return p.error_event_exceed_maximum_number_6_3_6_7_sdp51c;
                    }
                }
            }
            return p.error_event_exceed_maximum_number_16;
        }

        private Companion() {
        }
    }
}
