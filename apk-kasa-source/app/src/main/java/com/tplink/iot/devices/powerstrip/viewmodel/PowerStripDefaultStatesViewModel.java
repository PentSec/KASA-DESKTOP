package com.tplink.iot.devices.powerstrip.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.PowerStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripDefaultStatesViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerStripRepository f40789a;

    public PowerStripDefaultStatesViewModel(@NonNull Application application, @NonNull ThingContext thingContext) {
        super(application);
        this.f40789a = (PowerStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PowerStripRepository.class);
    }

    public LiveData<List<BaseALIoTDevice>> o() {
        return this.f40789a.G1();
    }
}
