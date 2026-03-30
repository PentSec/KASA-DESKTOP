package n8;

import android.content.Context;
import android.util.Log;
import com.tplinkra.db.android.dao.AccountDAO;
import com.tplinkra.db.android.model.Account;
import java.util.Iterator;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: SecurityMigrationV1.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f83217a = "c";

    @Override // n8.a
    public boolean a(Context context) {
        zd0.a aVarS = zd0.a.s(context);
        i.u();
        try {
            if (aVarS.c0()) {
                Log.d(f83217a, "migrating to security v1");
                AccountDAO accountDAO = m8.a.a(i.e()).getAccountDAO();
                List<Account> allEncryptedAccounts = accountDAO.getAllEncryptedAccounts();
                if (allEncryptedAccounts != null) {
                    Iterator<Account> it = allEncryptedAccounts.iterator();
                    while (it.hasNext()) {
                        accountDAO.update(it.next());
                    }
                }
            }
            aVarS.I0(1);
            return true;
        } catch (Exception e11) {
            Log.e(f83217a, "Unable to migrate to Security V1", e11);
            return false;
        }
    }
}
