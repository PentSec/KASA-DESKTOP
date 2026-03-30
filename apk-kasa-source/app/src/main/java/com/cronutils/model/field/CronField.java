package com.cronutils.model.field;

import com.cronutils.model.field.constraint.FieldConstraints;
import com.cronutils.model.field.expression.FieldExpression;
import com.google.common.base.g;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class CronField implements Serializable {
    private FieldConstraints constraints;
    private FieldExpression expression;
    private CronFieldName field;

    static class a implements Comparator<CronField> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CronField cronField, CronField cronField2) {
            return cronField.getField().getOrder() - cronField2.getField().getOrder();
        }
    }

    public CronField(CronFieldName cronFieldName, FieldExpression fieldExpression, FieldConstraints fieldConstraints) {
        this.field = cronFieldName;
        this.expression = (FieldExpression) k1.a.b(fieldExpression, "FieldExpression must not be null");
        this.constraints = (FieldConstraints) k1.a.b(fieldConstraints, "FieldConstraints must not be null");
    }

    public static Comparator<CronField> createFieldComparator() {
        return new a();
    }

    public FieldConstraints getConstraints() {
        return this.constraints;
    }

    public FieldExpression getExpression() {
        return this.expression;
    }

    public CronFieldName getField() {
        return this.field;
    }

    public String toString() {
        return g.b(this).d("field", this.field).toString();
    }
}
