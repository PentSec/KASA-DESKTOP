package com.tplink.iot.devices.ths.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureUnitParams;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.t;

/* JADX INFO: compiled from: TemperatureUnitsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR#\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/devices/ths/viewmodel/TemperatureUnitsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "Lze0/a;", "q", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "a", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "getMTHSRepository", "()Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mTHSRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "b", "Lbg0/d;", "o", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "p", "()Landroidx/databinding/ObservableBoolean;", "showTips", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureUnitsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41578d = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(TemperatureUnitsViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SensorRepository mTHSRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean showTips;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperatureUnitsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, SensorRepository.class);
        kotlin.jvm.internal.j.g(bVarC, "create(iotDeviceContext,…orRepository::class.java)");
        this.mTHSRepository = (SensorRepository) bVarC;
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        String deviceModel = iotDeviceContext.getIoTDevice().getDeviceModel();
        kotlin.jvm.internal.j.g(deviceModel, "iotDeviceContext.ioTDevice.deviceModel");
        this.showTips = new ObservableBoolean(t.C(deviceModel, "T315", false, 2, null));
    }

    public final LiveData<BaseALIoTDevice> o() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f41578d[0]);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ObservableBoolean getShowTips() {
        return this.showTips;
    }

    public final ze0.a q(EnumTemperatureUnit unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        return this.mTHSRepository.X5(new TemperatureUnitParams(unit.getValue()));
    }
}
