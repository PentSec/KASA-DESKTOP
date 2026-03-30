package com.tplink.iot.viewmodel.home;

import android.text.TextUtils;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.iot.model.home.HomeCacheBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HomeCacheManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f58480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile g f58481e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediatorLiveData<nt.h> f58482a = new MediatorLiveData<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<Boolean> f58484c = new MutableLiveData<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f58483b = new b(u10.a.g().e().getEmail());

    /* JADX INFO: compiled from: HomeCacheManager.java */
    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<HomeCacheBean> f58485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<HomeCacheBean> f58486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<HomeCacheBean> f58487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<HomeCacheBean> f58488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<HomeCacheBean> f58489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<HomeCacheBean> f58490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f58491g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r10.d f58492h;

        /* JADX INFO: Access modifiers changed from: private */
        public nt.h f(boolean z11) {
            return new nt.h(this.f58487c, z11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b j() {
            this.f58485a.clear();
            this.f58486b.clear();
            if (com.tplink.iot.Utils.o.b(this.f58487c)) {
                return this;
            }
            for (HomeCacheBean homeCacheBean : this.f58487c) {
                if (homeCacheBean.isFavorite()) {
                    this.f58485a.add(homeCacheBean);
                } else {
                    this.f58486b.add(homeCacheBean);
                }
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b k() {
            if (com.tplink.iot.Utils.o.b(this.f58487c)) {
                this.f58492h.k(g.f58480d, "");
                return this;
            }
            this.f58492h.k(g.f58480d, xc0.b.i(this.f58487c));
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b l(List<LocalDeviceBean> list) {
            if (com.tplink.iot.Utils.o.b(list)) {
                this.f58492h.k(g.f58480d, "");
                return this;
            }
            this.f58487c.clear();
            for (LocalDeviceBean localDeviceBean : list) {
                if (localDeviceBean.k() != null) {
                    this.f58487c.add(localDeviceBean.k());
                }
            }
            this.f58492h.k(g.f58480d, xc0.b.i(this.f58487c));
            return this;
        }

        public b e() {
            this.f58491g = true;
            this.f58488d = com.tplink.iot.Utils.o.a(this.f58485a);
            this.f58489e = com.tplink.iot.Utils.o.a(this.f58486b);
            this.f58490f = com.tplink.iot.Utils.o.a(this.f58487c);
            return this;
        }

        public b g(List<nt.g> list) {
            if (com.tplink.iot.Utils.o.b(list)) {
                return this;
            }
            if (com.tplink.iot.Utils.o.b(this.f58487c)) {
                this.f58487c = new ArrayList();
            }
            this.f58487c.clear();
            for (int i11 = 0; i11 < list.size(); i11++) {
                nt.g gVar = list.get(i11);
                if (gVar instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                    localDeviceBean.A(i11);
                    if (localDeviceBean.k() != null) {
                        this.f58487c.add(localDeviceBean.k());
                    }
                }
            }
            return this;
        }

        public b h() {
            if (this.f58491g) {
                this.f58491g = false;
                this.f58485a.clear();
                this.f58485a.addAll(this.f58488d);
                this.f58486b.clear();
                this.f58486b.addAll(this.f58489e);
                this.f58487c.clear();
                this.f58487c.addAll(this.f58490f);
            }
            return this;
        }

        public b i(boolean z11, String str) {
            for (HomeCacheBean homeCacheBean : this.f58487c) {
                if (TextUtils.equals(homeCacheBean.getDeviceIdMD5(), str)) {
                    homeCacheBean.setNewDevice(z11);
                }
            }
            return this;
        }

        private b(String str) {
            this.f58485a = new ArrayList();
            this.f58486b = new ArrayList();
            this.f58487c = new ArrayList();
            this.f58488d = new ArrayList();
            this.f58489e = new ArrayList();
            this.f58490f = new ArrayList();
            this.f58492h = r10.d.H0();
            String unused = g.f58480d = "HOME_LIST" + str;
            this.f58487c = xc0.b.e(r10.d.H0().f(g.f58480d, ""), HomeCacheBean.class);
            j();
            qb0.a.e("get cache list-->" + r10.d.H0().f(g.f58480d, ""));
        }
    }

    private g() {
    }

    public static g g() {
        if (f58481e == null) {
            synchronized (g.class) {
                if (f58481e == null) {
                    f58481e = new g();
                }
            }
        }
        return f58481e;
    }

    public void c() {
        f58481e = null;
    }

    public MediatorLiveData<nt.h> d() {
        return this.f58482a;
    }

    public MutableLiveData<Boolean> e() {
        return this.f58484c;
    }

    public void f() {
        this.f58482a.postValue(this.f58483b.f(false));
    }

    public void h() {
        this.f58482a.postValue(this.f58483b.f(true));
    }

    public void i(List<nt.g> list, boolean z11) {
        this.f58482a.postValue(this.f58483b.g(list).j().k().f(z11));
    }

    public void j() {
        this.f58482a.postValue(this.f58483b.h().f(true));
    }

    public void k() {
        this.f58483b.e();
    }

    public void l(boolean z11, String str) {
        this.f58483b.i(z11, str).j().k();
        h();
    }

    public void m(boolean z11, String str) {
        this.f58483b.i(z11, str).j().k();
    }

    public void n(List<LocalDeviceBean> list) {
        this.f58483b.l(list).j();
    }

    public void o(List<LocalDeviceBean> list, boolean z11) {
        this.f58482a.postValue(this.f58483b.l(list).j().f(z11));
    }

    public void p(List<ShareDeviceResult> list) {
        boolean z11;
        if (list == null || list.isEmpty()) {
            z11 = false;
        } else {
            for (ShareDeviceResult shareDeviceResult : list) {
                if (shareDeviceResult.getExpired() != null && !shareDeviceResult.getExpired().booleanValue()) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        this.f58484c.postValue(Boolean.valueOf(z11));
    }
}
