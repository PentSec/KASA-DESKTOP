package x70;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.tplink.libtpmediaother.database.model.DeviceInfoDao;
import com.tplink.libtpmediaother.database.model.FileMemoryInfoDao;
import com.tplink.libtpmediaother.database.model.ModeSettingInfoDao;
import com.tplink.libtpmediaother.database.model.a;
import org.greenrobot.greendao.database.Database;

/* JADX INFO: compiled from: DaoHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends a.AbstractC0417a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.tplink.libtpmediaother.database.model.a f92575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.tplink.libtpmediaother.database.model.b f92576b;

    public a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
        super(context, str, cursorFactory);
    }

    public static com.tplink.libtpmediaother.database.model.a a(Context context) {
        if (f92575a == null) {
            f92575a = new com.tplink.libtpmediaother.database.model.a(new a(context, "tpCamera-db", null).getWritableDatabase());
        }
        return f92575a;
    }

    public static com.tplink.libtpmediaother.database.model.b b(Context context) {
        if (f92576b == null) {
            if (f92575a == null) {
                f92575a = a(context);
            }
            f92576b = f92575a.newSession();
        }
        return f92576b;
    }

    @Override // org.greenrobot.greendao.database.DatabaseOpenHelper
    public void onUpgrade(Database database, int i11, int i12) {
        qb0.a.f("DaoHelper", "onUpGrade");
        b.e().h(database, DeviceInfoDao.class, FileMemoryInfoDao.class, ModeSettingInfoDao.class);
    }
}
