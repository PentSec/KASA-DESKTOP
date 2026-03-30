package com.tplink.iot.devices.ths.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSReportModeViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0004R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/devices/ths/viewmodel/THSReportModeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/enumerate/EnumTHSReportMode;", "reportMode", "Lpf0/j;", "q", "Lze0/a;", "r", "p", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "a", "Lcom/tplink/libtapoiotapi/repository/child/SensorRepository;", "mTHSRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/THSReportMode;", "b", "Landroidx/lifecycle/MutableLiveData;", "o", "()Landroidx/lifecycle/MutableLiveData;", "reportModeLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSReportModeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SensorRepository mTHSRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<THSReportMode> reportModeLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public THSReportModeViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, SensorRepository.class);
        kotlin.jvm.internal.j.g(bVarC, "create(iotDeviceContext,…orRepository::class.java)");
        SensorRepository sensorRepository = (SensorRepository) bVarC;
        this.mTHSRepository = sensorRepository;
        this.reportModeLiveData = sensorRepository.p5();
    }

    public final MutableLiveData<THSReportMode> o() {
        return this.reportModeLiveData;
    }

    public final void p() {
        this.mTHSRepository.m5().C();
    }

    public final void q(EnumTHSReportMode reportMode) {
        kotlin.jvm.internal.j.h(reportMode, "reportMode");
        this.mTHSRepository.M5(reportMode).C();
    }

    public final ze0.a r(EnumTHSReportMode reportMode) {
        kotlin.jvm.internal.j.h(reportMode, "reportMode");
        return this.mTHSRepository.M5(reportMode);
    }
}
