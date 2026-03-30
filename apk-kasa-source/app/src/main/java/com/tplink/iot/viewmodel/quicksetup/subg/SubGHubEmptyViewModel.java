package com.tplink.iot.viewmodel.quicksetup.subg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yc0.b;

/* JADX INFO: loaded from: classes5.dex */
public class SubGHubEmptyViewModel extends SubGBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPIoTClientManager f61944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediatorLiveData<List<BaseALIoTDevice>> f61945b;

    public SubGHubEmptyViewModel(@NonNull Application application) {
        super(application);
        this.f61945b = new MediatorLiveData<>();
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.f61944a = tPIoTClientManager;
        this.f61945b.addSource(tPIoTClientManager.Q0(), new Observer() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f62016a.s((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
            if (baseALIoTDevice.isTapoProtocolHub()) {
                arrayList.add(baseALIoTDevice);
            }
        }
        this.f61945b.postValue(arrayList);
    }

    public LiveData<List<BaseALIoTDevice>> p() {
        return this.f61945b;
    }

    @NonNull
    public List<String> q(@NonNull SubDeviceModel subDeviceModel) {
        return subDeviceModel.isCamera() ? new ArrayList(b.c.CameraHubModels) : new ArrayList(com.tplink.iot.view.quicksetup.base.d.d());
    }

    public List<String> r(@NonNull SubDeviceModel subDeviceModel) {
        return com.tplink.iot.view.quicksetup.base.d.k();
    }
}
