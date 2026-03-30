package com.tplink.iot.view.home.dialog;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import java.util.List;
import lv.b;
import lv.c;
import lv.d;
import lv.e;
import lv.g;
import nt.f;

/* JADX INFO: compiled from: HomeDialogManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends kv.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile a f50783n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<Boolean> f50784f = new MutableLiveData<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<Boolean> f50785g = new MutableLiveData<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MutableLiveData<Integer> f50786h = new MutableLiveData<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<f> f50787i = new MediatorLiveData<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediatorLiveData<List<TPDiscoverDevice>> f50788j = new MediatorLiveData<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<Boolean> f50789k = new MutableLiveData<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableLiveData<Boolean> f50790l = new MutableLiveData<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MediatorLiveData<Boolean> f50791m = new MediatorLiveData<>();

    public static a g() {
        if (f50783n == null) {
            synchronized (a.class) {
                if (f50783n == null) {
                    f50783n = new a();
                }
            }
        }
        return f50783n;
    }

    public LiveData<Boolean> h() {
        return this.f50790l;
    }

    public MediatorLiveData<f> i() {
        this.f50787i.setValue(null);
        return this.f50787i;
    }

    public MutableLiveData<Boolean> j() {
        return this.f50785g;
    }

    public MediatorLiveData<List<TPDiscoverDevice>> k() {
        return this.f50788j;
    }

    public MediatorLiveData<Boolean> l() {
        return this.f50791m;
    }

    public LiveData<Boolean> m() {
        return this.f50784f;
    }

    public MutableLiveData<Integer> n() {
        return this.f50786h;
    }

    public void o() {
        e(new c(this.f50791m));
    }

    public void p() {
        e(new e(this.f50790l));
    }

    public void q(f fVar) {
        e(new d(this.f50787i, fVar));
    }

    public void r() {
        e(new b(this.f50785g));
    }

    public void s(List<TPDiscoverDevice> list) {
        e(new lv.a(this.f50788j, list));
    }

    public void t() {
        e(new lv.f(this.f50784f));
    }

    public void u(int i11) {
        e(new g(this.f50786h, i11));
    }
}
