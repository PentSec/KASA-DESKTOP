package sg0;

import androidx.databinding.library.baseAdapters.BR;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Accessor.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Field f88937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Method f88938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Method f88939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f88940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Class<?> f88941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Type f88942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f88943g;

    public b(Class<?> cls, Field field, j jVar) {
        this.f88943g = field.getName();
        int modifiers = field.getModifiers();
        if ((modifiers & BR.mapNameVisible) > 0) {
            return;
        }
        if ((modifiers & 1) > 0) {
            this.f88937a = field;
        }
        try {
            this.f88938b = cls.getDeclaredMethod(a.e(field.getName()), field.getType());
        } catch (Exception unused) {
        }
        boolean zEquals = field.getType().equals(Boolean.TYPE);
        try {
            this.f88939c = cls.getDeclaredMethod(zEquals ? a.d(field.getName()) : a.c(field.getName()), new Class[0]);
        } catch (Exception unused2) {
        }
        if (this.f88939c == null && zEquals) {
            try {
                this.f88939c = cls.getDeclaredMethod(a.c(field.getName()), new Class[0]);
            } catch (Exception unused3) {
            }
        }
        if (this.f88937a == null && this.f88939c == null && this.f88938b == null) {
            return;
        }
        Method method = this.f88939c;
        if (method != null && !jVar.a(field, method)) {
            this.f88939c = null;
        }
        Method method2 = this.f88938b;
        if (method2 != null && !jVar.a(field, method2)) {
            this.f88938b = null;
        }
        if (this.f88939c == null && this.f88938b == null && this.f88937a == null) {
            return;
        }
        this.f88941e = field.getType();
        this.f88942f = field.getGenericType();
    }

    public int a() {
        return this.f88940d;
    }

    public String b() {
        return this.f88943g;
    }

    public Class<?> c() {
        return this.f88941e;
    }

    public boolean d() {
        return this.f88941e.isEnum();
    }

    public boolean e() {
        return this.f88938b == null;
    }

    public boolean f() {
        return (this.f88937a == null && this.f88939c == null) ? false : true;
    }

    public boolean g() {
        return (this.f88937a == null && this.f88939c == null && this.f88938b == null) ? false : true;
    }

    public boolean h() {
        return (this.f88937a == null && this.f88939c == null) ? false : true;
    }
}
