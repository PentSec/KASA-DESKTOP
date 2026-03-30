package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DiagnoseStatus;
import com.tplink.libtapocameranetwork.model.ImageFlip;
import com.tplink.libtapocameranetwork.model.SystemInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
public class LdcDianoseSettingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<Boolean> f66050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<Boolean> f66051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<Boolean> f66052d;

    class a implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f66053a;

        a(boolean z11) {
            this.f66053a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (!this.f66053a || bool == null || bool.booleanValue()) {
                return;
            }
            LdcDianoseSettingRepository.this.f66052d.postValue(Boolean.TRUE);
        }
    }

    class b implements df0.c<Boolean, DiagnoseStatus, Boolean> {
        b() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool, DiagnoseStatus diagnoseStatus) throws Exception {
            return Boolean.valueOf(bool != null && bool.booleanValue() && diagnoseStatus != null && TextUtils.equals(diagnoseStatus.getStatus(), RobotCleanConfigParams.TYPE_RUNNING));
        }
    }

    class c implements df0.l<Boolean, ze0.t<Boolean>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return LdcDianoseSettingRepository.this.b0(true).t(1L, TimeUnit.SECONDS);
        }
    }

    class d implements df0.l<SystemInfo, ze0.t<Boolean>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(SystemInfo systemInfo) throws Exception {
            return LdcDianoseSettingRepository.this.e0(TextUtils.equals(systemInfo.getDiagnoseMode(), "on"));
        }
    }

    class e implements df0.l<Boolean, ze0.t<Boolean>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return LdcDianoseSettingRepository.this.t().Q7(true).k(t20.m.o()).R0(jf0.a.c()).E(new bb.d());
        }
    }

    class f implements df0.l<ResponseBody, ze0.t<String>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<String> apply(ResponseBody responseBody) throws Exception {
            InputStream inputStreamByteStream = responseBody.byteStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStreamByteStream.read(bArr);
                if (i11 == -1) {
                    String string = byteArrayOutputStream.toString();
                    byteArrayOutputStream.close();
                    return ze0.q.h0(string);
                }
                byteArrayOutputStream.write(bArr, 0, i11);
                byteArrayOutputStream.flush();
            }
        }
    }

    public LdcDianoseSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66050b = new MutableLiveData<>();
        this.f66051c = new MutableLiveData<>();
        this.f66052d = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(Throwable th2) {
        boolean z11 = th2 instanceof CameraException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean R(SystemInfo systemInfo) throws Exception {
        return Boolean.valueOf("on".equals(systemInfo.getDiagnoseMode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) throws Exception {
        this.f66051c.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean T(ImageFlip imageFlip) throws Exception {
        return Boolean.valueOf("on".equals(imageFlip.getLdc()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(Boolean bool) throws Exception {
        this.f66050b.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Boolean bool) throws Exception {
        this.f66051c.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean W(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        this.f66051c.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(boolean z11, Boolean bool) throws Exception {
        this.f66050b.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(boolean z11, Throwable th2) throws Exception {
        this.f66050b.postValue(Boolean.valueOf(!z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a0(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> e0(boolean z11) {
        return z11 ? t().Q7(false).k(t20.m.o()).R0(jf0.a.c()).P(new e()).E(new bb.d()) : t().Q7(true).k(t20.m.o()).R0(jf0.a.c()).E(new bb.d());
    }

    public ze0.q<String> M() {
        return t().m2().R0(jf0.a.c()).P(new f()).E(new bb.d());
    }

    public MutableLiveData<Boolean> N() {
        return this.f66051c;
    }

    public MutableLiveData<Boolean> O() {
        return this.f66050b;
    }

    public MutableLiveData<Boolean> P() {
        return this.f66052d;
    }

    public ze0.q<Boolean> b0(boolean z11) {
        return ze0.q.h(t().V2().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.d7
            @Override // df0.l
            public final Object apply(Object obj) {
                return LdcDianoseSettingRepository.R((SystemInfo) obj);
            }
        }).E(new bb.d()), t().W2().k(t20.m.i()).R0(jf0.a.c()), new b()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.f7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66372a.S((Boolean) obj);
            }
        }).G(new a(z11)).E(new bb.d());
    }

    public ze0.q<Boolean> c0() {
        return t().q3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.g7
            @Override // df0.l
            public final Object apply(Object obj) {
                return LdcDianoseSettingRepository.T((ImageFlip) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.h7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66414a.U((Boolean) obj);
            }
        }).E(new bb.d());
    }

    public ze0.q<Boolean> d0(boolean z11) {
        return !z11 ? t().Q7(false).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66494a.V((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.m7
            @Override // df0.g
            public final void accept(Object obj) {
                this.f66516a.Q((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.n7
            @Override // df0.l
            public final Object apply(Object obj) {
                return LdcDianoseSettingRepository.W((Boolean) obj);
            }
        }) : t().V2().k(t20.m.i()).R0(jf0.a.c()).P(new d()).P(new c()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.e7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66349a.X((Throwable) obj);
            }
        });
    }

    public ze0.q<Boolean> f0(final boolean z11) {
        return t().i8(z11).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.i7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66435a.Y(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.j7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66454a.Z(z11, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k7
            @Override // df0.l
            public final Object apply(Object obj) {
                return LdcDianoseSettingRepository.a0((Boolean) obj);
            }
        });
    }
}
