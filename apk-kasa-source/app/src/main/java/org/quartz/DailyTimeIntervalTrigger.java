package org.quartz;

import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public interface DailyTimeIntervalTrigger extends Trigger {
    public static final int MISFIRE_INSTRUCTION_DO_NOTHING = 2;
    public static final int MISFIRE_INSTRUCTION_FIRE_ONCE_NOW = 1;
    public static final int REPEAT_INDEFINITELY = -1;

    Set<Integer> getDaysOfWeek();

    TimeOfDay getEndTimeOfDay();

    int getRepeatCount();

    int getRepeatInterval();

    DateBuilder$IntervalUnit getRepeatIntervalUnit();

    TimeOfDay getStartTimeOfDay();

    int getTimesTriggered();

    @Override // org.quartz.Trigger
    l<DailyTimeIntervalTrigger> getTriggerBuilder();
}
