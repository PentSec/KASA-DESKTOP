package com.cronutils.model.field.definition;

import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.constraint.FieldConstraints;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class FieldDefinition implements Serializable {
    private FieldConstraints constraints;
    private CronFieldName fieldName;
    private final boolean optional;

    static class a implements Comparator<FieldDefinition> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(FieldDefinition fieldDefinition, FieldDefinition fieldDefinition2) {
            return fieldDefinition.getFieldName().getOrder() - fieldDefinition2.getFieldName().getOrder();
        }
    }

    public FieldDefinition(CronFieldName cronFieldName, FieldConstraints fieldConstraints) {
        this(cronFieldName, fieldConstraints, false);
    }

    public static Comparator<FieldDefinition> createFieldDefinitionComparator() {
        return new a();
    }

    public FieldConstraints getConstraints() {
        return this.constraints;
    }

    public CronFieldName getFieldName() {
        return this.fieldName;
    }

    public boolean isOptional() {
        return this.optional;
    }

    public FieldDefinition(CronFieldName cronFieldName, FieldConstraints fieldConstraints, boolean z11) {
        this.fieldName = (CronFieldName) k1.a.b(cronFieldName, "CronFieldName must not be null");
        this.constraints = (FieldConstraints) k1.a.b(fieldConstraints, "FieldConstraints must not be null");
        this.optional = z11;
    }
}
