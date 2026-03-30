package d8;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplinkra.common.utils.Utils;
import fd0.c;
import java.util.Map;

/* JADX INFO: compiled from: SingleSceneWidgetRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends fd0.b<Long> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Integer, Long> f74494c;

    public b(c cVar) {
        super(cVar);
        h();
    }

    private void h() {
        if (f74494c == null) {
            f74494c = this.f75995a.b();
        }
    }

    @Override // fd0.b
    @NonNull
    protected Map<Integer, Long> a() {
        return f74494c;
    }

    @Nullable
    public Long g(int i11) {
        return (Long) Utils.C(Utils.A0(super.b(i11)), Long.class);
    }
}
