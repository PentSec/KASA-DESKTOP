package org.quartz.spi;

import java.util.Date;
import org.quartz.JobDataMap;
import org.quartz.JobKey;
import org.quartz.Trigger;
import org.quartz.TriggerKey;

/* JADX INFO: loaded from: classes8.dex */
public interface MutableTrigger extends Trigger {
    Object clone();

    void setCalendarName(String str);

    void setDescription(String str);

    void setEndTime(Date date);

    void setJobDataMap(JobDataMap jobDataMap);

    void setJobKey(JobKey jobKey);

    void setKey(TriggerKey triggerKey);

    void setMisfireInstruction(int i11);

    void setPriority(int i11);

    void setStartTime(Date date);
}
