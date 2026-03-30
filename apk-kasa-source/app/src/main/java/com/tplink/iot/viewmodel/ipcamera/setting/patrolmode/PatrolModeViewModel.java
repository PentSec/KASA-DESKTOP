package com.tplink.iot.viewmodel.ipcamera.setting.patrolmode;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.PatrolModeRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.Switch;
import df0.g;
import g80.i;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.Iterator;
import java.util.List;
import r10.d;

/* JADX INFO: loaded from: classes5.dex */
public class PatrolModeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f61343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PatrolModeRepository f61344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f61345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Boolean> f61346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Boolean> f61347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MutableLiveData<Boolean> f61348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MutableLiveData<Boolean> f61349g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MutableLiveData<String> f61350i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f61351k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f61352o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a f61353p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61354q;

    public PatrolModeViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f61346d = new MutableLiveData<>(bool);
        this.f61347e = new MutableLiveData<>(bool);
        this.f61348f = new MutableLiveData<>(bool);
        this.f61349g = new MutableLiveData<>(bool);
        this.f61350i = new MutableLiveData<>("");
        this.f61351k = new ObservableBoolean(false);
        this.f61352o = new ObservableBoolean(false);
        this.f61353p = new a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f61343a = deviceIdMD5;
        this.f61344b = (PatrolModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PatrolModeRepository.class);
        this.f61345c = d.H0();
    }

    private boolean A() {
        int i11;
        List<MarkPointInfo> listN = this.f61344b.N();
        if (listN != null) {
            i11 = 0;
            for (int i12 = 1; i12 < listN.size(); i12++) {
                MarkPointInfo markPointInfo = listN.get(i12 - 1);
                if (markPointInfo != null && TextUtils.equals(markPointInfo.getEnabled(), Switch.ON.getValue())) {
                    i11++;
                }
            }
        } else {
            i11 = 0;
        }
        return i11 >= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(b bVar) throws Exception {
        this.f61346d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f61347e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f61346d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() throws Exception {
        this.f61346d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(b bVar) throws Exception {
        this.f61346d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f61347e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f61349g.postValue(Boolean.valueOf(this.f61344b.L()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(b bVar) throws Exception {
        this.f61346d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f61348f.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f61347e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() throws Exception {
        this.f61346d.postValue(Boolean.FALSE);
    }

    public void B(List<String> list) {
        if (i.j(this.f61349g)) {
            this.f61350i.postValue(getApplication().getString(R.string.can_not_sort_when_patrol_mode_on));
        } else if (((Boolean) i.f(this.f61348f, Boolean.FALSE)).booleanValue()) {
            W(list);
        } else {
            this.f61348f.postValue(Boolean.TRUE);
        }
    }

    public List<MarkPointInfo> C() {
        List<MarkPointInfo> listN = this.f61344b.N();
        Iterator<MarkPointInfo> it = listN.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (TextUtils.equals(OptionSwitch.ON.getRaw(), it.next().getEnabled())) {
                i11++;
            }
        }
        this.f61351k.set(i11 >= 8);
        return listN;
    }

    public boolean D() {
        return this.f61344b.L();
    }

    public int E() {
        int i11 = 0;
        for (MarkPointInfo markPointInfo : this.f61344b.N()) {
            if (markPointInfo.getEnabled() != null && OptionSwitch.isOn(markPointInfo.getEnabled())) {
                i11++;
            }
        }
        return i11;
    }

    public void F() {
        this.f61353p.c(this.f61344b.Q().H(new g() { // from class: wy.h0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92322a.K((io.reactivex.disposables.b) obj);
            }
        }).E(new g() { // from class: wy.i0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92324a.L((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.z
            @Override // df0.a
            public final void run() throws Exception {
                this.f92361a.M();
            }
        }).L0());
    }

    public String G() {
        String scheduleTime = this.f61344b.S().getScheduleTime();
        return !this.f61344b.V() ? "always on" : TextUtils.equals(scheduleTime, "0800-2000,127") ? "during the Day" : TextUtils.equals(scheduleTime, "2000-0800,127") ? "during the Night" : "Custom time";
    }

    public boolean H() {
        return this.f61344b.V();
    }

    public int I() {
        for (MarkPointInfo markPointInfo : this.f61344b.N()) {
            if (markPointInfo.getEnabled() != null && !OptionSwitch.isOn(markPointInfo.getEnabled()) && markPointInfo.getIndex() != null) {
                return Integer.parseInt(markPointInfo.getIndex());
            }
        }
        return -1;
    }

    public void J(int i11) {
        int i12;
        this.f61354q = i11;
        if (A()) {
            this.f61349g.postValue(Boolean.valueOf(this.f61344b.L()));
        } else {
            this.f61349g.postValue(Boolean.FALSE);
        }
        List<MarkPointInfo> listN = this.f61344b.N();
        for (int i13 = 1; i13 <= listN.size(); i13++) {
            MarkPointInfo markPointInfo = listN.get(i13 - 1);
            if (markPointInfo != null && markPointInfo.getId() != null && !"".equals(markPointInfo.getId()) && (i12 = Integer.parseInt(markPointInfo.getId())) != 0) {
                String strP0 = this.f61345c.p0(this.f61343a, i12);
                if (TextUtils.equals(Switch.OFF.getValue(), markPointInfo.getEnabled()) && !TextUtils.isEmpty(strP0)) {
                    a80.d.s(strP0);
                    this.f61345c.T1(this.f61343a, i12, "");
                }
            }
        }
    }

    public void V() {
        if (A()) {
            this.f61349g.postValue(Boolean.FALSE);
            this.f61353p.c(this.f61344b.h0(!r0.L()).H(new g() { // from class: wy.y
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92360a.O((io.reactivex.disposables.b) obj);
                }
            }).E(new g() { // from class: wy.a0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92308a.P((Throwable) obj);
                }
            }).G(new g() { // from class: wy.b0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92310a.Q((Boolean) obj);
                }
            }).A(new df0.a() { // from class: wy.c0
                @Override // df0.a
                public final void run() throws Exception {
                    this.f92312a.N();
                }
            }).L0());
            return;
        }
        if (this.f61349g.getValue() != null && !this.f61349g.getValue().booleanValue()) {
            this.f61350i.postValue(getApplication().getString(R.string.patrol_mode_switch_note));
        }
        this.f61349g.postValue(Boolean.FALSE);
    }

    public void W(List<String> list) {
        this.f61344b.g0(list).H(new g() { // from class: wy.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92314a.R((io.reactivex.disposables.b) obj);
            }
        }).G(new g() { // from class: wy.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92316a.S((Boolean) obj);
            }
        }).E(new g() { // from class: wy.f0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f92318a.T((Throwable) obj);
            }
        }).A(new df0.a() { // from class: wy.g0
            @Override // df0.a
            public final void run() throws Exception {
                this.f92320a.U();
            }
        }).L0();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f61353p.dispose();
    }
}
