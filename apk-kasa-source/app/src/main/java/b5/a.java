package b5;

import com.jayway.jsonpath.JsonPathException;
import java.util.List;

/* JADX INFO: compiled from: AbstractAggregation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements z4.b {
    @Override // z4.b
    public Object a(String str, x4.f fVar, Object obj, x4.c cVar, List<z4.a> list) {
        int i11 = 0;
        if (cVar.configuration().h().j(obj)) {
            for (Object obj2 : cVar.configuration().h().f(obj)) {
                if (obj2 instanceof Number) {
                    i11++;
                    c((Number) obj2);
                }
            }
        }
        if (list != null) {
            for (z4.a aVar : list) {
                if (aVar.a() instanceof Number) {
                    i11++;
                    c((Number) aVar.a());
                }
            }
        }
        if (i11 != 0) {
            return b();
        }
        throw new JsonPathException("Aggregation function attempted to calculate value using empty array");
    }

    protected abstract Number b();

    protected abstract void c(Number number);
}
