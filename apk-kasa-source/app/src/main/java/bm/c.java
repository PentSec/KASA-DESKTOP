package bm;

import android.text.TextUtils;
import android.util.Log;
import androidx.work.PeriodicWorkRequest;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.ListRulesRequest;
import com.tplinkra.router.iotrouter.rules.impl.ListRulesResponse;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleResponse;
import com.tplinkra.router.iotrouter.xml.Rule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RuleListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<bm.b> implements bm.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1335e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1336b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    zd0.a f1337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.tplink.hellotp.features.rules.a f1338d;

    /* JADX INFO: compiled from: RuleListPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f1339c;

        a(List list) {
            this.f1339c = list;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, ListRulesResponse.class) && c.this.C8()) {
                List<Rule> listing = ((ListRulesResponse) iOTResponse.getData()).getListing();
                ArrayList arrayList = new ArrayList();
                if (listing != null) {
                    Iterator<Rule> it = listing.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new cm.c(it.next()));
                    }
                }
                c.this.B8().setData(c.this.J8(this.f1339c, arrayList));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            Log.e(c.f1335e, "Failed to get rules " + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: RuleListPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, DeleteRuleResponse.class) && c.this.C8()) {
                List<Rule> listF = c.this.f1338d.f();
                ArrayList arrayList = new ArrayList();
                if (listF != null) {
                    Iterator<Rule> it = listF.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new cm.c(it.next()));
                    }
                }
                c.this.B8().setData(arrayList);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: renamed from: bm.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RuleListPresenter.java */
    class C0035c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ cm.b f1342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f1343d;

        C0035c(cm.b bVar, int i11) {
            this.f1342c = bVar;
            this.f1343d = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, UpdateRuleResponse.class) && c.this.C8()) {
                this.f1342c.c(false);
                c.this.B8().vb(this.f1342c.f(), this.f1343d, true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            this.f1342c.c(false);
            c.this.B8().vb(this.f1342c.f(), this.f1343d, false);
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            this.f1342c.c(false);
            c.this.B8().vb(this.f1342c.f(), this.f1343d, false);
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: RuleListPresenter.java */
    class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ cm.b f1345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f1346d;

        d(cm.b bVar, int i11) {
            this.f1345c = bVar;
            this.f1346d = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, UpdateRuleResponse.class) && c.this.C8()) {
                this.f1345c.c(false);
                c.this.B8().vb(this.f1345c.f(), this.f1346d, false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            this.f1345c.c(false);
            c.this.B8().vb(this.f1345c.f(), this.f1346d, true);
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            this.f1345c.c(false);
            c.this.B8().vb(this.f1345c.f(), this.f1346d, true);
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar, com.tplink.hellotp.features.rules.a aVar2) {
        this.f1337c = aVar;
        this.f1338d = aVar2;
    }

    private void F8(cm.b bVar, int i11) {
        UserContext userContextO = td0.c.o(this.f1337c);
        Rule ruleG = this.f1338d.g(Long.valueOf(bVar.f()));
        if (ruleG == null) {
            I8(false, bVar, i11);
        }
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        ruleG.setSuspend(Boolean.TRUE);
        updateRuleRequest.setRule(ruleG);
        this.f1338d.invoke(td0.c.l(ContextFactory.b(userContextO, null), updateRuleRequest), new d(bVar, i11));
    }

    private void G8(cm.b bVar, int i11) {
        UserContext userContextO = td0.c.o(this.f1337c);
        Rule ruleG = this.f1338d.g(Long.valueOf(bVar.f()));
        if (ruleG == null) {
            I8(true, bVar, i11);
        }
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        ruleG.setSuspend(Boolean.FALSE);
        updateRuleRequest.setRule(ruleG);
        this.f1338d.invoke(td0.c.l(ContextFactory.b(userContextO, null), updateRuleRequest), new C0035c(bVar, i11));
    }

    private List<cm.b> H8() {
        List<Rule> listF = this.f1338d.f();
        ArrayList arrayList = new ArrayList();
        if (listF != null) {
            Iterator<Rule> it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(new cm.c(it.next()));
            }
        }
        return arrayList;
    }

    private void I8(boolean z11, cm.b bVar, int i11) {
        if (C8()) {
            bVar.c(false);
            B8().vb(bVar.f(), i11, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<cm.b> J8(List<cm.b> list, List<cm.b> list2) {
        ArrayList arrayList = new ArrayList();
        for (cm.b bVar : list2) {
            try {
                if (list.indexOf(bVar) == -1) {
                    arrayList.add(bVar);
                } else {
                    bVar.c(list.get(list.indexOf(bVar)).a());
                    arrayList.add(bVar);
                }
            } catch (IndexOutOfBoundsException e11) {
                Log.e(f1335e, "illegal index ", e11);
            }
        }
        return arrayList;
    }

    @Override // bm.a
    public void I6(cm.b bVar, boolean z11, int i11) {
        if (z11) {
            G8(bVar, i11);
        } else {
            F8(bVar, i11);
        }
    }

    @Override // bm.a
    public void Y(cm.b bVar) {
        UserContext userContextO = td0.c.o(this.f1337c);
        DeleteRuleRequest deleteRuleRequest = new DeleteRuleRequest();
        deleteRuleRequest.setId(Long.valueOf(bVar.f()));
        this.f1338d.invoke(td0.c.l(ContextFactory.b(userContextO, null), deleteRuleRequest), new b());
    }

    @Override // bm.a
    public void f6(List<cm.b> list, boolean z11) {
        if (this.f1337c.c0() && this.f1337c.k0()) {
            if (C8()) {
                list = J8(list, H8());
                B8().setData(list);
            }
            if (z11 || System.currentTimeMillis() - this.f1336b >= PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
                this.f1336b = System.currentTimeMillis();
                UserContext userContextO = td0.c.o(this.f1337c);
                this.f1338d.invoke(td0.c.l(ContextFactory.b(userContextO, null), new ListRulesRequest()), new a(list));
            }
        }
    }
}
