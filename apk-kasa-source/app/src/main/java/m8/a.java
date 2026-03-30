package m8;

import android.content.Context;
import com.j256.ormlite.android.apptools.OpenHelperManager;
import com.tplinkra.android.db.AndroidDatabaseManager;
import com.tplinkra.iot.config.Configuration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Database.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f82554a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Map<String, AndroidDatabaseManager> f82555b = new ConcurrentHashMap();

    public static AndroidDatabaseManager a(Context context) {
        AndroidDatabaseManager androidDatabaseManager = f82555b.get(Configuration.getConfig().getDatabase().getReadWriteConnection().getLocation());
        if (androidDatabaseManager == null) {
            synchronized (f82554a) {
                androidDatabaseManager = (AndroidDatabaseManager) OpenHelperManager.getHelper(context, AndroidDatabaseManager.class);
                f82555b.put(androidDatabaseManager.getDatabaseName(), androidDatabaseManager);
                androidDatabaseManager.getWritableDatabase();
            }
        }
        return androidDatabaseManager;
    }
}
