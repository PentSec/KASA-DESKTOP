package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectHubInfoViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/ConnectHubInfoViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "rssi", "", "q", "(Ljava/lang/Integer;)Ljava/lang/String;", "Landroidx/databinding/ObservableField;", "a", "Landroidx/databinding/ObservableField;", "r", "()Landroidx/databinding/ObservableField;", "signalStrength", "b", "p", "parentHubName", "c", "o", "parentHubConnectType", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "kotlin.jvm.PlatformType", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tpIoTClientManager", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConnectHubInfoViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> signalStrength;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> parentHubName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> parentHubConnectType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tpIoTClientManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectHubInfoViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        ObservableField<String> observableField = new ObservableField<>("");
        this.signalStrength = observableField;
        ObservableField<String> observableField2 = new ObservableField<>("");
        this.parentHubName = observableField2;
        ObservableField<String> observableField3 = new ObservableField<>("");
        this.parentHubConnectType = observableField3;
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(deviceContext.getAccountContext(), TPIoTClientManager.class);
        this.tpIoTClientManager = tPIoTClientManager;
        ALCameraDevice cameraDevice = deviceContext.getCameraDevice();
        if (cameraDevice != null) {
            String parentDeviceIDMD5 = cameraDevice.getParentDeviceIDMD5();
            if (parentDeviceIDMD5 != null) {
                kotlin.jvm.internal.j.g(parentDeviceIDMD5, "parentDeviceIDMD5");
                BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(parentDeviceIDMD5);
                if (baseALIoTDeviceS1 != null) {
                    observableField2.set(com.tplink.iot.Utils.iot.q.f(AppContext.f64084c, baseALIoTDeviceS1));
                }
            }
            CameraBasicInfo basicInfo = cameraDevice.getBasicInfo();
            if (basicInfo != null) {
                kotlin.jvm.internal.j.g(basicInfo, "basicInfo");
                observableField3.set(com.tplink.iot.devices.camerahub.utils.a.f39635a.d(basicInfo.getParentLinkType()));
                observableField.set(q(basicInfo.getRssi()));
            }
        }
    }

    private final String q(Integer rssi) {
        if (rssi == null) {
            return "";
        }
        int iIntValue = rssi.intValue();
        if (iIntValue >= -60) {
            String strB = com.tplink.libbaseui.base.utils.q.b(R.string.common_great);
            kotlin.jvm.internal.j.g(strB, "{\n               ResUtil…ommon_great)\n           }");
            return strB;
        }
        if (iIntValue < -70 || iIntValue >= -60) {
            String strB2 = com.tplink.libbaseui.base.utils.q.b(R.string.common_bad);
            kotlin.jvm.internal.j.g(strB2, "{\n               ResUtil….common_bad)\n           }");
            return strB2;
        }
        String strB3 = com.tplink.libbaseui.base.utils.q.b(R.string.device_setting_good);
        kotlin.jvm.internal.j.g(strB3, "{\n               ResUtil…etting_good)\n           }");
        return strB3;
    }

    public final ObservableField<String> o() {
        return this.parentHubConnectType;
    }

    public final ObservableField<String> p() {
        return this.parentHubName;
    }

    public final ObservableField<String> r() {
        return this.signalStrength;
    }
}
