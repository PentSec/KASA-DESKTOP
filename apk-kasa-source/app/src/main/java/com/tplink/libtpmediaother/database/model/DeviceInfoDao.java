package com.tplink.libtpmediaother.database.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.tplink.libtpmediaother.database.model.c;
import com.tplinkra.db.android.model.Device;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceInfoDao extends AbstractDao<c, String> {
    public static final String TABLENAME = "DEVICE_INFO";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.b f69944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.a f69945b;

    public static class Properties {
        public static final Property DeviceIdMD5 = new Property(0, String.class, "deviceIdMD5", true, "DEVICE_ID_MD5");
        public static final Property DeviceAlias = new Property(1, String.class, Device.DEVICE_ALIAS, false, "DEVICE_ALIAS");
        public static final Property Resolution = new Property(2, String.class, "resolution", false, "RESOLUTION");
        public static final Property IsLiveMuteAudio = new Property(3, Boolean.class, "isLiveMuteAudio", false, "IS_LIVE_MUTE_AUDIO");
        public static final Property IsPlayBackMuteAudio = new Property(4, Boolean.class, "isPlayBackMuteAudio", false, "IS_PLAY_BACK_MUTE_AUDIO");
        public static final Property PreImageUrl = new Property(5, String.class, "preImageUrl", false, "PRE_IMAGE_URL");
        public static final Property RelayServerPort = new Property(6, Integer.class, "relayServerPort", false, "RELAY_SERVER_PORT");
        public static final Property LocalPassword = new Property(7, String.class, "localPassword", false, "LOCAL_PASSWORD");
        public static final Property MotorLastResetTime = new Property(8, Long.class, "motorLastResetTime", false, "MOTOR_LAST_RESET_TIME");
        public static final Property MotorLastCruiseVerticalTime = new Property(9, Long.class, "motorLastCruiseVerticalTime", false, "MOTOR_LAST_CRUISE_VERTICAL_TIME");
        public static final Property MotorLastCruiseHorizontalTime = new Property(10, Long.class, "motorLastCruiseHorizontalTime", false, "MOTOR_LAST_CRUISE_HORIZONTAL_TIME");
        public static final Property AutoSwitchStream = new Property(11, Boolean.class, "autoSwitchStream", false, "AUTO_SWITCH_STREAM");
        public static final Property QuickRespItemList = new Property(12, String.class, "quickRespItemList", false, "QUICK_RESP_ITEM_LIST");
        public static final Property QuickRespCapability = new Property(13, String.class, "quickRespCapability", false, "QUICK_RESP_CAPABILITY");
        public static final Property VideoRatio = new Property(14, String.class, "videoRatio", false, "VIDEO_RATIO");
    }

    public DeviceInfoDao(DaoConfig daoConfig, b bVar) {
        super(daoConfig, bVar);
        this.f69944a = new c.b();
        this.f69945b = new c.a();
    }

    public static void c(Database database, boolean z11) {
        database.execSQL("CREATE TABLE " + (z11 ? "IF NOT EXISTS " : "") + "\"DEVICE_INFO\" (\"DEVICE_ID_MD5\" TEXT PRIMARY KEY NOT NULL ,\"DEVICE_ALIAS\" TEXT,\"RESOLUTION\" TEXT,\"IS_LIVE_MUTE_AUDIO\" INTEGER,\"IS_PLAY_BACK_MUTE_AUDIO\" INTEGER,\"PRE_IMAGE_URL\" TEXT,\"RELAY_SERVER_PORT\" INTEGER,\"LOCAL_PASSWORD\" TEXT,\"MOTOR_LAST_RESET_TIME\" INTEGER,\"MOTOR_LAST_CRUISE_VERTICAL_TIME\" INTEGER,\"MOTOR_LAST_CRUISE_HORIZONTAL_TIME\" INTEGER,\"AUTO_SWITCH_STREAM\" INTEGER,\"QUICK_RESP_ITEM_LIST\" TEXT,\"QUICK_RESP_CAPABILITY\" TEXT,\"VIDEO_RATIO\" TEXT);");
    }

    public static void d(Database database, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z11 ? "IF EXISTS " : "");
        sb2.append("\"DEVICE_INFO\"");
        database.execSQL(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void bindValues(SQLiteStatement sQLiteStatement, c cVar) {
        sQLiteStatement.clearBindings();
        String strC = cVar.c();
        if (strC != null) {
            sQLiteStatement.bindString(1, strC);
        }
        String strB = cVar.b();
        if (strB != null) {
            sQLiteStatement.bindString(2, strB);
        }
        String strN = cVar.n();
        if (strN != null) {
            sQLiteStatement.bindString(3, strN);
        }
        Boolean boolD = cVar.d();
        if (boolD != null) {
            sQLiteStatement.bindLong(4, boolD.booleanValue() ? 1L : 0L);
        }
        Boolean boolE = cVar.e();
        if (boolE != null) {
            sQLiteStatement.bindLong(5, boolE.booleanValue() ? 1L : 0L);
        }
        String strJ = cVar.j();
        if (strJ != null) {
            sQLiteStatement.bindString(6, strJ);
        }
        if (cVar.m() != null) {
            sQLiteStatement.bindLong(7, r0.intValue());
        }
        String strF = cVar.f();
        if (strF != null) {
            sQLiteStatement.bindString(8, strF);
        }
        Long lI = cVar.i();
        if (lI != null) {
            sQLiteStatement.bindLong(9, lI.longValue());
        }
        Long lH = cVar.h();
        if (lH != null) {
            sQLiteStatement.bindLong(10, lH.longValue());
        }
        Long lG = cVar.g();
        if (lG != null) {
            sQLiteStatement.bindLong(11, lG.longValue());
        }
        Boolean boolA = cVar.a();
        if (boolA != null) {
            sQLiteStatement.bindLong(12, boolA.booleanValue() ? 1L : 0L);
        }
        List<c.b> listL = cVar.l();
        if (listL != null) {
            sQLiteStatement.bindString(13, this.f69944a.convertToDatabaseValue(listL));
        }
        c.a aVarK = cVar.k();
        if (aVarK != null) {
            sQLiteStatement.bindString(14, this.f69945b.convertToDatabaseValue(aVarK));
        }
        String strO = cVar.o();
        if (strO != null) {
            sQLiteStatement.bindString(15, strO);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void bindValues(DatabaseStatement databaseStatement, c cVar) {
        databaseStatement.clearBindings();
        String strC = cVar.c();
        if (strC != null) {
            databaseStatement.bindString(1, strC);
        }
        String strB = cVar.b();
        if (strB != null) {
            databaseStatement.bindString(2, strB);
        }
        String strN = cVar.n();
        if (strN != null) {
            databaseStatement.bindString(3, strN);
        }
        Boolean boolD = cVar.d();
        if (boolD != null) {
            databaseStatement.bindLong(4, boolD.booleanValue() ? 1L : 0L);
        }
        Boolean boolE = cVar.e();
        if (boolE != null) {
            databaseStatement.bindLong(5, boolE.booleanValue() ? 1L : 0L);
        }
        String strJ = cVar.j();
        if (strJ != null) {
            databaseStatement.bindString(6, strJ);
        }
        if (cVar.m() != null) {
            databaseStatement.bindLong(7, r0.intValue());
        }
        String strF = cVar.f();
        if (strF != null) {
            databaseStatement.bindString(8, strF);
        }
        Long lI = cVar.i();
        if (lI != null) {
            databaseStatement.bindLong(9, lI.longValue());
        }
        Long lH = cVar.h();
        if (lH != null) {
            databaseStatement.bindLong(10, lH.longValue());
        }
        Long lG = cVar.g();
        if (lG != null) {
            databaseStatement.bindLong(11, lG.longValue());
        }
        Boolean boolA = cVar.a();
        if (boolA != null) {
            databaseStatement.bindLong(12, boolA.booleanValue() ? 1L : 0L);
        }
        List<c.b> listL = cVar.l();
        if (listL != null) {
            databaseStatement.bindString(13, this.f69944a.convertToDatabaseValue(listL));
        }
        c.a aVarK = cVar.k();
        if (aVarK != null) {
            databaseStatement.bindString(14, this.f69945b.convertToDatabaseValue(aVarK));
        }
        String strO = cVar.o();
        if (strO != null) {
            databaseStatement.bindString(15, strO);
        }
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String getKey(c cVar) {
        if (cVar != null) {
            return cVar.c();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean hasKey(c cVar) {
        return cVar.c() != null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public c readEntity(Cursor cursor, int i11) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        int i12 = i11 + 0;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        int i13 = i11 + 1;
        String string2 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i11 + 2;
        String string3 = cursor.isNull(i14) ? null : cursor.getString(i14);
        int i15 = i11 + 3;
        if (cursor.isNull(i15)) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(cursor.getShort(i15) != 0);
        }
        int i16 = i11 + 4;
        if (cursor.isNull(i16)) {
            boolValueOf2 = null;
        } else {
            boolValueOf2 = Boolean.valueOf(cursor.getShort(i16) != 0);
        }
        int i17 = i11 + 5;
        String string4 = cursor.isNull(i17) ? null : cursor.getString(i17);
        int i18 = i11 + 6;
        Integer numValueOf = cursor.isNull(i18) ? null : Integer.valueOf(cursor.getInt(i18));
        int i19 = i11 + 7;
        String string5 = cursor.isNull(i19) ? null : cursor.getString(i19);
        int i21 = i11 + 8;
        Long lValueOf = cursor.isNull(i21) ? null : Long.valueOf(cursor.getLong(i21));
        int i22 = i11 + 9;
        Long lValueOf2 = cursor.isNull(i22) ? null : Long.valueOf(cursor.getLong(i22));
        int i23 = i11 + 10;
        Long lValueOf3 = cursor.isNull(i23) ? null : Long.valueOf(cursor.getLong(i23));
        int i24 = i11 + 11;
        if (cursor.isNull(i24)) {
            boolValueOf3 = null;
        } else {
            boolValueOf3 = Boolean.valueOf(cursor.getShort(i24) != 0);
        }
        int i25 = i11 + 12;
        List<c.b> listConvertToEntityProperty = cursor.isNull(i25) ? null : this.f69944a.convertToEntityProperty(cursor.getString(i25));
        int i26 = i11 + 13;
        c.a aVarConvertToEntityProperty = cursor.isNull(i26) ? null : this.f69945b.convertToEntityProperty(cursor.getString(i26));
        int i27 = i11 + 14;
        return new c(string, string2, string3, boolValueOf, boolValueOf2, string4, numValueOf, string5, lValueOf, lValueOf2, lValueOf3, boolValueOf3, listConvertToEntityProperty, aVarConvertToEntityProperty, cursor.isNull(i27) ? null : cursor.getString(i27));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readEntity(Cursor cursor, c cVar, int i11) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        int i12 = i11 + 0;
        cVar.r(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i11 + 1;
        cVar.q(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i11 + 2;
        cVar.C(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i11 + 3;
        if (cursor.isNull(i15)) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(cursor.getShort(i15) != 0);
        }
        cVar.s(boolValueOf);
        int i16 = i11 + 4;
        if (cursor.isNull(i16)) {
            boolValueOf2 = null;
        } else {
            boolValueOf2 = Boolean.valueOf(cursor.getShort(i16) != 0);
        }
        cVar.t(boolValueOf2);
        int i17 = i11 + 5;
        cVar.y(cursor.isNull(i17) ? null : cursor.getString(i17));
        int i18 = i11 + 6;
        cVar.B(cursor.isNull(i18) ? null : Integer.valueOf(cursor.getInt(i18)));
        int i19 = i11 + 7;
        cVar.u(cursor.isNull(i19) ? null : cursor.getString(i19));
        int i21 = i11 + 8;
        cVar.x(cursor.isNull(i21) ? null : Long.valueOf(cursor.getLong(i21)));
        int i22 = i11 + 9;
        cVar.w(cursor.isNull(i22) ? null : Long.valueOf(cursor.getLong(i22)));
        int i23 = i11 + 10;
        cVar.v(cursor.isNull(i23) ? null : Long.valueOf(cursor.getLong(i23)));
        int i24 = i11 + 11;
        if (cursor.isNull(i24)) {
            boolValueOf3 = null;
        } else {
            boolValueOf3 = Boolean.valueOf(cursor.getShort(i24) != 0);
        }
        cVar.p(boolValueOf3);
        int i25 = i11 + 12;
        cVar.A(cursor.isNull(i25) ? null : this.f69944a.convertToEntityProperty(cursor.getString(i25)));
        int i26 = i11 + 13;
        cVar.z(cursor.isNull(i26) ? null : this.f69945b.convertToEntityProperty(cursor.getString(i26)));
        int i27 = i11 + 14;
        cVar.D(cursor.isNull(i27) ? null : cursor.getString(i27));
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
    public final String updateKeyAfterInsert(c cVar, long j11) {
        return cVar.c();
    }
}
