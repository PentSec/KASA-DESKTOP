package com.tplink.libtapoiotapi.iotcomponent.autooff;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotapi.iotcomponent.autooff.a;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatusV2;
import kotlin.Metadata;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: AutoOffComponentProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/autooff/AutoOffComponentProxyImpl;", "Ld30/a;", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "config", "Lpf0/j;", "O", "", "ver", "", "f", "Lze0/q;", "v", "Lze0/a;", "t", "k", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "mAutoOffConfig", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "mAutoOffConfigLiveData", "i", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "cachedAutoOffConfig", "Landroidx/lifecycle/LiveData;", "s", "()Landroidx/lifecycle/LiveData;", "autoOffConfigLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class AutoOffComponentProxyImpl extends d30.a implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AutoOffConfig mAutoOffConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<AutoOffConfig> mAutoOffConfigLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoOffComponentProxyImpl(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.mAutoOffConfigLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(AutoOffConfig autoOffConfig) {
        this.mAutoOffConfig = autoOffConfig;
        this.mAutoOffConfigLiveData.postValue(autoOffConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public boolean f(int ver) {
        return ver <= 1;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    /* JADX INFO: renamed from: i, reason: from getter */
    public AutoOffConfig getMAutoOffConfig() {
        return this.mAutoOffConfig;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public ze0.a k() {
        q qVarA = A("cancel_auto_off", Boolean.class);
        final AutoOffComponentProxyImpl$cancelAutoOff$1 autoOffComponentProxyImpl$cancelAutoOff$1 = new AutoOffComponentProxyImpl$cancelAutoOff$1(this);
        ze0.a aVarB0 = qVarA.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoOffComponentProxyImpl.L(autoOffComponentProxyImpl$cancelAutoOff$1, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "override fun cancelAutoO…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public q<AutoOffStatusV2> r() {
        return a.C0408a.a(this);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public LiveData<AutoOffConfig> s() {
        return this.mAutoOffConfigLiveData;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public ze0.a t(final AutoOffConfig config) {
        kotlin.jvm.internal.j.h(config, "config");
        AutoOffConfig autoOffConfig = this.mAutoOffConfig;
        final AutoOffConfig autoOffConfigCopy$default = autoOffConfig != null ? AutoOffConfig.copy$default(autoOffConfig, false, 0, 3, null) : null;
        q qVarB = B("set_auto_off_config", config, Boolean.class);
        final AutoOffComponentProxyImpl$setAutoOffConfig$1 autoOffComponentProxyImpl$setAutoOffConfig$1 = new AutoOffComponentProxyImpl$setAutoOffConfig$1(this, config);
        q qVarQ0 = qVarB.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoOffComponentProxyImpl.P(autoOffComponentProxyImpl$setAutoOffConfig$1, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.AutoOffComponentProxyImpl$setAutoOffConfig$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.O(config);
            }
        };
        q qVarH = qVarQ0.H(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.f
            @Override // df0.g
            public final void accept(Object obj) {
                AutoOffComponentProxyImpl.Q(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.AutoOffComponentProxyImpl$setAutoOffConfig$3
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
                AutoOffConfig autoOffConfig2 = autoOffConfigCopy$default;
                if (autoOffConfig2 != null) {
                    this.O(autoOffConfig2);
                }
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.g
            @Override // df0.g
            public final void accept(Object obj) {
                AutoOffComponentProxyImpl.R(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "override fun setAutoOffC…  .ignoreElements()\n    }");
        return aVarB0;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public q<AutoOffConfig> v() {
        q qVarA = A("get_auto_off_config", AutoOffConfig.class);
        final AutoOffComponentProxyImpl$getAutoOffConfig$1 autoOffComponentProxyImpl$getAutoOffConfig$1 = new AutoOffComponentProxyImpl$getAutoOffConfig$1(this);
        q qVarQ0 = qVarA.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoOffComponentProxyImpl.M(autoOffComponentProxyImpl$getAutoOffConfig$1, obj);
            }
        });
        final yf0.l<AutoOffConfig, pf0.j> lVar = new yf0.l<AutoOffConfig, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.AutoOffComponentProxyImpl$getAutoOffConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AutoOffConfig autoOffConfig) {
                invoke2(autoOffConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoOffConfig it) {
                AutoOffComponentProxyImpl autoOffComponentProxyImpl = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                autoOffComponentProxyImpl.O(it);
            }
        };
        q<AutoOffConfig> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.d
            @Override // df0.g
            public final void accept(Object obj) {
                AutoOffComponentProxyImpl.N(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getAutoOffC…g(it)\n            }\n    }");
        return qVarG;
    }
}
