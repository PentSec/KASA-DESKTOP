package com.tplink.iot.viewmodel.group;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupLightingEffectBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: GroupLightingEffectsViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\u0002J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010\u000e\u001a\u00020\u0002J\u0018\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0002J\u0018\u0010\u0013\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R%\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010 0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/iot/viewmodel/group/GroupLightingEffectsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "groupId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/group/GroupLightingEffectBean;", "groupLightingEffect", "Lze0/a;", "L", "Lze0/f;", "B", "effectId", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "H", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "K", "Lpf0/j;", "w", "z", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "a", "Lbg0/d;", "J", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", "b", "I", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", "mGroupRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "c", "Landroidx/lifecycle/MutableLiveData;", "mApplyLightingEffectEvent", "Landroidx/lifecycle/LiveData;", "d", "Landroidx/lifecycle/LiveData;", "G", "()Landroidx/lifecycle/LiveData;", "applyLightingEffectEvent", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupLightingEffectsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f58249e = {m.h(new PropertyReference1Impl(GroupLightingEffectsViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0)), m.h(new PropertyReference1Impl(GroupLightingEffectsViewModel.class, "mGroupRepository", "getMGroupRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GroupRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mGroupRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mApplyLightingEffectEvent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> applyLightingEffectEvent;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/group/GroupLightingEffectsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public a(n7.b bVar) {
            ?? A = s7.b.a(bVar, LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/group/GroupLightingEffectsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, GroupRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final GroupRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository, java.lang.Object, s7.a] */
        public b(n7.b bVar) {
            ?? A = s7.b.a(bVar, GroupRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupLightingEffectsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mLightingEffectRepository = new a(aVarG);
        zp.a aVarG2 = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG2, "getCurrentAccountContext()");
        this.mGroupRepository = new b(aVarG2);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mApplyLightingEffectEvent = mutableLiveData;
        this.applyLightingEffectEvent = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e A(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final ze0.f B() {
        return new ze0.f() { // from class: com.tplink.iot.viewmodel.group.e
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return GroupLightingEffectsViewModel.C(this.f58310a, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e C(final GroupLightingEffectsViewModel this$0, ze0.a source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.group.GroupLightingEffectsViewModel$buildApplyLightingEffectEventTransformer$1$1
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
                this.this$0.mApplyLightingEffectEvent.postValue(new p20.a(100));
            }
        };
        ze0.a aVarL = source.o(new df0.g() { // from class: com.tplink.iot.viewmodel.group.f
            @Override // df0.g
            public final void accept(Object obj) {
                GroupLightingEffectsViewModel.D(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.group.g
            @Override // df0.a
            public final void run() {
                GroupLightingEffectsViewModel.E(this.f58312a);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.group.GroupLightingEffectsViewModel$buildApplyLightingEffectEventTransformer$1$3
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
                this.this$0.mApplyLightingEffectEvent.postValue(new p20.a(300));
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.group.h
            @Override // df0.g
            public final void accept(Object obj) {
                GroupLightingEffectsViewModel.F(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(GroupLightingEffectsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mApplyLightingEffectEvent.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final GroupRepository I() {
        return (GroupRepository) this.mGroupRepository.getValue(this, f58249e[1]);
    }

    private final LightingEffectRepository J() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f58249e[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.a L(String groupId, GroupLightingEffectBean groupLightingEffect) {
        ze0.a aVarF = I().n0(groupId, groupLightingEffect).f(B());
        kotlin.jvm.internal.j.g(aVarF, "mGroupRepository.setLigh…EffectEventTransformer())");
        return aVarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e y(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    public final LiveData<p20.a<Integer>> G() {
        return this.applyLightingEffectEvent;
    }

    public final q<CustomizedEffect> H(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        return J().j0(effectId);
    }

    public final q<PredefinedEffect> K(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        return J().r0(predefinedEffectId);
    }

    public final void w(final String str, String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        q<CustomizedEffect> qVarH = H(effectId);
        final l<CustomizedEffect, ze0.e> lVar = new l<CustomizedEffect, ze0.e>() { // from class: com.tplink.iot.viewmodel.group.GroupLightingEffectsViewModel$applyCustomizedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(CustomizedEffect it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.L(str, new GroupLightingEffectBean(cr.d.F(it), cr.d.I(it)));
            }
        };
        qVarH.T(new df0.l() { // from class: com.tplink.iot.viewmodel.group.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return GroupLightingEffectsViewModel.y(lVar, obj);
            }
        }).C();
    }

    public final void z(final String str, String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        q<PredefinedEffect> qVarK = K(predefinedEffectId);
        final l<PredefinedEffect, ze0.e> lVar = new l<PredefinedEffect, ze0.e>() { // from class: com.tplink.iot.viewmodel.group.GroupLightingEffectsViewModel$applyPredefinedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(PredefinedEffect it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.L(str, new GroupLightingEffectBean(cr.d.G(it), cr.d.J(it)));
            }
        };
        qVarK.T(new df0.l() { // from class: com.tplink.iot.viewmodel.group.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return GroupLightingEffectsViewModel.A(lVar, obj);
            }
        }).C();
    }
}
