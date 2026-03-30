package com.cronutils.model.field.expression;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class FieldExpression implements Serializable {
    public static FieldExpression always() {
        return Always.INSTANCE;
    }

    public static FieldExpression questionMark() {
        return QuestionMark.INSTANCE;
    }

    public final FieldExpression accept(i1.a aVar) {
        k1.a.b(aVar, "FieldExpressionVisitor must not be null");
        return aVar.a(this);
    }

    public And and(FieldExpression fieldExpression) {
        return new And().and(this).and(fieldExpression);
    }

    public abstract String asString();
}
