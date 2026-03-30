package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MediatorLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.QuickRespCapability;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.QuickResponseConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class QuickRespRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f66165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickRespCapability f66166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<QuickRespItem> f66167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MediatorLiveData<List<QuickRespItem>> f66168e;

    public QuickRespRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66168e = new MediatorLiveData<>();
        this.f66165b = tPCameraDeviceContext.getDeviceIdMD5();
        this.f66167d = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(Boolean bool) throws Exception {
        List<QuickRespItem> list = this.f66167d;
        if (list == null) {
            return;
        }
        this.f66168e.postValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(QuickResponseConfig quickResponseConfig) throws Exception {
        this.f66166c = quickResponseConfig.getQuickRespCapability();
        this.f66167d.clear();
        if (quickResponseConfig.getQuickRespList() != null) {
            this.f66167d.addAll(quickResponseConfig.getQuickRespList());
            V();
            this.f66168e.postValue(this.f66167d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean O(QuickResponseConfig quickResponseConfig) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(List list) throws Exception {
        this.f66167d.clear();
        this.f66167d.addAll(list);
        V();
        this.f66168e.postValue(this.f66167d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Q(List list) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(ArrayList arrayList, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f66167d.clear();
            this.f66167d.addAll(arrayList);
            V();
            this.f66168e.postValue(this.f66167d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int S(QuickRespItem quickRespItem, QuickRespItem quickRespItem2) {
        return Integer.compare(Integer.parseInt(quickRespItem.getIndex() == null ? "1" : quickRespItem.getIndex()), Integer.parseInt(quickRespItem2.getIndex() != null ? quickRespItem2.getIndex() : "1"));
    }

    private void V() {
        Collections.sort(this.f66167d, new Comparator() { // from class: com.tplink.libtapocameraapi.repo.cg
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return QuickRespRepository.S((QuickRespItem) obj, (QuickRespItem) obj2);
            }
        });
    }

    public ze0.q<Boolean> G(List<String> list) {
        return t().h2(list).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.dg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66336a.M((Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public QuickRespCapability H() {
        return this.f66166c;
    }

    public ze0.q<Boolean> I() {
        return t().U3().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.zf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66757a.N((QuickResponseConfig) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ag
            @Override // df0.l
            public final Object apply(Object obj) {
                return QuickRespRepository.O((QuickResponseConfig) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> J() {
        return t().T3().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.eg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66360a.P((List) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.fg
            @Override // df0.l
            public final Object apply(Object obj) {
                return QuickRespRepository.Q((List) obj);
            }
        }).o0(bf0.a.a());
    }

    public MediatorLiveData<List<QuickRespItem>> K() {
        return this.f66168e;
    }

    public List<QuickRespItem> L() {
        return this.f66167d;
    }

    public ze0.q<Boolean> T(String str, boolean z11) {
        return t().r7(str, z11).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public ze0.q<Boolean> U(final ArrayList<QuickRespItem> arrayList) {
        return t().K8(arrayList).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.bg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66236a.R(arrayList, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> W() {
        return t().j9().k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    public void X(QuickRespCapability quickRespCapability, List<QuickRespItem> list) {
        this.f66166c = quickRespCapability;
        this.f66167d.clear();
        this.f66167d.addAll(list);
        V();
        this.f66168e.postValue(this.f66167d);
    }
}
