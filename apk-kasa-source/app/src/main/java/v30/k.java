package v30;

import android.os.Handler;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.cloud.bean.webservice.params.DataCollectEventBean;
import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import com.tplink.libtpanalytics.bean.EncryptedContent;
import com.tplink.libtpanalytics.bean.EncryptedSourceParam;
import com.tplink.libtpanalytics.bean.EncryptionVersionOption;
import com.tplink.libtpanalytics.bean.EventParams;
import com.tplink.libtpanalytics.bean.PlaintextEventParam;
import com.tplink.libtpanalytics.bean.SourceParams;
import com.tplink.libtpanalytics.net.TPCloudManager;
import df0.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TAMCommit.java */
/* JADX INFO: loaded from: classes6.dex */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g40.b f91169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TPCloudManager f91170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w30.c f91171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g40.c f91172g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f91166a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Gson f91168c = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<d40.a> f91173h = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f91167b = new Handler(w30.a.f91950a.getLooper());

    public k(g40.b bVar, TPCloudManager tPCloudManager, w30.c cVar, g40.c cVar2) {
        this.f91171f = cVar;
        this.f91170e = tPCloudManager;
        this.f91169d = bVar;
        this.f91172g = cVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        d40.a aVarD;
        g40.c cVar = this.f91172g;
        if (cVar == null || !(cVar instanceof j40.f) || (aVarD = ((j40.f) cVar).d()) == null) {
            return;
        }
        this.f91169d.d(aVarD);
    }

    private void B(w30.b bVar, com.google.gson.j jVar, int i11, List<d40.b> list, String str, String str2) {
        DataCollectRequestParams dataCollectRequestParams = new DataCollectRequestParams();
        dataCollectRequestParams.setUvi(str);
        dataCollectRequestParams.setSource(AppPlatform.ANDROID);
        dataCollectRequestParams.setSourceParams(jVar);
        dataCollectRequestParams.setLanguage(this.f91171f.g());
        dataCollectRequestParams.setTimeZone(Integer.valueOf(i11));
        ArrayList arrayList = new ArrayList();
        Iterator<d40.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(l(it.next()));
        }
        y(bVar, 0, 0, list.size(), arrayList, dataCollectRequestParams, list, str2);
    }

    private void k() {
        i40.i.b("events count > 20000");
        this.f91169d.l();
        this.f91169d.f();
        A();
        this.f91173h.clear();
    }

    private DataCollectEventBean l(d40.b bVar) {
        DataCollectEventBean dataCollectEventBean = new DataCollectEventBean();
        dataCollectEventBean.setCurrentTime(bVar.m());
        dataCollectEventBean.setEventId(bVar.g());
        dataCollectEventBean.setEventParams(this.f91168c.A(o(bVar)).f());
        dataCollectEventBean.setUserId(bVar.n());
        dataCollectEventBean.setPageViewId(bVar.f());
        return dataCollectEventBean;
    }

    private String m() {
        EncryptedContent encryptedContent = new EncryptedContent();
        encryptedContent.setAppId(this.f91171f.c());
        encryptedContent.setAppVersion(this.f91171f.d());
        encryptedContent.setRegion(this.f91171f.k());
        encryptedContent.setNetworkType(this.f91171f.i());
        encryptedContent.setMobileBrand(this.f91171f.h().b());
        encryptedContent.setMobileModel(this.f91171f.h().c());
        encryptedContent.setResolution(this.f91171f.h().d());
        encryptedContent.setDpi(this.f91171f.h().a());
        encryptedContent.setSystemVersion(this.f91171f.j());
        return this.f91172g.a(this.f91168c.u(encryptedContent));
    }

    private List<EncryptionVersionOption> n() {
        ArrayList arrayList = new ArrayList();
        for (d40.a aVar : this.f91173h) {
            EncryptionVersionOption encryptionVersionOption = new EncryptionVersionOption();
            encryptionVersionOption.setEncryptionVersionOptionId(aVar.a());
            encryptionVersionOption.setKey(aVar.b());
            encryptionVersionOption.setKeySize(aVar.c());
            encryptionVersionOption.setTransformation(aVar.d());
            arrayList.add(encryptionVersionOption);
        }
        return arrayList;
    }

    private EventParams o(d40.b bVar) {
        EventParams eventParams = new EventParams();
        PlaintextEventParam plaintextEventParam = (PlaintextEventParam) this.f91168c.l(bVar.k(), PlaintextEventParam.class);
        String strE = bVar.e();
        int iC = bVar.c();
        eventParams.setEncryptedEventParam(strE);
        eventParams.setPlaintextEventParam(plaintextEventParam);
        eventParams.setEncryptedVersion(iC);
        if (!TextUtils.isEmpty(bVar.d())) {
            eventParams.setEncryptedVersionOptionId(bVar.d());
        }
        String strB = bVar.b().equals(this.f91171f.d()) ? null : bVar.b();
        String strL = bVar.l().equals(this.f91171f.k()) ? null : bVar.l();
        String strH = bVar.h().equals(this.f91171f.g()) ? null : bVar.h();
        String strJ = bVar.j().equals(this.f91171f.j()) ? null : bVar.j();
        EncryptedSourceParam encryptedSourceParam = new EncryptedSourceParam();
        encryptedSourceParam.setAppVersion(strB);
        encryptedSourceParam.setLanguage(strH);
        encryptedSourceParam.setRegion(strL);
        encryptedSourceParam.setSystemVersion(strJ);
        if (encryptedSourceParam.isNotAllNull()) {
            String strA = this.f91172g.a(this.f91168c.u(encryptedSourceParam));
            if (strE != null) {
                eventParams.setEncryptedSourceParam(strA);
            }
        }
        return eventParams;
    }

    private SourceParams p(String str) {
        SourceParams sourceParams = new SourceParams();
        g40.c cVar = this.f91172g;
        if (cVar != null && (cVar instanceof j40.f) && !TextUtils.isEmpty(((j40.f) cVar).e())) {
            sourceParams.setEncryptVersionOptionId(((j40.f) this.f91172g).e());
        }
        if (!this.f91173h.isEmpty()) {
            sourceParams.setEncryptVersionOption(n());
        }
        sourceParams.setEncryptedContent(m());
        sourceParams.setEncryptedVersion(2);
        sourceParams.setLibraryVersion(4);
        sourceParams.setCommitMethod(str);
        return sourceParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(final String str) {
        long jH = this.f91169d.h();
        List<String> listA = this.f91169d.a();
        i40.i.b("event count before:" + jH + "  commitMethod:" + str);
        for (final String str2 : listA) {
            if (!this.f91166a) {
                this.f91166a = true;
                if (jH >= 20000) {
                    k();
                    this.f91166a = false;
                } else {
                    this.f91169d.i(str2).G(new df0.g() { // from class: v30.e
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f91149a.r((Integer) obj);
                        }
                    }).G(new df0.g() { // from class: v30.f
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f91150a.s(str, str2, (Integer) obj);
                        }
                    }).E(new df0.g() { // from class: v30.g
                        @Override // df0.g
                        public final void accept(Object obj) {
                            ((Throwable) obj).printStackTrace();
                        }
                    }).A(new df0.a() { // from class: v30.h
                        @Override // df0.a
                        public final void run() throws Exception {
                            this.f91153a.u();
                        }
                    }).L0();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Integer num) throws Exception {
        this.f91173h.clear();
        this.f91173h.addAll(this.f91169d.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(String str, String str2, Integer num) throws Exception {
        if (num.intValue() > 0) {
            com.google.gson.j jVarF = this.f91168c.A(p(str)).f();
            int iG = i40.h.g();
            String strM = this.f91171f.m() != null ? this.f91171f.m() : "";
            w30.b bVar = new w30.b(0);
            while (bVar.b().intValue() < num.intValue() && bVar.b().intValue() >= 0) {
                List<d40.b> listB = this.f91169d.b(bVar.b().intValue());
                if (listB.size() == 0) {
                    break;
                }
                i40.i.b("upload:" + bVar + "---" + listB.size());
                B(bVar, jVarF, iG, listB, strM, str2);
            }
            this.f91169d.j();
            if (bVar.b().equals(num)) {
                this.f91169d.f();
                A();
                i40.i.b("上报成功");
            }
            this.f91173h.clear();
            i40.i.b("event count after:" + this.f91169d.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        this.f91166a = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean v(List list, int i11, w30.b bVar, DataCollectRequestParams dataCollectRequestParams, int i12, int i13, int i14, List list2, String str, CloudResult cloudResult) throws Exception {
        this.f91169d.e(list.subList(0, i11));
        bVar.a(i11);
        dataCollectRequestParams.setEventList(null);
        int i15 = i12 + i11;
        if (i15 < i13) {
            i40.i.b("递归上报");
            y(bVar, i14 + 1, i15, i13, list2.subList(i11, list2.size()), dataCollectRequestParams, list.subList(i11, list.size()), str);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(w30.b bVar, Throwable th2) throws Exception {
        bVar.c(-1);
        this.f91169d.j();
        if (this.f91169d.h() >= 20000) {
            k();
        }
        i40.i.b("上报失败");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.f91169d.j();
        this.f91169d.l();
        this.f91169d.f();
    }

    private void y(final w30.b bVar, final int i11, final int i12, final int i13, final List<DataCollectEventBean> list, final DataCollectRequestParams dataCollectRequestParams, final List<d40.b> list2, final String str) {
        if (i12 >= i13 || i11 >= 5) {
            return;
        }
        ArrayList<DataCollectEventBean> arrayList = new ArrayList<>();
        final int size = list.size();
        while (size > 0) {
            arrayList.addAll(list.subList(0, size));
            dataCollectRequestParams.setEventList(arrayList);
            if (this.f91168c.u(dataCollectRequestParams).getBytes().length <= 1048576) {
                break;
            }
            arrayList.clear();
            dataCollectRequestParams.setEventList(null);
            size /= 2;
        }
        if (size <= 0 || size > list.size()) {
            return;
        }
        this.f91170e.p(dataCollectRequestParams, str).i0(new l() { // from class: v30.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f91154a.v(list2, size, bVar, dataCollectRequestParams, i12, i13, i11, list, str, (CloudResult) obj);
            }
        }).E(new df0.g() { // from class: v30.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f91164a.w(bVar, (Throwable) obj);
            }
        }).L0();
    }

    public void j(final String str) {
        if (i40.f.a()) {
            this.f91167b.post(new Runnable() { // from class: v30.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91147a.q(str);
                }
            });
        }
    }

    public void z(boolean z11) {
        if (z11) {
            a.a().c(this);
            this.f91167b.post(new Runnable() { // from class: v30.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91145a.A();
                }
            });
        } else {
            a.a().d();
            this.f91167b.post(new Runnable() { // from class: v30.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91146a.x();
                }
            });
        }
    }
}
