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
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import lt.a;
import s7.b;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareSlideViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f58202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FirmwareUpdateManager f58203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<List<IotSeriesBean>> f58204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MediatorLiveData<Pair<IotSeriesBean, Integer>> f58208g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Comparator<IotSeriesBean> f58209i;

    public FirmwareSlideViewModel(@NonNull Application application) {
        super(application);
        this.f58204c = new MediatorLiveData<>();
        this.f58205d = new SingleLiveEvent<>();
        this.f58206e = new SingleLiveEvent<>();
        this.f58207f = new SingleLiveEvent<>();
        this.f58208g = new SingleLiveEvent();
        this.f58209i = new a();
        this.f58202a = (TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class);
        FirmwareUpdateManager firmwareUpdateManager = (FirmwareUpdateManager) b.a(u10.a.g(), FirmwareUpdateManager.class);
        this.f58203b = firmwareUpdateManager;
        this.f58204c.addSource(firmwareUpdateManager.b0(), new Observer() { // from class: my.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83025a.D((List) obj);
            }
        });
        this.f58205d.addSource(this.f58203b.d0(), new Observer() { // from class: my.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83026a.E((Boolean) obj);
            }
        });
        this.f58206e.addSource(this.f58203b.c0(), new Observer() { // from class: my.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83027a.F((Boolean) obj);
            }
        });
    }

    private boolean C(List<IotSeriesBean> list) {
        if (list != null) {
            Iterator<IotSeriesBean> it = list.iterator();
            while (it.hasNext()) {
                if (H(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(List list) {
        I(list);
        this.f58204c.postValue(list);
        this.f58207f.postValue(Boolean.valueOf(C(list)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Boolean bool) {
        this.f58205d.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Boolean bool) {
        this.f58206e.postValue(bool);
    }

    private boolean H(IotSeriesBean iotSeriesBean) {
        return (iotSeriesBean.getCurrentState() == EnumIoTSeriesState.DOWNLOADING || iotSeriesBean.getCurrentState() == EnumIoTSeriesState.INSTALLING || (iotSeriesBean.getCurrentState() == EnumIoTSeriesState.SUCCESS && iotSeriesBean.getSuccessCount() == iotSeriesBean.getIoTDeviceStateList().size())) ? false : true;
    }

    private void I(List<IotSeriesBean> list) {
        Collections.sort(list, this.f58209i);
    }

    public void A() {
        this.f58203b.O0(true);
    }

    public boolean B(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub();
    }

    public void G() {
        this.f58203b.O0(false);
    }

    public void J(List<IotSeriesBean> list) {
        this.f58207f.postValue(Boolean.FALSE);
        if (list == null) {
            return;
        }
        r();
        for (IotSeriesBean iotSeriesBean : list) {
            if (H(iotSeriesBean)) {
                if (iotSeriesBean.getCurrentState() == EnumIoTSeriesState.SUCCESS) {
                    this.f58203b.X0(iotSeriesBean.getId(), true, true);
                } else {
                    this.f58203b.W0(iotSeriesBean.getId());
                }
            }
        }
    }

    @NonNull
    public List<String> K(@Nullable List<String> list) {
        return this.f58203b.a1(list);
    }

    public void r() {
        this.f58208g.removeSource(this.f58203b.V());
        MediatorLiveData<Pair<IotSeriesBean, Integer>> mediatorLiveData = this.f58208g;
        LiveData liveDataV = this.f58203b.V();
        final MediatorLiveData<Pair<IotSeriesBean, Integer>> mediatorLiveData2 = this.f58208g;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(liveDataV, new Observer() { // from class: my.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.postValue((Pair) obj);
            }
        });
    }

    public void s() {
        this.f58203b.K();
    }

    public LiveData<Pair<IotSeriesBean, Integer>> t() {
        return this.f58208g;
    }

    public LiveData<p20.a<n<List<String>>>> u() {
        return this.f58203b.Z();
    }

    public LiveData<List<IotSeriesBean>> v() {
        return this.f58204c;
    }

    public SingleLiveEvent<Boolean> w() {
        return this.f58206e;
    }

    public SingleLiveEvent<Boolean> y() {
        return this.f58205d;
    }

    public SingleLiveEvent<Boolean> z() {
        return this.f58207f;
    }
}
