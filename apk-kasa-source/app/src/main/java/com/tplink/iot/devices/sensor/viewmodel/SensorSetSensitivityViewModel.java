package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotnetwork.ThingContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorSetSensitivityViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetSensitivityViewModel;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingBaseViewModel;", "Lpf0/j;", "D", "B", "", "sensitivity", "C", "Landroidx/databinding/ObservableInt;", "e", "Landroidx/databinding/ObservableInt;", "z", "()Landroidx/databinding/ObservableInt;", "sensitivityProgress", "", "f", "I", "mOldSensitivity", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "", "g", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "w", "()Lcom/tplink/libcloud/utils/SingleLiveEvent;", "sensitivityChangedEvent", "i", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "updateSensitivityResult", "Landroidx/lifecycle/MediatorLiveData;", "k", "Landroidx/lifecycle/MediatorLiveData;", "mSensitivityInfoLiveData", "Landroidx/lifecycle/LiveData;", "o", "Landroidx/lifecycle/LiveData;", "y", "()Landroidx/lifecycle/LiveData;", "sensitivityInfoLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorSetSensitivityViewModel extends SensorSettingBaseViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt sensitivityProgress;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mOldSensitivity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> sensitivityChangedEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> updateSensitivityResult;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<String> mSensitivityInfoLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> sensitivityInfoLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorSetSensitivityViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.sensitivityProgress = new ObservableInt(1);
        this.mOldSensitivity = 1;
        this.sensitivityChangedEvent = new SingleLiveEvent<>();
        this.updateSensitivityResult = new SingleLiveEvent<>();
        MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        this.mSensitivityInfoLiveData = mediatorLiveData;
        this.sensitivityInfoLiveData = mediatorLiveData;
        LiveData<String> liveDataT5 = o().t5();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorSetSensitivityViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                SensorSetSensitivityViewModel.this.mSensitivityInfoLiveData.postValue(str);
            }
        };
        mediatorLiveData.addSource(liveDataT5, new Observer() { // from class: com.tplink.iot.devices.sensor.viewmodel.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorSetSensitivityViewModel.t(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(SensorSetSensitivityViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.updateSensitivityResult.setValue(0);
        this$0.mOldSensitivity = this$0.sensitivityProgress.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final SingleLiveEvent<Integer> A() {
        return this.updateSensitivityResult;
    }

    public final void B() {
        if (this.sensitivityProgress.get() != this.mOldSensitivity) {
            this.sensitivityChangedEvent.setValue(Boolean.TRUE);
        }
    }

    public final void C(String sensitivity) {
        kotlin.jvm.internal.j.h(sensitivity, "sensitivity");
        ObservableInt observableInt = this.sensitivityProgress;
        int iHashCode = sensitivity.hashCode();
        int i11 = 1;
        if (iHashCode == -1039745817) {
            sensitivity.equals("normal");
        } else if (iHashCode != 107348) {
            if (iHashCode == 3202466 && sensitivity.equals("high")) {
                i11 = 2;
            }
        } else if (sensitivity.equals("low")) {
            i11 = 0;
        }
        observableInt.set(i11);
        this.mOldSensitivity = this.sensitivityProgress.get();
    }

    public final void D() {
        String str;
        int i11 = this.sensitivityProgress.get();
        if (i11 == 0) {
            str = "low";
        } else if (i11 == 1) {
            str = "normal";
        } else if (i11 != 2) {
            return;
        } else {
            str = "high";
        }
        ze0.a aVarL = o().Q5(str).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devices.sensor.viewmodel.k0
            @Override // df0.a
            public final void run() {
                SensorSetSensitivityViewModel.E(this.f41133a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.sensor.viewmodel.SensorSetSensitivityViewModel$updateSensitivity$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.getSensitivityProgress().set(this.this$0.mOldSensitivity);
                this.this$0.A().setValue(-1);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.sensor.viewmodel.l0
            @Override // df0.g
            public final void accept(Object obj) {
                SensorSetSensitivityViewModel.F(lVar, obj);
            }
        }).C();
    }

    public final SingleLiveEvent<Boolean> w() {
        return this.sensitivityChangedEvent;
    }

    public final LiveData<String> y() {
        return this.sensitivityInfoLiveData;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final ObservableInt getSensitivityProgress() {
        return this.sensitivityProgress;
    }
}
