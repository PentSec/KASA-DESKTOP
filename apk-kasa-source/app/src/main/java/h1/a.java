package h1;

import com.cronutils.mapper.WeekDay;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.definition.DayOfWeekFieldDefinition;

/* JADX INFO: compiled from: FieldDayOfWeekDefinitionBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f76814e;

    public a(com.cronutils.model.definition.a aVar, CronFieldName cronFieldName) {
        super(aVar, cronFieldName);
        this.f76814e = 1;
        k1.a.a(CronFieldName.DAY_OF_WEEK.equals(cronFieldName), "CronFieldName must be DAY_OF_WEEK");
    }

    @Override // h1.b
    public com.cronutils.model.definition.a a() {
        this.f76815a.h(new DayOfWeekFieldDefinition(this.f76816b, this.f76817c.f(), this.f76818d, new WeekDay(this.f76814e, this.f76817c.f().isInRange(0))));
        return this.f76815a;
    }

    public a l(int i11, int i12) {
        super.j(i11, i12);
        return this;
    }

    public a m(int i11) {
        this.f76817c.l(i11 - this.f76814e);
        this.f76814e = i11;
        return this;
    }

    @Override // h1.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a k(int i11, int i12) {
        super.k(i11, i12);
        return this;
    }
}
