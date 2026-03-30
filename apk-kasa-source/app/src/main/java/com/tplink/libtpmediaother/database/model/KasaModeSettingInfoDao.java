package com.tplink.libtpmediaother.database.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.tplink.libtpmediaother.database.model.d;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: loaded from: classes6.dex */
public class KasaModeSettingInfoDao extends AbstractDao<d, Void> {
    public static final String TABLENAME = "KASA_MODE_SETTING_INFO";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.b f69961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a f69962b;

    public static class Properties {
        public static final Property AllOtherDetectionMsgPush;
        public static final Property AutoLimitNotification;
        public static final Property BabyCryDetection;
        public static final Property BabyCryDetectionMsgPush;
        public static final Property DetectAreaList;
        public static final Property DeviceIdMD5 = new Property(0, String.class, "deviceIdMD5", false, "DEVICE_ID_MD5");
        public static final Property DoorbellIsPressedMsgPush;
        public static final Property InHomeMode;
        public static final Property MotionDetection;
        public static final Property MotionDetectionSensitivity;
        public static final Property MotionTrack;
        public static final Property MsgPushChosenDays;
        public static final Property MsgPushEndTime;
        public static final Property MsgPushSchedule;
        public static final Property MsgPushStartTime;
        public static final Property PersonDetection;
        public static final Property PersonDetectionMsgPush;
        public static final Property SoundListenEnable;
        public static final Property SoundSensitivity;

        static {
            Class cls = Boolean.TYPE;
            InHomeMode = new Property(1, cls, "inHomeMode", false, "IN_HOME_MODE");
            MotionDetection = new Property(2, cls, "motionDetection", false, "MOTION_DETECTION");
            MotionDetectionSensitivity = new Property(3, Integer.TYPE, "motionDetectionSensitivity", false, "MOTION_DETECTION_SENSITIVITY");
            DetectAreaList = new Property(4, String.class, "detectAreaList", false, "DETECT_AREA_LIST");
            PersonDetection = new Property(5, cls, "personDetection", false, "PERSON_DETECTION");
            SoundListenEnable = new Property(6, cls, "soundListenEnable", false, "SOUND_LISTEN_ENABLE");
            BabyCryDetection = new Property(7, cls, "babyCryDetection", false, "BABY_CRY_DETECTION");
            SoundSensitivity = new Property(8, String.class, "soundSensitivity", false, "SOUND_SENSITIVITY");
            PersonDetectionMsgPush = new Property(9, cls, "personDetectionMsgPush", false, "PERSON_DETECTION_MSG_PUSH");
            BabyCryDetectionMsgPush = new Property(10, cls, "babyCryDetectionMsgPush", false, "BABY_CRY_DETECTION_MSG_PUSH");
            DoorbellIsPressedMsgPush = new Property(11, cls, "doorbellIsPressedMsgPush", false, "DOORBELL_IS_PRESSED_MSG_PUSH");
            AllOtherDetectionMsgPush = new Property(12, cls, "allOtherDetectionMsgPush", false, "ALL_OTHER_DETECTION_MSG_PUSH");
            MsgPushSchedule = new Property(13, String.class, "msgPushSchedule", false, "MSG_PUSH_SCHEDULE");
            MsgPushStartTime = new Property(14, Integer.class, "msgPushStartTime", false, "MSG_PUSH_START_TIME");
            MsgPushEndTime = new Property(15, Integer.class, "msgPushEndTime", false, "MSG_PUSH_END_TIME");
            MsgPushChosenDays = new Property(16, String.class, "msgPushChosenDays", false, "MSG_PUSH_CHOSEN_DAYS");
            AutoLimitNotification = new Property(17, cls, "autoLimitNotification", false, "AUTO_LIMIT_NOTIFICATION");
            MotionTrack = new Property(18, cls, "motionTrack", false, "MOTION_TRACK");
        }
    }

    public KasaModeSettingInfoDao(DaoConfig daoConfig, b bVar) {
        super(daoConfig, bVar);
        this.f69961a = new d.b();
        this.f69962b = new d.a();
    }

    public static void c(Database database, boolean z11) {
        String str = z11 ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"KASA_MODE_SETTING_INFO\" (\"DEVICE_ID_MD5\" TEXT,\"IN_HOME_MODE\" INTEGER NOT NULL ,\"MOTION_DETECTION\" INTEGER NOT NULL ,\"MOTION_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"DETECT_AREA_LIST\" TEXT,\"PERSON_DETECTION\" INTEGER NOT NULL ,\"SOUND_LISTEN_ENABLE\" INTEGER NOT NULL ,\"BABY_CRY_DETECTION\" INTEGER NOT NULL ,\"SOUND_SENSITIVITY\" TEXT,\"PERSON_DETECTION_MSG_PUSH\" INTEGER NOT NULL ,\"BABY_CRY_DETECTION_MSG_PUSH\" INTEGER NOT NULL ,\"DOORBELL_IS_PRESSED_MSG_PUSH\" INTEGER NOT NULL ,\"ALL_OTHER_DETECTION_MSG_PUSH\" INTEGER NOT NULL ,\"MSG_PUSH_SCHEDULE\" TEXT,\"MSG_PUSH_START_TIME\" INTEGER,\"MSG_PUSH_END_TIME\" INTEGER,\"MSG_PUSH_CHOSEN_DAYS\" TEXT,\"AUTO_LIMIT_NOTIFICATION\" INTEGER NOT NULL ,\"MOTION_TRACK\" INTEGER NOT NULL );");
        database.execSQL("CREATE UNIQUE INDEX " + str + "IDX_KASA_MODE_SETTING_INFO_DEVICE_ID_MD5_IN_HOME_MODE ON \"KASA_MODE_SETTING_INFO\" (\"DEVICE_ID_MD5\" ASC,\"IN_HOME_MODE\" ASC);");
    }

    public static void d(Database database, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z11 ? "IF EXISTS " : "");
        sb2.append("\"KASA_MODE_SETTING_INFO\"");
        database.execSQL(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void bindValues(SQLiteStatement sQLiteStatement, d dVar) {
        sQLiteStatement.clearBindings();
        String strH = dVar.h();
        if (strH != null) {
            sQLiteStatement.bindString(1, strH);
        }
        sQLiteStatement.bindLong(2, dVar.j() ? 1L : 0L);
        sQLiteStatement.bindLong(3, dVar.k() ? 1L : 0L);
        sQLiteStatement.bindLong(4, dVar.l());
        List<d.b> listG = dVar.g();
        if (listG != null) {
            sQLiteStatement.bindString(5, this.f69961a.convertToDatabaseValue(listG));
        }
        sQLiteStatement.bindLong(6, dVar.r() ? 1L : 0L);
        sQLiteStatement.bindLong(7, dVar.t() ? 1L : 0L);
        sQLiteStatement.bindLong(8, dVar.e() ? 1L : 0L);
        String strU = dVar.u();
        if (strU != null) {
            sQLiteStatement.bindString(9, strU);
        }
        sQLiteStatement.bindLong(10, dVar.s() ? 1L : 0L);
        sQLiteStatement.bindLong(11, dVar.f() ? 1L : 0L);
        sQLiteStatement.bindLong(12, dVar.i() ? 1L : 0L);
        sQLiteStatement.bindLong(13, dVar.c() ? 1L : 0L);
        String strP = dVar.p();
        if (strP != null) {
            sQLiteStatement.bindString(14, strP);
        }
        if (dVar.q() != null) {
            sQLiteStatement.bindLong(15, r0.intValue());
        }
        if (dVar.o() != null) {
            sQLiteStatement.bindLong(16, r0.intValue());
        }
        List<d.a> listN = dVar.n();
        if (listN != null) {
            sQLiteStatement.bindString(17, this.f69962b.convertToDatabaseValue(listN));
        }
        sQLiteStatement.bindLong(18, dVar.d() ? 1L : 0L);
        sQLiteStatement.bindLong(19, dVar.m() ? 1L : 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void bindValues(DatabaseStatement databaseStatement, d dVar) {
        databaseStatement.clearBindings();
        String strH = dVar.h();
        if (strH != null) {
            databaseStatement.bindString(1, strH);
        }
        databaseStatement.bindLong(2, dVar.j() ? 1L : 0L);
        databaseStatement.bindLong(3, dVar.k() ? 1L : 0L);
        databaseStatement.bindLong(4, dVar.l());
        List<d.b> listG = dVar.g();
        if (listG != null) {
            databaseStatement.bindString(5, this.f69961a.convertToDatabaseValue(listG));
        }
        databaseStatement.bindLong(6, dVar.r() ? 1L : 0L);
        databaseStatement.bindLong(7, dVar.t() ? 1L : 0L);
        databaseStatement.bindLong(8, dVar.e() ? 1L : 0L);
        String strU = dVar.u();
        if (strU != null) {
            databaseStatement.bindString(9, strU);
        }
        databaseStatement.bindLong(10, dVar.s() ? 1L : 0L);
        databaseStatement.bindLong(11, dVar.f() ? 1L : 0L);
        databaseStatement.bindLong(12, dVar.i() ? 1L : 0L);
        databaseStatement.bindLong(13, dVar.c() ? 1L : 0L);
        String strP = dVar.p();
        if (strP != null) {
            databaseStatement.bindString(14, strP);
        }
        if (dVar.q() != null) {
            databaseStatement.bindLong(15, r0.intValue());
        }
        if (dVar.o() != null) {
            databaseStatement.bindLong(16, r0.intValue());
        }
        List<d.a> listN = dVar.n();
        if (listN != null) {
            databaseStatement.bindString(17, this.f69962b.convertToDatabaseValue(listN));
        }
        databaseStatement.bindLong(18, dVar.d() ? 1L : 0L);
        databaseStatement.bindLong(19, dVar.m() ? 1L : 0L);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void getKey(d dVar) {
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean hasKey(d dVar) {
        return false;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public d readEntity(Cursor cursor, int i11) {
        int i12 = i11 + 0;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        boolean z11 = cursor.getShort(i11 + 1) != 0;
        boolean z12 = cursor.getShort(i11 + 2) != 0;
        int i13 = cursor.getInt(i11 + 3);
        int i14 = i11 + 4;
        List<d.b> listConvertToEntityProperty = cursor.isNull(i14) ? null : this.f69961a.convertToEntityProperty(cursor.getString(i14));
        boolean z13 = cursor.getShort(i11 + 5) != 0;
        boolean z14 = cursor.getShort(i11 + 6) != 0;
        boolean z15 = cursor.getShort(i11 + 7) != 0;
        int i15 = i11 + 8;
        String string2 = cursor.isNull(i15) ? null : cursor.getString(i15);
        boolean z16 = cursor.getShort(i11 + 9) != 0;
        boolean z17 = cursor.getShort(i11 + 10) != 0;
        boolean z18 = cursor.getShort(i11 + 11) != 0;
        boolean z19 = cursor.getShort(i11 + 12) != 0;
        int i16 = i11 + 13;
        String string3 = cursor.isNull(i16) ? null : cursor.getString(i16);
        int i17 = i11 + 14;
        Integer numValueOf = cursor.isNull(i17) ? null : Integer.valueOf(cursor.getInt(i17));
        int i18 = i11 + 15;
        Integer numValueOf2 = cursor.isNull(i18) ? null : Integer.valueOf(cursor.getInt(i18));
        int i19 = i11 + 16;
        return new d(string, z11, z12, i13, listConvertToEntityProperty, z13, z14, z15, string2, z16, z17, z18, z19, string3, numValueOf, numValueOf2, cursor.isNull(i19) ? null : this.f69962b.convertToEntityProperty(cursor.getString(i19)), cursor.getShort(i11 + 17) != 0, cursor.getShort(i11 + 18) != 0);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readEntity(Cursor cursor, d dVar, int i11) {
        int i12 = i11 + 0;
        dVar.G(cursor.isNull(i12) ? null : cursor.getString(i12));
        dVar.I(cursor.getShort(i11 + 1) != 0);
        dVar.J(cursor.getShort(i11 + 2) != 0);
        dVar.K(cursor.getInt(i11 + 3));
        int i13 = i11 + 4;
        dVar.F(cursor.isNull(i13) ? null : this.f69961a.convertToEntityProperty(cursor.getString(i13)));
        dVar.Q(cursor.getShort(i11 + 5) != 0);
        dVar.S(cursor.getShort(i11 + 6) != 0);
        dVar.D(cursor.getShort(i11 + 7) != 0);
        int i14 = i11 + 8;
        dVar.T(cursor.isNull(i14) ? null : cursor.getString(i14));
        dVar.R(cursor.getShort(i11 + 9) != 0);
        dVar.E(cursor.getShort(i11 + 10) != 0);
        dVar.H(cursor.getShort(i11 + 11) != 0);
        dVar.B(cursor.getShort(i11 + 12) != 0);
        int i15 = i11 + 13;
        dVar.O(cursor.isNull(i15) ? null : cursor.getString(i15));
        int i16 = i11 + 14;
        dVar.P(cursor.isNull(i16) ? null : Integer.valueOf(cursor.getInt(i16)));
        int i17 = i11 + 15;
        dVar.N(cursor.isNull(i17) ? null : Integer.valueOf(cursor.getInt(i17)));
        int i18 = i11 + 16;
        dVar.M(cursor.isNull(i18) ? null : this.f69962b.convertToEntityProperty(cursor.getString(i18)));
        dVar.C(cursor.getShort(i11 + 17) != 0);
        dVar.L(cursor.getShort(i11 + 18) != 0);
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Void readKey(Cursor cursor, int i11) {
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    protected final boolean isEntityUpdateable() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final Void updateKeyAfterInsert(d dVar, long j11) {
        return null;
    }
}
