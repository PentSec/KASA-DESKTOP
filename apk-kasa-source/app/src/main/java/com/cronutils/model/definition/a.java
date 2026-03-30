package com.cronutils.model.definition;

import com.cronutils.model.CronType;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.definition.FieldDefinition;
import h1.b;
import h1.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CronDefinitionBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CronFieldName, FieldDefinition> f3594a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<CronConstraint> f3595b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3597d;

    /* JADX INFO: renamed from: com.cronutils.model.definition.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CronDefinitionBuilder.java */
    static /* synthetic */ class C0065a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3598a;

        static {
            int[] iArr = new int[CronType.values().length];
            f3598a = iArr;
            try {
                iArr[CronType.CRON4J.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3598a[CronType.QUARTZ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3598a[CronType.UNIX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private a() {
    }

    private static CronDefinition a() {
        return b().n().a().m().a().k().g().a().o().a().l().d(0, 6).m(1).a().c().f().d();
    }

    public static a b() {
        return new a();
    }

    public static CronDefinition e(CronType cronType) {
        int i11 = C0065a.f3598a[cronType.ordinal()];
        if (i11 == 1) {
            return a();
        }
        if (i11 == 2) {
            return g();
        }
        if (i11 == 3) {
            return i();
        }
        throw new RuntimeException(String.format("No cron definition found for %s", cronType));
    }

    private static CronDefinition g() {
        return b().p().a().n().a().m().a().k().g().i().h().e().a().o().a().l().d(1, 7).m(2).f().g().e().a().q().k(1970, 2099).b().a().j(CronConstraintsFactory.a()).d();
    }

    private static CronDefinition i() {
        return b().n().a().m().a().k().a().o().a().l().d(0, 7).m(1).l(7, 0).a().c().d();
    }

    public a c() {
        this.f3596c = true;
        return this;
    }

    public CronDefinition d() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f3595b);
        ArrayList arrayList = new ArrayList(this.f3594a.values());
        Collections.sort(arrayList, FieldDefinition.createFieldDefinitionComparator());
        return new CronDefinition(arrayList, hashSet, this.f3596c, this.f3597d);
    }

    public a f() {
        this.f3597d = true;
        return this;
    }

    public void h(FieldDefinition fieldDefinition) {
        boolean z11;
        Iterator<FieldDefinition> it = this.f3594a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            } else if (it.next().isOptional()) {
                z11 = true;
                break;
            }
        }
        if (!fieldDefinition.isOptional() && z11) {
            throw new IllegalArgumentException("Can't register mandatory definition after a optional definition.");
        }
        this.f3594a.put(fieldDefinition.getFieldName(), fieldDefinition);
    }

    public a j(CronConstraint cronConstraint) {
        this.f3595b.add(cronConstraint);
        return this;
    }

    public d k() {
        return new d(this, CronFieldName.DAY_OF_MONTH);
    }

    public h1.a l() {
        return new h1.a(this, CronFieldName.DAY_OF_WEEK);
    }

    public b m() {
        return new b(this, CronFieldName.HOUR);
    }

    public b n() {
        return new b(this, CronFieldName.MINUTE);
    }

    public b o() {
        return new b(this, CronFieldName.MONTH);
    }

    public b p() {
        return new b(this, CronFieldName.SECOND);
    }

    public b q() {
        return new b(this, CronFieldName.YEAR);
    }
}
