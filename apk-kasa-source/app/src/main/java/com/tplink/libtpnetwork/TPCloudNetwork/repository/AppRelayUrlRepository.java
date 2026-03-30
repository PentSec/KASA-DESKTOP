package com.tplink.libtpnetwork.TPCloudNetwork.repository;

import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class AppRelayUrlRepository extends s7.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f70667f = q10.a.p();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f70668g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final io.reactivex.subjects.c<String> f70669h = PublishSubject.x1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m7.k f70670e;

    public AppRelayUrlRepository(n7.b bVar) {
        super(bVar);
        this.f70670e = (m7.k) bVar.i().w1(m7.k.class);
    }
}
