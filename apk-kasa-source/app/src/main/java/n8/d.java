package n8;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.db.android.dao.AccountDAO;
import com.tplinkra.db.android.dao.DeviceDAO;
import com.tplinkra.db.android.model.Account;
import com.tplinkra.db.android.model.Device;
import java.util.Iterator;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: SecurityMigrationV2.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f83218a = "d";

    private String b(Crypto crypto, String str) {
        try {
            return crypto.a(str);
        } catch (Exception e11) {
            Log.e(f83218a, "Unable to decrypt AES string", e11);
            return "";
        }
    }

    private String c(se.a aVar, i iVar, String str) {
        try {
            return aVar.b(str, i.e());
        } catch (Exception e11) {
            Log.e(f83218a, "Unable to decrypt RSA string", e11);
            return "";
        }
    }

    private boolean d(i iVar, se.a aVar, Crypto crypto) {
        try {
            AccountDAO accountDAO = m8.a.a(i.e()).getAccountDAO();
            List<Account> allEncryptedAccounts = accountDAO.getAllEncryptedAccounts();
            if (allEncryptedAccounts != null) {
                for (Account account : allEncryptedAccounts) {
                    if (!h(iVar, aVar, crypto, account) || !g(iVar, aVar, crypto, account)) {
                        return false;
                    }
                    f(crypto, account);
                    accountDAO.update(account);
                }
            }
            Log.d(f83218a, "Migrate AccountDAO succeed");
            return true;
        } catch (Exception e11) {
            Log.e(f83218a, "Unable to migrate to Security V2", e11);
            return false;
        }
    }

    private boolean e(Context context) {
        i.u();
        DeviceDAO deviceDAO = m8.a.a(i.e()).getDeviceDAO();
        try {
            List<Device> allEncryptedDevices = deviceDAO.getAllEncryptedDevices();
            if (allEncryptedDevices != null) {
                Iterator<Device> it = allEncryptedDevices.iterator();
                while (it.hasNext()) {
                    deviceDAO.update(it.next());
                }
            }
            Log.d(f83218a, "Migrate deviceDAO succeed");
            return true;
        } catch (Exception e11) {
            Log.e(f83218a, "Can not migrate deviceDAO", e11);
            return false;
        }
    }

    private void f(Crypto crypto, Account account) {
        String strB = b(crypto, account.getEmail());
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        account.setEmail(strB);
    }

    private boolean g(i iVar, se.a aVar, Crypto crypto, Account account) {
        String strB = b(crypto, account.getPassword());
        if (!TextUtils.isEmpty(strB)) {
            account.setPassword(strB);
            return true;
        }
        String strC = c(aVar, iVar, account.getPassword());
        if (TextUtils.isEmpty(strC)) {
            return false;
        }
        account.setPassword(strC);
        return true;
    }

    private boolean h(i iVar, se.a aVar, Crypto crypto, Account account) {
        String strB = b(crypto, account.getToken());
        if (!TextUtils.isEmpty(strB)) {
            account.setToken(strB);
            return true;
        }
        String strC = c(aVar, iVar, account.getToken());
        if (TextUtils.isEmpty(strC)) {
            return false;
        }
        account.setToken(strC);
        return true;
    }

    @Override // n8.a
    public boolean a(Context context) {
        zd0.a aVarS = zd0.a.s(context);
        i iVarU = i.u();
        Crypto cryptoB = com.tplink.hellotp.features.device.security.crypto.a.b(2, iVarU);
        if (cryptoB == null) {
            return false;
        }
        se.a aVar = new se.a(context);
        try {
            Log.d(f83218a, "migrating to security v2");
            if ((aVarS.c0() && !d(iVarU, aVar, cryptoB)) || !e(context)) {
                return false;
            }
            aVarS.I0(1);
            return true;
        } catch (Exception e11) {
            Log.e(f83218a, "Unable to migrate to Security V2", e11);
            return false;
        }
    }
}
