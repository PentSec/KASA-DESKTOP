package com.cronutils.model.definition;

import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.definition.FieldDefinition;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CronDefinition implements Serializable {
    private Set<CronConstraint> cronConstraints;
    private Map<CronFieldName, FieldDefinition> fieldDefinitions;
    private boolean matchDayOfWeekAndDayOfMonth;
    private boolean strictRanges;

    public CronDefinition(List<FieldDefinition> list, Set<CronConstraint> set, boolean z11, boolean z12) {
        k1.a.b(list, "Field definitions must not be null");
        k1.a.b(set, "Cron validations must not be null");
        k1.a.c(list, "Field definitions must not be empty");
        k1.a.a(!list.get(0).isOptional(), "The first field must not be optional");
        this.fieldDefinitions = new HashMap();
        for (FieldDefinition fieldDefinition : list) {
            this.fieldDefinitions.put(fieldDefinition.getFieldName(), fieldDefinition);
        }
        this.cronConstraints = Collections.unmodifiableSet(set);
        this.strictRanges = z11;
        this.matchDayOfWeekAndDayOfMonth = z12;
    }

    public boolean containsFieldDefinition(CronFieldName cronFieldName) {
        return this.fieldDefinitions.containsKey(cronFieldName);
    }

    public Set<CronConstraint> getCronConstraints() {
        return this.cronConstraints;
    }

    public FieldDefinition getFieldDefinition(CronFieldName cronFieldName) {
        return this.fieldDefinitions.get(cronFieldName);
    }

    public Set<FieldDefinition> getFieldDefinitions() {
        return new HashSet(this.fieldDefinitions.values());
    }

    public boolean isMatchDayOfWeekAndDayOfMonth() {
        return this.matchDayOfWeekAndDayOfMonth;
    }

    public boolean isStrictRanges() {
        return this.strictRanges;
    }

    public Map<CronFieldName, FieldDefinition> retrieveFieldDefinitionsAsMap() {
        return Collections.unmodifiableMap(this.fieldDefinitions);
    }
}
