package com.tplink.hellotp.features.rules.builder;

import android.util.Log;
import com.tplink.hellotp.features.rules.RuleTypeImageResolver;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.router.iotrouter.rules.AbstractRouterRules;
import com.tplinkra.router.iotrouter.rules.RouterRules;
import com.tplinkra.router.iotrouter.rules.impl.CreateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.CreateRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleRequest;
import com.tplinkra.router.iotrouter.xml.Rule;
import vl.e;
import vl.f;

/* JADX INFO: compiled from: RuleBuilderPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends com.tplink.hellotp.ui.mvp.a<f> implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f20273d = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RouterRules f20274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f20275c;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.rules.builder.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RuleBuilderPresenter.java */
    class C0335a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ vl.d f20276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Rule f20277d;

        C0335a(vl.d dVar, Rule rule) {
            this.f20276c = dVar;
            this.f20277d = rule;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            Rule rule = ((CreateRuleResponse) iOTResponse.getData()).getRule();
            if (rule != null) {
                String ruleName = rule.getRuleName();
                int iA = RuleTypeImageResolver.a(this.f20276c.a());
                if (a.this.C8()) {
                    a.this.B8().O9(ruleName, iA);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f20273d, Log.getStackTraceString(iOTResponse.getException()));
            if (a.this.C8()) {
                a.this.B8().z();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f20273d, "onFailed to create rule - " + this.f20277d.getRuleName());
            if (a.this.C8()) {
                a.this.B8().z();
            }
        }
    }

    /* JADX INFO: compiled from: RuleBuilderPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rule f20279c;

        b(Rule rule) {
            this.f20279c = rule;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (a.this.C8()) {
                a.this.B8().u();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f20273d, Log.getStackTraceString(iOTResponse.getException()));
            if (a.this.C8()) {
                a.this.B8().b(iOTResponse.getException().getMessage());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f20273d, "onFailed to update rule - " + this.f20279c.getRuleName());
            if (a.this.C8()) {
                a.this.B8().b(iOTResponse.getMsg());
            }
        }
    }

    a(RouterRules routerRules, zd0.a aVar) {
        this.f20275c = aVar;
        this.f20274b = routerRules;
    }

    @Override // vl.e
    public void P7(vl.d dVar) {
        CreateRuleRequest createRuleRequest = new CreateRuleRequest();
        Rule ruleD = dVar.d();
        createRuleRequest.setRule(ruleD);
        ((AbstractRouterRules) this.f20274b).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f20275c), null), createRuleRequest), new C0335a(dVar, ruleD));
    }

    @Override // vl.e
    public void X3(vl.d dVar) {
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        Rule ruleD = dVar.d();
        updateRuleRequest.setRule(ruleD);
        ((AbstractRouterRules) this.f20274b).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f20275c), null), updateRuleRequest), new b(ruleD));
    }
}
