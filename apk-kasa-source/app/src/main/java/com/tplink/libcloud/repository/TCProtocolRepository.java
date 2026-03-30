package com.tplink.libcloud.repository;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.protocol.params.HelloCloudParams;
import com.tplink.cloud.bean.protocol.result.HelloCloudResult;
import df0.g;
import df0.l;
import m7.i;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class TCProtocolRepository extends s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f65553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HelloCloudParams f65554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.subjects.a<Boolean> f65555g;

    class a implements g<Boolean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            TCProtocolRepository.this.f65555g.onNext(bool);
        }
    }

    class b implements l<CloudResult<HelloCloudResult>, Boolean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<HelloCloudResult> cloudResult) throws Exception {
            return Boolean.valueOf(cloudResult.getResult().getTcspStatus() != 2);
        }
    }

    public TCProtocolRepository(n7.b bVar) {
        super(bVar);
        this.f65555g = io.reactivex.subjects.a.x1();
        this.f65553e = (i) bVar.i().w1(i.class);
        n7.a aVarJ = bVar.j();
        HelloCloudParams helloCloudParams = new HelloCloudParams();
        this.f65554f = helloCloudParams;
        helloCloudParams.setTcspVer("1.1");
        helloCloudParams.setAppType(aVarJ.b());
        helloCloudParams.setAppPackageName(aVarJ.c());
        helloCloudParams.setTerminalUUID(aVarJ.t());
    }

    public q<Boolean> f() {
        return this.f65553e.a(this.f65554f).i0(new b()).t0(Boolean.FALSE).G(new a());
    }

    public boolean g() {
        Object obj = this.f65553e;
        return !(obj instanceof l7.a) || ((l7.a) obj).x1();
    }
}
