package com.tplink.iot.viewmodel.common;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import df0.g;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;

/* JADX INFO: loaded from: classes5.dex */
public class LocationCameraViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediatorLiveData<Integer> f58105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CameraSettingRepository f58106b;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            LocationCameraViewModel.this.f58105a.postValue(30);
        }
    }

    class b implements g<DeviceLocationInfo> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                LocationCameraViewModel.this.f58105a.postValue(30);
                return;
            }
            int iIntValue = deviceLocationInfo.getLatitude().intValue();
            int iIntValue2 = deviceLocationInfo.getLongitude().intValue();
            if (j.V(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue))) {
                LocationCameraViewModel.this.r(iIntValue2, iIntValue);
            } else {
                LocationCameraViewModel.this.f58105a.postValue(30);
            }
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            LocationCameraViewModel.this.f58105a.postValue(0);
        }
    }

    class d implements g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                LocationCameraViewModel.this.f58105a.postValue(-1012);
            } else {
                LocationCameraViewModel.this.f58105a.postValue(-1);
            }
        }
    }

    public LocationCameraViewModel(@NonNull Application application, @NonNull TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f58105a = new MediatorLiveData<>();
        this.f58106b = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraSettingRepository.class);
    }

    public void p() {
        m00.c.h().g(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME).G(new b()).E(new a()).L0();
    }

    public LiveData<Integer> q() {
        return this.f58105a;
    }

    @SuppressLint({"CheckResult"})
    public void r(int i11, int i12) {
        ze0.a aVarP = ze0.a.p(new Throwable("Null Device Repository"));
        CameraSettingRepository cameraSettingRepository = this.f58106b;
        if (cameraSettingRepository != null) {
            aVarP = cameraSettingRepository.M1(new LocationInfo(i11, i12));
        }
        aVarP.u(bf0.a.a()).E(new c(), new d());
    }
}
