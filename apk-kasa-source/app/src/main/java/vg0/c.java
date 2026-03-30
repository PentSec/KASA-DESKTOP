package vg0;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import net.minidev.json.JSONObject;
import net.minidev.json.f;

/* JADX INFO: compiled from: BeansWriterASM.java */
/* JADX INFO: loaded from: classes8.dex */
public class c implements e<Object> {
    @Override // vg0.e
    public <E> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
        try {
            sg0.d dVarC = sg0.d.c(e11.getClass(), f.f83443a);
            appendable.append('{');
            boolean z11 = false;
            for (sg0.b bVar : dVarC.d()) {
                Object objB = dVarC.b(e11, bVar.a());
                if (objB != null || !eVar.g()) {
                    if (z11) {
                        appendable.append(StringUtil.COMMA);
                    } else {
                        z11 = true;
                    }
                    JSONObject.writeJSONKV(bVar.b(), objB, appendable, eVar);
                }
            }
            appendable.append('}');
        } catch (IOException e12) {
            throw e12;
        }
    }
}
