package n8;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.db.android.dao.AccountDAO;
import com.tplinkra.db.android.dao.DeviceDAO;
import com.tplinkra.db.android.dao.LocationV2DAO;
import com.tplinkra.db.android.model.Account;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.db.android.model.LocalDBLocation;
import java.sql.SQLException;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: SecurityMigrationV3.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f83219b = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Crypto f83220a;

    private void b(i iVar) {
        zd0.a aVarT = zd0.a.t(iVar);
        aVarT.t0("email");
        aVarT.t0("token");
        aVarT.t0("password");
        aVarT.t0("active_device");
    }

    private void c(i iVar) {
        PreferenceManager.getDefaultSharedPreferences(i.e()).edit().remove("KEY_FILTERED_DEVICES").apply();
    }

    private String d(String str) {
        try {
            return this.f83220a.a(str);
        } catch (Exception e11) {
            r.c(f83219b, e11.getMessage(), e11);
            return "";
        }
    }

    private boolean e(i iVar) {
        AccountDAO accountDAO = m8.a.a(i.e()).getAccountDAO();
        List<Account> allEncryptedAccounts = accountDAO.getAllEncryptedAccounts();
        if (allEncryptedAccounts == null) {
            return true;
        }
        for (Account account : allEncryptedAccounts) {
            if (!i(account) || !j(account)) {
                return false;
            }
            g(account);
            accountDAO.update(account);
        }
        return true;
    }

    private boolean f(i iVar) {
        DeviceDAO deviceDAO = m8.a.a(i.e()).getDeviceDAO();
        List<Device> allEncryptedDevices = deviceDAO.getAllEncryptedDevices();
        if (allEncryptedDevices == null) {
            return true;
        }
        for (Device device : allEncryptedDevices) {
            if (!TextUtils.isEmpty(device.getPassword())) {
                String strD = d(device.getPassword());
                if (TextUtils.isEmpty(strD)) {
                    return false;
                }
                device.setPassword(strD);
            }
            if (!TextUtils.isEmpty(device.getUsername())) {
                String strD2 = d(device.getUsername());
                if (!TextUtils.isEmpty(strD2)) {
                    device.setUsername(strD2);
                }
            }
            if (!TextUtils.isEmpty(device.getIpAddress())) {
                String strD3 = d(device.getIpAddress());
                if (!TextUtils.isEmpty(strD3)) {
                    device.setIpAddress(strD3);
                }
            }
            deviceDAO.update(device);
        }
        return true;
    }

    private boolean g(Account account) {
        if (TextUtils.isEmpty(account.getEmail())) {
            return true;
        }
        String strD = d(account.getEmail());
        if (TextUtils.isEmpty(strD)) {
            return true;
        }
        account.setEmail(strD);
        return true;
    }

    private boolean h(i iVar) {
        LocationV2DAO locationV2DAO = m8.a.a(i.e()).getLocationV2DAO();
        try {
            List<LocalDBLocation> listListAllEncryptedLocations = locationV2DAO.listAllEncryptedLocations();
            if (listListAllEncryptedLocations == null) {
                return true;
            }
            for (LocalDBLocation localDBLocation : listListAllEncryptedLocations) {
                if (!TextUtils.isEmpty(localDBLocation.getLongitude())) {
                    String strD = d(localDBLocation.getLongitude());
                    if (!TextUtils.isEmpty(strD)) {
                        localDBLocation.setLongitude(strD);
                    }
                }
                if (!TextUtils.isEmpty(localDBLocation.getLatitude())) {
                    String strD2 = d(localDBLocation.getLatitude());
                    if (!TextUtils.isEmpty(strD2)) {
                        localDBLocation.setLatitude(strD2);
                    }
                }
                locationV2DAO.update(localDBLocation);
            }
            return true;
        } catch (SQLException unused) {
            return false;
        }
    }

    private boolean i(Account account) {
        if (TextUtils.isEmpty(account.getPassword())) {
            return true;
        }
        String strD = d(account.getPassword());
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        account.setPassword(strD);
        return true;
    }

    private boolean j(Account account) {
        if (TextUtils.isEmpty(account.getToken())) {
            return true;
        }
        String strD = d(account.getToken());
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        account.setToken(strD);
        return true;
    }

    @Override // n8.a
    public boolean a(Context context) {
        i iVarU = i.u();
        this.f83220a = com.tplink.hellotp.features.device.security.crypto.a.b(3, iVarU);
        b(iVarU);
        c(iVarU);
        if (!e(iVarU) || !f(iVarU) || !h(iVarU)) {
            return false;
        }
        zd0.a.t(iVarU).I0(3);
        return true;
    }
}
