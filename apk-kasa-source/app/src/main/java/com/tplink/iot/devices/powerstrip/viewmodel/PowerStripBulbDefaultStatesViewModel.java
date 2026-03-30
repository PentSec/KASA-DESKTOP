package com.tplink.iot.devices.powerstrip.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: PowerStripBulbDefaultStatesViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripBulbDefaultStatesViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/powerstrip/IoTPowerStripDevice;", "o", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "Lpf0/j;", "q", "Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", "a", "Lpf0/f;", "p", "()Lcom/tplink/libtapoiotapi/repository/parent/PowerStripRepository;", "mPowerStripRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripBulbDefaultStatesViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPowerStripRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerStripBulbDefaultStatesViewModel(Application application, final ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mPowerStripRepository = kotlin.b.b(new yf0.a<PowerStripRepository>() { // from class: com.tplink.iot.devices.powerstrip.viewmodel.PowerStripBulbDefaultStatesViewModel$mPowerStripRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PowerStripRepository invoke() {
                return (PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, PowerStripRepository.class);
            }
        });
    }

    private final PowerStripRepository p() {
        Object value = this.mPowerStripRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mPowerStripRepository>(...)");
        return (PowerStripRepository) value;
    }

    public final LiveData<IoTPowerStripDevice> o() {
        LiveData<IoTPowerStripDevice> liveDataH1 = p().H1();
        kotlin.jvm.internal.j.g(liveDataH1, "mPowerStripRepository.deviceInfoData");
        return liveDataH1;
    }

    public final void q(DefaultStatesBean defaultStates) {
        kotlin.jvm.internal.j.h(defaultStates, "defaultStates");
        p().Q1(defaultStates).C();
    }
}
