package com.tplink.iot.viewmodel.quicksetup;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libtapoiotapi.repository.parent.QuickSetupRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import df0.l;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class QsFirmwareViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final QuickSetupRepository f61745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPIoTClientManager f61746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThingContext f61747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<n<ThingFirmware>> f61748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<FwDownloadStatus> f61749e;

    class a implements df0.g<IoTDataWrapper<ThingFirmware>> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(IoTDataWrapper<ThingFirmware> ioTDataWrapper) throws Exception {
            if (ioTDataWrapper == null || ioTDataWrapper.getData() == null) {
                qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get fw失败或没有新固件");
                QsFirmwareViewModel.this.f61748d.postValue(new n(1, null));
            } else {
                qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get fw成功");
                QsFirmwareViewModel.this.f61748d.postValue(new n(0, ioTDataWrapper.getData()));
            }
        }
    }

    class b implements l<IoTDataWrapper<LocalIoTBaseDevice>, t<IoTDataWrapper<ThingFirmware>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ QuickSetupDeviceInfoBean f61751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f61752b;

        b(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
            this.f61751a = quickSetupDeviceInfoBean;
            this.f61752b = i11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<IoTDataWrapper<ThingFirmware>> apply(IoTDataWrapper<LocalIoTBaseDevice> ioTDataWrapper) throws Exception {
            if (ioTDataWrapper == null || ioTDataWrapper.getData() == null) {
                qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get Device Info失败");
                return q.h0(new IoTDataWrapper());
            }
            qb0.a.e("getFirmwareLatestInfoAndDeviceInfo get Device Info成功");
            LocalIoTBaseDevice data = ioTDataWrapper.getData();
            QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = this.f61751a;
            if (quickSetupDeviceInfoBean != null) {
                QsFirmwareViewModel.this.M(quickSetupDeviceInfoBean, this.f61752b);
            }
            return QsFirmwareViewModel.this.v(data);
        }
    }

    class c implements l<FirmwareListResult, t<IoTDataWrapper<ThingFirmware>>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<IoTDataWrapper<ThingFirmware>> apply(FirmwareListResult firmwareListResult) throws Exception {
            return (firmwareListResult == null || firmwareListResult.getFwList() == null || firmwareListResult.getFwList().isEmpty()) ? q.h0(new IoTDataWrapper()) : QsFirmwareViewModel.this.f61745a.N1();
        }
    }

    class d implements df0.g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            QsFirmwareViewModel.this.f61749e.postValue(new FwDownloadStatus(3));
        }
    }

    class e implements df0.g<FwDownloadStatus> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(FwDownloadStatus fwDownloadStatus) throws Exception {
            QsFirmwareViewModel.this.K(fwDownloadStatus);
        }
    }

    class f implements df0.g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FwDownloadStatus f61757a;

        f(FwDownloadStatus fwDownloadStatus) {
            this.f61757a = fwDownloadStatus;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            this.f61757a.setErrorCode(6);
            QsFirmwareViewModel.this.f61749e.postValue(this.f61757a);
        }
    }

    class g implements df0.c<IoTDataWrapper<LocalIoTBaseDevice>, IoTDataWrapper<List<ComponentBean>>, IoTDataWrapper<LocalIoTBaseDevice>> {
        g() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IoTDataWrapper<LocalIoTBaseDevice> apply(IoTDataWrapper<LocalIoTBaseDevice> ioTDataWrapper, IoTDataWrapper<List<ComponentBean>> ioTDataWrapper2) throws Exception {
            if (ioTDataWrapper == null || ioTDataWrapper.getData() == null || ioTDataWrapper2 == null || ioTDataWrapper2.getData() == null) {
                LocalIoTBaseDevice data = ioTDataWrapper != null ? ioTDataWrapper.getData() : null;
                if (QsFirmwareViewModel.this.f61745a.getIoTDeviceContext() != null && QsFirmwareViewModel.this.f61745a.getIoTDeviceContext().getIoTDevice() != null) {
                    if (data != null) {
                        QsFirmwareViewModel.this.f61745a.getIoTDeviceContext().getIoTDevice().setLocalIoTDevice(data);
                    }
                    QsFirmwareViewModel.this.f61745a.getIoTDeviceContext().getIoTDevice().setDeviceState(EnumIoTDeviceState.OFFLINE);
                    QsFirmwareViewModel.this.f61746b.b3();
                }
            } else {
                LocalIoTBaseDevice data2 = ioTDataWrapper.getData();
                if (data2 != null) {
                    data2.setComponents(ioTDataWrapper2.getData());
                }
                if (QsFirmwareViewModel.this.f61745a.getIoTDeviceContext() != null && QsFirmwareViewModel.this.f61745a.getIoTDeviceContext().getIoTDevice() != null) {
                    QsFirmwareViewModel.this.f61745a.getIoTDeviceContext().getIoTDevice().updateLocalIoTDevice(data2);
                    QsFirmwareViewModel.this.f61745a.getIoTDeviceContext().getIoTDevice().setDeviceState(EnumIoTDeviceState.ONLINE);
                    QsFirmwareViewModel.this.f61746b.b3();
                }
            }
            return ioTDataWrapper;
        }
    }

    public QsFirmwareViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f61748d = new MutableLiveData<>();
        this.f61749e = new MutableLiveData<>();
        this.f61747c = thingContext;
        this.f61745a = (QuickSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, QuickSetupRepository.class);
        this.f61746b = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    private String J(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(SSLClient.WHITE_SPACE);
        if (iIndexOf <= 0) {
            return str;
        }
        try {
            return str.substring(0, iIndexOf);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void K(FwDownloadStatus fwDownloadStatus) {
        this.f61749e.postValue(fwDownloadStatus);
        if (fwDownloadStatus == null || fwDownloadStatus.getErrorCode() != 5) {
            return;
        }
        int installTime = fwDownloadStatus.getInstallTime();
        if (installTime > 0) {
            q.f1(installTime, TimeUnit.SECONDS).M0(new f(fwDownloadStatus));
        } else {
            fwDownloadStatus.setErrorCode(6);
            this.f61749e.postValue(fwDownloadStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
        this.f61745a.V1(quickSetupDeviceInfoBean, i11).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q<IoTDataWrapper<ThingFirmware>> v(LocalIoTBaseDevice localIoTBaseDevice) {
        FirmwareInfoParams firmwareInfoParams = new FirmwareInfoParams();
        if (TextUtils.isEmpty(localIoTBaseDevice.getDeviceId())) {
            firmwareInfoParams.setDeviceId(this.f61747c.getDeviceId());
        } else {
            firmwareInfoParams.setDeviceId(localIoTBaseDevice.getDeviceId());
        }
        firmwareInfoParams.setFwId(localIoTBaseDevice.getFwId());
        firmwareInfoParams.setHwId(localIoTBaseDevice.getHwId());
        firmwareInfoParams.setOemId(localIoTBaseDevice.getOemId());
        firmwareInfoParams.setDevFwCurrentVer(J(localIoTBaseDevice.getFwVer()));
        firmwareInfoParams.setLocale(g80.t.e(Locale.getDefault()));
        return this.f61746b.g1(firmwareInfoParams).c1(10L, TimeUnit.SECONDS).t0(new FirmwareListResult()).P(new c());
    }

    private q<IoTDataWrapper<LocalIoTBaseDevice>> w() {
        return q.m1(this.f61745a.M1(), this.f61745a.G1(), new g());
    }

    public String A(String str) {
        return j80.d.c(str);
    }

    public String B() {
        String deviceIdMD5 = this.f61747c.getDeviceIdMD5();
        if (!this.f61747c.isSupportChild() || !this.f61747c.isWiFiSwitchDevice()) {
            return deviceIdMD5;
        }
        for (BaseALIoTDevice baseALIoTDevice : qs.a.f87274a.c(deviceIdMD5)) {
            if (EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER.value().equals(baseALIoTDevice.getCategory()) || baseALIoTDevice.isTapoRemodelKasaDimmer()) {
                return baseALIoTDevice.getDeviceIdMD5();
            }
        }
        return deviceIdMD5;
    }

    public int C(CommonQuickSetupBean commonQuickSetupBean) {
        int iY = commonQuickSetupBean != null ? j.y(commonQuickSetupBean.getComponentResult()) : 0;
        return (iY != 0 || this.f61747c.getIoTDevice() == null || this.f61747c.getIoTDevice().getLocalIoTDevice() == null) ? iY : this.f61747c.getIoTDevice().getLocalIoTDevice().getComponentVersion(EnumIoTComponent.FIRMWARE);
    }

    @SuppressLint({"CheckResult"})
    public void D(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean, int i11) {
        if (this.f61745a != null) {
            w().P(new b(quickSetupDeviceInfoBean, i11)).M0(new a());
        } else {
            qb0.a.e("getFirmwareLatestInfoAndDeviceInfo");
            this.f61748d.postValue(new n<>(1, null));
        }
    }

    public MutableLiveData<FwDownloadStatus> E() {
        return this.f61749e;
    }

    public LiveData<n<ThingFirmware>> F() {
        return this.f61748d;
    }

    public boolean G() {
        return this.f61747c.getIoTDevice() != null && this.f61747c.getIoTDevice().isHub();
    }

    public boolean H() {
        return this.f61747c.getIoTDevice() != null && this.f61747c.getIoTDevice().isSupportIoTComponent(EnumIoTComponent.DIMMER_CALIBRATION);
    }

    public boolean I() {
        return this.f61747c.getIoTDevice() != null && this.f61747c.getIoTDevice().isTapoRemodelKasaHub();
    }

    public void L(int i11) {
        QuickSetupRepository quickSetupRepository = this.f61745a;
        if (quickSetupRepository == null) {
            return;
        }
        quickSetupRepository.setThingAutoUpdateInfo(new AutoUpdateBean(true, i11, 120)).C();
    }

    public void N() {
        QuickSetupRepository quickSetupRepository = this.f61745a;
        if (quickSetupRepository == null) {
            this.f61749e.postValue(new FwDownloadStatus(1));
        } else {
            quickSetupRepository.startFirmwareDownload().G(new e()).E(new d()).L0();
        }
    }

    public String y(String str) {
        return j80.d.a(str);
    }

    public String z(String str) {
        return j80.d.b(str);
    }
}
