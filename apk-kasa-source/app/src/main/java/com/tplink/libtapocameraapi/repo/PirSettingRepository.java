package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.DetectionBean;
import com.tplink.libtapocameranetwork.model.WakeUpConfig;
import com.tplink.libtapocameranetwork.model.WakeUpEnum;
import kotlin.Metadata;

/* JADX INFO: compiled from: PirSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\tR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/PirSettingRepository;", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "Lze0/q;", "", "k2", "", "sensitivity", "s2", "o2", "Lcom/tplink/libtapocameranetwork/model/WakeUpConfig;", "config", "e2", "Landroidx/lifecycle/MutableLiveData;", "g", "Landroidx/lifecycle/MutableLiveData;", "i2", "()Landroidx/lifecycle/MutableLiveData;", "pirSensitivityLiveData", "h", "Lcom/tplink/libtapocameranetwork/model/WakeUpConfig;", "j2", "()Lcom/tplink/libtapocameranetwork/model/WakeUpConfig;", "w2", "(Lcom/tplink/libtapocameranetwork/model/WakeUpConfig;)V", "wakeUpConfig", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PirSettingRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> pirSensitivityLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private WakeUpConfig wakeUpConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PirSettingRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        this.pirSensitivityLiveData = new MutableLiveData<>(10);
        this.wakeUpConfig = new WakeUpConfig(WakeUpEnum.DOORBELL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean r2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t2(PirSettingRepository this$0, int i11, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.pirSensitivityLiveData.setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean v2(Object it) {
        kotlin.jvm.internal.j.h(it, "it");
        return Boolean.TRUE;
    }

    public final ze0.q<Boolean> e2(final WakeUpConfig config) {
        kotlin.jvm.internal.j.h(config, "config");
        ze0.q qVarO0 = t().a9(config).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$changeWakeUpConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.w2(config);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.kd
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.h2(lVar, obj);
            }
        });
        final PirSettingRepository$changeWakeUpConfig$2 pirSettingRepository$changeWakeUpConfig$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$changeWakeUpConfig$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ld
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.f2(pirSettingRepository$changeWakeUpConfig$2, obj);
            }
        });
        final PirSettingRepository$changeWakeUpConfig$3 pirSettingRepository$changeWakeUpConfig$3 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$changeWakeUpConfig$3
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.md
            @Override // df0.l
            public final Object apply(Object obj) {
                return PirSettingRepository.g2(pirSettingRepository$changeWakeUpConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun changeWakeUpConfig(c…      .map { true }\n    }");
        return qVarI0;
    }

    public final MutableLiveData<Integer> i2() {
        return this.pirSensitivityLiveData;
    }

    /* JADX INFO: renamed from: j2, reason: from getter */
    public final WakeUpConfig getWakeUpConfig() {
        return this.wakeUpConfig;
    }

    public final ze0.q<Boolean> k2() {
        ze0.q qVarO0 = t().S3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<DetectionBean, pf0.j> lVar = new yf0.l<DetectionBean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$loadPirSensitivityConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DetectionBean detectionBean) {
                invoke2(detectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DetectionBean detectionBean) {
                Integer numK;
                String sensitivity = detectionBean.getSensitivity();
                if (sensitivity == null || (numK = kotlin.text.s.k(sensitivity)) == null) {
                    return;
                }
                this.this$0.i2().postValue(Integer.valueOf(numK.intValue()));
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.nd
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.l2(lVar, obj);
            }
        });
        final PirSettingRepository$loadPirSensitivityConfig$2 pirSettingRepository$loadPirSensitivityConfig$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$loadPirSensitivityConfig$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.od
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.m2(pirSettingRepository$loadPirSensitivityConfig$2, obj);
            }
        });
        final PirSettingRepository$loadPirSensitivityConfig$3 pirSettingRepository$loadPirSensitivityConfig$3 = new yf0.l<DetectionBean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$loadPirSensitivityConfig$3
            @Override // yf0.l
            public final Boolean invoke(DetectionBean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.pd
            @Override // df0.l
            public final Object apply(Object obj) {
                return PirSettingRepository.n2(pirSettingRepository$loadPirSensitivityConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun loadPirSensitivityCo…      .map { true }\n    }");
        return qVarI0;
    }

    public final ze0.q<Boolean> o2() {
        ze0.q qVarR0 = t().r4().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<WakeUpConfig, pf0.j> lVar = new yf0.l<WakeUpConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$loadWakeUpConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WakeUpConfig wakeUpConfig) {
                invoke2(wakeUpConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WakeUpConfig it) {
                PirSettingRepository pirSettingRepository = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                pirSettingRepository.w2(it);
            }
        };
        ze0.q qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.qd
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.p2(lVar, obj);
            }
        });
        final PirSettingRepository$loadWakeUpConfig$2 pirSettingRepository$loadWakeUpConfig$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$loadWakeUpConfig$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.gd
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.q2(pirSettingRepository$loadWakeUpConfig$2, obj);
            }
        });
        final PirSettingRepository$loadWakeUpConfig$3 pirSettingRepository$loadWakeUpConfig$3 = new yf0.l<WakeUpConfig, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$loadWakeUpConfig$3
            @Override // yf0.l
            public final Boolean invoke(WakeUpConfig it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.hd
            @Override // df0.l
            public final Object apply(Object obj) {
                return PirSettingRepository.r2(pirSettingRepository$loadWakeUpConfig$3, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun loadWakeUpConfig(): …ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<Boolean> s2(final int sensitivity) {
        ze0.q qVarG = t().J8(new DetectionBean((String) null, String.valueOf(sensitivity))).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.fd
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.t2(this.f66379a, sensitivity, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.PirSettingRepository$setPirSensitivity$2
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
                this.this$0.i2().setValue(this.this$0.i2().getValue());
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.id
            @Override // df0.g
            public final void accept(Object obj) {
                PirSettingRepository.u2(lVar, obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.jd
            @Override // df0.l
            public final Object apply(Object obj) {
                return PirSettingRepository.v2(obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun setPirSensitivity(se…      .map { true }\n    }");
        return qVarI0;
    }

    public final void w2(WakeUpConfig wakeUpConfig) {
        kotlin.jvm.internal.j.h(wakeUpConfig, "<set-?>");
        this.wakeUpConfig = wakeUpConfig;
    }
}
