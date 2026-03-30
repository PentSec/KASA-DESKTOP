package b8;

import fd0.c;
import java.util.Map;

/* JADX INFO: compiled from: OnOffAppWidgetRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends fd0.b<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Integer, String> f1084c;

    public b(c cVar) {
        super(cVar);
        g();
    }

    private void g() {
        if (f1084c == null) {
            f1084c = this.f75995a.b();
        }
    }

    @Override // fd0.b
    protected Map<Integer, String> a() {
        return f1084c;
    }
}
