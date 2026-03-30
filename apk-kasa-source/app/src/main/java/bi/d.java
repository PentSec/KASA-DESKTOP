package bi;

import android.content.res.Resources;
import com.tplink.hellotp.model.WanConnectionType;

/* JADX INFO: compiled from: WanTypeListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements xn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f1286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    WanConnectionType f1287b;

    public static d a(WanConnectionType wanConnectionType, Resources resources) {
        d dVar = new d();
        dVar.d(wanConnectionType);
        if (ei.b.b(wanConnectionType) != 0) {
            dVar.c(resources.getString(ei.b.b(wanConnectionType)));
        }
        return dVar;
    }

    public WanConnectionType b() {
        return this.f1287b;
    }

    public void c(String str) {
        this.f1286a = str;
    }

    public void d(WanConnectionType wanConnectionType) {
        this.f1287b = wanConnectionType;
    }

    @Override // xn.b
    public String getTitle() {
        return this.f1286a;
    }
}
