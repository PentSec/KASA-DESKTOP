package com.tplink.hellotp.features.scene;

import android.app.Application;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.scenes.Scene;
import x7.i;

/* JADX INFO: compiled from: SceneDependencyInjectorInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f20530c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f20531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile a f20532b;

    public c(Application application) {
        this.f20531a = application;
    }

    @Override // com.tplink.hellotp.features.scene.b
    public d a() {
        return new d(m8.a.a(this.f20531a), zd0.a.s(this.f20531a), b());
    }

    public Scene b() {
        if (this.f20532b == null) {
            synchronized (f20530c) {
                this.f20532b = new a(MessageBrokerFactory.getDefaultMessageBroker(), m8.a.a(this.f20531a), i.u().f().b());
            }
        }
        return this.f20532b;
    }
}
