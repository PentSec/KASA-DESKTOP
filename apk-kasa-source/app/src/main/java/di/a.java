package di;

import android.content.res.Resources;
import com.tplink.hellotp.model.WanConnectionType;
import xn.b;

/* JADX INFO: compiled from: IPTypeListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f74728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    WanConnectionType f74729b;

    public static a a(WanConnectionType wanConnectionType, Resources resources) {
        a aVar = new a();
        aVar.d(wanConnectionType);
        if (ei.b.a(wanConnectionType) != 0) {
            aVar.c(resources.getString(ei.b.a(wanConnectionType)));
        }
        return aVar;
    }

    public WanConnectionType b() {
        return this.f74729b;
    }

    public void c(String str) {
        this.f74728a = str;
    }

    public void d(WanConnectionType wanConnectionType) {
        this.f74729b = wanConnectionType;
    }

    @Override // xn.b
    public String getTitle() {
        return this.f74728a;
    }
}
