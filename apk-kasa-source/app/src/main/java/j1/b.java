package j1;

import com.cronutils.model.field.CronField;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.constraint.FieldConstraints;
import com.google.common.base.g;
import java.util.Comparator;

/* JADX INFO: compiled from: CronParserField.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronFieldName f79720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FieldConstraints f79721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f79722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f79723d;

    /* JADX INFO: compiled from: CronParserField.java */
    static class a implements Comparator<b> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.b().getOrder() - bVar2.b().getOrder();
        }
    }

    public b(CronFieldName cronFieldName, FieldConstraints fieldConstraints, boolean z11) {
        this.f79720a = (CronFieldName) k1.a.b(cronFieldName, "CronFieldName must not be null");
        this.f79721b = (FieldConstraints) k1.a.b(fieldConstraints, "FieldConstraints must not be null");
        this.f79722c = new c(fieldConstraints);
        this.f79723d = z11;
    }

    public static Comparator<b> a() {
        return new a();
    }

    public CronFieldName b() {
        return this.f79720a;
    }

    public final boolean c() {
        return this.f79723d;
    }

    public CronField d(String str) {
        return new CronField(this.f79720a, this.f79722c.h(str), this.f79721b);
    }

    public String toString() {
        return g.b(this).d("field", this.f79720a).toString();
    }
}
