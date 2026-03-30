package vg0;

import java.io.IOException;
import net.minidev.json.g;

/* JADX INFO: compiled from: ArrayWriter.java */
/* JADX INFO: loaded from: classes8.dex */
public class a implements e<Object> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // vg0.e
    public <E> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
        eVar.c(appendable);
        boolean z11 = false;
        for (Object obj : (Object[]) e11) {
            if (z11) {
                eVar.m(appendable);
            } else {
                z11 = true;
            }
            g.d(obj, appendable, eVar);
        }
        eVar.d(appendable);
    }
}
