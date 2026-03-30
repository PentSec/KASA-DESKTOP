package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.kasa_android.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleUnworkableType$2", f = "KasaTRVKe110DetailActivity.kt", l = {938, 940}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$handleUnworkableType$2 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ List<es.l> $subDevicesStateList;
    final /* synthetic */ Set<Integer> $unworkableTypeSet;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$handleUnworkableType$2(List<es.l> list, KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, Set<Integer> set, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$handleUnworkableType$2> cVar) {
        super(2, cVar);
        this.$subDevicesStateList = list;
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$unworkableTypeSet = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$handleUnworkableType$2(this.$subDevicesStateList, this.this$0, this.$unworkableTypeSet, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i11;
        Object next;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i12 = this.label;
        if (i12 != 0) {
            if (i12 == 1) {
                pf0.g.b(obj);
                return pf0.j.f86523a;
            }
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
            return pf0.j.f86523a;
        }
        pf0.g.b(obj);
        List<es.l> list = this.$subDevicesStateList;
        if ((list instanceof Collection) && list.isEmpty()) {
            i11 = 0;
        } else {
            Iterator<T> it = list.iterator();
            i11 = 0;
            while (it.hasNext()) {
                if (((es.l) it.next()).j() && (i11 = i11 + 1) < 0) {
                    kotlin.collections.r.q();
                }
            }
        }
        boolean z11 = i11 == this.$subDevicesStateList.size();
        boolean z12 = i11 == 1;
        this.this$0.Vi(z11 ? R.color.color_FFDBDC : R.color.color_FAECD1, z11 ? R.color.color_FF5156 : R.color.color_FF8400);
        if (z12) {
            Iterator<T> it2 = this.$subDevicesStateList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (((es.l) next).j()) {
                    break;
                }
            }
            final es.l lVar = (es.l) next;
            if (lVar != null) {
                final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = this.this$0;
                kasaTRVKe110DetailActivity.ak(new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleUnworkableType$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        kasaTRVKe110DetailActivity.Nj(lVar);
                    }
                });
            }
        } else {
            final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity2 = this.this$0;
            kasaTRVKe110DetailActivity2.ak(new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleUnworkableType$2.3
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    kasaTRVKe110DetailActivity2.qj();
                }
            });
        }
        if (this.$unworkableTypeSet.size() != 1) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity3 = this.this$0;
            List<es.l> list2 = this.$subDevicesStateList;
            this.label = 2;
            if (kasaTRVKe110DetailActivity3.wj(i11, list2, this) == objD) {
                return objD;
            }
            return pf0.j.f86523a;
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.M(this.$unworkableTypeSet);
        if (num == null) {
            return null;
        }
        KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity4 = this.this$0;
        List<es.l> list3 = this.$subDevicesStateList;
        int iIntValue = num.intValue();
        this.label = 1;
        if (kasaTRVKe110DetailActivity4.Bj(iIntValue, list3, i11, this) == objD) {
            return objD;
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$handleUnworkableType$2) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
