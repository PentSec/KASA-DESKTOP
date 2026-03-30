package com.tplink.iot.viewmodel.iotcommon;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.DeviceTimeInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import java.util.List;
import s7.b;

/* JADX INFO: loaded from: classes5.dex */
public class IoTDeviceInfoViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableInt f58600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractThingRepository f58601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPIoTClientManager f58602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<BaseALIoTDevice> f58603d;

    class a implements Observer<List<BaseALIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThingContext f58604a;

        a(ThingContext thingContext) {
            this.f58604a = thingContext;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            IoTDeviceInfoViewModel.this.f58603d.postValue(IoTDeviceInfoViewModel.this.q(this.f58604a.getDeviceIdMD5(), list));
        }
    }

    public IoTDeviceInfoViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        ObservableInt observableInt = new ObservableInt(1);
        this.f58600a = observableInt;
        this.f58603d = new MediatorLiveData<>();
        if (thingContext.getIoTDevice() != null && thingContext.getIoTDevice().getLocalIoTDevice() != null) {
            observableInt.set(thingContext.getIoTDevice().getLocalIoTDevice().getComponentVersion(EnumIoTComponent.DEVICE));
        }
        this.f58602c = (TPIoTClientManager) b.a(thingContext.getAccountContext(), TPIoTClientManager.class);
        if (thingContext.getIoTDevice() == null || !thingContext.getIoTDevice().isTapoBulb()) {
            this.f58601b = (AbstractThingRepository) d.c(thingContext, PlugRepository.class);
        } else {
            this.f58601b = (AbstractThingRepository) d.c(thingContext, BulbRepository.class);
        }
        this.f58603d.addSource(this.f58602c.Q0(), new a(thingContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseALIoTDevice q(String str, List<BaseALIoTDevice> list) {
        if (list != null && !list.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice.getDeviceIdMD5().equals(str)) {
                    return baseALIoTDevice;
                }
            }
        }
        return null;
    }

    public LiveData<BaseALIoTDevice> r() {
        return this.f58603d;
    }

    public LiveData<DeviceTimeInfo> s() {
        return this.f58601b.getDeviceTimeInfoLiveData();
    }

    public void t() {
        if (this.f58600a.get() == 1) {
            this.f58601b.getDeviceTime().L0();
        }
    }
}
