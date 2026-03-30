package c40;

import android.app.Application;
import androidx.room.Room;
import com.tplink.libtpanalytics.database.AppDatabase;
import com.tplink.libtpanalytics.database.DBException;
import df0.l;
import e40.e;
import i40.i;
import java.util.ArrayList;
import java.util.List;
import ze0.q;

/* JADX INFO: compiled from: TADatabaseImp.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements g40.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e40.c f1637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f1638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e40.a f1639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f1640d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppDatabase f1641e;

    private void n() {
        if (!this.f1640d) {
            throw new DBException("please call init(...) first");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer o(String str, Integer num) throws Exception {
        try {
            this.f1638b.deleteAll();
            try {
                this.f1641e.beginTransaction();
                this.f1641e.getOpenHelper().getWritableDatabase().execSQL("insert into TEMP_EVENT SELECT EVENT_ID, LEN FROM EVENT WHERE ACCOUNT_ID = ? Order by TIME Desc , EVENT_ID Desc", new Object[]{str});
                this.f1641e.setTransactionSuccessful();
                this.f1641e.endTransaction();
                return Integer.valueOf(this.f1638b.count());
            } catch (Throwable th2) {
                this.f1641e.endTransaction();
                throw th2;
            }
        } catch (Exception e11) {
            i.b("----copyEventsToTempTable Failed----");
            j();
            e11.printStackTrace();
            return -1;
        }
    }

    @Override // g40.b
    public List<String> a() {
        n();
        try {
            return this.f1637a.a();
        } catch (Exception e11) {
            i.b("----getDistinctAccount Failed----");
            e11.printStackTrace();
            return new ArrayList();
        }
    }

    @Override // g40.b
    public List<d40.b> b(int i11) {
        n();
        try {
            return this.f1637a.d(this.f1638b.b(i11));
        } catch (Exception e11) {
            i.b("----getLimitEvent Failed----");
            e11.printStackTrace();
            return new ArrayList();
        }
    }

    @Override // g40.b
    public void c(Application application) {
        if (this.f1640d) {
            return;
        }
        this.f1640d = true;
        AppDatabase appDatabase = (AppDatabase) Room.databaseBuilder(application, AppDatabase.class, "events.db").fallbackToDestructiveMigration().addMigrations(a.f1631a, a.f1633c, a.f1632b, a.f1634d).build();
        this.f1641e = appDatabase;
        this.f1637a = appDatabase.b();
        this.f1638b = this.f1641e.c();
        this.f1639c = this.f1641e.a();
    }

    @Override // g40.b
    public void d(d40.a aVar) {
        n();
        try {
            this.f1639c.a(aVar);
        } catch (Exception e11) {
            i.b("----addEncryptVersionOption Failed----");
            e11.printStackTrace();
        }
    }

    @Override // g40.b
    public void e(List<d40.b> list) {
        n();
        try {
            this.f1637a.c(list);
        } catch (Exception e11) {
            i.b("----deleteEventsWithTempTableAndRange Failed----");
            e11.printStackTrace();
            l();
            j();
        }
    }

    @Override // g40.b
    public void f() {
        n();
        try {
            this.f1639c.deleteAll();
        } catch (Exception e11) {
            i.b("----deleteEncryptVersionOptionAll Failed----");
            e11.printStackTrace();
        }
    }

    @Override // g40.b
    public void g(d40.b bVar) {
        n();
        try {
            this.f1637a.b(bVar);
        } catch (Exception e11) {
            i.b("----addEvent Failed----");
            l();
            e11.printStackTrace();
        }
    }

    @Override // g40.b
    public long h() {
        n();
        try {
            return this.f1637a.count();
        } catch (Exception e11) {
            i.b("----getEventsCount Failed----");
            l();
            e11.printStackTrace();
            return 0L;
        }
    }

    @Override // g40.b
    public q<Integer> i(final String str) {
        n();
        return q.h0(1).i0(new l() { // from class: c40.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1635a.o(str, (Integer) obj);
            }
        });
    }

    @Override // g40.b
    public void j() {
        n();
        try {
            this.f1638b.deleteAll();
        } catch (Exception e11) {
            i.b("----deleteTempAll Failed----");
            e11.printStackTrace();
        }
    }

    @Override // g40.b
    public List<d40.a> k() {
        n();
        try {
            return this.f1639c.getAll();
        } catch (Exception e11) {
            i.b("----getEncryptVersionOptionAll Failed----");
            e11.printStackTrace();
            return new ArrayList();
        }
    }

    @Override // g40.b
    public void l() {
        n();
        try {
            this.f1637a.deleteAll();
        } catch (Exception e11) {
            i.b("----deleteEventsAll Failed----");
            e11.printStackTrace();
        }
    }
}
