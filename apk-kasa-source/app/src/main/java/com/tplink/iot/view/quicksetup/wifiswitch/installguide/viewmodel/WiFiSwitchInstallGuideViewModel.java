package com.tplink.iot.view.quicksetup.wifiswitch.installguide.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.Utils.iot.r;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/viewmodel/WiFiSwitchInstallGuideViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "value", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", Device.DEVICE_MODEL, "", "b", "Z", "getHaveGroundWires", "()Z", "q", "(Z)V", "haveGroundWires", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallGuideViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean haveGroundWires;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WiFiSwitchInstallGuideViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.deviceModel = "S500";
        this.haveGroundWires = true;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void p(String value) {
        j.h(value, "value");
        this.deviceModel = r.h(value);
    }

    public final void q(boolean z11) {
        this.haveGroundWires = z11;
    }
}
