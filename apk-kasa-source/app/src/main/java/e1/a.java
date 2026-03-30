package e1;

import com.cronutils.model.Cron;
import com.cronutils.model.definition.CronDefinition;
import com.cronutils.model.field.CronField;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.constraint.FieldConstraints;
import com.cronutils.model.field.expression.FieldExpression;
import i1.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CronBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CronFieldName, CronField> f74897a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CronDefinition f74898b;

    private a(CronDefinition cronDefinition) {
        this.f74898b = cronDefinition;
    }

    public static a b(CronDefinition cronDefinition) {
        return new a(cronDefinition);
    }

    a a(CronFieldName cronFieldName, FieldExpression fieldExpression) {
        k1.a.d(this.f74898b != null, "CronBuilder not initialized.", new Object[0]);
        FieldConstraints constraints = this.f74898b.getFieldDefinition(cronFieldName).getConstraints();
        fieldExpression.accept(new b(constraints, this.f74898b.isStrictRanges()));
        this.f74897a.put(cronFieldName, new CronField(cronFieldName, fieldExpression, constraints));
        return this;
    }

    public Cron c() {
        return new Cron(this.f74898b, new ArrayList(this.f74897a.values())).validate();
    }

    public a d(FieldExpression fieldExpression) {
        return a(CronFieldName.DAY_OF_MONTH, fieldExpression);
    }

    public a e(FieldExpression fieldExpression) {
        return a(CronFieldName.DAY_OF_WEEK, fieldExpression);
    }

    public a f(FieldExpression fieldExpression) {
        return a(CronFieldName.HOUR, fieldExpression);
    }

    public a g(FieldExpression fieldExpression) {
        return a(CronFieldName.MINUTE, fieldExpression);
    }

    public a h(FieldExpression fieldExpression) {
        return a(CronFieldName.MONTH, fieldExpression);
    }

    public a i(FieldExpression fieldExpression) {
        return a(CronFieldName.SECOND, fieldExpression);
    }

    public a j(FieldExpression fieldExpression) {
        return a(CronFieldName.YEAR, fieldExpression);
    }
}
