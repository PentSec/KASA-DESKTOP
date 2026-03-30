package com.tplink.libtpmediaother.database.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseOpenHelper;
import org.greenrobot.greendao.database.StandardDatabase;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: compiled from: DaoMaster.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends AbstractDaoMaster {

    /* JADX INFO: renamed from: com.tplink.libtpmediaother.database.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaoMaster.java */
    public static abstract class AbstractC0417a extends DatabaseOpenHelper {
        public AbstractC0417a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 15);
        }

        @Override // org.greenrobot.greendao.database.DatabaseOpenHelper
        public void onCreate(Database database) {
            Log.i("greenDAO", "Creating tables for schema version 15");
            a.a(database, false);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this(new StandardDatabase(sQLiteDatabase));
    }

    public static void a(Database database, boolean z11) {
        DeviceInfoDao.c(database, z11);
        FileMemoryInfoDao.c(database, z11);
        KasaModeSettingInfoDao.c(database, z11);
        ModeSettingInfoDao.c(database, z11);
    }

    public static void b(Database database, boolean z11) {
        DeviceInfoDao.d(database, z11);
        FileMemoryInfoDao.d(database, z11);
        KasaModeSettingInfoDao.d(database, z11);
        ModeSettingInfoDao.d(database, z11);
    }

    @Override // org.greenrobot.greendao.AbstractDaoMaster
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b newSession() {
        return new b(this.f85508db, IdentityScopeType.Session, this.daoConfigMap);
    }

    @Override // org.greenrobot.greendao.AbstractDaoMaster
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b newSession(IdentityScopeType identityScopeType) {
        return new b(this.f85508db, identityScopeType, this.daoConfigMap);
    }

    public a(Database database) {
        super(database, 15);
        registerDaoClass(DeviceInfoDao.class);
        registerDaoClass(FileMemoryInfoDao.class);
        registerDaoClass(KasaModeSettingInfoDao.class);
        registerDaoClass(ModeSettingInfoDao.class);
    }
}
