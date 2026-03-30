package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class AutoUpdateSettingViewMode extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TPCameraDeviceContext f59845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FirmwareRepository f59846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<AutoUpdateInfo> f59847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f59848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SingleLiveEvent<Integer> f59849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f59850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AutoUpdateInfo f59851g;

    public AutoUpdateSettingViewMode(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59847c = new MutableLiveData<>();
        this.f59848d = new SingleLiveEvent<>();
        this.f59849e = new SingleLiveEvent<>();
        this.f59850f = new io.reactivex.disposables.a();
        this.f59845a = tPCameraDeviceContext;
        this.f59846b = (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, FirmwareRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(io.reactivex.disposables.b bVar) throws Exception {
        this.f59848d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        this.f59848d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(AutoUpdateInfo autoUpdateInfo) throws Exception {
        this.f59851g = autoUpdateInfo;
        this.f59847c.postValue(autoUpdateInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(io.reactivex.disposables.b bVar) throws Exception {
        this.f59848d.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f59848d.setValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Boolean bool) throws Exception {
        this.f59849e.setValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f59849e.setValue(-1);
    }

    private String M(int i11) {
        StringBuilder sb2;
        String str;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        if (i12 < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
        }
        sb2.append(i12);
        String string = sb2.toString();
        if (i13 < 10) {
            str = "0" + i13;
        } else {
            str = "" + i13;
        }
        return string + SSLClient.COLON + str;
    }

    public SingleLiveEvent<Integer> A() {
        return this.f59849e;
    }

    public int B(String str) {
        if (!Pattern.compile("(\\d{2}):(\\d{2})").matcher(str).matches()) {
            return 180;
        }
        String[] strArrSplit = str.split(SSLClient.COLON);
        return (Integer.parseInt(strArrSplit[0]) * 60) + Integer.parseInt(strArrSplit[1]);
    }

    public boolean C() {
        return this.f59845a.getIoTDevice() != null && this.f59845a.getIoTDevice().isHub();
    }

    public void L(boolean z11, int i11) {
        this.f59850f.c(this.f59846b.o0(new AutoUpdateInfo(OptionSwitch.fromBoolean(z11).getRaw(), M(i11), 120)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z2
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61667a.H((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a3
            @Override // df0.a
            public final void run() throws Exception {
                this.f60372a.I();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60721a.J((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60864a.K((Throwable) obj);
            }
        }));
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59850f.dispose();
    }

    public void w() {
        this.f59850f.c(this.f59846b.R().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60886a.D((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e3
            @Override // df0.a
            public final void run() throws Exception {
                this.f60956a.E();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60975a.F((AutoUpdateInfo) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AutoUpdateSettingViewMode.G((Throwable) obj);
            }
        }));
    }

    public LiveData<AutoUpdateInfo> y() {
        return this.f59847c;
    }

    public SingleLiveEvent<Boolean> z() {
        return this.f59848d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(Throwable th2) throws Exception {
    }
}
