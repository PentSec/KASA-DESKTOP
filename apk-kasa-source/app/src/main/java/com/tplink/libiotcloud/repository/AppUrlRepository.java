package com.tplink.libiotcloud.repository;

import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import yp.f;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class AppUrlRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f65604k = q10.a.t();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicBoolean f65605l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final io.reactivex.subjects.c<String> f65606m = PublishSubject.x1();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f65607j;

    public AppUrlRepository(zp.a aVar) {
        super(aVar);
        this.f65607j = aVar.p();
    }

    public q<String> f() {
        return q.h0("");
    }
}
