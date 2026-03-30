package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.UsrAudioCallback;
import com.tplink.libmediaapi.usralert.UsrAudioApi;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class CustomAlertViewModel extends AndroidViewModel implements UsrAudioCallback {
    private String A;
    private AlarmSettingRepository B;
    private io.reactivex.disposables.a H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f59867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableField<String> f59868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField<String> f59869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f59873g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59874i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59875k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableField<String> f59877p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<String> f59878q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f59879r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f59880s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ObservableField<String> f59881v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ObservableField<String> f59882w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ObservableInt f59883x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ObservableBoolean f59884y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ObservableBoolean f59885z;

    public CustomAlertViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59867a = new ObservableBoolean(false);
        this.f59868b = new ObservableField<>("");
        this.f59869c = new ObservableField<>("");
        this.f59870d = new ObservableBoolean(true);
        this.f59871e = new MutableLiveData<>(Boolean.FALSE);
        this.f59872f = new MutableLiveData<>();
        this.f59873g = new ObservableBoolean(false);
        this.f59874i = new MutableLiveData<>();
        this.f59875k = new ObservableBoolean(true);
        this.f59876o = new ObservableBoolean(false);
        this.f59877p = new ObservableField<>("");
        this.f59878q = new ObservableField<>("");
        this.f59879r = false;
        this.f59880s = null;
        this.f59881v = new ObservableField<>("");
        this.f59882w = new ObservableField<>("");
        this.f59883x = new ObservableInt(0);
        this.f59884y = new ObservableBoolean(false);
        this.f59885z = new ObservableBoolean(false);
        this.H = new io.reactivex.disposables.a();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.A = deviceIdMD5;
        this.B = (AlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AlarmSettingRepository.class);
        UsrAudioApi.setUsrAudioStreamCallback(this.A, this);
        this.f59868b.set(y());
        this.f59869c.set(getApplication().getString(R.string.alert_sound_custom_time_limit, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(io.reactivex.disposables.b bVar) throws Exception {
        this.f59871e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Boolean bool) throws Exception {
        this.f59874i.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        this.f59872f.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f59871e.postValue(Boolean.FALSE);
    }

    private void M() {
        String str = this.f59878q.get();
        String str2 = this.f59868b.get();
        if (str == null || str2 == null) {
            return;
        }
        this.f59871e.postValue(Boolean.FALSE);
        this.f59874i.postValue(new p20.a<>(Boolean.TRUE));
    }

    private boolean u(String str) {
        Iterator<UsrDefAudioFile> it = this.B.F().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getName()) && !str.equals(this.f59877p.get())) {
                return true;
            }
        }
        return false;
    }

    private String y() {
        String string = getApplication().getString(R.string.alert_sound_custom_sound_title);
        int size = this.B.F().size();
        int i11 = 0;
        while (i11 < size) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            i11++;
            sb2.append(i11);
            String string2 = sb2.toString();
            if (!u(string2)) {
                return string2;
            }
        }
        return string + (size + 1);
    }

    private String z(int i11) {
        return String.format(Locale.US, "%02d:%02d", Integer.valueOf(i11 / 60), Integer.valueOf(i11 % 60));
    }

    public void E(String str) {
        this.H.c(this.B.e1(this.f59878q.get(), str).R0(jf0.a.c()).o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60957a.A((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60976a.B((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61131a.C((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h4
            @Override // df0.a
            public final void run() throws Exception {
                this.f61149a.D();
            }
        }).L0());
    }

    public boolean F() {
        return this.f59876o.get() && this.f59875k.get();
    }

    public void G() {
        UsrAudioApi.createUsrAudioClient(this.A);
        this.f59879r = true;
    }

    public void H() {
        if (!this.f59879r) {
            UsrAudioApi.setUsrAudioStreamCallback(this.A, this);
            UsrAudioApi.createUsrAudioClient(this.A, this.f59880s);
        }
        this.f59885z.set(true);
        UsrAudioApi.resumePlayRecordAudio(this.A);
    }

    public void I() {
        this.f59884y.set(true);
        this.f59875k.set(false);
        this.f59867a.set(false);
        this.f59870d.set(true);
        UsrAudioApi.startRecordAudio(this.A);
    }

    public void J(String str) {
        UsrAudioApi.setUsrAudioStreamCallback(this.A, this);
        if (!this.f59876o.get() || TextUtils.isEmpty(this.f59878q.get())) {
            UsrAudioApi.openUsrAudioClient(this.A, str, "alarm", this.f59880s);
        } else {
            UsrAudioApi.reopenUsrAudioClient(this.A, str, "alarm", this.f59878q.get());
        }
        this.f59871e.postValue(Boolean.TRUE);
    }

    public void K() {
        this.f59885z.set(false);
        this.f59882w.set("");
        UsrAudioApi.pausePlayRecordAudio(this.A);
        UsrAudioApi.stopPlayRecordAudio(this.A);
    }

    public void L() {
        this.f59884y.set(false);
        this.f59870d.set(false);
        UsrAudioApi.stopRecordAudio(this.A);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onAudioSendFailure(String str, int i11, Exception exc) {
        this.f59871e.postValue(Boolean.FALSE);
        this.f59872f.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        this.f59873g.set(true);
        this.f59878q.set("");
        v();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onAudioSendFinish(String str) {
        this.f59880s = null;
        this.f59873g.set(false);
        this.f59878q.set("");
        v();
        w();
        M();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        K();
        this.H.dispose();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onCreateFailure(String str, int i11) {
        this.f59871e.postValue(Boolean.FALSE);
        if (4 == i11) {
            this.f59872f.postValue(new p20.a<>(getApplication().getString(R.string.alert_sound_custom_invalid)));
        } else {
            this.f59872f.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        }
        this.f59873g.set(true);
        this.f59878q.set("");
        v();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onCreateSuccess(String str, String str2, String str3) {
        this.f59878q.set(str2);
        UsrAudioApi.startSendAudio(str);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onUsrAudioPlay(String str, int i11) {
        if (this.f59885z.get()) {
            this.f59882w.set(z(i11 / 1000) + " | " + z(this.f59883x.get() / 1000));
            if (i11 + 50 >= this.f59883x.get()) {
                this.f59885z.set(false);
            }
        }
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onUsrAudioRecordCreate(String str, String str2) {
        this.f59880s = str2;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
    public void onUsrAudioRecordProgress(String str, int i11) {
        if (i11 <= 15000) {
            this.f59883x.set(i11);
            this.f59881v.set(z(15 - (i11 / 1000)));
            return;
        }
        if (this.f59884y.get()) {
            L();
        }
        this.f59883x.set(15000);
        this.f59882w.set(z(0) + " | " + z(15));
    }

    public boolean s() {
        String str = this.f59868b.get();
        int length = str != null ? str.getBytes(StandardCharsets.UTF_8).length : 0;
        return length > 0 && length <= 64;
    }

    public boolean t() {
        return u(this.f59868b.get());
    }

    public void v() {
        UsrAudioApi.destroyUsrAudioClient(this.A);
        this.f59879r = false;
    }

    public void w() {
        UsrAudioApi.deleteRecordAudio(this.A);
        this.f59881v.set("");
    }
}
