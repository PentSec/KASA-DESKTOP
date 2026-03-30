package dd;

import android.content.Context;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.AppManager;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.db.android.DatabaseManager;

/* JADX INFO: compiled from: DetailPresenterDependencies.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DatabaseManager f74639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f74640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f74641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AccountManager f74642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SmartDevice f74643e;

    public g(Context context) {
        x7.i iVarU = x7.i.u();
        zd0.c cVarI = zd0.c.i();
        this.f74639a = m8.a.a(context);
        this.f74640b = zd0.a.s(context);
        this.f74641c = iVarU.c();
        this.f74642d = AccountManager.getInstance();
        this.f74643e = cVarI.b();
    }

    public zd0.a a() {
        return this.f74640b;
    }

    public AppManager b() {
        return this.f74641c;
    }

    public DatabaseManager c() {
        return this.f74639a;
    }

    public SmartDevice d() {
        return this.f74643e;
    }
}
