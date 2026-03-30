package wl;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.router.iotrouter.rules.RouterRules;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.ReadRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.ReadRuleResponse;
import com.tplinkra.router.iotrouter.xml.Rule;

/* JADX INFO: compiled from: RuleEditPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<wl.b> implements wl.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f92220d = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.hellotp.features.rules.a f92221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f92222c;

    /* JADX INFO: compiled from: RuleEditPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Long f92223c;

        a(Long l11) {
            this.f92223c = l11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            Rule rule = ((ReadRuleResponse) iOTResponse.getData()).getRule();
            if (d.this.C8()) {
                d.this.B8().v2(rule);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(d.f92220d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f92220d, "onFailed to load rule + " + this.f92223c);
        }
    }

    /* JADX INFO: compiled from: RuleEditPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Long f92225c;

        b(Long l11) {
            this.f92225c = l11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().v1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(d.f92220d, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f92220d, "onFailed to delete rule - " + this.f92225c);
            if (d.this.C8()) {
                d.this.B8().h(iOTResponse);
            }
        }
    }

    public d(RouterRules routerRules, zd0.a aVar) {
        this.f92221b = (com.tplink.hellotp.features.rules.a) routerRules;
        this.f92222c = aVar;
    }

    @Override // wl.a
    public void P4(Long l11) {
        Rule ruleG = this.f92221b.g(l11);
        if (!C8() || ruleG == null) {
            return;
        }
        B8().v2(ruleG);
    }

    @Override // wl.a
    public void T3(Long l11) {
        UserContext userContextO = td0.c.o(this.f92222c);
        ReadRuleRequest readRuleRequest = new ReadRuleRequest();
        readRuleRequest.setId(l11);
        this.f92221b.invoke(new IOTRequest(ContextFactory.b(userContextO, null), readRuleRequest), new a(l11));
    }

    @Override // wl.a
    public void p5(Long l11) {
        UserContext userContextO = td0.c.o(this.f92222c);
        DeleteRuleRequest deleteRuleRequest = new DeleteRuleRequest();
        deleteRuleRequest.setId(l11);
        this.f92221b.invoke(new IOTRequest(ContextFactory.b(userContextO, null), deleteRuleRequest), new b(l11));
    }
}
