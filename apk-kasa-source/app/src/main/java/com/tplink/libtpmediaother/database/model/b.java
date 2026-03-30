package com.tplink.libtpmediaother.database.model;

import java.util.Map;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

/* JADX INFO: compiled from: DaoSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends AbstractDaoSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DaoConfig f69970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DaoConfig f69971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DaoConfig f69972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DaoConfig f69973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DeviceInfoDao f69974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileMemoryInfoDao f69975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final KasaModeSettingInfoDao f69976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ModeSettingInfoDao f69977h;

    public b(Database database, IdentityScopeType identityScopeType, Map<Class<? extends AbstractDao<?, ?>>, DaoConfig> map) {
        super(database);
        DaoConfig daoConfigM167clone = map.get(DeviceInfoDao.class).clone();
        this.f69970a = daoConfigM167clone;
        daoConfigM167clone.initIdentityScope(identityScopeType);
        DaoConfig daoConfigM167clone2 = map.get(FileMemoryInfoDao.class).clone();
        this.f69971b = daoConfigM167clone2;
        daoConfigM167clone2.initIdentityScope(identityScopeType);
        DaoConfig daoConfigM167clone3 = map.get(KasaModeSettingInfoDao.class).clone();
        this.f69972c = daoConfigM167clone3;
        daoConfigM167clone3.initIdentityScope(identityScopeType);
        DaoConfig daoConfigM167clone4 = map.get(ModeSettingInfoDao.class).clone();
        this.f69973d = daoConfigM167clone4;
        daoConfigM167clone4.initIdentityScope(identityScopeType);
        DeviceInfoDao deviceInfoDao = new DeviceInfoDao(daoConfigM167clone, this);
        this.f69974e = deviceInfoDao;
        FileMemoryInfoDao fileMemoryInfoDao = new FileMemoryInfoDao(daoConfigM167clone2, this);
        this.f69975f = fileMemoryInfoDao;
        KasaModeSettingInfoDao kasaModeSettingInfoDao = new KasaModeSettingInfoDao(daoConfigM167clone3, this);
        this.f69976g = kasaModeSettingInfoDao;
        ModeSettingInfoDao modeSettingInfoDao = new ModeSettingInfoDao(daoConfigM167clone4, this);
        this.f69977h = modeSettingInfoDao;
        registerDao(c.class, deviceInfoDao);
        registerDao(FileMemoryInfo.class, fileMemoryInfoDao);
        registerDao(d.class, kasaModeSettingInfoDao);
        registerDao(e.class, modeSettingInfoDao);
    }

    public DeviceInfoDao a() {
        return this.f69974e;
    }

    public FileMemoryInfoDao b() {
        return this.f69975f;
    }

    public KasaModeSettingInfoDao c() {
        return this.f69976g;
    }

    public ModeSettingInfoDao d() {
        return this.f69977h;
    }
}
