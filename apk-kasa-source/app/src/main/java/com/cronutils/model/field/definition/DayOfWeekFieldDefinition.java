package com.cronutils.model.field.definition;

import com.cronutils.mapper.WeekDay;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.constraint.FieldConstraints;

/* JADX INFO: loaded from: classes.dex */
public class DayOfWeekFieldDefinition extends FieldDefinition {
    private WeekDay mondayDoWValue;

    public DayOfWeekFieldDefinition(CronFieldName cronFieldName, FieldConstraints fieldConstraints, boolean z11, WeekDay weekDay) {
        super(cronFieldName, fieldConstraints, z11);
        this.mondayDoWValue = weekDay;
    }

    public WeekDay getMondayDoWValue() {
        return this.mondayDoWValue;
    }
}
