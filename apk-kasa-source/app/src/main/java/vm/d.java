package vm;

import android.app.Application;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.db.AndroidDatabaseManager;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: LocationDependencyInjectorInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f91662a;

    public d(Application application) {
        this.f91662a = application;
    }

    @Override // vm.c
    public f a() {
        AndroidDatabaseManager androidDatabaseManagerA = m8.a.a(this.f91662a);
        return new f(androidDatabaseManagerA, zd0.a.s(this.f91662a), new b(androidDatabaseManagerA, (ExecutorService) x7.i.u().g()));
    }

    @Override // vm.c
    public h b() {
        return new h(this.f91662a, a(), new TimeZoneInfo(this.f91662a), an.i.e());
    }
}
