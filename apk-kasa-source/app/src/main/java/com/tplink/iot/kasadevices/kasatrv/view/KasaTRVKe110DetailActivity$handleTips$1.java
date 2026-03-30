package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleTips$1", f = "KasaTRVKe110DetailActivity.kt", l = {366, 371}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$handleTips$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ boolean $needLatest;
    final /* synthetic */ boolean $needSummerMode;
    final /* synthetic */ boolean $needTemp;
    final /* synthetic */ IoTSubDevice $trvDevice;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleTips$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleTips$1$1", f = "KasaTRVKe110DetailActivity.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
        final /* synthetic */ List<es.l> $subDevicesStateList;
        final /* synthetic */ IoTSubDevice $trvDevice;
        int label;
        final /* synthetic */ KasaTRVKe110DetailActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, IoTSubDevice ioTSubDevice, List<es.l> list, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = kasaTRVKe110DetailActivity;
            this.$trvDevice = ioTSubDevice;
            this.$subDevicesStateList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$trvDevice, this.$subDevicesStateList, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
            this.this$0.Qi(this.$trvDevice, this.$subDevicesStateList);
            return pf0.j.f86523a;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$handleTips$1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, IoTSubDevice ioTSubDevice, boolean z11, boolean z12, boolean z13, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$handleTips$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$trvDevice = ioTSubDevice;
        this.$needLatest = z11;
        this.$needTemp = z12;
        this.$needSummerMode = z13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        KasaTRVKe110DetailActivity$handleTips$1 kasaTRVKe110DetailActivity$handleTips$1 = new KasaTRVKe110DetailActivity$handleTips$1(this.this$0, this.$trvDevice, this.$needLatest, this.$needTemp, this.$needSummerMode, cVar);
        kasaTRVKe110DetailActivity$handleTips$1.L$0 = obj;
        return kasaTRVKe110DetailActivity$handleTips$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List arrayList;
        kotlinx.coroutines.j0 j0Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            kotlinx.coroutines.j0 j0Var2 = (kotlinx.coroutines.j0) this.L$0;
            qb0.a.b("ke110 debug: handleTips() real start");
            arrayList = new ArrayList();
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = this.this$0;
            IoTSubDevice ioTSubDevice = this.$trvDevice;
            boolean z11 = this.$needLatest;
            boolean z12 = this.$needTemp;
            boolean z13 = this.$needSummerMode;
            this.L$0 = j0Var2;
            this.L$1 = arrayList;
            this.label = 1;
            Object objRj = kasaTRVKe110DetailActivity.Rj(ioTSubDevice, z11, z12, z13, this);
            if (objRj == objD) {
                return objD;
            }
            j0Var = j0Var2;
            obj = objRj;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
                qb0.a.b("ke110 debug: handleTips end");
                return pf0.j.f86523a;
            }
            arrayList = (List) this.L$1;
            j0Var = (kotlinx.coroutines.j0) this.L$0;
            pf0.g.b(obj);
        }
        List list = (List) obj;
        kotlinx.coroutines.l.d(j0Var, kotlinx.coroutines.v0.c(), null, new AnonymousClass1(this.this$0, this.$trvDevice, list, null), 2, null);
        this.this$0.Si(this.$trvDevice, arrayList, list);
        KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity2 = this.this$0;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (kasaTRVKe110DetailActivity2.Gj(arrayList, list, this) == objD) {
            return objD;
        }
        qb0.a.b("ke110 debug: handleTips end");
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$handleTips$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
