package com.tplink.libtpanalytics.database;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import e40.b;
import e40.c;
import e40.d;
import e40.e;
import e40.f;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class AppDatabase_Impl extends AppDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f68005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile e f68006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e40.a f68007c;

    @Override // com.tplink.libtpanalytics.database.AppDatabase
    public e40.a a() {
        e40.a aVar;
        if (this.f68007c != null) {
            return this.f68007c;
        }
        synchronized (this) {
            if (this.f68007c == null) {
                this.f68007c = new b(this);
            }
            aVar = this.f68007c;
        }
        return aVar;
    }

    @Override // com.tplink.libtpanalytics.database.AppDatabase
    public c b() {
        c cVar;
        if (this.f68005a != null) {
            return this.f68005a;
        }
        synchronized (this) {
            if (this.f68005a == null) {
                this.f68005a = new d(this);
            }
            cVar = this.f68005a;
        }
        return cVar;
    }

    @Override // com.tplink.libtpanalytics.database.AppDatabase
    public e c() {
        e eVar;
        if (this.f68006b != null) {
            return this.f68006b;
        }
        synchronized (this) {
            if (this.f68006b == null) {
                this.f68006b = new f(this);
            }
            eVar = this.f68006b;
        }
        return eVar;
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `EVENT`");
            writableDatabase.execSQL("DELETE FROM `TEMP_EVENT`");
            writableDatabase.execSQL("DELETE FROM `ENCRYPT`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "EVENT", "TEMP_EVENT", "ENCRYPT");
    }

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(4), "27232f3147ebeb56f62a5247de27ec88", "098efe27ac38031329ed34b5d0433f1d")).build());
    }

    class a extends RoomOpenHelper.Delegate {
        a(int i11) {
            super(i11);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `EVENT` (`EVENT_ID` TEXT NOT NULL, `EVENT_NAME` TEXT NOT NULL, `USER_ID` TEXT, `TIME` INTEGER NOT NULL, `ENCRYPTED_PARAM` TEXT, `PLAINTEXT_PARAM` TEXT, `LEN` INTEGER NOT NULL, `ENCRYPT_VER` INTEGER NOT NULL, `APP_VER` TEXT, `REGION` TEXT, `OS_VER` TEXT, `LANGUAGE` TEXT, `ENCRYPT_VERSION_ID` TEXT NOT NULL, `ACCOUNT_ID` TEXT NOT NULL, PRIMARY KEY(`EVENT_ID`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `TEMP_EVENT` (`EVENT_ID` TEXT NOT NULL, `LEN` INTEGER NOT NULL, PRIMARY KEY(`EVENT_ID`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ENCRYPT` (`ENCRYPT_VERSION_ID` TEXT NOT NULL, `TRANSFORMATION` TEXT NOT NULL, `KEY` TEXT NOT NULL, `KEY_SIZE` INTEGER NOT NULL, PRIMARY KEY(`ENCRYPT_VERSION_ID`))");
            supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '27232f3147ebeb56f62a5247de27ec88')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `EVENT`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `TEMP_EVENT`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ENCRYPT`");
            if (((RoomDatabase) AppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.get(i11)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            if (((RoomDatabase) AppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.get(i11)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
            ((RoomDatabase) AppDatabase_Impl.this).mDatabase = supportSQLiteDatabase;
            AppDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) AppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) AppDatabase_Impl.this).mCallbacks.get(i11)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap map = new HashMap(14);
            map.put("EVENT_ID", new TableInfo.Column("EVENT_ID", "TEXT", true, 1, null, 1));
            map.put("EVENT_NAME", new TableInfo.Column("EVENT_NAME", "TEXT", true, 0, null, 1));
            map.put("USER_ID", new TableInfo.Column("USER_ID", "TEXT", false, 0, null, 1));
            map.put("TIME", new TableInfo.Column("TIME", "INTEGER", true, 0, null, 1));
            map.put("ENCRYPTED_PARAM", new TableInfo.Column("ENCRYPTED_PARAM", "TEXT", false, 0, null, 1));
            map.put("PLAINTEXT_PARAM", new TableInfo.Column("PLAINTEXT_PARAM", "TEXT", false, 0, null, 1));
            map.put("LEN", new TableInfo.Column("LEN", "INTEGER", true, 0, null, 1));
            map.put("ENCRYPT_VER", new TableInfo.Column("ENCRYPT_VER", "INTEGER", true, 0, null, 1));
            map.put("APP_VER", new TableInfo.Column("APP_VER", "TEXT", false, 0, null, 1));
            map.put("REGION", new TableInfo.Column("REGION", "TEXT", false, 0, null, 1));
            map.put("OS_VER", new TableInfo.Column("OS_VER", "TEXT", false, 0, null, 1));
            map.put("LANGUAGE", new TableInfo.Column("LANGUAGE", "TEXT", false, 0, null, 1));
            map.put("ENCRYPT_VERSION_ID", new TableInfo.Column("ENCRYPT_VERSION_ID", "TEXT", true, 0, null, 1));
            map.put("ACCOUNT_ID", new TableInfo.Column("ACCOUNT_ID", "TEXT", true, 0, null, 1));
            TableInfo tableInfo = new TableInfo("EVENT", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "EVENT");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "EVENT(com.tplink.libtpanalytics.database.bean.Event).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(2);
            map2.put("EVENT_ID", new TableInfo.Column("EVENT_ID", "TEXT", true, 1, null, 1));
            map2.put("LEN", new TableInfo.Column("LEN", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo3 = new TableInfo("TEMP_EVENT", map2, new HashSet(0), new HashSet(0));
            TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "TEMP_EVENT");
            if (!tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(false, "TEMP_EVENT(com.tplink.libtpanalytics.database.bean.TempEvent).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
            HashMap map3 = new HashMap(4);
            map3.put("ENCRYPT_VERSION_ID", new TableInfo.Column("ENCRYPT_VERSION_ID", "TEXT", true, 1, null, 1));
            map3.put("TRANSFORMATION", new TableInfo.Column("TRANSFORMATION", "TEXT", true, 0, null, 1));
            map3.put("KEY", new TableInfo.Column("KEY", "TEXT", true, 0, null, 1));
            map3.put("KEY_SIZE", new TableInfo.Column("KEY_SIZE", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo("ENCRYPT", map3, new HashSet(0), new HashSet(0));
            TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "ENCRYPT");
            if (tableInfo5.equals(tableInfo6)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ENCRYPT(com.tplink.libtpanalytics.database.bean.EncryptInfo).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
