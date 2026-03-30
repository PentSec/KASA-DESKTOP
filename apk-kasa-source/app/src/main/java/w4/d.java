package w4;

import com.jayway.jsonpath.JsonPathException;
import com.jayway.jsonpath.Option;
import x4.g;

/* JADX INFO: compiled from: JsonPath.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x4.e f91997a;

    private d(String str, e[] eVarArr) {
        g.g(str, "path can not be null", new Object[0]);
        this.f91997a = d5.d.b(str, eVarArr);
    }

    public static d a(String str, e... eVarArr) {
        g.f(str, "json can not be null or empty", new Object[0]);
        return new d(str, eVarArr);
    }

    public static b b(String str) {
        return new x4.d().b(str);
    }

    public <T> T c(Object obj, a aVar) {
        Option option = Option.AS_PATH_LIST;
        boolean zC = aVar.c(option);
        Option option2 = Option.ALWAYS_RETURN_LIST;
        boolean zC2 = aVar.c(option2);
        boolean zC3 = aVar.c(Option.SUPPRESS_EXCEPTIONS);
        try {
            if (!this.f91997a.c()) {
                if (zC) {
                    return (T) this.f91997a.d(obj, obj, aVar).getPath();
                }
                T t11 = (T) this.f91997a.d(obj, obj, aVar).a(false);
                if (!zC2 || !this.f91997a.a()) {
                    return t11;
                }
                T t12 = (T) aVar.h().b();
                aVar.h().d(t12, 0, t11);
                return t12;
            }
            if (!zC && !zC2) {
                return (T) this.f91997a.d(obj, obj, aVar).a(true);
            }
            throw new JsonPathException("Options " + option + " and " + option2 + " are not allowed when using path functions!");
        } catch (RuntimeException e11) {
            if (!zC3) {
                throw e11;
            }
            if (zC) {
                return (T) aVar.h().b();
            }
            if (zC2) {
                return (T) aVar.h().b();
            }
            if (this.f91997a.a()) {
                return null;
            }
            return (T) aVar.h().b();
        }
    }
}
