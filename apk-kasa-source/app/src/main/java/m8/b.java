package m8;

import android.os.AsyncTask;
import com.tplinkra.android.db.AndroidDatabaseManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.network.response.ResponseHandler;
import java.util.List;
import n8.f;
import x7.i;

/* JADX INFO: compiled from: DatabaseHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f82556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f82557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AndroidDatabaseManager f82558c;

    /* JADX INFO: compiled from: DatabaseHelper.java */
    class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            b.this.f82557b.i().a().k();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            super.onPostExecute(r12);
        }
    }

    public b(i iVar, AndroidDatabaseManager androidDatabaseManager, ResponseHandler responseHandler) {
        this.f82557b = iVar;
        this.f82558c = androidDatabaseManager;
        c(responseHandler);
    }

    private void c(ResponseHandler responseHandler) {
        zd0.a aVarS = zd0.a.s(i.e());
        new f(i.e()).d();
        this.f82558c.initializeUserContext(td0.c.o(aVarS), responseHandler);
    }

    public c b() {
        if (this.f82556a == null) {
            this.f82556a = new c(this.f82557b, this.f82558c);
        }
        return this.f82556a;
    }

    public void d() {
        new a().execute(null);
    }

    public void e(List<DeviceContext> list) {
        b().h(list);
    }
}
