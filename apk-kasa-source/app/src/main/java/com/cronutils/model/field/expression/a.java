package com.cronutils.model.field.expression;

import com.cronutils.model.field.value.IntegerFieldValue;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FieldExpressionFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static Always a() {
        return new Always();
    }

    public static And b(List<FieldExpression> list) {
        And and = new And();
        Iterator<FieldExpression> it = list.iterator();
        while (it.hasNext()) {
            and.and(it.next());
        }
        return and;
    }

    public static On c(int i11) {
        return new On(new IntegerFieldValue(i11));
    }

    public static QuestionMark d() {
        return new QuestionMark();
    }
}
