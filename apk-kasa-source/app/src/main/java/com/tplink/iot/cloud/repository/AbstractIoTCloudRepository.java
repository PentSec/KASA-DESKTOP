package com.tplink.iot.cloud.repository;

import com.tplink.iot.cloud.bean.common.IoTWebServiceIdParams;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import java.util.concurrent.atomic.AtomicBoolean;
import m7.k;
import s7.a;
import ze0.q;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractIoTCloudRepository extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicBoolean f24886h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c<String> f24887i = PublishSubject.x1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected zp.a f24888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected IoTWebServiceIdParams f24889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected k f24890g;

    public AbstractIoTCloudRepository(zp.a aVar) {
        super(aVar);
        this.f24888e = aVar;
        this.f24889f = aVar.q();
        this.f24890g = (k) aVar.i().w1(k.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public q<String> e() {
        return q.h0(q10.a.i());
    }
}
