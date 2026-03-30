package ga;

import androidx.annotation.Nullable;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: AppForceUpdateDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f76489a;

    public a(c cVar) {
        this.f76489a = cVar;
    }

    public boolean a(b bVar) {
        return bVar == null || Utils.J(bVar.c(), 0) < Utils.J(bVar.b(), 0);
    }

    @Nullable
    public b b() {
        return this.f76489a.a(zd0.c.i().f());
    }

    public void c() {
        b bVarB = b();
        if (bVarB == null) {
            return;
        }
        bVarB.d(Integer.valueOf(Utils.J(bVarB.c(), 0) + 1));
        this.f76489a.b(bVarB);
    }
}
