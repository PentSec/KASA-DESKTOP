package c5;

import java.util.List;
import x4.c;
import x4.f;

/* JADX INFO: compiled from: Concatenate.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements z4.b {
    @Override // z4.b
    public Object a(String str, f fVar, Object obj, c cVar, List<z4.a> list) {
        StringBuffer stringBuffer = new StringBuffer();
        if (cVar.configuration().h().j(obj)) {
            for (Object obj2 : cVar.configuration().h().f(obj)) {
                if (obj2 instanceof String) {
                    stringBuffer.append(obj2.toString());
                }
            }
        }
        if (list != null) {
            for (z4.a aVar : list) {
                if (aVar.a() != null) {
                    stringBuffer.append(aVar.a().toString());
                }
            }
        }
        return stringBuffer.toString();
    }
}
