package com.cronutils.model.field.expression;

import com.cronutils.model.field.value.FieldValue;

/* JADX INFO: loaded from: classes.dex */
public class Between extends FieldExpression {
    private FieldValue<?> from;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private FieldValue<?> f3599to;

    public Between(Between between) {
        this(between.getFrom(), between.getTo());
    }

    @Override // com.cronutils.model.field.expression.FieldExpression
    public String asString() {
        return String.format("%s-%s", this.from, this.f3599to);
    }

    public FieldValue<?> getFrom() {
        return this.from;
    }

    public FieldValue<?> getTo() {
        return this.f3599to;
    }

    public Between(FieldValue<?> fieldValue, FieldValue<?> fieldValue2) {
        this.from = fieldValue;
        this.f3599to = fieldValue2;
    }
}
