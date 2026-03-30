package com.tplink.hellotp.features.rules.builder.edit.timer;

import android.util.Log;
import com.tplink.hellotp.features.rules.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.router.iotrouter.rules.RouterRules;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleResponse;
import com.tplinkra.router.iotrouter.xml.DeviceControl;
import com.tplinkra.router.iotrouter.xml.Rule;
import td0.c;
import xl.b;

/* JADX INFO: compiled from: AutoOffTimerSwitchPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends com.tplink.hellotp.ui.mvp.a<b> implements xl.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f20306d = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.hellotp.features.rules.a f20307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f20308c;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.rules.builder.edit.timer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoOffTimerSwitchPresenter.java */
    class C0336a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rule f20309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f20310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Rule f20311e;

        C0336a(Rule rule, boolean z11, Rule rule2) {
            this.f20309c = rule;
            this.f20310d = z11;
            this.f20311e = rule2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.c(iOTResponse, UpdateRuleResponse.class) && a.this.C8()) {
                Rule rule = ((UpdateRuleResponse) iOTResponse.getData()).getRule();
                DeviceControl deviceControlC = d.c(rule);
                DeviceControl deviceControlC2 = d.c(this.f20309c);
                if (deviceControlC != null && deviceControlC2 != null) {
                    deviceControlC2.setActionLifetime(deviceControlC.getActionLifetime());
                }
                a.this.B8().y2(this.f20310d);
                if (this.f20310d) {
                    a.this.B8().Ce(rule);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f20306d, Log.getStackTraceString(iOTResponse.getException()));
            if (a.this.C8()) {
                a.this.B8().h(iOTResponse);
                a.this.B8().y2(!this.f20310d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f20306d, "onFailed to update rule - " + this.f20311e.getRuleName());
            if (a.this.C8()) {
                a.this.B8().h(iOTResponse);
                a.this.B8().y2(!this.f20310d);
            }
        }
    }

    a(RouterRules routerRules, zd0.a aVar) {
        this.f20307b = (com.tplink.hellotp.features.rules.a) routerRules;
        this.f20308c = aVar;
    }

    @Override // xl.a
    public void Y3(Rule rule, boolean z11) {
        vl.d dVar = new vl.d();
        dVar.c(rule);
        if (z11) {
            dVar.i(30);
        } else {
            dVar.i(0);
        }
        Rule ruleD = dVar.d();
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        updateRuleRequest.setRule(ruleD);
        this.f20307b.invoke(new IOTRequest(ContextFactory.b(c.o(this.f20308c), null), updateRuleRequest), new C0336a(rule, z11, ruleD));
    }
}
