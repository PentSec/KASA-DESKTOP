package com.tplink.iot.viewmodel.common;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;

/* JADX INFO: loaded from: classes5.dex */
public class LocationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediatorLiveData<Integer> f58111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThingBaseRepository f58112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CameraHubSettingRepository f58113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThingContext f58114d;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            LocationViewModel.this.f58111a.postValue(30);
        }
    }

    class b implements g<DeviceLocationInfo> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                LocationViewModel.this.f58111a.postValue(30);
                return;
            }
            int iIntValue = deviceLocationInfo.getLatitude().intValue();
            int iIntValue2 = deviceLocationInfo.getLongitude().intValue();
            if (j.V(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue))) {
                LocationViewModel.this.s(iIntValue2, iIntValue);
            } else {
                LocationViewModel.this.f58111a.postValue(30);
            }
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            LocationViewModel.this.f58111a.postValue(0);
        }
    }

    class d implements g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (n0.d(th2)) {
                LocationViewModel.this.f58111a.postValue(-1012);
            } else {
                LocationViewModel.this.f58111a.postValue(-1);
            }
        }
    }

    public LocationViewModel(@NonNull Application application, @NonNull ThingContext thingContext) {
        super(application);
        this.f58111a = new MediatorLiveData<>();
        this.f58114d = thingContext;
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        if (ioTDevice != null) {
            if (ioTDevice.isTapoPowerStripChildDevice() || ioTDevice.isTapoSwitchChildDevice()) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ioTDevice.getOriginalDeviceIdMD5());
                if (baseALIoTDeviceW0 != null) {
                    this.f58112b = c30.b.i(baseALIoTDeviceW0.getDeviceIdMD5());
                    return;
                } else {
                    this.f58112b = c30.b.i(ioTDevice.getDeviceIdMD5());
                    return;
                }
            }
            if (!ioTDevice.isSubDevice()) {
                this.f58112b = c30.b.i(ioTDevice.getDeviceIdMD5());
                return;
            }
            BaseALIoTDevice baseALIoTDeviceW02 = TPIoTClientManager.W0(ioTDevice.getParentDeviceIDMD5());
            if (baseALIoTDeviceW02 == null) {
                this.f58112b = c30.b.i(ioTDevice.getDeviceIdMD5());
            } else if (baseALIoTDeviceW02.isCameraHub()) {
                this.f58113c = (CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(baseALIoTDeviceW02.getDeviceIdMD5(), CameraHubSettingRepository.class);
            } else {
                this.f58112b = c30.b.i(baseALIoTDeviceW02.getDeviceIdMD5());
            }
        }
    }

    private ze0.a p() {
        qb0.a.d("LocationViewModel", "getDeviceRunningInfo after set location success.");
        ThingBaseRepository thingBaseRepositoryH = c30.b.h(this.f58114d);
        return thingBaseRepositoryH instanceof AbstractThingRepository ? ((AbstractThingRepository) thingBaseRepositoryH).getDeviceRunningInfo().b0() : thingBaseRepositoryH instanceof AbstractSubThingRepository ? ((AbstractSubThingRepository) thingBaseRepositoryH).getDeviceRunningInfo().b0() : ze0.a.e();
    }

    public void q() {
        m00.c.h().g(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME).G(new b()).E(new a()).L0();
    }

    public LiveData<Integer> r() {
        return this.f58111a;
    }

    @SuppressLint({"CheckResult"})
    public void s(int i11, int i12) {
        ze0.a aVarP = ze0.a.p(new Throwable("Null Device Repository"));
        ThingBaseRepository thingBaseRepository = this.f58112b;
        if (thingBaseRepository instanceof AbstractThingRepository) {
            aVarP = ((AbstractThingRepository) thingBaseRepository).setGeographicLocation(i11, i12);
        } else if (thingBaseRepository instanceof AbstractSubThingRepository) {
            aVarP = ((AbstractSubThingRepository) thingBaseRepository).setGeographicLocation(i11, i12);
        } else {
            CameraHubSettingRepository cameraHubSettingRepository = this.f58113c;
            if (cameraHubSettingRepository != null) {
                aVarP = cameraHubSettingRepository.f1(new LocationInfo(i11, i12));
            }
        }
        aVarP.c(p()).u(bf0.a.a()).E(new c(), new d());
    }
}
