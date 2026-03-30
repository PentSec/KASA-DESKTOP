package org.quartz;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Date;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public interface Trigger extends Serializable, Cloneable, Comparable<Trigger> {
    public static final int DEFAULT_PRIORITY = 5;
    public static final int MISFIRE_INSTRUCTION_IGNORE_MISFIRE_POLICY = -1;
    public static final int MISFIRE_INSTRUCTION_SMART_POLICY = 0;
    public static final long serialVersionUID = -3904243490805975570L;

    public enum CompletedExecutionInstruction {
        NOOP,
        RE_EXECUTE_JOB,
        SET_TRIGGER_COMPLETE,
        DELETE_TRIGGER,
        SET_ALL_JOB_TRIGGERS_COMPLETE,
        SET_TRIGGER_ERROR,
        SET_ALL_JOB_TRIGGERS_ERROR
    }

    public enum TriggerState {
        NONE,
        NORMAL,
        PAUSED,
        COMPLETE,
        ERROR,
        BLOCKED
    }

    public static class TriggerTimeComparator implements Comparator<Trigger>, Serializable {
        private static final long serialVersionUID = -3904243490805975570L;

        public static int compare(Date date, int i11, TriggerKey triggerKey, Date date2, int i12, TriggerKey triggerKey2) {
            if (date != null || date2 != null) {
                if (date == null) {
                    return 1;
                }
                if (date2 == null || date.before(date2)) {
                    return -1;
                }
                if (date.after(date2)) {
                    return 1;
                }
            }
            int i13 = i12 - i11;
            return i13 != 0 ? i13 : triggerKey.compareTo((Key) triggerKey2);
        }

        @Override // java.util.Comparator
        public int compare(Trigger trigger, Trigger trigger2) {
            return compare(trigger.getNextFireTime(), trigger.getPriority(), trigger.getKey(), trigger2.getNextFireTime(), trigger2.getPriority(), trigger2.getKey());
        }
    }

    int compareTo(Trigger trigger);

    boolean equals(Object obj);

    String getCalendarName();

    String getDescription();

    Date getEndTime();

    Date getFinalFireTime();

    Date getFireTimeAfter(Date date);

    JobDataMap getJobDataMap();

    JobKey getJobKey();

    TriggerKey getKey();

    int getMisfireInstruction();

    Date getNextFireTime();

    Date getPreviousFireTime();

    int getPriority();

    i<? extends Trigger> getScheduleBuilder();

    Date getStartTime();

    l<? extends Trigger> getTriggerBuilder();

    boolean mayFireAgain();
}
