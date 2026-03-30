package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.bean.DeviceAvatarFeatureInfo;
import com.tplink.libtapocameranetwork.bean.DeviceFeatureInfo;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class LocateSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f60122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private ALCameraDevice f60123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<p20.a<ma>> f60124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TCDeviceRepository f60125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraSettingRepository f60126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPCameraDeviceContext f60127g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CameraAPIRepository f60128i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.a f60129k;

    public LocateSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60121a = new ObservableBoolean(false);
        this.f60124d = new MutableLiveData<>();
        this.f60129k = new io.reactivex.disposables.a();
        this.f60122b = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60123c = tPCameraDeviceContext.getCameraDevice();
        this.f60127g = tPCameraDeviceContext;
        this.f60125e = (TCDeviceRepository) s7.b.c(tPCameraDeviceContext.getTcAccountContext()).a(TCDeviceRepository.class);
        this.f60128i = (CameraAPIRepository) s7.b.a(tPCameraDeviceContext.getTcAccountContext(), CameraAPIRepository.class);
        this.f60126f = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60122b, CameraSettingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(ALCameraDevice aLCameraDevice, boolean z11, String str, String str2) throws Exception {
        CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
        if (cameraAvatarInfo == null) {
            cameraAvatarInfo = new CameraAvatarInfo();
            aLCameraDevice.setCameraAvatarInfo(cameraAvatarInfo);
        }
        cameraAvatarInfo.setAvatarDefault(Boolean.valueOf(z11));
        cameraAvatarInfo.setAvatarRemoteUrl(str);
        cameraAvatarInfo.setAvatarName(str2);
        cameraAvatarInfo.setAvatarNameModified(Boolean.FALSE);
    }

    private void D(final String str) {
        this.f60129k.c(this.f60126f.G1(str).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ka
            @Override // df0.a
            public final void run() throws Exception {
                this.f61222a.v(str);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.la
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                LocateSettingViewModel.w((Boolean) obj);
            }
        }, new bb.d()));
    }

    private void E(String str, boolean z11, boolean z12, String str2, String str3) {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        if (cameraDevice == null) {
            return;
        }
        CameraAvatarInfo cameraAvatarInfo = cameraDevice.getCameraAvatarInfo();
        if (cameraAvatarInfo == null) {
            cameraAvatarInfo = new CameraAvatarInfo();
            cameraDevice.setCameraAvatarInfo(cameraAvatarInfo);
        }
        cameraAvatarInfo.setAvatarName(str2);
        cameraAvatarInfo.setAvatarDefault(Boolean.valueOf(z12));
        cameraAvatarInfo.setAvatarNameModified(Boolean.TRUE);
        if (z12) {
            return;
        }
        cameraAvatarInfo.setAvatarRemoteUrl(str3);
    }

    private void H(final ALCameraDevice aLCameraDevice, final String str, final String str2, final boolean z11) {
        String deviceId = aLCameraDevice.getDeviceId();
        String cloudUserName = this.f60127g.getTcAccountContext().e().getCloudUserName();
        String token = this.f60127g.getTcAccountContext().e().getToken();
        DeviceFeatureInfo deviceFeatureInfo = new DeviceFeatureInfo();
        deviceFeatureInfo.setLastUpdateTimestamp(Long.valueOf(System.currentTimeMillis()));
        deviceFeatureInfo.setDeviceAvatarFeatureInfo(new DeviceAvatarFeatureInfo(Boolean.valueOf(z11), str));
        this.f60129k.c(this.f60125e.a0(cloudUserName, deviceId, JsonUtils.h(deviceFeatureInfo), token).G(jf0.a.c()).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ha
            @Override // df0.a
            public final void run() throws Exception {
                this.f61155a.z(str);
            }
        }).E(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ia
            @Override // df0.a
            public final void run() throws Exception {
                LocateSettingViewModel.A(aLCameraDevice, z11, str2, str);
            }
        }, new bb.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(String str) throws Exception {
        this.f60124d.postValue(new p20.a<>(new ma(str, null, true)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(String str, String str2, String str3) {
        String strConcat = a80.d.e(str).concat(File.separator).concat(str2).concat(str3).concat(".png");
        E(str, true, false, str3, strConcat);
        this.f60124d.postValue(new p20.a<>(new ma(str3, strConcat, false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(String str) throws Exception {
        this.f60124d.postValue(new p20.a<>(new ma(str, null, true)));
    }

    public void B() {
        this.f60128i.p(this.f60122b).C();
    }

    public void C(String str, String str2, String str3) {
        ALCameraDevice aLCameraDevice = this.f60123c;
        if (aLCameraDevice == null || !aLCameraDevice.isFirmwareSupportIoTCloud()) {
            G(str, str2, str3);
        } else {
            D(str2);
        }
    }

    public void F(Context context, final String str, final String str2, String str3) {
        final String strValueOf = String.valueOf(System.currentTimeMillis());
        a80.d.m(context, str, str2, strValueOf, null);
        new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ja
            @Override // java.lang.Runnable
            public final void run() {
                this.f61195a.y(str, strValueOf, str2);
            }
        }, 600L);
    }

    public void G(String str, String str2, String str3) {
        E(str, true, true, str2, null);
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        if (cameraDevice == null || !g80.d.l(cameraDevice.getDeviceIdMD5())) {
            this.f60124d.postValue(new p20.a<>(new ma(str2, null, true)));
        } else {
            H(cameraDevice, str2, null, true);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60129k.dispose();
    }

    public String t() {
        ALCameraDevice aLCameraDevice = this.f60123c;
        return aLCameraDevice != null ? aLCameraDevice.getDeviceLocation() : "";
    }

    public boolean u() {
        ALCameraDevice aLCameraDevice = this.f60123c;
        return aLCameraDevice != null && aLCameraDevice.isDefaultLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(Boolean bool) throws Exception {
    }
}
