package com.tplink.iot.viewmodel.ipcamera.setting;

import a30.f;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.Timezone;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TimezoneViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f60330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<f.b> f60331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f60332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.b f60333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final com.tplink.libtapocameraapi.repo.ih f60334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f60335g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f60336i;

    public TimezoneViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        boolean z11 = false;
        this.f60329a = new ObservableBoolean(false);
        this.f60330b = new ObservableBoolean(false);
        this.f60331c = new ArrayList();
        this.f60335g = new MutableLiveData<>();
        this.f60332d = tPCameraDeviceContext.getDeviceIdMD5();
        if (tPCameraDeviceContext.getIoTDevice() != null && tPCameraDeviceContext.getIoTDevice().isCameraHub()) {
            z11 = true;
        }
        this.f60330b.set(z11);
        if (z11) {
            this.f60334f = (com.tplink.libtapocameraapi.repo.ih) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60332d, CameraHubSettingRepository.class);
        } else {
            this.f60334f = (com.tplink.libtapocameraapi.repo.ih) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60332d, CameraSettingRepository.class);
        }
        if (tPCameraDeviceContext.getIoTDevice() != null) {
            this.f60336i = tPCameraDeviceContext.getIoTDevice().getDeviceId();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Timezone timezone) throws Exception {
        w(timezone.getZoneId());
        this.f60335g.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() throws Exception {
        this.f60329a.set(false);
    }

    public LiveData<p20.a<Boolean>> q() {
        return this.f60335g;
    }

    public com.tplink.libtapocameraapi.repo.ih r() {
        return this.f60334f;
    }

    public f.b s() {
        return this.f60333e;
    }

    public void t(boolean z11) {
        String strM = this.f60334f.m();
        this.f60331c.addAll(a30.f.e());
        w(strM);
        if (TextUtils.isEmpty(strM) || z11) {
            this.f60329a.set(true);
            this.f60334f.getTimeZone().o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.zg
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61681a.u((Timezone) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ah
                @Override // df0.a
                public final void run() throws Exception {
                    this.f60387a.v();
                }
            }).L0();
        }
    }

    public void w(String str) {
        for (f.b bVar : this.f60331c) {
            if (TextUtils.equals(str, bVar.d())) {
                this.f60333e = bVar;
                return;
            }
        }
    }
}
