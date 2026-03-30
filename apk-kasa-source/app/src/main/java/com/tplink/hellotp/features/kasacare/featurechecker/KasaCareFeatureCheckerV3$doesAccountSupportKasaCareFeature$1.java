package com.tplink.hellotp.features.kasacare.featurechecker;

import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.cache.CachePolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFeatureCheckerV3.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.kasacare.featurechecker.KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1", f = "KasaCareFeatureCheckerV3.kt", l = {76}, m = "invokeSuspend")
final class KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ b $handler;
    final /* synthetic */ String $kasaCareFeature;
    int label;
    final /* synthetic */ KasaCareFeatureCheckerV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1(KasaCareFeatureCheckerV3 kasaCareFeatureCheckerV3, b bVar, String str, kotlin.coroutines.c<? super KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFeatureCheckerV3;
        this.$handler = bVar;
        this.$kasaCareFeature = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1(this.this$0, this.$handler, this.$kasaCareFeature, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.data.kasacare.d dVar = this.this$0.kasaCareRepository;
            CachePolicy.Type type = CachePolicy.Type.NETWORK_ONLY;
            this.label = 1;
            obj = dVar.q0(type, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        KasaCarePlan kasaCarePlan = (KasaCarePlan) obj;
        if (kasaCarePlan == null) {
            this.$handler.a(false);
            return j.f86523a;
        }
        List<KasaCareFeature> includedFeatures = kasaCarePlan.getIncludedFeatures();
        ArrayList arrayList = new ArrayList(s.s(includedFeatures, 10));
        Iterator<T> it = includedFeatures.iterator();
        while (it.hasNext()) {
            arrayList.add(((KasaCareFeature) it.next()).getKey());
        }
        this.$handler.a(CollectionsKt___CollectionsKt.s0(arrayList).contains(this.$kasaCareFeature));
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
