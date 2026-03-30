package c8;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: compiled from: PresetWidgetRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends fd0.b<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Integer, String> f1733c;

    public c(fd0.c cVar) {
        super(cVar);
        g();
    }

    private void g() {
        if (f1733c == null) {
            f1733c = this.f75995a.b();
        }
    }

    @Override // fd0.b
    @NonNull
    protected Map<Integer, String> a() {
        return f1733c;
    }
}
