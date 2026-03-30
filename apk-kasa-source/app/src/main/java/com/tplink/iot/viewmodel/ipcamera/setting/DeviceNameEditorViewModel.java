package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraInfoCache;
import com.tplink.libtapocameranetwork.net.CameraException;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceNameEditorViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f59910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableField<String> f59911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f59912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.a f59913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraSettingRepository f59914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraAPIRepository f59915f;

    public DeviceNameEditorViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59910a = new ObservableBoolean(false);
        this.f59911b = new ObservableField<>("");
        this.f59913d = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59912c = deviceIdMD5;
        this.f59914e = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        this.f59915f = (CameraAPIRepository) s7.b.a(u10.a.g(), CameraAPIRepository.class);
    }

    public boolean o(String str) {
        int length;
        try {
            length = str.getBytes("UTF-8").length;
        } catch (Exception e11) {
            e11.printStackTrace();
            length = 0;
        }
        return length > 0 && length <= 32;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59913d.dispose();
    }

    public void p() {
        CameraInfoCache cameraInfo = this.f59914e.u0().getCameraInfo();
        this.f59911b.set(cameraInfo == null ? "" : cameraInfo.getName());
    }

    public ze0.q<Boolean> q(String str) {
        return o(str) ? this.f59914e.H1(str) : ze0.q.L(new CameraException(-63103, "DEVICE NAME EXCESSIVE"));
    }

    public void r(String str) {
        this.f59914e.u0().getCameraInfo().setName(str);
    }
}
