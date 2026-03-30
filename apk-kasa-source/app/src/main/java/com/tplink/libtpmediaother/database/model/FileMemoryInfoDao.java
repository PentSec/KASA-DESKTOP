package com.tplink.libtpmediaother.database.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.tplinkra.db.android.model.Device;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: loaded from: classes6.dex */
public class FileMemoryInfoDao extends AbstractDao<FileMemoryInfo, String> {
    public static final String TABLENAME = "FILE_MEMORY_INFO";

    public static class Properties {
        public static final Property FileCategory;
        public static final Property ImageAngle;
        public static final Property IsDeletedByUser;
        public static final Property IsFavorite;
        public static final Property SnapshotImagePath;
        public static final Property VideoLength;
        public static final Property ViewRatio;
        public static final Property UtcTimestamp = new Property(0, String.class, "utcTimestamp", true, "UTC_TIMESTAMP");
        public static final Property DeviceAlias = new Property(1, String.class, Device.DEVICE_ALIAS, false, "DEVICE_ALIAS");
        public static final Property DeviceModel = new Property(2, String.class, Device.DEVICE_MODEL, false, "DEVICE_MODEL");
        public static final Property DeviceIdMD5 = new Property(3, String.class, "deviceIdMD5", false, "DEVICE_ID_MD5");
        public static final Property LocationUrl = new Property(4, String.class, "locationUrl", false, "LOCATION_URL");
        public static final Property LocationName = new Property(5, String.class, "locationName", false, "LOCATION_NAME");
        public static final Property AssociatedAccount = new Property(6, String.class, "associatedAccount", false, "ASSOCIATED_ACCOUNT");
        public static final Property FileAbsolutePath = new Property(7, String.class, "fileAbsolutePath", false, "FILE_ABSOLUTE_PATH");

        static {
            Class cls = Boolean.TYPE;
            IsFavorite = new Property(8, cls, "isFavorite", false, "IS_FAVORITE");
            IsDeletedByUser = new Property(9, cls, "isDeletedByUser", false, "IS_DELETED_BY_USER");
            SnapshotImagePath = new Property(10, String.class, "snapshotImagePath", false, "SNAPSHOT_IMAGE_PATH");
            Class cls2 = Integer.TYPE;
            VideoLength = new Property(11, cls2, "videoLength", false, "VIDEO_LENGTH");
            FileCategory = new Property(12, cls2, "fileCategory", false, "FILE_CATEGORY");
            ViewRatio = new Property(13, String.class, "ViewRatio", false, "VIEW_RATIO");
            ImageAngle = new Property(14, cls2, "imageAngle", false, "IMAGE_ANGLE");
        }
    }

    public FileMemoryInfoDao(DaoConfig daoConfig, b bVar) {
        super(daoConfig, bVar);
    }

    public static void c(Database database, boolean z11) {
        database.execSQL("CREATE TABLE " + (z11 ? "IF NOT EXISTS " : "") + "\"FILE_MEMORY_INFO\" (\"UTC_TIMESTAMP\" TEXT PRIMARY KEY NOT NULL ,\"DEVICE_ALIAS\" TEXT,\"DEVICE_MODEL\" TEXT,\"DEVICE_ID_MD5\" TEXT,\"LOCATION_URL\" TEXT,\"LOCATION_NAME\" TEXT,\"ASSOCIATED_ACCOUNT\" TEXT,\"FILE_ABSOLUTE_PATH\" TEXT,\"IS_FAVORITE\" INTEGER NOT NULL ,\"IS_DELETED_BY_USER\" INTEGER NOT NULL ,\"SNAPSHOT_IMAGE_PATH\" TEXT,\"VIDEO_LENGTH\" INTEGER NOT NULL ,\"FILE_CATEGORY\" INTEGER NOT NULL ,\"VIEW_RATIO\" TEXT,\"IMAGE_ANGLE\" INTEGER NOT NULL );");
    }

    public static void d(Database database, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z11 ? "IF EXISTS " : "");
        sb2.append("\"FILE_MEMORY_INFO\"");
        database.execSQL(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void bindValues(SQLiteStatement sQLiteStatement, FileMemoryInfo fileMemoryInfo) {
        sQLiteStatement.clearBindings();
        String strM = fileMemoryInfo.m();
        if (strM != null) {
            sQLiteStatement.bindString(1, strM);
        }
        String strB = fileMemoryInfo.b();
        if (strB != null) {
            sQLiteStatement.bindString(2, strB);
        }
        String strD = fileMemoryInfo.d();
        if (strD != null) {
            sQLiteStatement.bindString(3, strD);
        }
        String strC = fileMemoryInfo.c();
        if (strC != null) {
            sQLiteStatement.bindString(4, strC);
        }
        String strK = fileMemoryInfo.k();
        if (strK != null) {
            sQLiteStatement.bindString(5, strK);
        }
        String strJ = fileMemoryInfo.j();
        if (strJ != null) {
            sQLiteStatement.bindString(6, strJ);
        }
        String strA = fileMemoryInfo.a();
        if (strA != null) {
            sQLiteStatement.bindString(7, strA);
        }
        String strE = fileMemoryInfo.e();
        if (strE != null) {
            sQLiteStatement.bindString(8, strE);
        }
        sQLiteStatement.bindLong(9, fileMemoryInfo.i() ? 1L : 0L);
        sQLiteStatement.bindLong(10, fileMemoryInfo.h() ? 1L : 0L);
        String strL = fileMemoryInfo.l();
        if (strL != null) {
            sQLiteStatement.bindString(11, strL);
        }
        sQLiteStatement.bindLong(12, fileMemoryInfo.n());
        sQLiteStatement.bindLong(13, fileMemoryInfo.f());
        String strO = fileMemoryInfo.o();
        if (strO != null) {
            sQLiteStatement.bindString(14, strO);
        }
        sQLiteStatement.bindLong(15, fileMemoryInfo.g());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void bindValues(DatabaseStatement databaseStatement, FileMemoryInfo fileMemoryInfo) {
        databaseStatement.clearBindings();
        String strM = fileMemoryInfo.m();
        if (strM != null) {
            databaseStatement.bindString(1, strM);
        }
        String strB = fileMemoryInfo.b();
        if (strB != null) {
            databaseStatement.bindString(2, strB);
        }
        String strD = fileMemoryInfo.d();
        if (strD != null) {
            databaseStatement.bindString(3, strD);
        }
        String strC = fileMemoryInfo.c();
        if (strC != null) {
            databaseStatement.bindString(4, strC);
        }
        String strK = fileMemoryInfo.k();
        if (strK != null) {
            databaseStatement.bindString(5, strK);
        }
        String strJ = fileMemoryInfo.j();
        if (strJ != null) {
            databaseStatement.bindString(6, strJ);
        }
        String strA = fileMemoryInfo.a();
        if (strA != null) {
            databaseStatement.bindString(7, strA);
        }
        String strE = fileMemoryInfo.e();
        if (strE != null) {
            databaseStatement.bindString(8, strE);
        }
        databaseStatement.bindLong(9, fileMemoryInfo.i() ? 1L : 0L);
        databaseStatement.bindLong(10, fileMemoryInfo.h() ? 1L : 0L);
        String strL = fileMemoryInfo.l();
        if (strL != null) {
            databaseStatement.bindString(11, strL);
        }
        databaseStatement.bindLong(12, fileMemoryInfo.n());
        databaseStatement.bindLong(13, fileMemoryInfo.f());
        String strO = fileMemoryInfo.o();
        if (strO != null) {
            databaseStatement.bindString(14, strO);
        }
        databaseStatement.bindLong(15, fileMemoryInfo.g());
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String getKey(FileMemoryInfo fileMemoryInfo) {
        if (fileMemoryInfo != null) {
            return fileMemoryInfo.m();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean hasKey(FileMemoryInfo fileMemoryInfo) {
        return fileMemoryInfo.m() != null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public FileMemoryInfo readEntity(Cursor cursor, int i11) {
        int i12 = i11 + 0;
        int i13 = i11 + 1;
        int i14 = i11 + 2;
        int i15 = i11 + 3;
        int i16 = i11 + 4;
        int i17 = i11 + 5;
        int i18 = i11 + 6;
        int i19 = i11 + 7;
        int i21 = i11 + 10;
        int i22 = i11 + 13;
        return new FileMemoryInfo(cursor.isNull(i12) ? null : cursor.getString(i12), cursor.isNull(i13) ? null : cursor.getString(i13), cursor.isNull(i14) ? null : cursor.getString(i14), cursor.isNull(i15) ? null : cursor.getString(i15), cursor.isNull(i16) ? null : cursor.getString(i16), cursor.isNull(i17) ? null : cursor.getString(i17), cursor.isNull(i18) ? null : cursor.getString(i18), cursor.isNull(i19) ? null : cursor.getString(i19), cursor.getShort(i11 + 8) != 0, cursor.getShort(i11 + 9) != 0, cursor.isNull(i21) ? null : cursor.getString(i21), cursor.getInt(i11 + 11), cursor.getInt(i11 + 12), cursor.isNull(i22) ? null : cursor.getString(i22), cursor.getInt(i11 + 14));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readEntity(Cursor cursor, FileMemoryInfo fileMemoryInfo, int i11) {
        int i12 = i11 + 0;
        fileMemoryInfo.C(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i11 + 1;
        fileMemoryInfo.q(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i11 + 2;
        fileMemoryInfo.s(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i11 + 3;
        fileMemoryInfo.r(cursor.isNull(i15) ? null : cursor.getString(i15));
        int i16 = i11 + 4;
        fileMemoryInfo.A(cursor.isNull(i16) ? null : cursor.getString(i16));
        int i17 = i11 + 5;
        fileMemoryInfo.z(cursor.isNull(i17) ? null : cursor.getString(i17));
        int i18 = i11 + 6;
        fileMemoryInfo.p(cursor.isNull(i18) ? null : cursor.getString(i18));
        int i19 = i11 + 7;
        fileMemoryInfo.t(cursor.isNull(i19) ? null : cursor.getString(i19));
        fileMemoryInfo.y(cursor.getShort(i11 + 8) != 0);
        fileMemoryInfo.x(cursor.getShort(i11 + 9) != 0);
        int i21 = i11 + 10;
        fileMemoryInfo.B(cursor.isNull(i21) ? null : cursor.getString(i21));
        fileMemoryInfo.D(cursor.getInt(i11 + 11));
        fileMemoryInfo.u(cursor.getInt(i11 + 12));
        int i22 = i11 + 13;
        fileMemoryInfo.E(cursor.isNull(i22) ? null : cursor.getString(i22));
        fileMemoryInfo.w(cursor.getInt(i11 + 14));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String readKey(Cursor cursor, int i11) {
        int i12 = i11 + 0;
        if (cursor.isNull(i12)) {
            return null;
        }
        return cursor.getString(i12);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    protected final boolean isEntityUpdateable() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final String updateKeyAfterInsert(FileMemoryInfo fileMemoryInfo, long j11) {
        return fileMemoryInfo.m();
    }
}
