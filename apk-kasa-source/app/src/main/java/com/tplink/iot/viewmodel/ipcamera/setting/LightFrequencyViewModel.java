package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LightFrequencyCapability;
import com.tplink.libtapocameranetwork.model.LightFrequencyMode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LightFrequencyViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f60088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f60089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f60090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f60091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f60092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f60093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CameraSettingRepository f60094g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CommonCameraRepository f60095i;

    public LightFrequencyViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60089b = new ObservableBoolean(false);
        this.f60090c = new ObservableBoolean(false);
        this.f60091d = new ObservableBoolean(true);
        this.f60092e = new ObservableBoolean(true);
        this.f60093f = new ObservableBoolean(true);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60088a = deviceIdMD5;
        this.f60094g = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        this.f60095i = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60088a, CommonCameraRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(CameraComponent cameraComponent) throws Exception {
        this.f60090c.set(cameraComponent.getComponent(ComponentType.LIGHT_FREQUENCY) >= 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() throws Exception {
        LightFrequencyCapability lightFrequencyCapability;
        if (!this.f60090c.get() || this.f60094g.u0().getLightFrequencyConfigs() == null || (lightFrequencyCapability = this.f60094g.u0().getLightFrequencyConfigs().getLightFrequencyCapability()) == null || lightFrequencyCapability.getLightFrequencyCapability() == null) {
            return;
        }
        List<String> lightFrequencyCapability2 = lightFrequencyCapability.getLightFrequencyCapability();
        this.f60091d.set(lightFrequencyCapability2.contains(LightFrequencyMode.AUTO.getRaw()));
        this.f60092e.set(lightFrequencyCapability2.contains(LightFrequencyMode.FREQUENCY_50_HZ.getRaw()));
        this.f60093f.set(lightFrequencyCapability2.contains(LightFrequencyMode.FREQUENCY_60_HZ.getRaw()));
    }

    public void s() {
        this.f60095i.V1().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61243a.q((CameraComponent) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m9
            @Override // df0.a
            public final void run() throws Exception {
                this.f61260a.r();
            }
        }).L0();
    }
}
