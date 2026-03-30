package com.tplink.iot.viewmodel.ipcamera.setting.patrolmode;

import android.app.Application;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import df0.g;
import df0.l;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import r10.d;
import x40.f;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes5.dex */
public class ViewPointSettingViewModel extends AndroidViewModel {
    private final a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f61355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f61356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PatrolModeRepository f61358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f61359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableInt f61360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f61361g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f61362i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f61363k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f61364o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f61365p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MutableLiveData<String> f61366q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public MutableLiveData<Boolean> f61367r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public MutableLiveData<Boolean> f61368s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public MutableLiveData<Boolean> f61369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MutableLiveData<Boolean> f61370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public MutableLiveData<f<Pair<Bitmap, String>>> f61371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public MutableLiveData<Boolean> f61372y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public MutableLiveData<Boolean> f61373z;

    public ViewPointSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f61359e = "Viewpoint_Name";
        this.f61360f = new ObservableInt(1);
        this.f61361g = new ObservableField<>(getApplication().getResources().getString(R.string.time_minute_abbr, 1));
        this.f61362i = new ObservableBoolean(false);
        this.f61363k = new ObservableBoolean(false);
        this.f61364o = new ObservableBoolean(false);
        this.f61365p = new ObservableBoolean(false);
        this.f61366q = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f61367r = new MutableLiveData<>(bool);
        this.f61368s = new MutableLiveData<>(bool);
        this.f61369v = new MutableLiveData<>(bool);
        this.f61370w = new MutableLiveData<>(bool);
        this.f61371x = new MutableLiveData<>();
        this.f61372y = new MutableLiveData<>();
        this.f61373z = new MutableLiveData<>();
        this.A = new a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f61356b = deviceIdMD5;
        this.f61358d = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PatrolModeRepository.class);
        this.f61355a = d.H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(b bVar) throws Exception {
        this.f61367r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f61368s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(int i11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f61357c = i11;
            MarkPointInfo markPointInfo = this.f61358d.N().get(i11 - 1);
            if (markPointInfo == null || TextUtils.isEmpty(markPointInfo.getId()) || this.f61371x.getValue() == null) {
                return;
            }
            d.H0().T1(this.f61356b, Integer.parseInt(markPointInfo.getId()), (String) this.f61371x.getValue().b().second);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f61370w.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f61367r.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(int i11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            a80.d.s(this.f61355a.p0(this.f61356b, i11));
            this.f61355a.T1(this.f61356b, i11, "");
            this.f61369v.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t S(Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            return q.h0(Boolean.FALSE);
        }
        ArrayList arrayList = new ArrayList();
        for (MarkPointInfo markPointInfo : this.f61358d.N()) {
            if (markPointInfo.getEnabled() != null && OptionSwitch.isOn(markPointInfo.getEnabled()) && markPointInfo.getIndex() != null) {
                arrayList.add(markPointInfo.getId());
            }
        }
        while (arrayList.size() < 8) {
            arrayList.add("0");
        }
        return this.f61358d.g0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f61367r.postValue(Boolean.FALSE);
        }
        this.f61369v.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f61368s.postValue(Boolean.TRUE);
        this.f61369v.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f61367r.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(b bVar) throws Exception {
        this.f61367r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f61367r.postValue(Boolean.FALSE);
            this.f61370w.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(b bVar) throws Exception {
        this.f61367r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        this.f61368s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f61367r.postValue(Boolean.FALSE);
    }

    public void E(int i11) {
        F(this.f61359e, Long.valueOf(this.f61360f.get()), i11);
    }

    public void F(String str, Long l11, final int i11) {
        this.A.c(this.f61358d.I(Integer.valueOf(i11), str, Long.valueOf(l11.longValue() * 60000)).H(new g() { // from class: wy.j0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92326a.M((io.reactivex.disposables.b) obj);
            }
        }).E(new g() { // from class: wy.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92339a.N((Throwable) obj);
            }
        }).G(new g() { // from class: wy.q0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92341a.O(i11, (Boolean) obj);
            }
        }).G(new g() { // from class: wy.r0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92344a.P((Boolean) obj);
            }
        }).A(new df0.a() { // from class: wy.s0
            @Override // df0.a
            public final void run() throws Exception {
                this.f92346a.Q();
            }
        }).L0());
    }

    public void G() {
        this.f61363k.set(!r0.get());
    }

    public void H(int i11) {
        this.f61360f.set(i11);
        this.f61361g.set(getApplication().getResources().getString(R.string.time_minute_abbr, Integer.valueOf(i11)));
    }

    public void I() {
        f<Pair<Bitmap, String>> value = this.f61371x.getValue();
        String str = value != null ? (String) value.b().second : "";
        if (!TextUtils.isEmpty(str)) {
            a80.d.s(str);
        }
        this.f61371x.setValue(new f<>(new Pair(null, "")));
    }

    public void J() {
        final int iM = this.f61358d.M(this.f61357c);
        this.A.c(this.f61358d.J(this.f61357c).H(new g() { // from class: wy.x0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92359a.W((io.reactivex.disposables.b) obj);
            }
        }).G(new g() { // from class: wy.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92328a.R(iM, (Boolean) obj);
            }
        }).P(new l() { // from class: wy.l0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f92331a.S((Boolean) obj);
            }
        }).G(new g() { // from class: wy.m0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92333a.T((Boolean) obj);
            }
        }).E(new g() { // from class: wy.n0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92335a.U((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.o0
            @Override // df0.a
            public final void run() throws Exception {
                this.f92337a.V();
            }
        }).L0());
    }

    public void K(int i11) {
        this.f61357c = i11;
        MarkPointInfo markPointInfo = this.f61358d.N().get(i11 - 1);
        if (markPointInfo != null) {
            this.f61366q.postValue(markPointInfo.getName());
            if (TextUtils.isEmpty(markPointInfo.getWaitTime())) {
                return;
            }
            this.f61361g.set(getApplication().getResources().getString(R.string.time_minute_abbr, Integer.valueOf(Integer.parseInt(markPointInfo.getWaitTime()) / 60000)));
        }
    }

    public boolean L() {
        return this.f61358d.L();
    }

    public void b0() {
        c0(this.f61359e, this.f61360f.get());
    }

    public void c0(String str, long j11) {
        this.A.c(this.f61358d.K(this.f61357c, str, Long.valueOf(j11 * 60000)).G(new g() { // from class: wy.t0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92348a.X((Boolean) obj);
            }
        }).H(new g() { // from class: wy.u0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92353a.Y((io.reactivex.disposables.b) obj);
            }
        }).E(new g() { // from class: wy.v0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92355a.Z((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.w0
            @Override // df0.a
            public final void run() throws Exception {
                this.f92357a.a0();
            }
        }).L0());
    }

    public void d0(String str) {
        this.f61359e = str;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.A.dispose();
    }
}
