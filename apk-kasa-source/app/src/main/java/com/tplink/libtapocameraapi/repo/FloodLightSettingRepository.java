package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ACTION;
import com.tplink.libtapocameranetwork.model.FloodLightCapability;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.FloodLightStatus;
import com.tplink.libtapocameranetwork.model.ManualFloodOpTimer;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplink.libtapocameranetwork.model.WhiteLampStatus;
import io.netty.handler.ssl.ApplicationProtocolNames;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002J\u0006\u0010\u000e\u001a\u00020\bJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0013R\u0014\u0010\u001b\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\"\u0010/\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006="}, d2 = {"Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;", "m2", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "i2", "floodLightConfig", "Lze0/a;", "E2", "Lcom/tplink/libtapocameranetwork/model/FloodLightStatus;", "p2", "Lcom/tplink/libtapocameranetwork/model/ManualFloodOpTimer;", "B2", "y2", "", "f2", "()Ljava/lang/Integer;", "g2", "", ApplicationProtocolNames.HTTP_2, "", "l2", "x2", "w2", "g", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtapocameranetwork/model/WhiteLampStatus;", "h", "Landroidx/lifecycle/MutableLiveData;", "u2", "()Landroidx/lifecycle/MutableLiveData;", "setMFloodLightStatus", "(Landroidx/lifecycle/MutableLiveData;)V", "mFloodLightStatus", "i", "v2", "setMFloodLightSwitchStatus", "mFloodLightSwitchStatus", "j", "Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;", "s2", "()Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;", "H2", "(Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;)V", "mFloodLightCapabilityCache", "k", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "t2", "()Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "I2", "(Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;)V", "mFloodLightConfigCache", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "l", "a", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightSettingRepository extends CameraSettingRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<WhiteLampStatus> mFloodLightStatus;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Integer> mFloodLightSwitchStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private FloodLightCapability mFloodLightCapabilityCache;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private FloodLightConfig mFloodLightConfigCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightSettingRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        this.TAG = "FloodLightSettingRepository";
        this.mFloodLightStatus = new MutableLiveData<>();
        this.mFloodLightSwitchStatus = new MutableLiveData<>();
        this.mFloodLightCapabilityCache = new FloodLightCapability("", "", "", "");
        this.mFloodLightConfigCache = new FloodLightConfig("", "", "", "", "", "", "", "", "", null, null, 1536, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(FloodLightSettingRepository this$0, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mFloodLightSwitchStatus.setValue(0);
        this$0.mFloodLightStatus.setValue(new WhiteLampStatus(0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(FloodLightSettingRepository this$0, FloodLightConfig floodLightConfig, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(floodLightConfig, "$floodLightConfig");
        this$0.mFloodLightConfigCache = floodLightConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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
    public static final void n2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.q<ManualFloodOpTimer> B2() {
        ze0.q qVarO0 = t().o7(ACTION.START).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final FloodLightSettingRepository$manualFloodlightOn$1 floodLightSettingRepository$manualFloodlightOn$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$manualFloodlightOn$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.r6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.C2(floodLightSettingRepository$manualFloodlightOn$1, obj);
            }
        });
        final yf0.l<ManualFloodOpTimer, pf0.j> lVar = new yf0.l<ManualFloodOpTimer, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$manualFloodlightOn$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ManualFloodOpTimer manualFloodOpTimer) {
                invoke2(manualFloodOpTimer);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ManualFloodOpTimer manualFloodOpTimer) {
                this.this$0.v2().setValue(1);
                this.this$0.u2().setValue(new WhiteLampStatus(1, manualFloodOpTimer.getTimer()));
            }
        };
        ze0.q<ManualFloodOpTimer> qVarG = qVarE.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.D2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun manualFloodlightOn()…)\n                }\n    }");
        return qVarG;
    }

    public final ze0.a E2(final FloodLightConfig floodLightConfig) {
        kotlin.jvm.internal.j.h(floodLightConfig, "floodLightConfig");
        ze0.q qVarG = t().T7(floodLightConfig).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.p6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.F2(this.f66562a, floodLightConfig, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$setFloodLightConfig$2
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
                String str = this.this$0.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getFloodLightConfig error:");
                th2.printStackTrace();
                sb2.append(pf0.j.f86523a);
                qb0.a.f(str, sb2.toString());
            }
        };
        ze0.a aVarB0 = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.G2(lVar, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setFloodLightConfig(…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final void H2(FloodLightCapability floodLightCapability) {
        kotlin.jvm.internal.j.h(floodLightCapability, "<set-?>");
        this.mFloodLightCapabilityCache = floodLightCapability;
    }

    public final void I2(FloodLightConfig floodLightConfig) {
        kotlin.jvm.internal.j.h(floodLightConfig, "<set-?>");
        this.mFloodLightConfigCache = floodLightConfig;
    }

    public final Integer f2() {
        return kotlin.text.s.k(this.mFloodLightConfigCache.getIntensityLevel());
    }

    public final Integer g2() {
        return kotlin.text.s.k(this.mFloodLightConfigCache.getManualDuration());
    }

    public final boolean h2() {
        return kotlin.jvm.internal.j.c(this.mFloodLightConfigCache.getAutoOffEnabled(), Switch.ON.getValue());
    }

    public final ze0.q<FloodLightConfig> i2() {
        ze0.q qVarO0 = t().f3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$getFloodLightConfig$1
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
                String str = this.this$0.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getFloodLightConfig error:");
                th2.printStackTrace();
                sb2.append(pf0.j.f86523a);
                qb0.a.f(str, sb2.toString());
            }
        };
        ze0.q qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.v6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.j2(lVar, obj);
            }
        });
        final yf0.l<FloodLightConfig, pf0.j> lVar2 = new yf0.l<FloodLightConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$getFloodLightConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FloodLightConfig floodLightConfig) {
                invoke2(floodLightConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FloodLightConfig it) {
                FloodLightSettingRepository floodLightSettingRepository = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                floodLightSettingRepository.I2(it);
            }
        };
        ze0.q<FloodLightConfig> qVarG = qVarE.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.w6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.k2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getFloodLightConfig(…t\n                }\n    }");
        return qVarG;
    }

    public final String l2() {
        return this.mFloodLightConfigCache.getLightScheduleEnabled();
    }

    public final ze0.q<FloodLightCapability> m2() {
        ze0.q qVarO0 = t().e3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$getFloodLightSettingCapability$1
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
                String str = this.this$0.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getFloodLightSettingCapability error:");
                th2.printStackTrace();
                sb2.append(pf0.j.f86523a);
                qb0.a.f(str, sb2.toString());
            }
        };
        ze0.q qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.n2(lVar, obj);
            }
        });
        final yf0.l<FloodLightCapability, pf0.j> lVar2 = new yf0.l<FloodLightCapability, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$getFloodLightSettingCapability$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FloodLightCapability floodLightCapability) {
                invoke2(floodLightCapability);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FloodLightCapability it) {
                FloodLightSettingRepository floodLightSettingRepository = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                floodLightSettingRepository.H2(it);
            }
        };
        ze0.q<FloodLightCapability> qVarG = qVarE.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.o6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.o2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getFloodLightSetting…t\n                }\n    }");
        return qVarG;
    }

    public final ze0.q<FloodLightStatus> p2() {
        ze0.q qVarO0 = t().g3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final FloodLightSettingRepository$getFloodLightStatus$1 floodLightSettingRepository$getFloodLightStatus$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$getFloodLightStatus$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.q qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.m6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.q2(floodLightSettingRepository$getFloodLightStatus$1, obj);
            }
        });
        final yf0.l<FloodLightStatus, pf0.j> lVar = new yf0.l<FloodLightStatus, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$getFloodLightStatus$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FloodLightStatus floodLightStatus) {
                invoke2(floodLightStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FloodLightStatus floodLightStatus) {
                this.this$0.v2().setValue(floodLightStatus.getStatus());
                MutableLiveData<WhiteLampStatus> mutableLiveDataU2 = this.this$0.u2();
                Integer status = floodLightStatus.getStatus();
                Integer timer = floodLightStatus.getTimer();
                mutableLiveDataU2.setValue(new WhiteLampStatus(status, Integer.valueOf(timer != null ? timer.intValue() : 0)));
            }
        };
        ze0.q<FloodLightStatus> qVarG = qVarE.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.r2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getFloodLightStatus(…)\n                }\n    }");
        return qVarG;
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final FloodLightCapability getMFloodLightCapabilityCache() {
        return this.mFloodLightCapabilityCache;
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final FloodLightConfig getMFloodLightConfigCache() {
        return this.mFloodLightConfigCache;
    }

    public final MutableLiveData<WhiteLampStatus> u2() {
        return this.mFloodLightStatus;
    }

    public final MutableLiveData<Integer> v2() {
        return this.mFloodLightSwitchStatus;
    }

    public final boolean w2() {
        Integer value;
        return (this.mFloodLightSwitchStatus.getValue() == null || (value = this.mFloodLightSwitchStatus.getValue()) == null || value.intValue() != 1) ? false : true;
    }

    public final boolean x2() {
        return kotlin.jvm.internal.j.c(this.mFloodLightConfigCache.getImgDetRriEnabled(), Switch.ON.getValue());
    }

    public final ze0.a y2() {
        ze0.q qVarO0 = t().n7(ACTION.STOP).k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final FloodLightSettingRepository$manualFloodlightOff$1 floodLightSettingRepository$manualFloodlightOff$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.FloodLightSettingRepository$manualFloodlightOff$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.a aVarB0 = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.t6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.z2(floodLightSettingRepository$manualFloodlightOff$1, obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.u6
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightSettingRepository.A2(this.f66655a, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "cameraClient.manualFlood…        .ignoreElements()");
        return aVarB0;
    }
}
