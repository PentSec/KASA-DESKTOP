package com.tplink.libtapoiotapi.repository;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import df0.l;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class CloudConnectRepository extends ThingBaseRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private io.reactivex.disposables.b f66874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f66875b;

    public CloudConnectRepository(ThingContext thingContext) {
        super(thingContext);
        this.f66875b = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(final r<CloudConnectStatus> rVar) {
        final CloudConnectStatus cloudConnectStatus = new CloudConnectStatus(2, null);
        q<CloudConnectStateResult> qVarG = Z().w0(new df0.e() { // from class: com.tplink.libtapoiotapi.repository.e
            @Override // df0.e
            public final boolean a() {
                return CloudConnectRepository.b0(cloudConnectStatus, rVar);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f67460a.c0(cloudConnectStatus, rVar, (CloudConnectStateResult) obj);
            }
        });
        Objects.requireNonNull(rVar);
        this.f66874a = qVarG.E(new com.tplink.iot.Utils.iot.f(rVar)).R0(jf0.a.c()).L0();
    }

    private q<CloudConnectStateResult> Z() {
        return q.f1(2L, TimeUnit.SECONDS).P(new l() { // from class: com.tplink.libtapoiotapi.repository.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67463a.f0((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b0(CloudConnectStatus cloudConnectStatus, r rVar) throws Exception {
        boolean z11 = cloudConnectStatus.getErrorCode() != 2;
        if (z11) {
            rVar.onComplete();
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(CloudConnectStatus cloudConnectStatus, r rVar, CloudConnectStateResult cloudConnectStateResult) throws Exception {
        if (cloudConnectStateResult == null) {
            cloudConnectStatus.setErrorCode(1);
            rVar.onNext(cloudConnectStatus);
            return;
        }
        int status = cloudConnectStateResult.getStatus();
        if (status == 0) {
            h0();
            cloudConnectStatus.setErrorCode(0);
            rVar.onNext(cloudConnectStatus);
        } else if (status != 2) {
            cloudConnectStatus.setErrorCode(cloudConnectStateResult.getStatus());
            rVar.onNext(cloudConnectStatus);
        } else {
            cloudConnectStatus.setErrorCode(2);
            rVar.onNext(cloudConnectStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(CloudConnectStateResult cloudConnectStateResult) throws Exception {
        if (cloudConnectStateResult.getStatus() == 0) {
            h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t e0(Long l11) throws Exception {
        qb0.a.f("CloudConnectRepo", "getCloudConnectStateWithEmitter takeUntil timeout");
        j0();
        return q.L(new TimeoutException());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t f0(Long l11) throws Exception {
        return W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t g0(Boolean bool) throws Exception {
        return bool.booleanValue() ? Y() : q.h0(new CloudConnectStatus(1, CloudConnectStatus.ERROR_MSG_CLOUD_SEND_CONNECT_FAIL));
    }

    protected ze0.a V() {
        return postRequest("connect_cloud", Boolean.class).b0();
    }

    public q<CloudConnectStateResult> W() {
        return postRequest("get_connect_cloud_state", CloudConnectStateResult.class).G(new df0.g() { // from class: com.tplink.libtapoiotapi.repository.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66880a.d0((CloudConnectStateResult) obj);
            }
        });
    }

    public q<CloudConnectStatus> Y() {
        return q.o(new s() { // from class: com.tplink.libtapoiotapi.repository.b
            @Override // ze0.s
            public final void subscribe(r rVar) {
                this.f66881a.X(rVar);
            }
        }).Z0(q.f1(120L, TimeUnit.SECONDS).P(new l() { // from class: com.tplink.libtapoiotapi.repository.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67045a.e0((Long) obj);
            }
        }));
    }

    public LiveData<p20.a<Boolean>> a0() {
        return this.f66875b;
    }

    public void h0() {
        this.f66875b.postValue(new p20.a<>(Boolean.TRUE));
    }

    public q<CloudConnectStatus> i0() {
        return V().d(q.h0(Boolean.TRUE)).t0(Boolean.FALSE).P(new l() { // from class: com.tplink.libtapoiotapi.repository.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f67457a.g0((Boolean) obj);
            }
        });
    }

    public void j0() {
        io.reactivex.disposables.b bVar = this.f66874a;
        if (bVar != null) {
            bVar.dispose();
            this.f66874a = null;
        }
    }
}
