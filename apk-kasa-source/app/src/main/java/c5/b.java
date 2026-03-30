package c5;

import java.util.List;
import x4.c;
import x4.f;

/* JADX INFO: compiled from: Length.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements z4.b {
    @Override // z4.b
    public Object a(String str, f fVar, Object obj, c cVar, List<z4.a> list) {
        if (cVar.configuration().h().j(obj)) {
            return Integer.valueOf(cVar.configuration().h().k(obj));
        }
        if (cVar.configuration().h().g(obj)) {
            return Integer.valueOf(cVar.configuration().h().k(obj));
        }
        return null;
    }
}
