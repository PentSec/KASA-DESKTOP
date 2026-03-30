package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCloudConnectRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCloudConnectRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "Lze0/r;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStatus;", "emitter", "Lpf0/j;", ApplicationProtocolNames.HTTP_2, "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "p2", "Lze0/a;", "f2", "g2", "s2", "m2", "r2", "u2", "Lio/reactivex/disposables/b;", "o", "Lio/reactivex/disposables/b;", "mGetCloudConnectRepeatDisposable", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "p", "Landroidx/lifecycle/MutableLiveData;", "mCloudConnectSuccessEventLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "q", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCloudConnectRepository extends RobotRepository {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mGetCloudConnectRepeatDisposable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mCloudConnectSuccessEventLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotCloudConnectRepository(TPRobotDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mCloudConnectSuccessEventLiveData = new MutableLiveData<>();
    }

    private final ze0.a f2() {
        ze0.a aVarB0 = q0(new Request(Method.METHOD_CONNECT_CLOUD, (Object) null), Boolean.TYPE, null).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postSingle(request, Bool…a, null).ignoreElements()");
        return aVarB0;
    }

    private final void h2(final ze0.r<CloudConnectStatus> rVar) {
        final CloudConnectStatus cloudConnectStatus = new CloudConnectStatus(2, null);
        ze0.q<CloudConnectStateResult> qVarW0 = p2().w0(new df0.e() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e
            @Override // df0.e
            public final boolean a() {
                return RobotCloudConnectRepository.i2(cloudConnectStatus, rVar);
            }
        });
        final yf0.l<CloudConnectStateResult, pf0.j> lVar = new yf0.l<CloudConnectStateResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository$getCloudConnectState$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStateResult cloudConnectStateResult) {
                invoke2(cloudConnectStateResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStateResult cloudConnectStateResult) {
                if (cloudConnectStateResult == null) {
                    cloudConnectStatus.setErrorCode(1);
                    rVar.onNext(cloudConnectStatus);
                    return;
                }
                int status = cloudConnectStateResult.getStatus();
                if (status == 0) {
                    this.r2();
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
        };
        ze0.q<CloudConnectStateResult> qVarG = qVarW0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectRepository.j2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository$getCloudConnectState$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                rVar.onError(th2);
            }
        };
        this.mGetCloudConnectRepeatDisposable = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectRepository.k2(lVar2, obj);
            }
        }).R0(jf0.a.c()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i2(CloudConnectStatus cloudConnectStatus, ze0.r emitter) {
        kotlin.jvm.internal.j.h(cloudConnectStatus, "$cloudConnectStatus");
        kotlin.jvm.internal.j.h(emitter, "$emitter");
        boolean z11 = cloudConnectStatus.getErrorCode() != 2;
        if (z11) {
            emitter.onComplete();
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(RobotCloudConnectRepository this$0, ze0.r emitter) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        this$0.h2(emitter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t o2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final ze0.q<CloudConnectStateResult> p2() {
        ze0.q<Long> qVarF1 = ze0.q.f1(2L, TimeUnit.SECONDS);
        final yf0.l<Long, ze0.t<? extends CloudConnectStateResult>> lVar = new yf0.l<Long, ze0.t<? extends CloudConnectStateResult>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository$getCloudConnectStatesDelay$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CloudConnectStateResult> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.g2();
            }
        };
        ze0.q qVarP = qVarF1.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCloudConnectRepository.q2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun getCloudConn…ctState()\n        }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t t2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final ze0.q<CloudConnectStateResult> g2() {
        ze0.q qVarR0 = q0(new Request(Method.METHOD_GET_CONNECT_CLOUD_STATE, (Object) null), CloudConnectStateResult.class, null).k(e90.g.g()).R0(jf0.a.c());
        final yf0.l<CloudConnectStateResult, pf0.j> lVar = new yf0.l<CloudConnectStateResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository$getCloudConnectState$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStateResult cloudConnectStateResult) {
                invoke2(cloudConnectStateResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStateResult cloudConnectStateResult) {
                kotlin.jvm.internal.j.h(cloudConnectStateResult, "cloudConnectStateResult");
                if (cloudConnectStateResult.getStatus() == 0) {
                    this.this$0.r2();
                }
            }
        };
        ze0.q<CloudConnectStateResult> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectRepository.l2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getCloudConnectState…    }\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<CloudConnectStatus> m2() {
        ze0.s sVar = new ze0.s() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                RobotCloudConnectRepository.n2(this.f70871a, rVar);
            }
        };
        kotlin.jvm.internal.j.f(sVar, "null cannot be cast to non-null type io.reactivex.ObservableOnSubscribe<com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus>");
        ze0.q qVarO = ze0.q.o(sVar);
        ze0.q<Long> qVarF1 = ze0.q.f1(120L, TimeUnit.SECONDS);
        final yf0.l<Long, ze0.t<? extends Object>> lVar = new yf0.l<Long, ze0.t<? extends Object>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository$getCloudConnectStateWithEmitter$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Object> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                qb0.a.f("CloudConnectRepo", "getCloudConnectStateWithEmitter takeUntil timeout");
                this.this$0.u2();
                return ze0.q.L(new TimeoutException());
            }
        };
        ze0.q<CloudConnectStatus> qVarZ0 = qVarO.Z0(qVarF1.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCloudConnectRepository.o2(lVar, obj);
            }
        }));
        kotlin.jvm.internal.j.g(qVarZ0, "fun getCloudConnectState…    }\n            )\n    }");
        return qVarZ0;
    }

    public final void r2() {
        this.mCloudConnectSuccessEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    public final ze0.q<CloudConnectStatus> s2() {
        ze0.q qVarT0 = f2().d(ze0.q.h0(Boolean.TRUE)).t0(Boolean.FALSE);
        final yf0.l<Boolean, ze0.t<? extends CloudConnectStatus>> lVar = new yf0.l<Boolean, ze0.t<? extends CloudConnectStatus>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository$startConnectCloud$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ ze0.t<? extends CloudConnectStatus> invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            public final ze0.t<? extends CloudConnectStatus> invoke(boolean z11) {
                if (z11) {
                    return this.this$0.m2();
                }
                ze0.q qVarH0 = ze0.q.h0(new CloudConnectStatus(1, CloudConnectStatus.ERROR_MSG_CLOUD_SEND_CONNECT_FAIL));
                kotlin.jvm.internal.j.g(qVarH0, "{\n                    Ob…      )\n                }");
                return qVarH0;
            }
        };
        ze0.q<CloudConnectStatus> qVarP = qVarT0.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotCloudConnectRepository.t2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "fun startConnectCloud():…    }\n            }\n    }");
        return qVarP;
    }

    public final void u2() {
        io.reactivex.disposables.b bVar = this.mGetCloudConnectRepeatDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.mGetCloudConnectRepeatDisposable = null;
    }
}
