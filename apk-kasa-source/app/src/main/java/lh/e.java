package lh;

import com.tplink.hellotp.dependencyinjection.n1;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.devicegroups.DeviceGroups;

/* JADX INFO: compiled from: GroupRepositoryProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements n1<d> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f81864f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f81865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f81866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DatabaseManager f81867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceGroups f81868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppManager f81869e;

    public e(zd0.a aVar, DatabaseManager databaseManager, DeviceGroups deviceGroups, AppManager appManager) {
        this.f81866b = aVar;
        this.f81867c = databaseManager;
        this.f81868d = deviceGroups;
        this.f81869e = appManager;
    }

    @Override // com.tplink.hellotp.dependencyinjection.n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a() {
        if (this.f81865a == null) {
            synchronized (f81864f) {
                this.f81865a = new d(this.f81867c, this.f81866b, this.f81868d, this.f81869e);
            }
        }
        return this.f81865a;
    }
}
