package com.tplink.hellotp.features.rules;

import android.app.Application;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.router.iotrouter.rules.RouterRules;
import x7.i;

/* JADX INFO: compiled from: RuleDependencyInjectorInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f20453c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f20454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile RouterRules f20455b;

    public c(Application application) {
        this.f20454a = application;
    }

    @Override // com.tplink.hellotp.features.rules.b
    public d a() {
        i iVarU = i.u();
        return new d(iVarU.c(), iVarU.n().a());
    }

    @Override // com.tplink.hellotp.features.rules.b
    public RouterRules b() {
        if (this.f20455b == null) {
            synchronized (f20453c) {
                this.f20455b = new a(MessageBrokerFactory.getDefaultMessageBroker());
            }
        }
        return this.f20455b;
    }
}
