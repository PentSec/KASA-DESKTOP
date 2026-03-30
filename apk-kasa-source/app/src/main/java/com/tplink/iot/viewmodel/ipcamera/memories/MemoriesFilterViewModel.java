package com.tplink.iot.viewmodel.ipcamera.memories;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.List;
import y70.r;
import y70.t;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesFilterViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r f58907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    t f58908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f58909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f58910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f58911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f58912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f58913g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f58914i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f58915k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<List<y70.a>> f58916o;

    class a implements t {
        a() {
        }

        @Override // y70.t
        public void a(List<y70.a> list) {
            if (list != null) {
                MemoriesFilterViewModel.this.f58916o.postValue(new ArrayList(list));
            }
        }
    }

    public MemoriesFilterViewModel(@NonNull Application application) {
        super(application);
        this.f58909c = new ObservableBoolean(false);
        this.f58910d = new ObservableBoolean(false);
        this.f58911e = new ObservableBoolean(false);
        this.f58912f = new ObservableBoolean(false);
        this.f58913g = new ObservableBoolean(false);
        this.f58914i = new ObservableBoolean(false);
        this.f58915k = new ObservableBoolean(true);
        this.f58916o = new MutableLiveData<>();
        this.f58907a = r.w();
        r();
    }

    private void r() {
        a aVar = new a();
        this.f58908b = aVar;
        this.f58907a.n(aVar);
    }

    private void s() {
        this.f58907a.S(this.f58908b);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        s();
    }

    public MutableLiveData<List<y70.a>> p() {
        return this.f58916o;
    }

    public void q() {
        this.f58907a.L();
    }
}
