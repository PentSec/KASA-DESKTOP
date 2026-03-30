package com.tplink.hellotp.features.smartactions;

import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.smartactions.model.conditions.TimeCondition;
import com.tplinkra.smartactions.model.conditions.TimeConditionRangeDescriptorType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import lm.a;

/* JADX INFO: compiled from: SmartActionTimeRangeValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/SmartActionTimeRangeValidator;", "", "a", "SmartActionsTimeRangeError", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartActionTimeRangeValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SmartActionTimeRangeValidator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/SmartActionTimeRangeValidator$SmartActionsTimeRangeError;", "", "(Ljava/lang/String;I)V", "START_TIME_CONFLICTS_SUNRISE", "START_TIME_CONFLICTS_SUNSET", "END_TIME_CONFLICTS_SUNSET", "END_TIME_CONFLICTS_SUNRISE", "START_END_TIME_SAME", "VALID", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SmartActionsTimeRangeError {
        START_TIME_CONFLICTS_SUNRISE,
        START_TIME_CONFLICTS_SUNSET,
        END_TIME_CONFLICTS_SUNSET,
        END_TIME_CONFLICTS_SUNRISE,
        START_END_TIME_SAME,
        VALID
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.smartactions.SmartActionTimeRangeValidator$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartActionTimeRangeValidator.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\fJ=\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0007J;\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0011J/\u0010\u0016\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/SmartActionTimeRangeValidator$a;", "", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedules", "", "a", "([Lcom/tplinkra/iot/devices/common/Schedule;)Z", "", "time", "sunriseRange", "b", "(I[Ljava/lang/Integer;)Z", "sunsetRange", "c", "Lcom/tplink/hellotp/features/smartactions/SmartActionTimeRangeValidator$SmartActionsTimeRangeError;", "d", "([Lcom/tplinkra/iot/devices/common/Schedule;[Ljava/lang/Integer;[Ljava/lang/Integer;)Lcom/tplink/hellotp/features/smartactions/SmartActionTimeRangeValidator$SmartActionsTimeRangeError;", "f", "g", "todaySunriseTime", "todaySunsetTime", "e", "([Lcom/tplinkra/iot/devices/common/Schedule;Ljava/lang/Integer;Ljava/lang/Integer;)Z", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.smartactions.SmartActionTimeRangeValidator$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmartActionTimeRangeValidator.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0348a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21121a;

            static {
                int[] iArr = new int[Schedule.TimeOption.values().length];
                try {
                    iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Schedule.TimeOption.SUNSET.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f21121a = iArr;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final boolean a(Schedule[] schedules) {
            Schedule schedule = schedules[0];
            Schedule schedule2 = schedules[1];
            Schedule.TimeOption timeOption = schedule.getTimeOption();
            Schedule.TimeOption timeOption2 = Schedule.TimeOption.SUNRISE;
            if (timeOption != timeOption2 || schedule2.getTimeOption() != timeOption2) {
                Schedule.TimeOption timeOption3 = schedule.getTimeOption();
                Schedule.TimeOption timeOption4 = Schedule.TimeOption.SUNSET;
                if (timeOption3 != timeOption4 || schedule2.getTimeOption() != timeOption4) {
                    Schedule.TimeOption timeOption5 = schedule.getTimeOption();
                    Schedule.TimeOption timeOption6 = Schedule.TimeOption.TIME;
                    if (timeOption5 != timeOption6 || schedule2.getTimeOption() != timeOption6 || !j.c(schedule.getMin(), schedule2.getMin())) {
                        return false;
                    }
                }
            }
            return true;
        }

        private final boolean b(int time, Integer[] sunriseRange) {
            if (sunriseRange != null) {
                return time < sunriseRange[1].intValue() && time > sunriseRange[0].intValue();
            }
            return false;
        }

        private final boolean c(int time, Integer[] sunsetRange) {
            if (sunsetRange != null) {
                return time < sunsetRange[0].intValue() && time > sunsetRange[1].intValue();
            }
            return false;
        }

        private final SmartActionsTimeRangeError d(Schedule[] schedules, Integer[] sunriseRange, Integer[] sunsetRange) {
            TimeCondition timeConditionH = a.h(schedules[0], schedules[1]);
            if (timeConditionH.getTimeConditionRangeDescriptor().getStart() == TimeConditionRangeDescriptorType.Start) {
                if (timeConditionH.getTimeConditionRangeDescriptor().getEnd() == TimeConditionRangeDescriptorType.Sunrise) {
                    Integer start = timeConditionH.getStart();
                    j.g(start, "timeCondition.start");
                    if (b(start.intValue(), sunriseRange)) {
                        return SmartActionsTimeRangeError.START_TIME_CONFLICTS_SUNRISE;
                    }
                } else {
                    Integer start2 = timeConditionH.getStart();
                    j.g(start2, "timeCondition.start");
                    if (c(start2.intValue(), sunsetRange)) {
                        return SmartActionsTimeRangeError.START_TIME_CONFLICTS_SUNSET;
                    }
                }
            }
            if (timeConditionH.getTimeConditionRangeDescriptor().getEnd() == TimeConditionRangeDescriptorType.End) {
                if (timeConditionH.getTimeConditionRangeDescriptor().getStart() == TimeConditionRangeDescriptorType.Sunrise) {
                    Integer end = timeConditionH.getEnd();
                    j.g(end, "timeCondition.end");
                    if (b(end.intValue(), sunriseRange)) {
                        return SmartActionsTimeRangeError.END_TIME_CONFLICTS_SUNRISE;
                    }
                } else {
                    Integer end2 = timeConditionH.getEnd();
                    j.g(end2, "timeCondition.end");
                    if (c(end2.intValue(), sunsetRange)) {
                        return SmartActionsTimeRangeError.END_TIME_CONFLICTS_SUNSET;
                    }
                }
            }
            return SmartActionsTimeRangeError.VALID;
        }

        private final boolean f(Schedule[] schedules) {
            Schedule schedule = schedules[0];
            Schedule schedule2 = schedules[1];
            Schedule.TimeOption timeOption = schedule.getTimeOption();
            Schedule.TimeOption timeOption2 = Schedule.TimeOption.SUNRISE;
            if (timeOption != timeOption2 || schedule2.getTimeOption() != Schedule.TimeOption.TIME) {
                Schedule.TimeOption timeOption3 = schedule.getTimeOption();
                Schedule.TimeOption timeOption4 = Schedule.TimeOption.SUNSET;
                if (timeOption3 != timeOption4 || schedule2.getTimeOption() != Schedule.TimeOption.TIME) {
                    Schedule.TimeOption timeOption5 = schedule.getTimeOption();
                    Schedule.TimeOption timeOption6 = Schedule.TimeOption.TIME;
                    if ((timeOption5 != timeOption6 || schedule2.getTimeOption() != timeOption4) && (schedule.getTimeOption() != timeOption6 || schedule2.getTimeOption() != timeOption2)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final boolean e(Schedule[] schedules, Integer todaySunriseTime, Integer todaySunsetTime) {
            j.h(schedules, "schedules");
            Schedule schedule = schedules[0];
            Schedule schedule2 = schedules[1];
            Schedule.TimeOption timeOption = schedule.getTimeOption();
            int i11 = timeOption == null ? -1 : C0348a.f21121a[timeOption.ordinal()];
            Integer min = i11 != 1 ? i11 != 2 ? schedule.getMin() : todaySunsetTime : todaySunriseTime;
            Schedule.TimeOption timeOption2 = schedule2.getTimeOption();
            int i12 = timeOption2 != null ? C0348a.f21121a[timeOption2.ordinal()] : -1;
            if (i12 != 1) {
                todaySunriseTime = i12 != 2 ? schedule2.getMin() : todaySunsetTime;
            }
            return (min == null || todaySunriseTime == null || min.intValue() <= todaySunriseTime.intValue()) ? false : true;
        }

        public final SmartActionsTimeRangeError g(Schedule[] schedules, Integer[] sunriseRange, Integer[] sunsetRange) {
            j.h(schedules, "schedules");
            return a(schedules) ? SmartActionsTimeRangeError.START_END_TIME_SAME : f(schedules) ? d(schedules, sunriseRange, sunsetRange) : SmartActionsTimeRangeError.VALID;
        }

        private Companion() {
        }
    }
}
