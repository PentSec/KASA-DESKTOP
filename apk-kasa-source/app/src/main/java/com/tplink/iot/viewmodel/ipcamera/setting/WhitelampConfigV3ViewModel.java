package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.WhiteLampConfigV3;
import com.tplink.libtapocameranetwork.model.WhitelampCapability;

/* JADX INFO: loaded from: classes5.dex */
public class WhitelampConfigV3ViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceModel f60353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NightVisionRepository f60354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BatterySettingRepository f60355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f60356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<String> f60357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediatorLiveData<Boolean> f60358g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<Integer> f60359i;

    class a implements df0.g<WhitelampCapability> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WhitelampCapability whitelampCapability) throws Exception {
            if (whitelampCapability == null || whitelampCapability.getWtlIntensityRange() == null) {
                return;
            }
            WhitelampConfigV3ViewModel.this.f60359i.postValue(Integer.valueOf(Integer.parseInt(whitelampCapability.getWtlIntensityRange())));
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            WhitelampConfigV3ViewModel.this.f60356e.set(false);
        }
    }

    class c implements df0.g<io.reactivex.disposables.b> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            WhitelampConfigV3ViewModel.this.f60356e.set(true);
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            WhitelampConfigV3ViewModel.this.f60356e.set(false);
        }
    }

    class e implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WhiteLampConfigV3 f60364a;

        e(WhiteLampConfigV3 whiteLampConfigV3) {
            this.f60364a = whiteLampConfigV3;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            WhitelampConfigV3ViewModel.this.v().postValue(this.f60364a);
            WhitelampConfigV3ViewModel.this.f60357f.postValue(WhitelampConfigV3ViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class f implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WhiteLampConfigV3 f60366a;

        f(WhiteLampConfigV3 whiteLampConfigV3) {
            this.f60366a = whiteLampConfigV3;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            WhitelampConfigV3ViewModel.this.f60356e.set(true);
            WhitelampConfigV3ViewModel.this.v().postValue(this.f60366a);
        }
    }

    public WhitelampConfigV3ViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60356e = new ObservableBoolean(false);
        this.f60357f = new MutableLiveData<>();
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.f60358g = mediatorLiveData;
        this.f60359i = new MutableLiveData<>();
        this.f60352a = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60353b = tPCameraDeviceContext.getCameraDevice() == null ? DeviceModel.CAMERA_C200 : DeviceModel.fromValue(tPCameraDeviceContext.getCameraDevice().getModel());
        this.f60354c = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60352a, NightVisionRepository.class);
        BatterySettingRepository batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60352a, BatterySettingRepository.class);
        this.f60355d = batterySettingRepository;
        mediatorLiveData.addSource(batterySettingRepository.f65931d, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.rh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f61470a.C((BatteryPowerSave) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Boolean bool) throws Exception {
        this.f60356e.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f60356e.set(false);
        this.f60357f.postValue(getApplication().getString(R.string.general_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(BatteryPowerSave batteryPowerSave) {
        this.f60358g.postValue(Boolean.valueOf(z()));
    }

    public void D(Integer num, Integer num2) {
        WhiteLampConfigV3 whiteLampConfigV3;
        WhiteLampConfigV3 value = v().getValue();
        if (value != null) {
            whiteLampConfigV3 = new WhiteLampConfigV3(value.getWtlIntensityLevel(), value.getWtlForceTime());
            if (num != null) {
                whiteLampConfigV3.setWtlIntensityLevel(num.toString());
            }
            if (num2 != null) {
                whiteLampConfigV3.setWtlForceTime(num2.toString());
            }
        } else {
            whiteLampConfigV3 = new WhiteLampConfigV3(num, num2);
        }
        this.f60354c.T1(whiteLampConfigV3).H(new f(whiteLampConfigV3)).E(new e(value)).A(new d()).L0();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.f60358g.removeSource(this.f60355d.f65931d);
        super.onCleared();
    }

    public MutableLiveData<String> t() {
        return this.f60357f;
    }

    public MutableLiveData<Integer> u() {
        return this.f60359i;
    }

    public MutableLiveData<WhiteLampConfigV3> v() {
        return this.f60354c.d1();
    }

    @SuppressLint({"CheckResult"})
    public void w() {
        this.f60354c.j1().H(new c()).A(new b()).M0(new a());
    }

    @SuppressLint({"CheckResult"})
    public void y() {
        this.f60356e.set(true);
        this.f60354c.e1().N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ph
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61380a.A((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61450a.B((Throwable) obj);
            }
        });
    }

    public boolean z() {
        return this.f60355d.e0();
    }
}
