package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LdcDianoseSettingRepository;
import com.tplink.libtapocameraapi.repo.RecordPlanRepository;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.HardDiskInfo;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SDCardFormatStatus;
import com.tplink.libtapocameranetwork.model.SdCardFormatProgress;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.SettingCompositeV2;
import com.tplink.libtapocameranetwork.model.SingleChildCameraSDCardInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SDCardManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class bg {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f60847c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraSettingRepository f60849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f60850f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f60845a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.reactivex.subjects.c<String> f60848d = PublishSubject.x1();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f60851g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    io.reactivex.disposables.b f60852h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<String> f60853i = new MutableLiveData<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f60854j = new MutableLiveData<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g80.k f60846b = g80.k.a();

    /* JADX INFO: compiled from: SDCardManager.java */
    class a implements df0.l<String, ze0.t<?>> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(String str) throws Exception {
            return bg.this.K(str, false);
        }
    }

    /* JADX INFO: compiled from: SDCardManager.java */
    class b implements df0.l<HardDiskInfo, String> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(HardDiskInfo hardDiskInfo) throws Exception {
            bg.this.v(hardDiskInfo);
            return hardDiskInfo.getStatus();
        }
    }

    /* JADX INFO: compiled from: SDCardManager.java */
    class c implements df0.l<CameraComponent, ze0.t<Boolean>> {

        /* JADX INFO: compiled from: SDCardManager.java */
        class a implements df0.l<SettingCompositeV2, Boolean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean apply(@NonNull SettingCompositeV2 settingCompositeV2) throws Exception {
                return Boolean.valueOf(bg.this.f60849e.I0());
            }
        }

        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(@NonNull CameraComponent cameraComponent) throws Exception {
            return bg.this.f60849e.C0(cameraComponent).i0(new a());
        }
    }

    public bg(String str) {
        this.f60847c = str;
    }

    private String A() {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f60847c);
        return com.tplink.iot.Utils.iot.q.h(AppContext.f64084c, baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceType() : null, baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceName() : null, baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceModel() : null);
    }

    private LdcDianoseSettingRepository B() {
        return (LdcDianoseSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, LdcDianoseSettingRepository.class);
    }

    @SuppressLint({"CheckResult"})
    private void D(SdCardRepository sdCardRepository, final int i11) {
        x();
        this.f60851g = false;
        if (i11 > 0) {
            this.f60853i.postValue(I(i11));
        }
        this.f60852h = sdCardRepository.J().R0(jf0.a.c()).q(2L, TimeUnit.SECONDS).w0(new df0.e() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.lf
            @Override // df0.e
            public final boolean a() {
                return this.f61248a.X();
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.mf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61267a.Y(i11, (SdCardFormatProgress) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.nf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61289a.Z((Throwable) obj);
            }
        });
    }

    private ze0.q<RecordPlanRepository> F() {
        return ze0.q.h0((RecordPlanRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, RecordPlanRepository.class));
    }

    private ze0.q<SdCardRepository> G() {
        return ze0.q.h0((SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, SdCardRepository.class));
    }

    private String I(int i11) {
        return A() + ": " + AppContext.f64084c.getString(R.string.playback_initializing_sd_card) + "(" + i11 + "%)";
    }

    private SdCardRepository J() {
        return (SdCardRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, SdCardRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public ze0.q<Boolean> K(String str, final boolean z11) {
        return ze0.q.h0(str).N(new df0.n() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.wf
            @Override // df0.n
            public final boolean test(Object obj) {
                return bg.a0((String) obj);
            }
        }).N(new df0.n() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xf
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f61648a.b0(z11, (String) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.yf
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61665a.c0((String) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.zf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61680a.e0((Boolean) obj);
            }
        });
    }

    public static boolean L(String str) {
        return "formatting".equals(str);
    }

    public static boolean N(String str) {
        return "normal".equals(str);
    }

    public static boolean O(String str) {
        return "unformatted".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(HardDiskInfo hardDiskInfo, String str, Response response) throws Exception {
        if (response.getResult() != null) {
            List<SingleChildCameraSDCardInfo> deviceList = ((MultiChildCameraSDCardInfos) response.getResult()).getDeviceList();
            if (deviceList.isEmpty()) {
                return;
            }
            float fQ = SdCardRepository.Q(hardDiskInfo.getTotalVideoSpace());
            float fQ2 = SdCardRepository.Q(hardDiskInfo.getFreeVideoSpace());
            Iterator<SingleChildCameraSDCardInfo> it = deviceList.iterator();
            float fQ3 = 0.0f;
            while (it.hasNext()) {
                fQ3 += SdCardRepository.Q(it.next().getUsedSpace());
            }
            float f11 = (fQ - fQ2) - fQ3;
            if (f11 > 0.0f) {
                if (!qo.c.e(Float.valueOf(f11)) || qo.c.d(str)) {
                    this.f60854j.postValue(new p20.a<>(Boolean.FALSE));
                } else {
                    this.f60854j.postValue(new p20.a<>(Boolean.TRUE));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Q(String str, CameraComponent cameraComponent) throws Exception {
        return cameraComponent.getComponent(ComponentType.SD_CARD) == 2 ? qo.c.d(str) ? ze0.q.K() : J().I(null) : ze0.q.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(HardDiskInfo hardDiskInfo) throws Exception {
        String status = hardDiskInfo.getStatus();
        if (SdCardStatus.NORMAL.getRaw().equals(status) || SdCardStatus.INSUFFICIENT.getRaw().equals(status) || SdCardStatus.FULL.getRaw().equals(status)) {
            String strM = u10.a.m();
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            String str = strM + "_" + this.f60847c;
            if (r10.d.H0().c(str, false)) {
                return;
            }
            r10.d.H0().h(str, true);
            uo.f.z(this.f60847c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean S(HardDiskInfo hardDiskInfo) throws Exception {
        if (!"dilatant_suspect".equals(hardDiskInfo.getDetectStatus())) {
            return true;
        }
        qb0.a.f("SDCardManager", "Status is cid dilatant suspect");
        if (!this.f60846b.e(this.f60847c + "edit_dilatant_suspect", false)) {
            this.f60846b.h(this.f60847c + "edit_dilatant_suspect", true);
            this.f60848d.onNext("dilatant_suspect");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U(Throwable th2) throws Exception {
        qb0.a.f("SDCardManager", "======================");
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(SdCardRepository sdCardRepository, Boolean bool) throws Exception {
        qb0.a.f("SDCardManager", "format start");
        D(sdCardRepository, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(final SdCardRepository sdCardRepository) throws Exception {
        sdCardRepository.E().M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61447a.V(sdCardRepository, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean X() throws Exception {
        return this.f60850f >= 100 || this.f60851g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(int i11, SdCardFormatProgress sdCardFormatProgress) throws Exception {
        if (SDCardFormatStatus.FAILED == SDCardFormatStatus.fromString(sdCardFormatProgress.getResult())) {
            qb0.a.f("SDCardManager", "progress =======>status==fail");
            this.f60851g = true;
            this.f60848d.onNext("formatFail");
            this.f60853i.postValue("");
            return;
        }
        int i12 = Integer.parseInt(sdCardFormatProgress.getPercent());
        this.f60850f = i12;
        this.f60853i.postValue(I(i12));
        qb0.a.f("SDCardManager", "progress =======>" + this.f60850f);
        if (this.f60850f >= 100) {
            this.f60853i.postValue("");
            if (i11 == -1) {
                i0();
            }
            K("normal", true).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        this.f60851g = true;
        this.f60853i.postValue("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a0(String str) throws Exception {
        return N(str) || O(str) || L(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b0(boolean z11, String str) throws Exception {
        if (!N(str)) {
            if (L(str)) {
                qb0.a.f("SDCardManager", "formatting status");
                k0();
                return false;
            }
            qb0.a.f("SDCardManager", "Status is unformatted");
            this.f60848d.onNext("unformatted");
            return false;
        }
        qb0.a.f("SDCardManager", "Status is normal");
        if ("".equals(this.f60846b.f(this.f60847c, ""))) {
            qb0.a.f("SDCardManager", "First discover status is normal");
            this.f60846b.i(this.f60847c, "normal");
            return true;
        }
        if (!z11) {
            qb0.a.f("SDCardManager", "Already discover status is normal");
            return false;
        }
        qb0.a.f("SDCardManager", "formatted success");
        this.f60848d.onNext("formatSuccess");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t c0(String str) throws Exception {
        return z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Boolean bool, RecordPlanRepository recordPlanRepository) throws Exception {
        qb0.a.f("SDCardManager", "isDetectOpen=" + bool);
        if (bool.booleanValue()) {
            this.f60848d.onNext("recordOpen");
        } else {
            this.f60848d.onNext("recordClose");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(final Boolean bool) throws Exception {
        qb0.a.f("SDCardManager", "get isDetectOpen and try to set Record Schedule Config");
        F().M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.of
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61308a.d0(bool, (RecordPlanRepository) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t f0(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.DIAGNOSE) ? B().b0(false) : ze0.q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(SdCardFormatProgress sdCardFormatProgress) throws Exception {
        SDCardFormatStatus sDCardFormatStatusFromString = SDCardFormatStatus.fromString(sdCardFormatProgress.getResult());
        qb0.a.f("SDCardManager", "updateFormatSdCardStatusOnlyOnce----" + sdCardFormatProgress.getResult());
        if (SDCardFormatStatus.WAITING == sDCardFormatStatusFromString) {
            this.f60850f = Integer.parseInt(sdCardFormatProgress.getPercent());
            D(J(), this.f60850f);
        }
    }

    @SuppressLint({"CheckResult"})
    private void k0() {
        qb0.a.f("SDCardManager", "updateFormatSdCardStatusOnlyOnce----");
        J().J().R0(jf0.a.c()).M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.kf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61230a.g0((SdCardFormatProgress) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(@NonNull final HardDiskInfo hardDiskInfo) {
        String status = hardDiskInfo.getStatus();
        if (!(SdCardStatus.NORMAL.getRaw().equals(status) || SdCardStatus.INSUFFICIENT.getRaw().equals(status) || SdCardStatus.FULL.getRaw().equals(status))) {
            if (SdCardStatus.OFFLINE.getRaw().equals(status)) {
                j0(false);
                return;
            }
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f60847c);
        if (baseALIoTDeviceW0 == null || baseALIoTDeviceW0.isUserRoleTypeDevice()) {
            return;
        }
        boolean z11 = baseALIoTDeviceW0.isCamera() && baseALIoTDeviceW0.isSubDevice();
        final String parentDeviceIDMD5 = baseALIoTDeviceW0.getParentDeviceIDMD5();
        if (!z11 || TextUtils.isEmpty(parentDeviceIDMD5)) {
            return;
        }
        ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, CommonCameraRepository.class)).V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ag
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f60385a.Q(parentDeviceIDMD5, (CameraComponent) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.jf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61205a.P(hardDiskInfo, parentDeviceIDMD5, (Response) obj);
            }
        }).L0();
    }

    public MutableLiveData<p20.a<Boolean>> C() {
        return this.f60854j;
    }

    public io.reactivex.subjects.c<String> E() {
        return this.f60848d;
    }

    public MutableLiveData<String> H() {
        return this.f60853i;
    }

    public ze0.q<Boolean> M() {
        return ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, CommonCameraRepository.class)).V1().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.rf
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f61468a.f0((CameraComponent) obj);
            }
        });
    }

    public void h0() {
        this.f60846b.h(this.f60847c + "edit", true);
    }

    public void i0() {
        this.f60845a = false;
        this.f60846b.g(this.f60847c);
        this.f60846b.g(this.f60847c + "edit");
        this.f60846b.g(this.f60847c + "edit_cid_illegal");
        this.f60846b.g(this.f60847c + "edit_dilatant_suspect");
    }

    public void j0(boolean z11) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f60847c);
        if (baseALIoTDeviceW0 == null) {
            return;
        }
        qo.c.f(baseALIoTDeviceW0.getParentDeviceIDMD5(), z11);
    }

    @SuppressLint({"CheckResult"})
    public void w() {
        if (this.f60845a) {
            k0();
        } else {
            this.f60845a = true;
            G().P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.if
                @Override // df0.l
                public final Object apply(Object obj) {
                    return ((SdCardRepository) obj).H();
                }
            }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.sf
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61486a.R((HardDiskInfo) obj);
                }
            }).N(new df0.n() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.tf
                @Override // df0.n
                public final boolean test(Object obj) {
                    return this.f61531a.S((HardDiskInfo) obj);
                }
            }).i0(new b()).P(new a()).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.uf
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    bg.T(obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.vf
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    bg.U((Throwable) obj);
                }
            });
        }
    }

    public void x() {
        this.f60853i.postValue("");
        io.reactivex.disposables.b bVar = this.f60852h;
        if (bVar != null) {
            bVar.dispose();
            this.f60852h = null;
        }
    }

    @SuppressLint({"CheckResult"})
    public void y() {
        qb0.a.f("SDCardManager", "format click");
        G().M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61378a.W((SdCardRepository) obj);
            }
        });
    }

    public ze0.q<Boolean> z() {
        String str = this.f60847c;
        if (str == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        CommonCameraRepository commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class);
        CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60847c, CameraSettingRepository.class);
        this.f60849e = cameraSettingRepository;
        return cameraSettingRepository.I0() ? ze0.q.h0(Boolean.TRUE) : commonCameraRepository.V1().P(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T(Object obj) throws Exception {
    }
}
