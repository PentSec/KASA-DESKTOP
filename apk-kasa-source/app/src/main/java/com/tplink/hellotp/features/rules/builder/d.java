package com.tplink.hellotp.features.rules.builder;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.router.iotrouter.rules.RouterRules;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleRequest;
import com.tplinkra.router.iotrouter.xml.Rule;

/* JADX INFO: compiled from: RulePickerPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f20281d = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.hellotp.features.rules.a f20282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f20283c;

    /* JADX INFO: compiled from: RulePickerPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rule f20284c;

        a(Rule rule) {
            this.f20284c = rule;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().S0();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(d.f20281d, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().F1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f20281d, "onFailed to update rule - " + this.f20284c.getRuleName());
            if (d.this.C8()) {
                d.this.B8().F1();
            }
        }
    }

    d(RouterRules routerRules, zd0.a aVar) {
        this.f20283c = aVar;
        this.f20282b = (com.tplink.hellotp.features.rules.a) routerRules;
    }

    @Override // com.tplink.hellotp.features.rules.builder.b
    public void q2(Rule rule) {
        UserContext userContextO = td0.c.o(this.f20283c);
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        updateRuleRequest.setRule(rule);
        this.f20282b.invoke(new IOTRequest(ContextFactory.b(userContextO, null), updateRuleRequest), new a(rule));
    }
}
