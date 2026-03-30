package i1;

import com.cronutils.model.field.constraint.FieldConstraints;
import com.cronutils.model.field.expression.Always;
import com.cronutils.model.field.expression.And;
import com.cronutils.model.field.expression.Between;
import com.cronutils.model.field.expression.Every;
import com.cronutils.model.field.expression.FieldExpression;
import com.cronutils.model.field.expression.On;
import com.cronutils.model.field.expression.QuestionMark;
import com.cronutils.model.field.value.FieldValue;
import com.cronutils.model.field.value.IntegerFieldValue;
import com.cronutils.model.field.value.SpecialChar;
import com.cronutils.model.field.value.SpecialCharFieldValue;
import java.util.Iterator;

/* JADX INFO: compiled from: ValidationFieldExpressionVisitor.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FieldConstraints f77674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d1.b f77675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77676c;

    public b(FieldConstraints fieldConstraints, boolean z11) {
        this.f77674a = fieldConstraints;
        this.f77675b = new d1.b(fieldConstraints);
        this.f77676c = z11;
    }

    private void f(Between between) {
        c(between.getFrom());
        c(between.getTo());
        if (e(between.getFrom()) || e(between.getTo())) {
            throw new IllegalArgumentException("No special characters allowed in range, except for 'L'");
        }
    }

    @Override // i1.a
    public FieldExpression a(FieldExpression fieldExpression) {
        String strD = this.f77675b.d(fieldExpression.asString());
        if ("".equals(strD)) {
            if (fieldExpression instanceof Always) {
                return g((Always) fieldExpression);
            }
            if (fieldExpression instanceof And) {
                return h((And) fieldExpression);
            }
            if (fieldExpression instanceof Between) {
                return i((Between) fieldExpression);
            }
            if (fieldExpression instanceof Every) {
                return j((Every) fieldExpression);
            }
            if (fieldExpression instanceof On) {
                return k((On) fieldExpression);
            }
            if (fieldExpression instanceof QuestionMark) {
                return l((QuestionMark) fieldExpression);
            }
        }
        throw new IllegalArgumentException(String.format("Invalid chars in expression! Expression: %s Invalid chars: %s", fieldExpression.asString(), strD));
    }

    protected boolean b(FieldValue<?> fieldValue) {
        return (fieldValue instanceof IntegerFieldValue) && ((IntegerFieldValue) fieldValue).getValue().intValue() == -1;
    }

    protected void c(FieldValue<?> fieldValue) {
        if (fieldValue instanceof IntegerFieldValue) {
            int iIntValue = ((IntegerFieldValue) fieldValue).getValue().intValue();
            if (!this.f77674a.isInRange(iIntValue)) {
                throw new IllegalArgumentException(String.format("Value %s not in range [%s, %s]", Integer.valueOf(iIntValue), Integer.valueOf(this.f77674a.getStartRange()), Integer.valueOf(this.f77674a.getEndRange())));
            }
        }
    }

    protected void d(FieldValue<?> fieldValue) {
        if (fieldValue instanceof IntegerFieldValue) {
            int iIntValue = ((IntegerFieldValue) fieldValue).getValue().intValue();
            if (!this.f77674a.isPeriodInRange(iIntValue)) {
                throw new IllegalArgumentException(String.format("Period %s not in range (0, %s]", Integer.valueOf(iIntValue), Integer.valueOf(this.f77674a.getEndRange() - this.f77674a.getStartRange())));
            }
        }
    }

    protected boolean e(FieldValue<?> fieldValue) {
        return (fieldValue instanceof SpecialCharFieldValue) && !SpecialChar.L.equals(fieldValue.getValue());
    }

    public And h(And and) {
        Iterator<FieldExpression> it = and.getExpressions().iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return and;
    }

    public Between i(Between between) {
        int iIntValue;
        int iIntValue2;
        f(between);
        if (this.f77676c && (between.getFrom() instanceof IntegerFieldValue) && (between.getTo() instanceof IntegerFieldValue) && (iIntValue = ((IntegerFieldValue) between.getFrom()).getValue().intValue()) > (iIntValue2 = ((IntegerFieldValue) between.getTo()).getValue().intValue())) {
            throw new IllegalArgumentException(String.format("Invalid range! [%s,%s]", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        }
        return between;
    }

    public Every j(Every every) {
        if (every.getExpression() instanceof Between) {
            i((Between) every.getExpression());
        }
        if (every.getExpression() instanceof On) {
            k((On) every.getExpression());
        }
        d(every.getPeriod());
        return every;
    }

    public On k(On on2) {
        if (!b(on2.getTime())) {
            c(on2.getTime());
        }
        if (!b(on2.getNth())) {
            c(on2.getNth());
        }
        return on2;
    }

    public Always g(Always always) {
        return always;
    }

    public QuestionMark l(QuestionMark questionMark) {
        return questionMark;
    }
}
