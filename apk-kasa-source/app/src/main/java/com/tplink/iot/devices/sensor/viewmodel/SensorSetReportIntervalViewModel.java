package com.tplink.iot.devices.sensor.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.libtapoiotnetwork.ThingContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorSetReportIntervalViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR'\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R'\u0010\u0016\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetReportIntervalViewModel;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSettingBaseViewModel;", "Lpf0/j;", "r", "", "interval", "u", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "s", "()Landroidx/lifecycle/LiveData;", "reportIntervalLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "f", "Landroidx/lifecycle/MutableLiveData;", "q", "()Landroidx/lifecycle/MutableLiveData;", "getInfoEvent", "g", "t", "saveEvent", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorSetReportIntervalViewModel extends SensorSettingBaseViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> reportIntervalLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> getInfoEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> saveEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorSetReportIntervalViewModel(Application application, ThingContext thingContext) {
        super(application, thingContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.reportIntervalLiveData = o().l5();
        this.getInfoEvent = new MutableLiveData<>();
        this.saveEvent = new MutableLiveData<>();
    }

    public final MutableLiveData<p20.a<Integer>> q() {
        return this.getInfoEvent;
    }

    public final void r() {
        if (this.reportIntervalLiveData.getValue() == null) {
            o().q5().k(RxJavaTransformersKt.i(this.getInfoEvent)).L0();
        }
    }

    public final LiveData<Integer> s() {
        return this.reportIntervalLiveData;
    }

    public final MutableLiveData<p20.a<Integer>> t() {
        return this.saveEvent;
    }

    public final void u(int i11) {
        o().J5(i11).f(RxJavaTransformersKt.n(this.saveEvent)).C();
    }
}
