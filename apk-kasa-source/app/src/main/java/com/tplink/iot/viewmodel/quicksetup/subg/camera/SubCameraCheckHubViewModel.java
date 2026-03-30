package com.tplink.iot.viewmodel.quicksetup.subg.camera;

import android.app.Application;
import androidx.annotation.NonNull;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubCameraCheckHubViewModel extends SubGBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TPIoTClientManager f62029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f62030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62031c;

    public SubCameraCheckHubViewModel(@NonNull Application application) {
        super(application);
        this.f62030b = false;
        this.f62031c = false;
        this.f62029a = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    public void o() {
        this.f62030b = false;
        this.f62031c = false;
        List<BaseALIoTDevice> value = this.f62029a.Q0().getValue();
        if (value == null || value.isEmpty()) {
            return;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (baseALIoTDevice.isCameraHub() && !baseALIoTDevice.isUserRoleTypeDevice()) {
                this.f62030b = true;
                if (baseALIoTDevice.isOnline()) {
                    this.f62031c = true;
                    return;
                }
            }
        }
    }

    public boolean p() {
        return this.f62030b;
    }

    public boolean q() {
        return this.f62031c;
    }
}
