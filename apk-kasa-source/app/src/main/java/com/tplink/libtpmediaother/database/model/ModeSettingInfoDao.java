package com.tplink.libtpmediaother.database.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.tplink.libtpmediaother.database.model.e;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: loaded from: classes6.dex */
public class ModeSettingInfoDao extends AbstractDao<e, Void> {
    public static final String TABLENAME = "MODE_SETTING_INFO";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f69963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.C0418e f69964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.d f69965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e.C0418e f69966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e.b f69967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e.c f69968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.b f69969g;

    public static class Properties {
        public static final Property AlarmDays;
        public static final Property AlarmDetectionEnabled;
        public static final Property AlarmDetectionSensitivity;
        public static final Property AlarmDurationNoBattery;
        public static final Property AlarmEnabled;
        public static final Property AlarmEndHour;
        public static final Property AlarmEndMinute;
        public static final Property AlarmLightEnabled;
        public static final Property AlarmLightType;
        public static final Property AlarmSoundDuration;
        public static final Property AlarmSoundEnabled;
        public static final Property AlarmSoundType;
        public static final Property AlarmSoundVolume;
        public static final Property AlarmStartHour;
        public static final Property AlarmStartMinute;
        public static final Property AlarmTypeList;
        public static final Property AreaIntrusionArmScheduleInfo;
        public static final Property AreaIntrusionDetectionEnabled;
        public static final Property AreaIntrusionRegionList;
        public static final Property BabyCryingDetectionEnabled;
        public static final Property BabyCryingDetectionSensitivity;
        public static final Property BarkDetectionEnabled;
        public static final Property BarkDetectionSensitivity;
        public static final Property DetectionEnable;
        public static final Property DeviceIdMD5 = new Property(0, String.class, "deviceIdMD5", false, "DEVICE_ID_MD5");
        public static final Property ExpressionDetectionEnabled;
        public static final Property GlassDetectionEnabled;
        public static final Property GlassDetectionSensitivity;
        public static final Property HprDetectionEnabled;
        public static final Property HumanDetectSensitivity;
        public static final Property HumanEnhancedEnabled;
        public static final Property HumanRecognitionEnabled;
        public static final Property InHomeMode;
        public static final Property LineCrossingArmScheduleInfo;
        public static final Property LineCrossingDetectionEnabled;
        public static final Property LineCrossingRegionList;
        public static final Property MeowDetectionEnabled;
        public static final Property MeowDetectionSensitivity;
        public static final Property MsgPushDays;
        public static final Property MsgPushEndHour;
        public static final Property MsgPushEndMinute;
        public static final Property MsgPushNotificationEnabled;
        public static final Property MsgPushRichNotificationEnabled;
        public static final Property MsgPushScheduleEnabled;
        public static final Property MsgPushStartHour;
        public static final Property MsgPushStartMinute;
        public static final Property NotificationEnable;
        public static final Property PackageDetectionEnabled;
        public static final Property PetDetectionEnabled;
        public static final Property PetDetectionSensitivity;
        public static final Property PushEventItemList;
        public static final Property RegionList;
        public static final Property ScheduleEnabled;
        public static final Property Sensitivity;
        public static final Property TamperDetectionEnabled;
        public static final Property TamperSensitivity;
        public static final Property TargetTrackEnabled;
        public static final Property VehicleDetectionEnabled;
        public static final Property VehicleDetectionSensitivity;

        static {
            Class cls = Boolean.TYPE;
            InHomeMode = new Property(1, cls, "inHomeMode", false, "IN_HOME_MODE");
            NotificationEnable = new Property(2, cls, "notificationEnable", false, "NOTIFICATION_ENABLE");
            DetectionEnable = new Property(3, cls, "detectionEnable", false, "DETECTION_ENABLE");
            HumanRecognitionEnabled = new Property(4, cls, "humanRecognitionEnabled", false, "HUMAN_RECOGNITION_ENABLED");
            BabyCryingDetectionEnabled = new Property(5, cls, "babyCryingDetectionEnabled", false, "BABY_CRYING_DETECTION_ENABLED");
            HumanEnhancedEnabled = new Property(6, cls, "humanEnhancedEnabled", false, "HUMAN_ENHANCED_ENABLED");
            TargetTrackEnabled = new Property(7, cls, "targetTrackEnabled", false, "TARGET_TRACK_ENABLED");
            PetDetectionEnabled = new Property(8, cls, "petDetectionEnabled", false, "PET_DETECTION_ENABLED");
            BarkDetectionEnabled = new Property(9, cls, "barkDetectionEnabled", false, "BARK_DETECTION_ENABLED");
            MeowDetectionEnabled = new Property(10, cls, "meowDetectionEnabled", false, "MEOW_DETECTION_ENABLED");
            GlassDetectionEnabled = new Property(11, cls, "glassDetectionEnabled", false, "GLASS_DETECTION_ENABLED");
            AlarmDetectionEnabled = new Property(12, cls, "alarmDetectionEnabled", false, "ALARM_DETECTION_ENABLED");
            VehicleDetectionEnabled = new Property(13, cls, "vehicleDetectionEnabled", false, "VEHICLE_DETECTION_ENABLED");
            ExpressionDetectionEnabled = new Property(14, cls, "expressionDetectionEnabled", false, "EXPRESSION_DETECTION_ENABLED");
            HprDetectionEnabled = new Property(15, cls, "hprDetectionEnabled", false, "HPR_DETECTION_ENABLED");
            PackageDetectionEnabled = new Property(16, cls, "packageDetectionEnabled", false, "PACKAGE_DETECTION_ENABLED");
            Class cls2 = Integer.TYPE;
            BabyCryingDetectionSensitivity = new Property(17, cls2, "babyCryingDetectionSensitivity", false, "BABY_CRYING_DETECTION_SENSITIVITY");
            PetDetectionSensitivity = new Property(18, cls2, "petDetectionSensitivity", false, "PET_DETECTION_SENSITIVITY");
            BarkDetectionSensitivity = new Property(19, cls2, "barkDetectionSensitivity", false, "BARK_DETECTION_SENSITIVITY");
            MeowDetectionSensitivity = new Property(20, cls2, "meowDetectionSensitivity", false, "MEOW_DETECTION_SENSITIVITY");
            GlassDetectionSensitivity = new Property(21, cls2, "glassDetectionSensitivity", false, "GLASS_DETECTION_SENSITIVITY");
            AlarmDetectionSensitivity = new Property(22, cls2, "alarmDetectionSensitivity", false, "ALARM_DETECTION_SENSITIVITY");
            VehicleDetectionSensitivity = new Property(23, cls2, "vehicleDetectionSensitivity", false, "VEHICLE_DETECTION_SENSITIVITY");
            Sensitivity = new Property(24, cls2, "sensitivity", false, "SENSITIVITY");
            HumanDetectSensitivity = new Property(25, cls2, "humanDetectSensitivity", false, "HUMAN_DETECT_SENSITIVITY");
            AlarmEnabled = new Property(26, cls, "alarmEnabled", false, "ALARM_ENABLED");
            AlarmSoundEnabled = new Property(27, cls, "alarmSoundEnabled", false, "ALARM_SOUND_ENABLED");
            AlarmLightEnabled = new Property(28, cls, "alarmLightEnabled", false, "ALARM_LIGHT_ENABLED");
            ScheduleEnabled = new Property(29, cls, "scheduleEnabled", false, "SCHEDULE_ENABLED");
            AlarmSoundType = new Property(30, String.class, "alarmSoundType", false, "ALARM_SOUND_TYPE");
            AlarmSoundVolume = new Property(31, String.class, "alarmSoundVolume", false, "ALARM_SOUND_VOLUME");
            AlarmDurationNoBattery = new Property(32, cls2, "alarmDurationNoBattery", false, "ALARM_DURATION_NO_BATTERY");
            AlarmTypeList = new Property(33, String.class, "alarmTypeList", false, "ALARM_TYPE_LIST");
            AlarmLightType = new Property(34, String.class, "alarmLightType", false, "ALARM_LIGHT_TYPE");
            AlarmSoundDuration = new Property(35, cls2, "alarmSoundDuration", false, "ALARM_SOUND_DURATION");
            AlarmStartHour = new Property(36, cls2, "alarmStartHour", false, "ALARM_START_HOUR");
            AlarmStartMinute = new Property(37, cls2, "alarmStartMinute", false, "ALARM_START_MINUTE");
            AlarmEndHour = new Property(38, cls2, "alarmEndHour", false, "ALARM_END_HOUR");
            AlarmEndMinute = new Property(39, cls2, "alarmEndMinute", false, "ALARM_END_MINUTE");
            AlarmDays = new Property(40, cls2, "alarmDays", false, "ALARM_DAYS");
            MsgPushNotificationEnabled = new Property(41, cls, "msgPushNotificationEnabled", false, "MSG_PUSH_NOTIFICATION_ENABLED");
            MsgPushRichNotificationEnabled = new Property(42, cls, "msgPushRichNotificationEnabled", false, "MSG_PUSH_RICH_NOTIFICATION_ENABLED");
            MsgPushScheduleEnabled = new Property(43, cls, "msgPushScheduleEnabled", false, "MSG_PUSH_SCHEDULE_ENABLED");
            MsgPushStartHour = new Property(44, cls2, "msgPushStartHour", false, "MSG_PUSH_START_HOUR");
            MsgPushStartMinute = new Property(45, cls2, "msgPushStartMinute", false, "MSG_PUSH_START_MINUTE");
            MsgPushEndHour = new Property(46, cls2, "msgPushEndHour", false, "MSG_PUSH_END_HOUR");
            MsgPushEndMinute = new Property(47, cls2, "msgPushEndMinute", false, "MSG_PUSH_END_MINUTE");
            MsgPushDays = new Property(48, cls2, "msgPushDays", false, "MSG_PUSH_DAYS");
            RegionList = new Property(49, String.class, "regionList", false, "REGION_LIST");
            PushEventItemList = new Property(50, String.class, "pushEventItemList", false, "PUSH_EVENT_ITEM_LIST");
            TamperDetectionEnabled = new Property(51, cls, "tamperDetectionEnabled", false, "TAMPER_DETECTION_ENABLED");
            AreaIntrusionDetectionEnabled = new Property(52, cls, "areaIntrusionDetectionEnabled", false, "AREA_INTRUSION_DETECTION_ENABLED");
            LineCrossingDetectionEnabled = new Property(53, cls, "lineCrossingDetectionEnabled", false, "LINE_CROSSING_DETECTION_ENABLED");
            TamperSensitivity = new Property(54, String.class, "tamperSensitivity", false, "TAMPER_SENSITIVITY");
            AreaIntrusionRegionList = new Property(55, String.class, "areaIntrusionRegionList", false, "AREA_INTRUSION_REGION_LIST");
            AreaIntrusionArmScheduleInfo = new Property(56, String.class, "areaIntrusionArmScheduleInfo", false, "AREA_INTRUSION_ARM_SCHEDULE_INFO");
            LineCrossingRegionList = new Property(57, String.class, "lineCrossingRegionList", false, "LINE_CROSSING_REGION_LIST");
            LineCrossingArmScheduleInfo = new Property(58, String.class, "lineCrossingArmScheduleInfo", false, "LINE_CROSSING_ARM_SCHEDULE_INFO");
        }
    }

    public ModeSettingInfoDao(DaoConfig daoConfig, b bVar) {
        super(daoConfig, bVar);
        this.f69963a = new e.a();
        this.f69964b = new e.C0418e();
        this.f69965c = new e.d();
        this.f69966d = new e.C0418e();
        this.f69967e = new e.b();
        this.f69968f = new e.c();
        this.f69969g = new e.b();
    }

    public static void c(Database database, boolean z11) {
        String str = z11 ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"MODE_SETTING_INFO\" (\"DEVICE_ID_MD5\" TEXT,\"IN_HOME_MODE\" INTEGER NOT NULL ,\"NOTIFICATION_ENABLE\" INTEGER NOT NULL ,\"DETECTION_ENABLE\" INTEGER NOT NULL ,\"HUMAN_RECOGNITION_ENABLED\" INTEGER NOT NULL ,\"BABY_CRYING_DETECTION_ENABLED\" INTEGER NOT NULL ,\"HUMAN_ENHANCED_ENABLED\" INTEGER NOT NULL ,\"TARGET_TRACK_ENABLED\" INTEGER NOT NULL ,\"PET_DETECTION_ENABLED\" INTEGER NOT NULL ,\"BARK_DETECTION_ENABLED\" INTEGER NOT NULL ,\"MEOW_DETECTION_ENABLED\" INTEGER NOT NULL ,\"GLASS_DETECTION_ENABLED\" INTEGER NOT NULL ,\"ALARM_DETECTION_ENABLED\" INTEGER NOT NULL ,\"VEHICLE_DETECTION_ENABLED\" INTEGER NOT NULL ,\"EXPRESSION_DETECTION_ENABLED\" INTEGER NOT NULL ,\"HPR_DETECTION_ENABLED\" INTEGER NOT NULL ,\"PACKAGE_DETECTION_ENABLED\" INTEGER NOT NULL ,\"BABY_CRYING_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"PET_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"BARK_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"MEOW_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"GLASS_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"ALARM_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"VEHICLE_DETECTION_SENSITIVITY\" INTEGER NOT NULL ,\"SENSITIVITY\" INTEGER NOT NULL ,\"HUMAN_DETECT_SENSITIVITY\" INTEGER NOT NULL ,\"ALARM_ENABLED\" INTEGER NOT NULL ,\"ALARM_SOUND_ENABLED\" INTEGER NOT NULL ,\"ALARM_LIGHT_ENABLED\" INTEGER NOT NULL ,\"SCHEDULE_ENABLED\" INTEGER NOT NULL ,\"ALARM_SOUND_TYPE\" TEXT,\"ALARM_SOUND_VOLUME\" TEXT,\"ALARM_DURATION_NO_BATTERY\" INTEGER NOT NULL ,\"ALARM_TYPE_LIST\" TEXT,\"ALARM_LIGHT_TYPE\" TEXT,\"ALARM_SOUND_DURATION\" INTEGER NOT NULL ,\"ALARM_START_HOUR\" INTEGER NOT NULL ,\"ALARM_START_MINUTE\" INTEGER NOT NULL ,\"ALARM_END_HOUR\" INTEGER NOT NULL ,\"ALARM_END_MINUTE\" INTEGER NOT NULL ,\"ALARM_DAYS\" INTEGER NOT NULL ,\"MSG_PUSH_NOTIFICATION_ENABLED\" INTEGER NOT NULL ,\"MSG_PUSH_RICH_NOTIFICATION_ENABLED\" INTEGER NOT NULL ,\"MSG_PUSH_SCHEDULE_ENABLED\" INTEGER NOT NULL ,\"MSG_PUSH_START_HOUR\" INTEGER NOT NULL ,\"MSG_PUSH_START_MINUTE\" INTEGER NOT NULL ,\"MSG_PUSH_END_HOUR\" INTEGER NOT NULL ,\"MSG_PUSH_END_MINUTE\" INTEGER NOT NULL ,\"MSG_PUSH_DAYS\" INTEGER NOT NULL ,\"REGION_LIST\" TEXT NOT NULL ,\"PUSH_EVENT_ITEM_LIST\" TEXT NOT NULL ,\"TAMPER_DETECTION_ENABLED\" INTEGER NOT NULL ,\"AREA_INTRUSION_DETECTION_ENABLED\" INTEGER NOT NULL ,\"LINE_CROSSING_DETECTION_ENABLED\" INTEGER NOT NULL ,\"TAMPER_SENSITIVITY\" TEXT,\"AREA_INTRUSION_REGION_LIST\" TEXT,\"AREA_INTRUSION_ARM_SCHEDULE_INFO\" TEXT,\"LINE_CROSSING_REGION_LIST\" TEXT,\"LINE_CROSSING_ARM_SCHEDULE_INFO\" TEXT);");
        database.execSQL("CREATE UNIQUE INDEX " + str + "IDX_MODE_SETTING_INFO_DEVICE_ID_MD5_IN_HOME_MODE ON \"MODE_SETTING_INFO\" (\"DEVICE_ID_MD5\" ASC,\"IN_HOME_MODE\" ASC);");
    }

    public static void d(Database database, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z11 ? "IF EXISTS " : "");
        sb2.append("\"MODE_SETTING_INFO\"");
        database.execSQL(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void bindValues(SQLiteStatement sQLiteStatement, e eVar) {
        sQLiteStatement.clearBindings();
        String strZ = eVar.z();
        if (strZ != null) {
            sQLiteStatement.bindString(1, strZ);
        }
        sQLiteStatement.bindLong(2, eVar.H() ? 1L : 0L);
        sQLiteStatement.bindLong(3, eVar.W() ? 1L : 0L);
        sQLiteStatement.bindLong(4, eVar.y() ? 1L : 0L);
        sQLiteStatement.bindLong(5, eVar.G() ? 1L : 0L);
        sQLiteStatement.bindLong(6, eVar.u() ? 1L : 0L);
        sQLiteStatement.bindLong(7, eVar.F() ? 1L : 0L);
        sQLiteStatement.bindLong(8, eVar.g0() ? 1L : 0L);
        sQLiteStatement.bindLong(9, eVar.Y() ? 1L : 0L);
        sQLiteStatement.bindLong(10, eVar.w() ? 1L : 0L);
        sQLiteStatement.bindLong(11, eVar.L() ? 1L : 0L);
        sQLiteStatement.bindLong(12, eVar.B() ? 1L : 0L);
        sQLiteStatement.bindLong(13, eVar.c() ? 1L : 0L);
        sQLiteStatement.bindLong(14, eVar.h0() ? 1L : 0L);
        sQLiteStatement.bindLong(15, eVar.A() ? 1L : 0L);
        sQLiteStatement.bindLong(16, eVar.D() ? 1L : 0L);
        sQLiteStatement.bindLong(17, eVar.X() ? 1L : 0L);
        sQLiteStatement.bindLong(18, eVar.v());
        sQLiteStatement.bindLong(19, eVar.Z());
        sQLiteStatement.bindLong(20, eVar.x());
        sQLiteStatement.bindLong(21, eVar.M());
        sQLiteStatement.bindLong(22, eVar.C());
        sQLiteStatement.bindLong(23, eVar.d());
        sQLiteStatement.bindLong(24, eVar.i0());
        sQLiteStatement.bindLong(25, eVar.d0());
        sQLiteStatement.bindLong(26, eVar.E());
        sQLiteStatement.bindLong(27, eVar.f() ? 1L : 0L);
        sQLiteStatement.bindLong(28, eVar.l() ? 1L : 0L);
        sQLiteStatement.bindLong(29, eVar.i() ? 1L : 0L);
        sQLiteStatement.bindLong(30, eVar.c0() ? 1L : 0L);
        String strM = eVar.m();
        if (strM != null) {
            sQLiteStatement.bindString(31, strM);
        }
        String strN = eVar.n();
        if (strN != null) {
            sQLiteStatement.bindString(32, strN);
        }
        sQLiteStatement.bindLong(33, eVar.e());
        ArrayList<e.a> arrayListQ = eVar.q();
        if (arrayListQ != null) {
            sQLiteStatement.bindString(34, this.f69963a.convertToDatabaseValue(arrayListQ));
        }
        String strJ = eVar.j();
        if (strJ != null) {
            sQLiteStatement.bindString(35, strJ);
        }
        sQLiteStatement.bindLong(36, eVar.k());
        sQLiteStatement.bindLong(37, eVar.o());
        sQLiteStatement.bindLong(38, eVar.p());
        sQLiteStatement.bindLong(39, eVar.g());
        sQLiteStatement.bindLong(40, eVar.h());
        sQLiteStatement.bindLong(41, eVar.b());
        sQLiteStatement.bindLong(42, eVar.R() ? 1L : 0L);
        sQLiteStatement.bindLong(43, eVar.S() ? 1L : 0L);
        sQLiteStatement.bindLong(44, eVar.T() ? 1L : 0L);
        sQLiteStatement.bindLong(45, eVar.U());
        sQLiteStatement.bindLong(46, eVar.V());
        sQLiteStatement.bindLong(47, eVar.P());
        sQLiteStatement.bindLong(48, eVar.Q());
        sQLiteStatement.bindLong(49, eVar.O());
        sQLiteStatement.bindString(50, this.f69964b.convertToDatabaseValue(eVar.b0()));
        sQLiteStatement.bindString(51, this.f69965c.convertToDatabaseValue(eVar.a0()));
        sQLiteStatement.bindLong(52, eVar.e0() ? 1L : 0L);
        sQLiteStatement.bindLong(53, eVar.s() ? 1L : 0L);
        sQLiteStatement.bindLong(54, eVar.J() ? 1L : 0L);
        String strF0 = eVar.f0();
        if (strF0 != null) {
            sQLiteStatement.bindString(55, strF0);
        }
        List<e.C0418e> listT = eVar.t();
        if (listT != null) {
            sQLiteStatement.bindString(56, this.f69966d.convertToDatabaseValue(listT));
        }
        e.b bVarR = eVar.r();
        if (bVarR != null) {
            sQLiteStatement.bindString(57, this.f69967e.convertToDatabaseValue(bVarR));
        }
        List<e.c> listK = eVar.K();
        if (listK != null) {
            sQLiteStatement.bindString(58, this.f69968f.convertToDatabaseValue(listK));
        }
        e.b bVarI = eVar.I();
        if (bVarI != null) {
            sQLiteStatement.bindString(59, this.f69969g.convertToDatabaseValue(bVarI));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void bindValues(DatabaseStatement databaseStatement, e eVar) {
        databaseStatement.clearBindings();
        String strZ = eVar.z();
        if (strZ != null) {
            databaseStatement.bindString(1, strZ);
        }
        databaseStatement.bindLong(2, eVar.H() ? 1L : 0L);
        databaseStatement.bindLong(3, eVar.W() ? 1L : 0L);
        databaseStatement.bindLong(4, eVar.y() ? 1L : 0L);
        databaseStatement.bindLong(5, eVar.G() ? 1L : 0L);
        databaseStatement.bindLong(6, eVar.u() ? 1L : 0L);
        databaseStatement.bindLong(7, eVar.F() ? 1L : 0L);
        databaseStatement.bindLong(8, eVar.g0() ? 1L : 0L);
        databaseStatement.bindLong(9, eVar.Y() ? 1L : 0L);
        databaseStatement.bindLong(10, eVar.w() ? 1L : 0L);
        databaseStatement.bindLong(11, eVar.L() ? 1L : 0L);
        databaseStatement.bindLong(12, eVar.B() ? 1L : 0L);
        databaseStatement.bindLong(13, eVar.c() ? 1L : 0L);
        databaseStatement.bindLong(14, eVar.h0() ? 1L : 0L);
        databaseStatement.bindLong(15, eVar.A() ? 1L : 0L);
        databaseStatement.bindLong(16, eVar.D() ? 1L : 0L);
        databaseStatement.bindLong(17, eVar.X() ? 1L : 0L);
        databaseStatement.bindLong(18, eVar.v());
        databaseStatement.bindLong(19, eVar.Z());
        databaseStatement.bindLong(20, eVar.x());
        databaseStatement.bindLong(21, eVar.M());
        databaseStatement.bindLong(22, eVar.C());
        databaseStatement.bindLong(23, eVar.d());
        databaseStatement.bindLong(24, eVar.i0());
        databaseStatement.bindLong(25, eVar.d0());
        databaseStatement.bindLong(26, eVar.E());
        databaseStatement.bindLong(27, eVar.f() ? 1L : 0L);
        databaseStatement.bindLong(28, eVar.l() ? 1L : 0L);
        databaseStatement.bindLong(29, eVar.i() ? 1L : 0L);
        databaseStatement.bindLong(30, eVar.c0() ? 1L : 0L);
        String strM = eVar.m();
        if (strM != null) {
            databaseStatement.bindString(31, strM);
        }
        String strN = eVar.n();
        if (strN != null) {
            databaseStatement.bindString(32, strN);
        }
        databaseStatement.bindLong(33, eVar.e());
        ArrayList<e.a> arrayListQ = eVar.q();
        if (arrayListQ != null) {
            databaseStatement.bindString(34, this.f69963a.convertToDatabaseValue(arrayListQ));
        }
        String strJ = eVar.j();
        if (strJ != null) {
            databaseStatement.bindString(35, strJ);
        }
        databaseStatement.bindLong(36, eVar.k());
        databaseStatement.bindLong(37, eVar.o());
        databaseStatement.bindLong(38, eVar.p());
        databaseStatement.bindLong(39, eVar.g());
        databaseStatement.bindLong(40, eVar.h());
        databaseStatement.bindLong(41, eVar.b());
        databaseStatement.bindLong(42, eVar.R() ? 1L : 0L);
        databaseStatement.bindLong(43, eVar.S() ? 1L : 0L);
        databaseStatement.bindLong(44, eVar.T() ? 1L : 0L);
        databaseStatement.bindLong(45, eVar.U());
        databaseStatement.bindLong(46, eVar.V());
        databaseStatement.bindLong(47, eVar.P());
        databaseStatement.bindLong(48, eVar.Q());
        databaseStatement.bindLong(49, eVar.O());
        databaseStatement.bindString(50, this.f69964b.convertToDatabaseValue(eVar.b0()));
        databaseStatement.bindString(51, this.f69965c.convertToDatabaseValue(eVar.a0()));
        databaseStatement.bindLong(52, eVar.e0() ? 1L : 0L);
        databaseStatement.bindLong(53, eVar.s() ? 1L : 0L);
        databaseStatement.bindLong(54, eVar.J() ? 1L : 0L);
        String strF0 = eVar.f0();
        if (strF0 != null) {
            databaseStatement.bindString(55, strF0);
        }
        List<e.C0418e> listT = eVar.t();
        if (listT != null) {
            databaseStatement.bindString(56, this.f69966d.convertToDatabaseValue(listT));
        }
        e.b bVarR = eVar.r();
        if (bVarR != null) {
            databaseStatement.bindString(57, this.f69967e.convertToDatabaseValue(bVarR));
        }
        List<e.c> listK = eVar.K();
        if (listK != null) {
            databaseStatement.bindString(58, this.f69968f.convertToDatabaseValue(listK));
        }
        e.b bVarI = eVar.I();
        if (bVarI != null) {
            databaseStatement.bindString(59, this.f69969g.convertToDatabaseValue(bVarI));
        }
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void getKey(e eVar) {
        return null;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean hasKey(e eVar) {
        return false;
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e readEntity(Cursor cursor, int i11) {
        int i12 = i11 + 0;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        boolean z11 = cursor.getShort(i11 + 1) != 0;
        boolean z12 = cursor.getShort(i11 + 2) != 0;
        boolean z13 = cursor.getShort(i11 + 3) != 0;
        boolean z14 = cursor.getShort(i11 + 4) != 0;
        boolean z15 = cursor.getShort(i11 + 5) != 0;
        boolean z16 = cursor.getShort(i11 + 6) != 0;
        boolean z17 = cursor.getShort(i11 + 7) != 0;
        boolean z18 = cursor.getShort(i11 + 8) != 0;
        boolean z19 = cursor.getShort(i11 + 9) != 0;
        boolean z21 = cursor.getShort(i11 + 10) != 0;
        boolean z22 = cursor.getShort(i11 + 11) != 0;
        boolean z23 = cursor.getShort(i11 + 12) != 0;
        boolean z24 = cursor.getShort(i11 + 13) != 0;
        boolean z25 = cursor.getShort(i11 + 14) != 0;
        boolean z26 = cursor.getShort(i11 + 15) != 0;
        boolean z27 = cursor.getShort(i11 + 16) != 0;
        int i13 = cursor.getInt(i11 + 17);
        int i14 = cursor.getInt(i11 + 18);
        int i15 = cursor.getInt(i11 + 19);
        int i16 = cursor.getInt(i11 + 20);
        int i17 = cursor.getInt(i11 + 21);
        int i18 = cursor.getInt(i11 + 22);
        int i19 = cursor.getInt(i11 + 23);
        int i21 = cursor.getInt(i11 + 24);
        int i22 = cursor.getInt(i11 + 25);
        boolean z28 = cursor.getShort(i11 + 26) != 0;
        boolean z29 = cursor.getShort(i11 + 27) != 0;
        boolean z31 = cursor.getShort(i11 + 28) != 0;
        boolean z32 = cursor.getShort(i11 + 29) != 0;
        int i23 = i11 + 30;
        String string2 = cursor.isNull(i23) ? null : cursor.getString(i23);
        int i24 = i11 + 31;
        String string3 = cursor.isNull(i24) ? null : cursor.getString(i24);
        int i25 = cursor.getInt(i11 + 32);
        int i26 = i11 + 33;
        ArrayList<e.a> arrayListConvertToEntityProperty = cursor.isNull(i26) ? null : this.f69963a.convertToEntityProperty(cursor.getString(i26));
        int i27 = i11 + 34;
        String string4 = cursor.isNull(i27) ? null : cursor.getString(i27);
        int i28 = cursor.getInt(i11 + 35);
        int i29 = cursor.getInt(i11 + 36);
        int i31 = cursor.getInt(i11 + 37);
        int i32 = cursor.getInt(i11 + 38);
        int i33 = cursor.getInt(i11 + 39);
        int i34 = cursor.getInt(i11 + 40);
        boolean z33 = cursor.getShort(i11 + 41) != 0;
        boolean z34 = cursor.getShort(i11 + 42) != 0;
        boolean z35 = cursor.getShort(i11 + 43) != 0;
        int i35 = cursor.getInt(i11 + 44);
        int i36 = cursor.getInt(i11 + 45);
        int i37 = cursor.getInt(i11 + 46);
        int i38 = cursor.getInt(i11 + 47);
        int i39 = cursor.getInt(i11 + 48);
        List<e.C0418e> listConvertToEntityProperty = this.f69964b.convertToEntityProperty(cursor.getString(i11 + 49));
        List<e.d> listConvertToEntityProperty2 = this.f69965c.convertToEntityProperty(cursor.getString(i11 + 50));
        boolean z36 = cursor.getShort(i11 + 51) != 0;
        boolean z37 = cursor.getShort(i11 + 52) != 0;
        boolean z38 = cursor.getShort(i11 + 53) != 0;
        int i41 = i11 + 54;
        String string5 = cursor.isNull(i41) ? null : cursor.getString(i41);
        int i42 = i11 + 55;
        List<e.C0418e> listConvertToEntityProperty3 = cursor.isNull(i42) ? null : this.f69966d.convertToEntityProperty(cursor.getString(i42));
        int i43 = i11 + 56;
        e.b bVarConvertToEntityProperty = cursor.isNull(i43) ? null : this.f69967e.convertToEntityProperty(cursor.getString(i43));
        int i44 = i11 + 57;
        List<e.c> listConvertToEntityProperty4 = cursor.isNull(i44) ? null : this.f69968f.convertToEntityProperty(cursor.getString(i44));
        int i45 = i11 + 58;
        return new e(string, z11, z12, z13, z14, z15, z16, z17, z18, z19, z21, z22, z23, z24, z25, z26, z27, i13, i14, i15, i16, i17, i18, i19, i21, i22, z28, z29, z31, z32, string2, string3, i25, arrayListConvertToEntityProperty, string4, i28, i29, i31, i32, i33, i34, z33, z34, z35, i35, i36, i37, i38, i39, listConvertToEntityProperty, listConvertToEntityProperty2, z36, z37, z38, string5, listConvertToEntityProperty3, bVarConvertToEntityProperty, listConvertToEntityProperty4, cursor.isNull(i45) ? null : this.f69969g.convertToEntityProperty(cursor.getString(i45)));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readEntity(Cursor cursor, e eVar, int i11) {
        int i12 = i11 + 0;
        eVar.K0(cursor.isNull(i12) ? null : cursor.getString(i12));
        eVar.S0(cursor.getShort(i11 + 1) != 0);
        eVar.g1(cursor.getShort(i11 + 2) != 0);
        eVar.J0(cursor.getShort(i11 + 3) != 0);
        eVar.R0(cursor.getShort(i11 + 4) != 0);
        eVar.F0(cursor.getShort(i11 + 5) != 0);
        eVar.Q0(cursor.getShort(i11 + 6) != 0);
        eVar.q1(cursor.getShort(i11 + 7) != 0);
        eVar.i1(cursor.getShort(i11 + 8) != 0);
        eVar.H0(cursor.getShort(i11 + 9) != 0);
        eVar.W0(cursor.getShort(i11 + 10) != 0);
        eVar.M0(cursor.getShort(i11 + 11) != 0);
        eVar.n0(cursor.getShort(i11 + 12) != 0);
        eVar.r1(cursor.getShort(i11 + 13) != 0);
        eVar.L0(cursor.getShort(i11 + 14) != 0);
        eVar.O0(cursor.getShort(i11 + 15) != 0);
        eVar.h1(cursor.getShort(i11 + 16) != 0);
        eVar.G0(cursor.getInt(i11 + 17));
        eVar.j1(cursor.getInt(i11 + 18));
        eVar.I0(cursor.getInt(i11 + 19));
        eVar.X0(cursor.getInt(i11 + 20));
        eVar.N0(cursor.getInt(i11 + 21));
        eVar.o0(cursor.getInt(i11 + 22));
        eVar.s1(cursor.getInt(i11 + 23));
        eVar.n1(cursor.getInt(i11 + 24));
        eVar.P0(cursor.getInt(i11 + 25));
        eVar.q0(cursor.getShort(i11 + 26) != 0);
        eVar.w0(cursor.getShort(i11 + 27) != 0);
        eVar.t0(cursor.getShort(i11 + 28) != 0);
        eVar.m1(cursor.getShort(i11 + 29) != 0);
        int i13 = i11 + 30;
        eVar.x0(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i11 + 31;
        eVar.y0(cursor.isNull(i14) ? null : cursor.getString(i14));
        eVar.p0(cursor.getInt(i11 + 32));
        int i15 = i11 + 33;
        eVar.B0(cursor.isNull(i15) ? null : this.f69963a.convertToEntityProperty(cursor.getString(i15)));
        int i16 = i11 + 34;
        eVar.u0(cursor.isNull(i16) ? null : cursor.getString(i16));
        eVar.v0(cursor.getInt(i11 + 35));
        eVar.z0(cursor.getInt(i11 + 36));
        eVar.A0(cursor.getInt(i11 + 37));
        eVar.r0(cursor.getInt(i11 + 38));
        eVar.s0(cursor.getInt(i11 + 39));
        eVar.m0(cursor.getInt(i11 + 40));
        eVar.b1(cursor.getShort(i11 + 41) != 0);
        eVar.c1(cursor.getShort(i11 + 42) != 0);
        eVar.d1(cursor.getShort(i11 + 43) != 0);
        eVar.e1(cursor.getInt(i11 + 44));
        eVar.f1(cursor.getInt(i11 + 45));
        eVar.Z0(cursor.getInt(i11 + 46));
        eVar.a1(cursor.getInt(i11 + 47));
        eVar.Y0(cursor.getInt(i11 + 48));
        eVar.l1(this.f69964b.convertToEntityProperty(cursor.getString(i11 + 49)));
        eVar.k1(this.f69965c.convertToEntityProperty(cursor.getString(i11 + 50)));
        eVar.o1(cursor.getShort(i11 + 51) != 0);
        eVar.D0(cursor.getShort(i11 + 52) != 0);
        eVar.U0(cursor.getShort(i11 + 53) != 0);
        int i17 = i11 + 54;
        eVar.p1(cursor.isNull(i17) ? null : cursor.getString(i17));
        int i18 = i11 + 55;
        eVar.E0(cursor.isNull(i18) ? null : this.f69966d.convertToEntityProperty(cursor.getString(i18)));
        int i19 = i11 + 56;
        eVar.C0(cursor.isNull(i19) ? null : this.f69967e.convertToEntityProperty(cursor.getString(i19)));
        int i21 = i11 + 57;
        eVar.V0(cursor.isNull(i21) ? null : this.f69968f.convertToEntityProperty(cursor.getString(i21)));
        int i22 = i11 + 58;
        eVar.T0(cursor.isNull(i22) ? null : this.f69969g.convertToEntityProperty(cursor.getString(i22)));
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
    public final Void updateKeyAfterInsert(e eVar, long j11) {
        return null;
    }
}
