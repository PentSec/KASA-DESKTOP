package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.RecordAudioRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;

/* JADX INFO: loaded from: classes5.dex */
public class RecordAudioSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableBoolean f60264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecordAudioRepository f60265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<p20.a<String>> f60266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f60267e;

    public RecordAudioSettingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60263a = new ObservableBoolean(false);
        this.f60264b = new ObservableBoolean(false);
        this.f60266d = new MutableLiveData<>();
        this.f60267e = tPCameraDeviceContext.getDeviceIdMD5();
        RecordAudioRepository recordAudioRepository = (RecordAudioRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, RecordAudioRepository.class);
        this.f60265c = recordAudioRepository;
        this.f60263a.set(recordAudioRepository.V1());
    }

    private void s(Throwable th2) {
        this.f60264b.set(false);
        this.f60266d.postValue(new p20.a<>(getApplication().getString(R.string.common_operation_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(io.reactivex.disposables.b bVar) throws Exception {
        this.f60264b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        this.f60264b.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(boolean z11, Throwable th2) throws Exception {
        this.f60263a.set(!z11);
        s(th2);
    }

    private void y(boolean z11) {
        uo.h.A(this.f60267e, z11);
    }

    @SuppressLint({"CheckResult"})
    public void z(final boolean z11) {
        this.f60263a.set(z11);
        this.f60265c.Z1(z11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.te
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61530a.t((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ue
            @Override // df0.a
            public final void run() throws Exception {
                this.f61550a.u();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ve
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                RecordAudioSettingViewModel.v((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.we
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61629a.w(z11, (Throwable) obj);
            }
        });
        y(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(Boolean bool) throws Exception {
    }
}
