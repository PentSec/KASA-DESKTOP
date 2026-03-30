package h1;

import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.definition.FieldDefinition;

/* JADX INFO: compiled from: FieldDefinitionBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.cronutils.model.definition.a f76815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final CronFieldName f76816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g1.a f76817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f76818d;

    public b(com.cronutils.model.definition.a aVar, CronFieldName cronFieldName) {
        this.f76815a = (com.cronutils.model.definition.a) k1.a.b(aVar, "ParserBuilder must not be null");
        this.f76816b = (CronFieldName) k1.a.b(cronFieldName, "CronFieldName must not be null");
        this.f76817c = g1.a.i().h(cronFieldName);
    }

    public com.cronutils.model.definition.a a() {
        this.f76815a.h(new FieldDefinition(this.f76816b, this.f76817c.f(), this.f76818d));
        return this.f76815a;
    }

    public b b() {
        this.f76818d = true;
        return this;
    }

    public b c(int i11, int i12) {
        this.f76817c.k(i11, i12);
        return this;
    }

    public b d(int i11, int i12) {
        this.f76817c.m(i11, i12);
        return this;
    }
}
