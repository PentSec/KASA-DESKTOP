package com.cronutils.model.field.expression;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class And extends FieldExpression {
    private final List<FieldExpression> expressions;

    public And() {
        this.expressions = new ArrayList();
    }

    @Override // com.cronutils.model.field.expression.FieldExpression
    public And and(FieldExpression fieldExpression) {
        this.expressions.add(fieldExpression);
        return this;
    }

    @Override // com.cronutils.model.field.expression.FieldExpression
    public String asString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.expressions.size() - 1; i11++) {
            sb2.append(this.expressions.get(i11).asString());
            sb2.append(SSLClient.COMMA);
        }
        sb2.append(this.expressions.get(r1.size() - 1).asString());
        return sb2.toString();
    }

    public List<FieldExpression> getExpressions() {
        return Collections.unmodifiableList(this.expressions);
    }

    private And(And and) {
        this.expressions = new ArrayList(and.getExpressions());
    }
}
