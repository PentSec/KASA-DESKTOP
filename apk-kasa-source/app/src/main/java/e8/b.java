package e8;

import androidx.annotation.NonNull;
import fd0.c;
import java.util.Map;

/* JADX INFO: compiled from: FanWidgetRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends fd0.b<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Integer, String> f74987c;

    public b(c cVar) {
        super(cVar);
        g();
    }

    private void g() {
        if (f74987c == null) {
            f74987c = this.f75995a.b();
        }
    }

    @Override // fd0.b
    @NonNull
    protected Map<Integer, String> a() {
        return f74987c;
    }
}
