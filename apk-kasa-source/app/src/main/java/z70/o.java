package z70;

import android.util.Log;
import com.tplink.libtpmediaother.database.model.DeviceInfoDao;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpmediaother.database.model.FileMemoryInfoDao;
import com.tplink.libtpmediaother.database.model.KasaModeSettingInfoDao;
import com.tplink.libtpmediaother.database.model.ModeSettingInfoDao;
import java.io.File;
import java.util.List;
import org.greenrobot.greendao.query.WhereCondition;

/* JADX INFO: compiled from: DaoStoreUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f93678a = "o";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(DeviceInfoDao deviceInfoDao, String str, h80.b bVar) {
        com.tplink.libtpmediaother.database.model.c cVarLoad = deviceInfoDao.load(str);
        if (cVarLoad != null) {
            bVar.a(cVarLoad);
            deviceInfoDao.update(cVarLoad);
        } else {
            com.tplink.libtpmediaother.database.model.c cVar = new com.tplink.libtpmediaother.database.model.c();
            cVar.r(str);
            bVar.a(cVar);
            deviceInfoDao.insertOrReplace(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(KasaModeSettingInfoDao kasaModeSettingInfoDao, String str, boolean z11, h80.b bVar) {
        List<com.tplink.libtpmediaother.database.model.d> list = kasaModeSettingInfoDao.queryBuilder().where(KasaModeSettingInfoDao.Properties.DeviceIdMD5.eq(str), KasaModeSettingInfoDao.Properties.InHomeMode.eq(Boolean.valueOf(z11))).list();
        com.tplink.libtpmediaother.database.model.d dVarA = list.size() > 0 ? list.get(0) : null;
        if (dVarA == null) {
            dVarA = com.tplink.libtpmediaother.database.model.d.a(str, z11);
        }
        bVar.a(dVarA);
        kasaModeSettingInfoDao.insertOrReplace(dVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(ModeSettingInfoDao modeSettingInfoDao, String str, boolean z11, h80.b bVar) {
        List<com.tplink.libtpmediaother.database.model.e> list = modeSettingInfoDao.queryBuilder().where(ModeSettingInfoDao.Properties.DeviceIdMD5.eq(str), ModeSettingInfoDao.Properties.InHomeMode.eq(Boolean.valueOf(z11))).list();
        com.tplink.libtpmediaother.database.model.e eVarA = list.size() > 0 ? list.get(0) : null;
        if (eVarA == null) {
            eVarA = com.tplink.libtpmediaother.database.model.e.a(str, z11);
        }
        bVar.a(eVarA);
        modeSettingInfoDao.insertOrReplace(eVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(long j11, FileMemoryInfoDao fileMemoryInfoDao, h80.b bVar) {
        String strValueOf = String.valueOf(j11);
        FileMemoryInfo fileMemoryInfoLoad = fileMemoryInfoDao.load(strValueOf);
        if (fileMemoryInfoLoad != null) {
            bVar.a(fileMemoryInfoLoad);
            fileMemoryInfoDao.update(fileMemoryInfoLoad);
        } else {
            FileMemoryInfo fileMemoryInfo = new FileMemoryInfo();
            fileMemoryInfo.C(strValueOf);
            bVar.a(fileMemoryInfo);
            fileMemoryInfoDao.insertOrReplace(fileMemoryInfo);
        }
    }

    private static void E(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th2) {
            qb0.a.f(f93678a, Log.getStackTraceString(th2));
        }
    }

    public static void F(final String str, final h80.b<com.tplink.libtpmediaother.database.model.c> bVar) {
        final DeviceInfoDao deviceInfoDaoA = d.a().a();
        E(new Runnable() { // from class: z70.k
            @Override // java.lang.Runnable
            public final void run() {
                o.A(deviceInfoDaoA, str, bVar);
            }
        });
    }

    public static void G(final String str, final boolean z11, final h80.b<com.tplink.libtpmediaother.database.model.d> bVar) {
        final KasaModeSettingInfoDao kasaModeSettingInfoDaoC = d.a().c();
        E(new Runnable() { // from class: z70.j
            @Override // java.lang.Runnable
            public final void run() {
                o.B(kasaModeSettingInfoDaoC, str, z11, bVar);
            }
        });
    }

    public static void H(final String str, final boolean z11, final h80.b<com.tplink.libtpmediaother.database.model.e> bVar) {
        final ModeSettingInfoDao modeSettingInfoDaoD = d.a().d();
        E(new Runnable() { // from class: z70.h
            @Override // java.lang.Runnable
            public final void run() {
                o.C(modeSettingInfoDaoD, str, z11, bVar);
            }
        });
    }

    public static void I(final long j11, final h80.b<FileMemoryInfo> bVar) {
        final FileMemoryInfoDao fileMemoryInfoDaoB = d.a().b();
        E(new Runnable() { // from class: z70.m
            @Override // java.lang.Runnable
            public final void run() {
                o.D(j11, fileMemoryInfoDaoB, bVar);
            }
        });
    }

    public static boolean k(String str) {
        return !d.a().b().queryBuilder().where(FileMemoryInfoDao.Properties.FileAbsolutePath.eq(str), new WhereCondition[0]).list().isEmpty();
    }

    private static void l(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void m(final long j11, final h80.b<FileMemoryInfo> bVar) {
        final FileMemoryInfoDao fileMemoryInfoDaoB = d.a().b();
        E(new Runnable() { // from class: z70.n
            @Override // java.lang.Runnable
            public final void run() {
                o.v(j11, fileMemoryInfoDaoB, bVar);
            }
        });
    }

    public static void n(final String str, final h80.b<FileMemoryInfo> bVar) {
        final FileMemoryInfoDao fileMemoryInfoDaoB = d.a().b();
        E(new Runnable() { // from class: z70.f
            @Override // java.lang.Runnable
            public final void run() {
                o.u(fileMemoryInfoDaoB, str, bVar);
            }
        });
    }

    public static void o(String str) {
        n(str, null);
    }

    public static void p(final String str, final h80.b<com.tplink.libtpmediaother.database.model.c> bVar) {
        final DeviceInfoDao deviceInfoDaoA = d.a().a();
        E(new Runnable() { // from class: z70.e
            @Override // java.lang.Runnable
            public final void run() {
                o.w(deviceInfoDaoA, str, bVar);
            }
        });
    }

    public static com.tplink.libtpmediaother.database.model.c q(String str) {
        com.tplink.libtpmediaother.database.model.c cVarLoad = d.a().a().load(str);
        if (cVarLoad != null) {
            return cVarLoad;
        }
        com.tplink.libtpmediaother.database.model.c cVar = new com.tplink.libtpmediaother.database.model.c();
        cVar.r(str);
        return cVar;
    }

    public static void r(final String str, final boolean z11, final h80.b<com.tplink.libtpmediaother.database.model.d> bVar) {
        final KasaModeSettingInfoDao kasaModeSettingInfoDaoC = d.a().c();
        E(new Runnable() { // from class: z70.l
            @Override // java.lang.Runnable
            public final void run() {
                o.x(kasaModeSettingInfoDaoC, str, z11, bVar);
            }
        });
    }

    public static void s(final String str, final boolean z11, final h80.b<com.tplink.libtpmediaother.database.model.e> bVar) {
        final ModeSettingInfoDao modeSettingInfoDaoD = d.a().d();
        E(new Runnable() { // from class: z70.g
            @Override // java.lang.Runnable
            public final void run() {
                o.y(modeSettingInfoDaoD, str, z11, bVar);
            }
        });
    }

    public static void t(final h80.b<FileMemoryInfo> bVar) {
        final FileMemoryInfoDao fileMemoryInfoDaoB = d.a().b();
        E(new Runnable() { // from class: z70.i
            @Override // java.lang.Runnable
            public final void run() {
                o.z(bVar, fileMemoryInfoDaoB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(FileMemoryInfoDao fileMemoryInfoDao, String str, h80.b bVar) {
        List<FileMemoryInfo> list = fileMemoryInfoDao.queryBuilder().where(FileMemoryInfoDao.Properties.FileAbsolutePath.eq(str), new WhereCondition[0]).list();
        FileMemoryInfo fileMemoryInfo = list.size() > 0 ? list.get(0) : null;
        if (fileMemoryInfo != null) {
            if (bVar != null) {
                bVar.a(fileMemoryInfo);
            }
            fileMemoryInfoDao.delete(fileMemoryInfo);
            if (new File(str).exists()) {
                l(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(long j11, FileMemoryInfoDao fileMemoryInfoDao, h80.b bVar) {
        FileMemoryInfo fileMemoryInfoLoad = fileMemoryInfoDao.load(String.valueOf(j11));
        if (fileMemoryInfoLoad != null) {
            if (bVar != null) {
                bVar.a(fileMemoryInfoLoad);
            }
            fileMemoryInfoDao.delete(fileMemoryInfoLoad);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(DeviceInfoDao deviceInfoDao, String str, h80.b bVar) {
        com.tplink.libtpmediaother.database.model.c cVarLoad = deviceInfoDao.load(str);
        if (cVarLoad == null) {
            cVarLoad = new com.tplink.libtpmediaother.database.model.c();
            cVarLoad.r(str);
        }
        bVar.a(cVarLoad);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(KasaModeSettingInfoDao kasaModeSettingInfoDao, String str, boolean z11, h80.b bVar) {
        List<com.tplink.libtpmediaother.database.model.d> list = kasaModeSettingInfoDao.queryBuilder().where(KasaModeSettingInfoDao.Properties.DeviceIdMD5.eq(str), KasaModeSettingInfoDao.Properties.InHomeMode.eq(Boolean.valueOf(z11))).list();
        com.tplink.libtpmediaother.database.model.d dVarA = list.size() > 0 ? list.get(0) : null;
        if (dVarA == null) {
            dVarA = com.tplink.libtpmediaother.database.model.d.a(str, z11);
        }
        bVar.a(dVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(ModeSettingInfoDao modeSettingInfoDao, String str, boolean z11, h80.b bVar) {
        List<com.tplink.libtpmediaother.database.model.e> list = modeSettingInfoDao.queryBuilder().where(ModeSettingInfoDao.Properties.DeviceIdMD5.eq(str), ModeSettingInfoDao.Properties.InHomeMode.eq(Boolean.valueOf(z11))).list();
        com.tplink.libtpmediaother.database.model.e eVarA = list.size() > 0 ? list.get(0) : null;
        if (eVarA == null) {
            eVarA = com.tplink.libtpmediaother.database.model.e.a(str, z11);
        }
        bVar.a(eVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(h80.b bVar, FileMemoryInfoDao fileMemoryInfoDao) {
        FileMemoryInfo fileMemoryInfo = new FileMemoryInfo();
        bVar.a(fileMemoryInfo);
        fileMemoryInfoDao.insertOrReplace(fileMemoryInfo);
    }
}
