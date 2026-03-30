package com.cronutils.model.field.expression;

import com.cronutils.model.field.value.IntegerFieldValue;

/* JADX INFO: loaded from: classes.dex */
public class Every extends FieldExpression {
    private FieldExpression expression;
    private IntegerFieldValue period;

    private Every(Every every) {
        this(every.getExpression(), every.getPeriod());
    }

    @Override // com.cronutils.model.field.expression.FieldExpression
    public String asString() {
        String strAsString = this.expression.asString();
        return ("*".equals(strAsString) && this.period.getValue().intValue() == 1) ? strAsString : String.format("%s/%s", strAsString, this.period);
    }

    public FieldExpression getExpression() {
        return this.expression;
    }

    public IntegerFieldValue getPeriod() {
        return this.period;
    }

    public Every(IntegerFieldValue integerFieldValue) {
        this(new Always(), integerFieldValue);
    }

    public Every(FieldExpression fieldExpression, IntegerFieldValue integerFieldValue) {
        this.expression = (FieldExpression) k1.a.b(fieldExpression, "Expression must not be null");
        this.period = integerFieldValue == null ? new IntegerFieldValue(1) : integerFieldValue;
    }
}
