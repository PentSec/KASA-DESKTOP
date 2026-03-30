package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.UsrAudioCallback;
import com.tplink.libmediaapi.usralert.UsrAudioApi;
import com.tplink.libtapocameraapi.repo.QuickRespRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.QuickRespCapability;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpmediaother.database.model.c;
import com.tplink.libtpstreampreconnect.bean.UsrAudioType;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class QuickRespViewModel extends AndroidViewModel {
    public final ObservableBoolean A;
    public final ObservableField<String> B;
    public final ObservableBoolean H;
    public final ObservableField<String> I;
    public final ObservableInt L;
    public final ObservableField<String> M;
    public final ObservableBoolean P;
    public final ObservableBoolean Q;
    public final ObservableBoolean W;
    public final ObservableField<String> X;
    public String Y;
    public String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f59347b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f59348b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final QuickRespRepository f59349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediatorLiveData<List<QuickRespItem>> f59350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59353g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59354i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f59355i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59356k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59358p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public String f59359p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final UsrAudioCallback f59360p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<p20.a<Pair<Boolean, Integer>>> f59361q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59362r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59363s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59364v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final MutableLiveData<p20.a<Boolean>> f59365w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MutableLiveData<p20.a<String>> f59366x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ObservableBoolean f59367y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final MutableLiveData<p20.a<UsrDefAudioFile>> f59368z;

    class a implements h80.b<com.tplink.libtpmediaother.database.model.c> {
        a() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.c cVar) {
            ArrayList arrayList = new ArrayList();
            QuickRespCapability quickRespCapabilityA = cVar.k().a();
            if (quickRespCapabilityA.getUsrDefAudioDurationInSecond() == null || quickRespCapabilityA.getUsrDefAudioMaxNum() == null || quickRespCapabilityA.getUsrDefAudioSupport() == null || quickRespCapabilityA.getStartFileID() == null || quickRespCapabilityA.getStartFileID() == null || quickRespCapabilityA.getAudioType() == null) {
                QuickRespViewModel.this.g0();
                return;
            }
            for (int i11 = 0; i11 < cVar.l().size(); i11++) {
                arrayList.add(cVar.l().get(i11).a());
            }
            if (arrayList.isEmpty()) {
                QuickRespViewModel.this.g0();
                return;
            }
            QuickRespViewModel.this.f59355i1 = Integer.parseInt(quickRespCapabilityA.getUsrDefAudioDurationInSecond());
            QuickRespViewModel quickRespViewModel = QuickRespViewModel.this;
            quickRespViewModel.X.set(quickRespViewModel.getApplication().getString(R.string.quick_response_sound_custom_time_limit, Integer.valueOf(QuickRespViewModel.this.f59355i1)));
            QuickRespViewModel.this.f59349c.X(quickRespCapabilityA, arrayList);
        }
    }

    class b implements h80.b<com.tplink.libtpmediaother.database.model.c> {
        b() {
        }

        @Override // h80.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.tplink.libtpmediaother.database.model.c cVar) {
            cVar.z(new c.a(QuickRespViewModel.this.f59349c.H()));
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < QuickRespViewModel.this.f59349c.L().size(); i11++) {
                arrayList.add(new c.b(QuickRespViewModel.this.f59349c.L().get(i11)));
            }
            cVar.A(arrayList);
        }
    }

    class c implements UsrAudioCallback {
        c() {
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onAudioSendFailure(String str, int i11, Exception exc) {
            QuickRespViewModel.this.f59351e.postValue(new p20.a<>(Boolean.TRUE));
            QuickRespViewModel.this.f59354i.postValue(new p20.a<>(Boolean.FALSE));
            QuickRespViewModel.this.X();
            qb0.a.d(QuickRespViewModel.this.f59346a, "onAudioSendFailure");
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onAudioSendFinish(String str) {
            QuickRespViewModel quickRespViewModel = QuickRespViewModel.this;
            quickRespViewModel.f59359p0 = null;
            quickRespViewModel.X();
            QuickRespViewModel.this.Z();
            QuickRespViewModel.this.R();
            qb0.a.d(QuickRespViewModel.this.f59346a, "onAudioSendFinish");
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onCreateFailure(String str, int i11) {
            MutableLiveData<p20.a<Boolean>> mutableLiveData = QuickRespViewModel.this.f59356k;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(new p20.a<>(bool));
            if (i11 == 1) {
                QuickRespViewModel quickRespViewModel = QuickRespViewModel.this;
                quickRespViewModel.f59366x.postValue(new p20.a<>(quickRespViewModel.getApplication().getString(R.string.voice_line_is_busy)));
            } else if (i11 != 4) {
                QuickRespViewModel.this.f59351e.postValue(new p20.a<>(Boolean.TRUE));
            } else {
                QuickRespViewModel.this.g0();
                QuickRespViewModel.this.f59353g.postValue(new p20.a<>(Boolean.TRUE));
            }
            QuickRespViewModel.this.f59354i.postValue(new p20.a<>(bool));
            QuickRespViewModel.this.X();
            qb0.a.d(QuickRespViewModel.this.f59346a, "onCreateFailure: " + i11);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onCreateSuccess(String str, String str2, String str3) {
            QuickRespViewModel quickRespViewModel = QuickRespViewModel.this;
            quickRespViewModel.Y = str2;
            quickRespViewModel.Z = str3;
            UsrAudioApi.startSendAudio(str);
            qb0.a.d(QuickRespViewModel.this.f59346a, "onCreateSuccess");
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onUsrAudioPlay(String str, int i11) {
            if (QuickRespViewModel.this.W.get()) {
                QuickRespViewModel.this.M.set("");
                ObservableField<String> observableField = QuickRespViewModel.this.I;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(QuickRespViewModel.this.e0(i11 / 1000));
                sb2.append(" | ");
                QuickRespViewModel quickRespViewModel = QuickRespViewModel.this;
                sb2.append(quickRespViewModel.e0(quickRespViewModel.L.get() / 1000));
                observableField.set(sb2.toString());
                if (i11 + 50 >= QuickRespViewModel.this.L.get()) {
                    QuickRespViewModel.this.W.set(false);
                }
            }
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onUsrAudioRecordCreate(String str, String str2) {
            QuickRespViewModel quickRespViewModel = QuickRespViewModel.this;
            quickRespViewModel.f59359p0 = str2;
            qb0.a.d(quickRespViewModel.f59346a, QuickRespViewModel.this.f59359p0);
        }

        @Override // com.tplink.libmediaapi.common.apicallback.UsrAudioCallback
        public void onUsrAudioRecordProgress(String str, int i11) {
            QuickRespViewModel.this.L.set(i11);
            QuickRespViewModel.this.I.set("");
            QuickRespViewModel.this.M.set("" + QuickRespViewModel.this.e0(i11 / 1000));
            if (i11 > QuickRespViewModel.this.f59355i1 * 1000) {
                QuickRespViewModel.this.Z0();
            }
        }
    }

    public QuickRespViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59346a = getClass().getSimpleName();
        MediatorLiveData<List<QuickRespItem>> mediatorLiveData = new MediatorLiveData<>();
        this.f59350d = mediatorLiveData;
        this.f59351e = new MutableLiveData<>();
        this.f59352f = new MediatorLiveData();
        this.f59353g = new MutableLiveData<>();
        this.f59354i = new MutableLiveData<>();
        this.f59356k = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.f59357o = new MutableLiveData<>(bool);
        this.f59358p = new MutableLiveData<>();
        this.f59361q = new MutableLiveData<>();
        this.f59362r = new MutableLiveData<>(bool);
        this.f59363s = new MutableLiveData<>();
        this.f59364v = new MutableLiveData<>();
        this.f59365w = new MutableLiveData<>();
        this.f59366x = new MediatorLiveData();
        this.f59367y = new ObservableBoolean(true);
        this.f59368z = new MutableLiveData<>();
        this.A = new ObservableBoolean(false);
        ObservableField<String> observableField = new ObservableField<>("");
        this.B = observableField;
        this.H = new ObservableBoolean(true);
        this.I = new ObservableField<>("");
        this.L = new ObservableInt(0);
        this.M = new ObservableField<>("");
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableBoolean(false);
        this.W = new ObservableBoolean(false);
        this.X = new ObservableField<>("");
        this.Y = null;
        this.Z = null;
        this.f59359p0 = null;
        this.f59348b1 = false;
        this.f59355i1 = 0;
        c cVar = new c();
        this.f59360p1 = cVar;
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59347b = deviceIdMD5;
        QuickRespRepository quickRespRepository = (QuickRespRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, QuickRespRepository.class);
        this.f59349c = quickRespRepository;
        UsrAudioApi.setUsrAudioStreamCallback(deviceIdMD5, cVar);
        observableField.set(d0());
        mediatorLiveData.addSource(quickRespRepository.K(), new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f59706a.y0((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(String str, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f59363s.postValue(new p20.a<>(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0() throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(Boolean bool) throws Exception {
        if (x40.c.a(bool)) {
            this.f59362r.setValue(Boolean.FALSE);
            Q0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0() throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(String str, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f59364v.postValue(new p20.a<>(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0() throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.FALSE));
    }

    private void I0() {
        z70.o.p(this.f59347b, new a());
    }

    private void Q0() {
        z70.o.F(this.f59347b, new b());
    }

    private boolean V(String str) {
        Iterator<QuickRespItem> it = this.f59349c.L().iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getName())) {
                return true;
            }
        }
        return false;
    }

    private void a1() {
        qb0.a.d(this.f59346a, "id:" + this.Y + ", name:" + this.B.get());
        this.f59351e.postValue(new p20.a<>(Boolean.FALSE));
        String str = this.Y;
        String str2 = this.B.get();
        Objects.requireNonNull(str2);
        this.f59368z.postValue(new p20.a<>(new UsrDefAudioFile(str, str2, c0(), this.L.get())));
    }

    private int c0() {
        try {
            return Integer.parseInt(this.Z);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    private String d0() {
        String string = getApplication().getString(R.string.custom_sound);
        int size = this.f59349c.L().size();
        int i11 = 0;
        while (i11 < size) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            i11++;
            sb2.append(i11);
            String string2 = sb2.toString();
            if (!V(string2)) {
                return string2;
            }
        }
        return string + (size + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e0(int i11) {
        return String.format(Locale.US, "%02d:%02d", Integer.valueOf(i11 / 60), Integer.valueOf(i11 % 60));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(Throwable th2) {
        qb0.a.d(this.f59346a, th2.getMessage());
        if ((th2 instanceof CameraException) && ((CameraException) th2).getErrorCode() == 72102) {
            this.f59352f.postValue(new p20.a<>(getApplication().getString(R.string.quick_response_does_not_exist)));
        } else {
            this.f59351e.postValue(new p20.a<>(Boolean.TRUE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Boolean bool) throws Exception {
        if (x40.c.a(bool)) {
            Q0();
            Iterator<QuickRespItem> it = this.f59349c.L().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getId(), this.Y)) {
                    a1();
                    return;
                }
            }
            this.f59351e.postValue(new p20.a<>(Boolean.TRUE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        this.f59354i.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t p0(Boolean bool) throws Exception {
        return this.f59349c.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(Boolean bool) throws Exception {
        this.f59357o.postValue(Boolean.valueOf(k0()));
        Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0() throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(Boolean bool) throws Exception {
        if (x40.c.a(bool)) {
            Q0();
            QuickRespCapability quickRespCapabilityH = this.f59349c.H();
            if (quickRespCapabilityH == null || quickRespCapabilityH.getUsrDefAudioDurationInSecond() == null) {
                return;
            }
            this.f59355i1 = Integer.parseInt(quickRespCapabilityH.getUsrDefAudioDurationInSecond());
            this.X.set(getApplication().getString(R.string.quick_response_sound_custom_time_limit, Integer.valueOf(this.f59355i1)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0() throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.FALSE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(Boolean bool) throws Exception {
        if (x40.c.a(bool)) {
            this.f59362r.setValue(Boolean.FALSE);
            Q0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0() throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.FALSE));
        this.f59358p.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(List list) {
        this.f59350d.postValue(list);
        this.f59357o.postValue(Boolean.valueOf(k0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(io.reactivex.disposables.b bVar) throws Exception {
        this.f59356k.postValue(new p20.a<>(Boolean.TRUE));
    }

    public void J0(int i11) {
        String str = this.B.get();
        if (i11 != -1) {
            List<QuickRespItem> listL = this.f59349c.L();
            listL.get(i11).setName(str);
            this.f59349c.U(new ArrayList<>(listL)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59497a.x0((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f59506a.v0((Boolean) obj);
                }
            }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i4
                @Override // df0.a
                public final void run() throws Exception {
                    this.f59545a.w0();
                }
            }).L0();
        }
    }

    public void K0() {
        UsrAudioApi.createUsrAudioClient(this.f59347b);
        this.f59348b1 = true;
    }

    public void L0() {
        this.W.set(false);
        UsrAudioApi.pausePlayRecordAudio(this.f59347b);
    }

    public void M0(final String str, boolean z11) {
        this.f59349c.T(str, z11).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.o4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59631a.z0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.p4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59640a.A0(str, (Boolean) obj);
            }
        }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.q4
            @Override // df0.a
            public final void run() throws Exception {
                this.f59646a.B0();
            }
        }).L0();
    }

    public void N0() {
        if (!this.f59348b1) {
            UsrAudioApi.setUsrAudioStreamCallback(this.f59347b, this.f59360p1);
            UsrAudioApi.createUsrAudioClient(this.f59347b, this.f59359p0);
        }
        this.W.set(true);
        UsrAudioApi.resumePlayRecordAudio(this.f59347b);
    }

    public void O0(int i11) {
        this.f59361q.postValue(new p20.a<>(new Pair(Boolean.FALSE, Integer.valueOf(i11))));
    }

    public void P0() {
        this.f59361q.postValue(new p20.a<>(new Pair(Boolean.TRUE, null)));
    }

    public void R() {
        this.f59349c.I().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59613a.m0((Boolean) obj);
            }
        }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.n4
            @Override // df0.a
            public final void run() throws Exception {
                this.f59622a.n0();
            }
        }).L0();
    }

    public void R0(boolean z11) {
        if (!z11) {
            this.P.set(false);
        } else {
            this.P.set(false);
            this.B.set(d0());
        }
    }

    public boolean S() {
        String str = this.B.get();
        int length = str != null ? str.getBytes(StandardCharsets.UTF_8).length : 0;
        return length > 0 && length <= 64;
    }

    public void S0(ArrayList<QuickRespItem> arrayList) {
        this.f59349c.U(arrayList).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59536a.C0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.s4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59662a.D0((Boolean) obj);
            }
        }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.x4
            @Override // df0.a
            public final void run() throws Exception {
                this.f59699a.E0();
            }
        }).L0();
    }

    public boolean T() {
        return V(this.B.get());
    }

    public void T0() {
        this.f59365w.postValue(new p20.a<>(Boolean.TRUE));
    }

    public boolean U(int i11) {
        String str = this.B.get();
        List<QuickRespItem> listL = this.f59349c.L();
        for (int i12 = 0; i12 < listL.size(); i12++) {
            QuickRespItem quickRespItem = listL.get(i12);
            if (i12 != i11 && TextUtils.equals(str, quickRespItem.getName())) {
                return true;
            }
        }
        return false;
    }

    public void U0() {
        this.Q.set(true);
        this.H.set(true);
        this.A.set(false);
        UsrAudioApi.startRecordAudio(this.f59347b);
    }

    public void V0(String str) {
        W0(str, -1);
    }

    public boolean W(List<QuickRespItem> list) {
        List<QuickRespItem> listL = this.f59349c.L();
        if (list.size() != listL.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!TextUtils.equals(list.get(i11).getId(), listL.get(i11).getId())) {
                return true;
            }
        }
        return false;
    }

    public void W0(String str, int i11) {
        UsrAudioApi.setUsrAudioStreamCallback(this.f59347b, this.f59360p1);
        if (i11 != -1) {
            List<QuickRespItem> listL = this.f59349c.L();
            if (listL != null) {
                UsrAudioApi.reopenUsrAudioClient(this.f59347b, str, UsrAudioType.QUICK_RESP, listL.get(i11).getId());
            }
        } else {
            UsrAudioApi.openUsrAudioClient(this.f59347b, str, UsrAudioType.QUICK_RESP, this.f59359p0);
        }
        this.f59351e.postValue(new p20.a<>(Boolean.FALSE));
        this.f59354i.postValue(new p20.a<>(Boolean.TRUE));
    }

    public void X() {
        UsrAudioApi.destroyUsrAudioClient(this.f59347b);
        this.f59348b1 = false;
    }

    public void X0() {
        this.W.set(false);
        this.I.set("");
        UsrAudioApi.stopPlayRecordAudio(this.f59347b);
    }

    public void Y(List<String> list) {
        this.f59349c.G(list).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.r4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59653a.o0((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.play.t4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f59667a.p0((Boolean) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.u4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59678a.q0((Boolean) obj);
            }
        }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v4
            @Override // df0.a
            public final void run() throws Exception {
                this.f59685a.r0();
            }
        }).L0();
    }

    public void Y0(final String str) {
        this.f59349c.W().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59554a.F0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59561a.G0(str, (Boolean) obj);
            }
        }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l4
            @Override // df0.a
            public final void run() throws Exception {
                this.f59607a.H0();
            }
        }).L0();
    }

    public void Z() {
        UsrAudioApi.deleteRecordAudio(this.f59347b);
        this.P.set(false);
    }

    public void Z0() {
        this.Q.set(false);
        this.H.set(false);
        UsrAudioApi.stopRecordAudio(this.f59347b);
        this.P.set(true);
        if (TextUtils.isEmpty(this.Y) || TextUtils.isEmpty(this.B.get())) {
            return;
        }
        this.A.set(true);
    }

    public void a0() {
        this.f59362r.postValue(Boolean.TRUE);
    }

    public void b0() {
        this.f59362r.postValue(Boolean.FALSE);
    }

    public QuickRespCapability f0() {
        return this.f59349c.H();
    }

    public void g0() {
        this.f59349c.I().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59716a.s0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f59477a.t0((Boolean) obj);
            }
        }).E(new w4(this)).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b5
            @Override // df0.a
            public final void run() throws Exception {
                this.f59486a.u0();
            }
        }).L0();
    }

    public void h0() {
        I0();
    }

    public void j0(Integer num) {
        if (num != null && num.intValue() != -1) {
            this.B.set(this.f59349c.L().get(num.intValue()).getName());
        }
        this.A.set(false);
        this.P.set(false);
        this.I.set("");
        this.L.set(0);
        this.M.set("");
        this.Q.set(false);
        this.W.set(false);
    }

    public boolean k0() {
        if (this.f59349c.H() == null || this.f59349c.H().getUsrDefAudioMaxNum() == null) {
            return true;
        }
        int i11 = Integer.parseInt(this.f59349c.H().getUsrDefAudioMaxNum());
        Iterator<QuickRespItem> it = this.f59349c.L().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (!it.next().readOnly()) {
                i12++;
            }
        }
        return i12 >= i11;
    }

    public boolean l0(Integer num, String str) {
        if (num == null || num.intValue() == -1) {
            return false;
        }
        QuickRespItem quickRespItem = this.f59349c.L().get(num.intValue());
        return (TextUtils.equals(quickRespItem.getName(), str) || quickRespItem.readOnly()) ? false : true;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        X();
    }
}
