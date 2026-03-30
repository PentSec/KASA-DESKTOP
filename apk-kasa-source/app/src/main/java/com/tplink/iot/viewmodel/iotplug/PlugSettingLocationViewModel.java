package com.tplink.iot.viewmodel.iotplug;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.Utils.n0;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;

/* JADX INFO: loaded from: classes5.dex */
public class PlugSettingLocationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugRepository f58836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SingleLiveEvent<Integer> f58837b;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            PlugSettingLocationViewModel.this.f58837b.postValue(0);
        }
    }

    class b implements df0.g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                n0.f();
            } else {
                PlugSettingLocationViewModel.this.f58837b.postValue(-1);
            }
        }
    }

    public PlugSettingLocationViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58837b = new SingleLiveEvent<>();
        this.f58836a = (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, PlugRepository.class);
    }

    public String p() {
        LocalIoTBaseDevice value = this.f58836a.getDeviceInfoLiveData().getValue();
        return value != null ? value.getLocation() : "";
    }

    public SingleLiveEvent<Integer> q() {
        return this.f58837b;
    }

    @SuppressLint({"CheckResult"})
    public void r(String str) {
        this.f58836a.I3(str).u(bf0.a.a()).E(new a(), new b());
    }
}
