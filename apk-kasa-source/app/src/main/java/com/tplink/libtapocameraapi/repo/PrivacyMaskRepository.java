package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CoverConfig;
import com.tplink.libtapocameranetwork.model.CoverConfigInfo;
import com.tplink.libtapocameranetwork.model.CoverConfigRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class PrivacyMaskRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<n20.f> f66164b;

    public PrivacyMaskRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66164b = new MutableLiveData<>();
    }

    private CoverConfigRegion H(n20.e eVar) {
        return new CoverConfigRegion(eVar.c(), eVar.d(), eVar.b(), eVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K(n20.f fVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(boolean z11, Boolean bool) throws Exception {
        n20.f value = this.f66164b.getValue();
        if (value == null) {
            value = new n20.f();
        }
        value.c(z11);
        this.f66164b.setValue(value);
        R(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean N(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean O(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(List list, Boolean bool) throws Exception {
        n20.f value = this.f66164b.getValue();
        if (value == null) {
            value = new n20.f();
        }
        value.d(list);
        this.f66164b.setValue(value);
    }

    private void R(boolean z11) {
        if (getIoTDeviceContext() == null || getIoTDeviceContext().getDeviceIdMD5() == null || w10.e.l(getIoTDeviceContext().getDeviceIdMD5()) || !z11) {
            return;
        }
        w10.e.z(getIoTDeviceContext().getDeviceIdMD5(), true);
    }

    public static n20.f S(CoverConfigInfo coverConfigInfo) {
        CoverConfig config = coverConfigInfo.getConfig();
        List<CoverConfigRegion> regions = coverConfigInfo.getRegions();
        n20.f fVar = new n20.f();
        if (config != null) {
            fVar.c("on".equals(config.getEnabled()));
        }
        if (regions != null) {
            ArrayList arrayList = new ArrayList(regions.size());
            for (CoverConfigRegion coverConfigRegion : regions) {
                n20.e eVar = new n20.e();
                eVar.g(a30.g.e(coverConfigRegion.getX(), 0));
                eVar.h(a30.g.e(coverConfigRegion.getY(), 0));
                eVar.f(a30.g.e(coverConfigRegion.getWidth(), 0));
                eVar.e(a30.g.e(coverConfigRegion.getHeight(), 0));
                arrayList.add(eVar);
            }
            fVar.d(arrayList);
        }
        return fVar;
    }

    public ze0.q<Boolean> I() {
        ze0.q qVarO0 = t().O2().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.pf
            @Override // df0.l
            public final Object apply(Object obj) {
                return PrivacyMaskRepository.S((CoverConfigInfo) obj);
            }
        }).o0(bf0.a.a());
        final MutableLiveData<n20.f> mutableLiveData = this.f66164b;
        Objects.requireNonNull(mutableLiveData);
        return qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.qf
            @Override // df0.g
            public final void accept(Object obj) {
                mutableLiveData.setValue((n20.f) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.rf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PrivacyMaskRepository.J((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.sf
            @Override // df0.l
            public final Object apply(Object obj) {
                return PrivacyMaskRepository.K((n20.f) obj);
            }
        });
    }

    public ze0.q<Boolean> T(final boolean z11) {
        return t().M7(z11).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.wf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PrivacyMaskRepository.L((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.xf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66725a.M(z11, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.yf
            @Override // df0.l
            public final Object apply(Object obj) {
                return PrivacyMaskRepository.N((Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> U(final List<n20.e> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<n20.e> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(H(it.next()));
        }
        return t().N1(arrayList).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.tf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PrivacyMaskRepository.P((Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.uf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66665a.Q(list, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.vf
            @Override // df0.l
            public final Object apply(Object obj) {
                return PrivacyMaskRepository.O((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(Throwable th2) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(Throwable th2) throws Exception {
    }
}
