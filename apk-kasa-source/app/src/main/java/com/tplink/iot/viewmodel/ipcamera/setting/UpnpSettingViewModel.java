package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.UpnpSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;

/* JADX INFO: loaded from: classes5.dex */
public class UpnpSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableBoolean f60338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UpnpSettingRepository f60339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f60340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f60341e;

    public UpnpSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60337a = new ObservableBoolean(false);
        this.f60338b = new ObservableBoolean(false);
        this.f60340d = new MutableLiveData<>();
        this.f60341e = tPCameraDeviceContext.getDeviceIdMD5();
        UpnpSettingRepository upnpSettingRepository = (UpnpSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, UpnpSettingRepository.class);
        this.f60339c = upnpSettingRepository;
        this.f60337a.set(g80.i.j(upnpSettingRepository.V1()));
    }

    private void s(Throwable th2) {
        this.f60338b.set(false);
        this.f60340d.postValue(new p20.a<>(getApplication().getString(R.string.common_operation_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(io.reactivex.disposables.b bVar) throws Exception {
        this.f60338b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        this.f60338b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(boolean z11, Throwable th2) throws Exception {
        this.f60337a.set(!z11);
        s(th2);
    }

    private void y(boolean z11) {
        uo.h.D(this.f60341e, z11);
    }

    @SuppressLint({"CheckResult"})
    public void z(final boolean z11) {
        this.f60337a.set(z11);
        this.f60339c.Y1(z11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.bh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60859a.t((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ch
            @Override // df0.a
            public final void run() throws Exception {
                this.f60880a.u();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.dh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                UpnpSettingViewModel.v((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.eh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60968a.w(z11, (Throwable) obj);
            }
        });
        y(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(Boolean bool) throws Exception {
    }
}
