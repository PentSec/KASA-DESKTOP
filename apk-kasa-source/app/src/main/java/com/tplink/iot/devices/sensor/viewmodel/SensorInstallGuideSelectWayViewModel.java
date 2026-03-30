package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorInstallGuideSelectWayViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorInstallGuideSelectWayViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "onCleared", "", "k", "Landroid/content/Context;", "context", "", "q", "", Device.DEVICE_MODEL, "r", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "setDeviceModel", "(Ljava/lang/String;)V", "Lio/reactivex/disposables/a;", "b", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "c", "I", "getMSensorMountOption", "()I", "s", "(I)V", "mSensorMountOption", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "p", "()Landroidx/lifecycle/MutableLiveData;", "setMSensorMountOptionLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "mSensorMountOptionLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorInstallGuideSelectWayViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mSensorMountOption;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Integer> mSensorMountOptionLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorInstallGuideSelectWayViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.deviceModel = "S200B";
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.mSensorMountOption = 1;
        this.mSensorMountOptionLiveData = new MutableLiveData<>(1);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    public final MutableLiveData<Integer> p() {
        return this.mSensorMountOptionLiveData;
    }

    public final CharSequence q(int k11, Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        if (k11 == 1) {
            String string = context.getString(R.string.install_guide_sensor_no_wallplates_way);
            kotlin.jvm.internal.j.g(string, "context.getString(R.stri…sensor_no_wallplates_way)");
            return string;
        }
        if (k11 != 2) {
            return "";
        }
        String string2 = context.getString(R.string.install_guide_sensor_include_wallplates_way);
        kotlin.jvm.internal.j.g(string2, "context.getString(R.stri…r_include_wallplates_way)");
        return string2;
    }

    public final int r(int k11, String deviceModel) {
        kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
        return (k11 == 1 || k11 != 2) ? R.drawable.ic_sensor_no_wall_plates : R.drawable.ic_sensor_included_wall_plates;
    }

    public final void s(int i11) {
        this.mSensorMountOption = i11;
    }
}
