package x70;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.libtpmediaother.database.model.ModeSettingInfoDao;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: compiled from: MigrationHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f92577a;

    private static Boolean a(Database database, String str) {
        Cursor cursorRawQuery = database.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='" + str + "'", null);
        return cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) > 0 ? Boolean.TRUE : Boolean.FALSE : Boolean.FALSE;
    }

    private void b(Database database, Class<? extends AbstractDao<?, ?>>... clsArr) {
        String strG;
        qb0.a.f("MigrationHelper", "generateTempTables\n");
        for (Class<? extends AbstractDao<?, ?>> cls : clsArr) {
            DaoConfig daoConfig = new DaoConfig(database, cls);
            String str = daoConfig.tablename;
            String strConcat = str.concat("_TEMP");
            if (a(database, str).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CREATE TABLE ");
                sb2.append(strConcat);
                sb2.append(" (");
                String str2 = "";
                int i11 = 0;
                while (true) {
                    Property[] propertyArr = daoConfig.properties;
                    if (i11 >= propertyArr.length) {
                        break;
                    }
                    String str3 = propertyArr[i11].columnName;
                    if (c(database, str).contains(str3)) {
                        arrayList.add(str3);
                        try {
                            strG = g(daoConfig.properties[i11].type);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            strG = null;
                        }
                        sb2.append(str2);
                        sb2.append(str3);
                        sb2.append(SSLClient.WHITE_SPACE);
                        sb2.append(strG);
                        if (daoConfig.properties[i11].primaryKey) {
                            sb2.append(" PRIMARY KEY");
                        }
                        str2 = SSLClient.COMMA;
                    }
                    i11++;
                }
                sb2.append(");");
                database.execSQL(sb2.toString());
                qb0.a.f("MigrationHelper", sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append("INSERT INTO ");
                sb3.append(strConcat);
                sb3.append(" (");
                sb3.append(TextUtils.join(SSLClient.COMMA, arrayList));
                sb3.append(") SELECT ");
                sb3.append(TextUtils.join(SSLClient.COMMA, arrayList));
                sb3.append(" FROM ");
                sb3.append(str);
                sb3.append(";");
                database.execSQL(sb3.toString());
                qb0.a.f("MigrationHelper", sb3.toString());
            }
        }
    }

    private List<String> c(Database database, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = database.rawQuery("SELECT * FROM " + str + " limit 1", null);
                if (cursorRawQuery != null) {
                    arrayList = new ArrayList(Arrays.asList(cursorRawQuery.getColumnNames()));
                }
            } catch (Exception e11) {
                qb0.a.f(str, e11.getMessage() + e11);
                e11.printStackTrace();
                if (cursorRawQuery != null) {
                }
            }
            return arrayList;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    private static Object d(Class<?> cls, String str, String str2, boolean z11) {
        if (ModeSettingInfoDao.TABLENAME.equals(str)) {
            if ("MSG_PUSH_START_HOUR".equals(str2)) {
                return " 9";
            }
            if ("MSG_PUSH_END_HOUR".equals(str2)) {
                return " 17";
            }
            if ("MSG_PUSH_DAYS".equals(str2)) {
                return " 127";
            }
            if ("ALARM_SOUND_VOLUME".equals(str2)) {
                return " 'medium'";
            }
            if ("ALARM_LIGHT_TYPE".equals(str2)) {
                return " 'flicker'";
            }
            if ("ALARM_SOUND_DURATION".equals(str2)) {
                return " 5";
            }
            if ("PET_DETECTION_ENABLED".equals(str2) || "VEHICLE_DETECTION_ENABLED".equals(str2)) {
                return " 0";
            }
        }
        return (cls.equals(Integer.TYPE) || cls.equals(Long.TYPE)) ? " 0" : (!cls.equals(String.class) && cls.equals(Boolean.TYPE)) ? " 0" : " ''";
    }

    public static b e() {
        if (f92577a == null) {
            f92577a = new b();
        }
        return f92577a;
    }

    private static Object f(Class<?> cls, String str, String str2) {
        if (ModeSettingInfoDao.TABLENAME.equals(str) && cls.equals(Integer.TYPE)) {
            if ("MSG_PUSH_START_HOUR".equals(str2)) {
                return " INTEGER DEFAULT 9";
            }
            if ("MSG_PUSH_END_HOUR".equals(str2)) {
                return " INTEGER DEFAULT 17";
            }
            if ("MSG_PUSH_DAYS".equals(str2)) {
                return " INTEGER DEFAULT 127";
            }
            if ("ALARM_SOUND_VOLUME".equals(str2)) {
                return " TEXT DEFAULT 'medium'";
            }
            if ("ALARM_LIGHT_TYPE".equals(str2)) {
                return " TEXT DEFAULT 'flicker'";
            }
            if ("ALARM_SOUND_DURATION".equals(str2)) {
                return " INTEGER DEFAULT 5";
            }
            if ("MOTION_DETECT_SENSITIVITY_V2".equals(str2)) {
                return " INTEGER DEFAULT 0";
            }
            if ("HUMAN_DETECT_SENSITIVITY".equals(str2)) {
                return " INTEGER DEFAULT 80";
            }
        }
        return cls.equals(Integer.TYPE) ? " INTEGER DEFAULT 0" : cls.equals(Long.TYPE) ? " Long DEFAULT 0" : (!cls.equals(String.class) && cls.equals(Boolean.TYPE)) ? " NUMERIC DEFAULT 0" : " TEXT";
    }

    private String g(Class<?> cls) throws Exception {
        if (cls.equals(String.class)) {
            return "TEXT";
        }
        if (cls.equals(Integer.class) || cls.equals(Integer.TYPE)) {
            return "INTEGER";
        }
        if (cls.equals(Long.class) || cls.equals(Long.TYPE)) {
            return "LONG";
        }
        if (cls.equals(Boolean.class) || cls.equals(Boolean.TYPE)) {
            return "BOOLEAN";
        }
        Exception exc = new Exception("MIGRATION HELPER - CLASS DOESN'T MATCH WITH THE CURRENT PARAMETERS".concat(" - Class: ").concat(cls.toString()));
        exc.printStackTrace();
        throw exc;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i(org.greenrobot.greendao.database.Database r18, java.lang.Class<? extends org.greenrobot.greendao.AbstractDao<?, ?>>... r19) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x70.b.i(org.greenrobot.greendao.database.Database, java.lang.Class[]):void");
    }

    public void h(Database database, Class<? extends AbstractDao<?, ?>>... clsArr) {
        b(database, clsArr);
        com.tplink.libtpmediaother.database.model.a.b(database, true);
        com.tplink.libtpmediaother.database.model.a.a(database, false);
        try {
            i(database, clsArr);
        } catch (Exception e11) {
            qb0.a.f("MigrationHelper", "db migrate fail");
            qb0.a.f("MigrationHelper", Log.getStackTraceString(e11));
        }
    }
}
