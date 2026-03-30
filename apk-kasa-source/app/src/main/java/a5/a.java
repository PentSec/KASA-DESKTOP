package a5;

import java.util.List;
import x4.c;
import x4.f;
import z4.b;

/* JADX INFO: compiled from: Append.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements b {
    @Override // z4.b
    public Object a(String str, f fVar, Object obj, c cVar, List<z4.a> list) {
        f5.c cVarH = cVar.configuration().h();
        if (list != null && list.size() > 0) {
            for (z4.a aVar : list) {
                if (cVarH.j(obj)) {
                    cVarH.d(obj, cVarH.k(obj), aVar.a());
                }
            }
        }
        return obj;
    }
}
