package net.minidev.json;

import java.io.IOException;

/* JADX INFO: compiled from: JSONValue.java */
/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f83444a = e.f83433h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vg0.d f83445b = new vg0.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wg0.e f83446c = new wg0.e();

    public static String a(String str) {
        return b(str, f83444a);
    }

    public static String b(String str, e eVar) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        eVar.f(str, sb2);
        return sb2.toString();
    }

    public static void c(String str, Appendable appendable, e eVar) {
        if (str == null) {
            return;
        }
        eVar.f(str, appendable);
    }

    public static void d(Object obj, Appendable appendable, e eVar) throws IOException {
        if (obj == null) {
            appendable.append("null");
            return;
        }
        Class<?> cls = obj.getClass();
        vg0.d dVar = f83445b;
        vg0.e<Object> eVarA = dVar.a(cls);
        if (eVarA == null) {
            if (cls.isArray()) {
                eVarA = vg0.d.f91491l;
            } else {
                eVarA = dVar.b(obj.getClass());
                if (eVarA == null) {
                    eVarA = vg0.d.f91489j;
                }
            }
            dVar.d(eVarA, cls);
        }
        eVarA.a(obj, appendable, eVar);
    }
}
