package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.AccountInfoCache;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class PasswordSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableField<String> f60255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f60256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f60257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f60258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f60259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f60260g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CameraSettingRepository f60261i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f60262k;

    public PasswordSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60254a = new ObservableBoolean(false);
        this.f60255b = new ObservableField<>();
        this.f60257d = new ObservableField<>();
        this.f60258e = new ObservableField<>();
        this.f60259f = new ObservableBoolean(true);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60260g = deviceIdMD5;
        this.f60261i = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        this.f60262k = TPIoTClientManager.Y0(this.f60260g).getTcAccountContext().e().getPassword();
        this.f60257d.set(TPIoTClientManager.Y0(this.f60260g).getTcAccountContext().e().getCloudUserName());
        if (tPCameraDeviceContext.getCameraDevice() == null || !tPCameraDeviceContext.getCameraDevice().isNoRtspConstrain()) {
            return;
        }
        this.f60259f.set(false);
    }

    public ze0.q<Boolean> o(String str, String str2) {
        return this.f60261i.r0(str, str2);
    }

    public String p(String str) {
        if (str == null || str.length() < 6 || str.length() > 32) {
            return com.tplink.libbaseui.base.utils.q.b(R.string.device_string_invalid);
        }
        if (Pattern.compile("^[\\x21-\\x7E]{6,32}$").matcher(str).matches()) {
            return null;
        }
        return com.tplink.libbaseui.base.utils.q.b(R.string.account_contains_invalid_characters);
    }

    public boolean q(String str) {
        String str2 = this.f60262k;
        if (str2 != null) {
            return str2.equals(str);
        }
        return false;
    }

    public DeviceModel r() {
        if (this.f60261i.u0().getCameraInfo() != null) {
            return DeviceModel.fromValue(this.f60261i.u0().getCameraInfo().getModel());
        }
        return null;
    }

    public String s() {
        return this.f60256c;
    }

    public void t() {
        AccountInfoCache accountInfo = this.f60261i.u0().getAccountInfo();
        if (accountInfo != null) {
            this.f60255b.set(accountInfo.getUsername());
        }
    }

    public boolean u() {
        if (this.f60261i.u0().getAccountInfo() != null) {
            return !"---".equals(r0.getUsername());
        }
        return false;
    }

    public ze0.q<Boolean> v(String str, String str2) {
        return this.f60261i.R1(str, str2);
    }
}
