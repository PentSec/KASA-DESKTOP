package com.tplink.iot.viewmodel.ipcamera.memories;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import bb.d;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediaother.memory.MemoryBean;
import df0.g;
import io.reactivex.disposables.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import y70.r;
import y70.s;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r f58918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s f58919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f58920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f58921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f58922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f58923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f58924g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f58925i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f58926k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableField<CharSequence> f58927o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<String> f58928p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableBoolean f58929q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ObservableBoolean f58930r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f58931s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableBoolean f58932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MutableLiveData<List<MemoryBean>> f58933w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f58934x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private io.reactivex.disposables.a f58935y;

    public MemoriesViewModel(@NonNull Application application) {
        super(application);
        this.f58920c = new ObservableBoolean(false);
        this.f58921d = new ObservableBoolean(false);
        this.f58922e = new ObservableBoolean(false);
        this.f58923f = new ObservableBoolean(false);
        this.f58924g = new ObservableBoolean(false);
        this.f58925i = new ObservableBoolean(false);
        this.f58926k = new ObservableBoolean(true);
        this.f58927o = new ObservableField<>();
        this.f58928p = new ObservableField<>();
        this.f58929q = new ObservableBoolean(false);
        this.f58930r = new ObservableBoolean(false);
        this.f58931s = 0;
        this.f58932v = new ObservableBoolean(false);
        this.f58933w = new MutableLiveData<>();
        this.f58934x = new MutableLiveData<>();
        this.f58935y = new io.reactivex.disposables.a();
        this.f58918a = r.w();
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f58932v.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Boolean bool) throws Exception {
        this.f58934x.setValue(new p20.a<>(getApplication().getString(R.string.memory_record_save_success)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f58932v.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f58932v.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Boolean bool) throws Exception {
        this.f58934x.setValue(new p20.a<>(getApplication().getString(R.string.memory_record_save_success)));
    }

    private void I() {
        a aVar = new a();
        this.f58919b = aVar;
        this.f58918a.o(aVar);
    }

    private void J() {
        this.f58918a.T(this.f58919b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(b bVar) throws Exception {
        this.f58932v.set(true);
    }

    public void F() {
        r.d dVar = new r.d();
        dVar.a(z70.a.a());
        this.f58918a.N(dVar);
    }

    public void G(r.d dVar) {
        dVar.a(z70.a.a());
        this.f58918a.N(dVar);
    }

    public void H(MemoryBean memoryBean) {
        this.f58918a.Q(memoryBean);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        J();
        this.f58935y.e();
    }

    public void v(List<MemoryBean> list) {
        this.f58935y.c(r.w().r(list).H(new g() { // from class: py.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86795a.z((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: py.e
            @Override // df0.a
            public final void run() throws Exception {
                this.f86796a.A();
            }
        }).N0(new g() { // from class: py.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86797a.B((Boolean) obj);
            }
        }, new d()));
    }

    public void w(MemoryBean memoryBean) {
        this.f58935y.c(this.f58918a.s(memoryBean).H(new g() { // from class: py.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86792a.C((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: py.b
            @Override // df0.a
            public final void run() throws Exception {
                this.f86793a.D();
            }
        }).N0(new g() { // from class: py.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f86794a.E((Boolean) obj);
            }
        }, new d()));
    }

    public MutableLiveData<List<MemoryBean>> y() {
        return this.f58933w;
    }

    class a implements s {
        a() {
        }

        @Override // y70.s
        public void c(List<MemoryBean> list) {
            if (list == null || list.size() <= 0) {
                MemoriesViewModel.this.f58933w.postValue(new ArrayList());
                return;
            }
            int i11 = 0;
            while (i11 < list.size() && !new File(list.get(i11).getThumbnailPath()).exists()) {
                i11++;
            }
            if (i11 >= list.size()) {
                MemoriesViewModel.this.f58933w.postValue(new ArrayList());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (MemoryBean memoryBean : list) {
                if (new File(memoryBean.getThumbnailPath()).exists()) {
                    arrayList.add(memoryBean);
                } else {
                    r.w().O(memoryBean);
                }
            }
            MemoriesViewModel.this.f58933w.postValue(arrayList);
        }

        @Override // y70.s
        public void a() {
        }

        @Override // y70.s
        public void b() {
        }
    }
}
