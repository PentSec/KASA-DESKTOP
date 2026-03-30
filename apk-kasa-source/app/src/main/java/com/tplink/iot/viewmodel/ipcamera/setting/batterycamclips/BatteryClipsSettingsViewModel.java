package com.tplink.iot.viewmodel.ipcamera.setting.batterycamclips;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BatteryClipsSettingRepository;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.ClipsConfig;
import df0.g;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryClipsSettingsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceModel f60824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BatteryClipsSettingRepository f60825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BatterySettingRepository f60826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f60827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<String> f60828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<Integer> f60829g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<Integer> f60830i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<Integer> f60831k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MediatorLiveData<Boolean> f60832o;

    class a implements g<ClipsConfig> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ClipsConfig clipsConfig) throws Exception {
            if (clipsConfig != null) {
                BatteryClipsSettingsViewModel.this.C(clipsConfig);
            }
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryClipsSettingsViewModel.this.f60828f.postValue(BatteryClipsSettingsViewModel.this.getApplication().getString(R.string.general_failed));
            BatteryClipsSettingsViewModel.this.f60829g.postValue(5);
            BatteryClipsSettingsViewModel.this.f60830i.postValue(6);
            BatteryClipsSettingsViewModel.this.f60831k.postValue(60);
        }
    }

    class c implements df0.a {
        c() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryClipsSettingsViewModel.this.f60827e.set(false);
        }
    }

    class d implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClipsConfig f60836a;

        d(ClipsConfig clipsConfig) {
            this.f60836a = clipsConfig;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryClipsSettingsViewModel.this.f60828f.postValue(BatteryClipsSettingsViewModel.this.getApplication().getString(R.string.general_failed));
            BatteryClipsSettingsViewModel.this.C(this.f60836a);
        }
    }

    class e implements g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClipsConfig f60838a;

        e(ClipsConfig clipsConfig) {
            this.f60838a = clipsConfig;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryClipsSettingsViewModel.this.C(this.f60838a);
        }
    }

    public BatteryClipsSettingsViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60827e = new ObservableBoolean(false);
        this.f60828f = new MutableLiveData<>();
        this.f60829g = new MutableLiveData<>();
        this.f60830i = new MutableLiveData<>();
        this.f60831k = new MutableLiveData<>();
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.f60832o = mediatorLiveData;
        this.f60823a = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60824b = tPCameraDeviceContext.getCameraDevice() == null ? DeviceModel.CAMERA_C200 : DeviceModel.fromValue(tPCameraDeviceContext.getCameraDevice().getModel());
        this.f60825c = (BatteryClipsSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60823a, BatteryClipsSettingRepository.class);
        BatterySettingRepository batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60823a, BatterySettingRepository.class);
        this.f60826d = batterySettingRepository;
        mediatorLiveData.addSource(batterySettingRepository.f65931d, new Observer() { // from class: uy.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f90995a.B((BatteryPowerSave) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(BatteryPowerSave batteryPowerSave) {
        this.f60832o.postValue(Boolean.valueOf(A()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(ClipsConfig clipsConfig) {
        this.f60829g.postValue(Integer.valueOf(clipsConfig.getRetriggerTime() != null ? clipsConfig.getRetriggerTime().intValue() : 5));
        this.f60830i.postValue(Integer.valueOf(clipsConfig.getRecordBuffer() != null ? clipsConfig.getRecordBuffer().intValue() : 6));
        this.f60831k.postValue(Integer.valueOf(clipsConfig.getClipsLength() != null ? clipsConfig.getClipsLength().intValue() : 20));
    }

    public boolean A() {
        return this.f60826d.e0();
    }

    public void D(Integer num, Integer num2, Integer num3) {
        ClipsConfig clipsConfig = new ClipsConfig();
        ClipsConfig clipsConfig2 = new ClipsConfig();
        if (num == null) {
            num = this.f60829g.getValue();
        }
        clipsConfig.setRetriggerTime(num);
        if (num2 == null) {
            num2 = this.f60830i.getValue();
        }
        clipsConfig.setRecordBuffer(num2);
        if (num3 == null) {
            num3 = this.f60831k.getValue();
        }
        clipsConfig.setClipsLength(num3);
        clipsConfig2.setClipsLength(this.f60831k.getValue());
        clipsConfig2.setRecordBuffer(this.f60830i.getValue());
        clipsConfig2.setRetriggerTime(this.f60829g.getValue());
        this.f60825c.H(clipsConfig).o(new e(clipsConfig)).m(new d(clipsConfig2)).C();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.f60832o.removeSource(this.f60826d.f65931d);
        super.onCleared();
    }

    public MutableLiveData<Integer> u() {
        return this.f60831k;
    }

    public MutableLiveData<String> v() {
        return this.f60828f;
    }

    public MutableLiveData<Integer> w() {
        return this.f60829g;
    }

    public MutableLiveData<Integer> y() {
        return this.f60830i;
    }

    @SuppressLint({"CheckResult"})
    public void z() {
        this.f60827e.set(true);
        this.f60825c.D().A(new c()).N0(new a(), new b());
    }
}
