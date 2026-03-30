package z4;

import com.jayway.jsonpath.internal.function.ParamType;
import x4.e;

/* JADX INFO: compiled from: Parameter.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ParamType f93547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f93548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f93549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f93550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f93551e;

    public a() {
        this.f93550d = Boolean.FALSE;
    }

    public Object a() {
        return this.f93549c;
    }

    public String b() {
        return this.f93551e;
    }

    public e c() {
        return this.f93548b;
    }

    public ParamType d() {
        return this.f93547a;
    }

    public boolean e() {
        return this.f93550d.booleanValue();
    }

    public void f(Object obj) {
        this.f93549c = obj;
    }

    public void g(Boolean bool) {
        this.f93550d = bool;
    }

    public a(String str) {
        this.f93550d = Boolean.FALSE;
        this.f93551e = str;
        this.f93547a = ParamType.JSON;
    }

    public a(e eVar) {
        this.f93550d = Boolean.FALSE;
        this.f93548b = eVar;
        this.f93547a = ParamType.PATH;
    }
}
