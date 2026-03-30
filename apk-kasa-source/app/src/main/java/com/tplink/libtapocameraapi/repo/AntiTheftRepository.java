package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtapocameranetwork.model.AntiTheftStatus;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.OptionSwitch;

/* JADX INFO: loaded from: classes6.dex */
public class AntiTheftRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Boolean> f65894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<AntiTheftStatus> f65895c;

    class a implements df0.g<AntiTheftStatus> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(AntiTheftStatus antiTheftStatus) throws Exception {
            AntiTheftRepository.this.f65895c.postValue(antiTheftStatus);
            AntiTheftRepository.this.R(antiTheftStatus);
        }
    }

    public AntiTheftRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65894b = new MutableLiveData<>(Boolean.FALSE);
        MutableLiveData<AntiTheftStatus> mutableLiveData = new MutableLiveData<>();
        this.f65895c = mutableLiveData;
        mutableLiveData.postValue(new AntiTheftStatus(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f65894b.postValue(Boolean.valueOf(!g80.i.j(r2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(CommonStatus commonStatus) throws Exception {
        this.f65894b.postValue(Boolean.valueOf(OptionSwitch.isOn(commonStatus.getEnabled())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean N(CommonStatus commonStatus) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean O(AntiTheftStatus antiTheftStatus) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(AntiTheftStatus antiTheftStatus) {
        CameraBasicInfo basicInfo = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getBasicInfo() : null;
        if (basicInfo == null) {
            return;
        }
        basicInfo.setAntiTheftStatus(antiTheftStatus.getStatus());
    }

    public ze0.q<Boolean> F() {
        return t().H7(new CommonStatus(!g80.i.j(this.f65894b))).k(t20.m.o()).o0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.r0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66592a.L((Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return Boolean.valueOf(org.apache.commons.lang.b.d((Boolean) obj));
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> G() {
        return t().z2().k(t20.m.i()).o0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.p0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66559a.M((CommonStatus) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.q0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AntiTheftRepository.N((CommonStatus) obj);
            }
        }).o0(bf0.a.a());
    }

    public MutableLiveData<Boolean> H() {
        return this.f65894b;
    }

    public ze0.q<Boolean> I() {
        return t().A2().k(t20.m.i()).o0(jf0.a.c()).G(new a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.t0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AntiTheftRepository.O((AntiTheftStatus) obj);
            }
        }).o0(bf0.a.a());
    }

    public MutableLiveData<AntiTheftStatus> J() {
        return this.f65895c;
    }

    public boolean K() {
        return g80.i.j(this.f65894b);
    }

    public void P(CommonStatus commonStatus) {
        this.f65894b.postValue(Boolean.valueOf(OptionSwitch.isOn(commonStatus.getEnabled())));
    }

    public void Q(String str) {
        AntiTheftStatus antiTheftStatus = (AntiTheftStatus) g80.i.f(this.f65895c, new AntiTheftStatus(0));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        antiTheftStatus.setStatus(Integer.valueOf(OptionSwitch.isOn(str) ? 1 : 0));
        this.f65895c.postValue(antiTheftStatus);
    }
}
