package com.cronutils.model.field.expression;

import com.google.common.base.g;

/* JADX INFO: loaded from: classes.dex */
public class Always extends FieldExpression {
    static final Always INSTANCE = new Always();

    @Deprecated
    public Always() {
    }

    @Override // com.cronutils.model.field.expression.FieldExpression
    public String asString() {
        return "*";
    }

    public String toString() {
        return g.b(this).toString();
    }
}
