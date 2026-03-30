package org.quartz;

import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public interface CronTrigger extends Trigger {
    public static final int MISFIRE_INSTRUCTION_DO_NOTHING = 2;
    public static final int MISFIRE_INSTRUCTION_FIRE_ONCE_NOW = 1;
    public static final long serialVersionUID = -8644953146451592766L;

    String getCronExpression();

    String getExpressionSummary();

    TimeZone getTimeZone();

    @Override // org.quartz.Trigger
    l<CronTrigger> getTriggerBuilder();
}
