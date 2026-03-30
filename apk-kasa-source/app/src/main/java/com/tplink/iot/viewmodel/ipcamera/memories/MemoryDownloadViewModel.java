package com.tplink.iot.viewmodel.ipcamera.memories;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import py.k;
import qt.a;
import qt.b;

/* JADX INFO: loaded from: classes5.dex */
public class MemoryDownloadViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    k f58937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f58939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableInt f58940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f58941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediatorLiveData<a> f58942f;

    public MemoryDownloadViewModel(@NonNull Application application) {
        super(application);
        this.f58939c = new ObservableBoolean(false);
        this.f58940d = new ObservableInt(0);
        this.f58941e = new ObservableField<>();
        this.f58942f = new MediatorLiveData<>();
        k kVarK = k.k();
        this.f58937a = kVarK;
        this.f58942f.addSource(kVarK.l(), new Observer() { // from class: py.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f86798a.w((qt.a) obj);
            }
        });
    }

    private void q(List<a> list) {
        Iterator<a> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (4 == it.next().m()) {
                i11++;
            }
        }
        if (list.isEmpty()) {
            return;
        }
        this.f58940d.set((i11 * 100) / list.size());
        this.f58941e.set(i11 + " / " + list.size());
    }

    private List<a> u(List<a> list) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            if (4 != aVar.m()) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(a aVar) {
        this.f58942f.postValue(aVar);
    }

    public void A(String str) {
        this.f58938b = str;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f58942f.removeSource(this.f58937a.l());
    }

    public void p(a aVar) {
        this.f58937a.e(aVar);
    }

    public void r() {
        String str = this.f58938b;
        if (str != null) {
            List<a> listJ = this.f58937a.j(str);
            List<a> listU = u(listJ);
            this.f58939c.set(!listU.isEmpty());
            if (listU.isEmpty()) {
                return;
            }
            q(listJ);
            return;
        }
        List<a> listI = this.f58937a.i();
        List<a> listU2 = u(listI);
        this.f58939c.set(!listU2.isEmpty());
        if (listU2.isEmpty()) {
            return;
        }
        q(listI);
    }

    public void s() {
        String str = this.f58938b;
        if (str != null) {
            List<a> listJ = this.f58937a.j(str);
            this.f58939c.set(!listJ.isEmpty());
            if (listJ.isEmpty()) {
                return;
            }
            q(listJ);
            return;
        }
        List<a> listI = this.f58937a.i();
        this.f58939c.set(!listI.isEmpty());
        if (listI.isEmpty()) {
            return;
        }
        q(listI);
    }

    public LiveData<p20.a<b>> t() {
        return this.f58937a.m();
    }

    public List<a> v() {
        String str = this.f58938b;
        return str != null ? this.f58937a.j(str) : this.f58937a.i();
    }

    public void y() {
        String str = this.f58938b;
        if (str != null) {
            for (a aVar : this.f58937a.j(str)) {
                if (4 == aVar.m()) {
                    this.f58937a.s(aVar);
                }
            }
            return;
        }
        for (a aVar2 : this.f58937a.i()) {
            if (4 == aVar2.m()) {
                this.f58937a.s(aVar2);
            }
        }
    }

    public void z(a aVar) {
        this.f58937a.t(aVar);
    }
}
