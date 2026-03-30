package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;

/* JADX INFO: loaded from: classes5.dex */
public class DetectionRectViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPCameraDeviceContext f59887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r10.d f59888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Boolean> f59889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Boolean> f59890e;

    public DetectionRectViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59888c = r10.d.H0();
        Boolean bool = Boolean.FALSE;
        this.f59889d = new MutableLiveData<>(bool);
        this.f59890e = new MutableLiveData<>(bool);
        this.f59886a = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59887b = tPCameraDeviceContext;
    }

    public void o() {
        boolean z11 = !g80.i.j(this.f59889d);
        this.f59888c.C1(this.f59886a, z11);
        this.f59889d.postValue(Boolean.valueOf(z11));
    }

    public void p() {
        boolean z11 = !g80.i.j(this.f59890e);
        this.f59888c.D1(this.f59886a, z11);
        this.f59890e.postValue(Boolean.valueOf(z11));
    }

    public void q() {
        if (this.f59887b.getCameraDevice() != null && this.f59887b.getCameraDevice().isUserRoleTypeDevice()) {
            MutableLiveData<Boolean> mutableLiveData = this.f59889d;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(bool);
            this.f59890e.postValue(bool);
            return;
        }
        boolean zV = this.f59888c.V(this.f59886a);
        boolean zW = this.f59888c.W(this.f59886a);
        this.f59889d.postValue(Boolean.valueOf(zV));
        if (zV) {
            this.f59890e.postValue(Boolean.valueOf(zW));
        }
    }

    public void r(String str) {
        this.f59886a = str;
        q();
    }
}
