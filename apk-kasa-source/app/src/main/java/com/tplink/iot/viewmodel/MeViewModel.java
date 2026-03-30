package com.tplink.iot.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.o;
import com.tplink.iot.model.firmware.kasa.KasaDeviceFirmwareAgent;
import com.tplink.iot.viewmodel.home.g;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Iterator;
import java.util.List;
import r10.d;
import uo.z;

/* JADX INFO: loaded from: classes5.dex */
public class MeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TCAccountRepository f57876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPIoTClientManager f57877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaDeviceFirmwareAgent f57878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<Boolean> f57879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<Boolean> f57880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediatorLiveData<Boolean> f57881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediatorLiveData<Boolean> f57882g;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            MeViewModel.this.f57879d.postValue(bool);
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            MeViewModel.this.f57880e.postValue(bool);
        }
    }

    class c implements Observer<List<BaseALIoTDevice>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            if (list == null || list.isEmpty()) {
                MeViewModel.this.f57881f.postValue(Boolean.FALSE);
                return;
            }
            Iterator<BaseALIoTDevice> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().isCamera()) {
                    MeViewModel.this.f57881f.postValue(Boolean.TRUE);
                    return;
                }
            }
        }
    }

    public MeViewModel(@NonNull Application application) {
        super(application);
        this.f57879d = new MediatorLiveData<>();
        this.f57880e = new MediatorLiveData<>();
        this.f57881f = new MediatorLiveData<>();
        this.f57882g = new MediatorLiveData<>();
        zp.a aVarG = u10.a.g();
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f57876a = (TCAccountRepository) s7.b.a(aVarG, TCAccountRepository.class);
        this.f57877b = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        this.f57878c = (KasaDeviceFirmwareAgent) s7.b.a(aVarG, KasaDeviceFirmwareAgent.class);
        this.f57879d.addSource(tPIoTClientManager.O1(), new a());
        this.f57880e.addSource(g.g().e(), new b());
        this.f57881f.addSource(this.f57877b.Q0(), new c());
    }

    public void r() {
        this.f57877b.R0();
        for (BaseALIoTDevice baseALIoTDevice : this.f57877b.v1()) {
            if (baseALIoTDevice instanceof ALKasaDevice) {
                this.f57878c.i((ALKasaDevice) baseALIoTDevice, false).L0();
            }
        }
    }

    public MediatorLiveData<Boolean> s() {
        return this.f57880e;
    }

    public MediatorLiveData<List<ALKasaDevice>> t() {
        return this.f57877b.D1();
    }

    public MediatorLiveData<Boolean> u() {
        return this.f57881f;
    }

    public LiveData<TCAccountBean> v() {
        return this.f57876a.V();
    }

    public MediatorLiveData<Boolean> w() {
        return this.f57879d;
    }

    public boolean y() {
        return o.b(this.f57877b.Q0().getValue());
    }

    public void z(boolean z11) {
        zp.a aVarG;
        if (!z11 || (aVarG = u10.a.g()) == null || aVarG.e() == null) {
            return;
        }
        String accountId = aVarG.e().getAccountId();
        if (TextUtils.isEmpty(accountId) || d.H0().O0(accountId)) {
            return;
        }
        d.H0().b2(accountId);
        z.S();
    }
}
