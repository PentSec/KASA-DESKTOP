package com.tplink.iot.viewmodel.firmware;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.model.firmware.EnumIoTSeriesState;
import com.tplink.iot.model.firmware.FirmwareUpdateManager;
import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;
import kotlin.Pair;
import s7.b;
import u10.a;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareSlideDetailViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FirmwareUpdateManager f58198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<IotSeriesBean> f58200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MediatorLiveData<Integer> f58201d;

    public FirmwareSlideDetailViewModel(@NonNull Application application, String str) {
        super(application);
        this.f58200c = new MediatorLiveData<>();
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.f58201d = mediatorLiveData;
        this.f58199b = str;
        FirmwareUpdateManager firmwareUpdateManager = (FirmwareUpdateManager) b.a(a.g(), FirmwareUpdateManager.class);
        this.f58198a = firmwareUpdateManager;
        this.f58200c.addSource(firmwareUpdateManager.b0(), new Observer() { // from class: my.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83022a.u((List) obj);
            }
        });
        mediatorLiveData.addSource(this.f58198a.V(), new Observer() { // from class: my.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83023a.v((Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(List list) {
        IotSeriesBean iotSeriesBeanA0 = this.f58198a.a0(this.f58199b);
        if (iotSeriesBeanA0 != null) {
            this.f58200c.postValue(iotSeriesBeanA0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Pair pair) {
        if (this.f58199b.equals(((IotSeriesBean) pair.getFirst()).getId())) {
            this.f58201d.postValue((Integer) pair.getSecond());
        }
    }

    public LiveData<Integer> q() {
        return this.f58201d;
    }

    public LiveData<p20.a<n<List<String>>>> r() {
        return this.f58198a.Z();
    }

    public MediatorLiveData<IotSeriesBean> s() {
        return this.f58200c;
    }

    public boolean t(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub();
    }

    public void w() {
        IotSeriesBean iotSeriesBeanA0 = this.f58198a.a0(this.f58199b);
        if (iotSeriesBeanA0 != null) {
            EnumIoTSeriesState currentState = iotSeriesBeanA0.getCurrentState();
            EnumIoTSeriesState enumIoTSeriesState = EnumIoTSeriesState.IDLE;
            if (currentState == enumIoTSeriesState || (iotSeriesBeanA0.getCurrentState() == EnumIoTSeriesState.SUCCESS && iotSeriesBeanA0.getSuccessCount() < iotSeriesBeanA0.getIoTDeviceStateList().size())) {
                this.f58198a.X0(iotSeriesBeanA0.getId(), iotSeriesBeanA0.getCurrentState() != enumIoTSeriesState, true);
            }
        }
    }

    @NonNull
    public List<String> y(@Nullable List<String> list) {
        return this.f58198a.a1(list);
    }
}
