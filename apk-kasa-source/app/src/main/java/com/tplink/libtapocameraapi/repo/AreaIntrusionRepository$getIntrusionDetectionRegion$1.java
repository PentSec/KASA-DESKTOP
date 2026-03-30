package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameranetwork.model.IntrusionDetectionRegion;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;
import n20.d;

/* JADX INFO: compiled from: AreaIntrusionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010!\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b2\u009b\u0001\u0010\u0007\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001 \u0003*J\u0012D\u0012B\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001\u0018\u00010\u00060\u0000H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "", "", "kotlin.jvm.PlatformType", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionRegion;", "", "", "it", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AreaIntrusionRepository$getIntrusionDetectionRegion$1 extends Lambda implements yf0.l<List<Map<String, IntrusionDetectionRegion>>, pf0.j> {
    final /* synthetic */ AreaIntrusionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AreaIntrusionRepository$getIntrusionDetectionRegion$1(AreaIntrusionRepository areaIntrusionRepository) {
        super(1);
        this.this$0 = areaIntrusionRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(List<Map<String, IntrusionDetectionRegion>> list) {
        invoke2(list);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<Map<String, IntrusionDetectionRegion>> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            IntrusionDetectionRegion intrusionDetectionRegion = (IntrusionDetectionRegion) CollectionsKt___CollectionsKt.K(list.get(i11).values());
            d.a aVar = new d.a();
            AreaIntrusionRepository areaIntrusionRepository = this.this$0;
            kotlin.jvm.internal.j.g(intrusionDetectionRegion, "intrusionDetectionRegion");
            aVar.g(areaIntrusionRepository.T(intrusionDetectionRegion));
            aVar.h(this.this$0.U(intrusionDetectionRegion));
            aVar.f(this.this$0.W(intrusionDetectionRegion));
            aVar.e(this.this$0.Q(intrusionDetectionRegion));
            arrayList.add(aVar);
            int i12 = Integer.parseInt(intrusionDetectionRegion.getLeftBottomX());
            int i13 = Integer.parseInt(intrusionDetectionRegion.getLeftBottomX());
            if (i12 < Integer.parseInt(intrusionDetectionRegion.getRightBottomX()) && i12 != aVar.c() && i13 != aVar.d()) {
                z11 = true;
            }
        }
        if (z11) {
            ze0.q<Boolean> qVarN = this.this$0.N(arrayList);
            final AnonymousClass1 anonymousClass1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AreaIntrusionRepository$getIntrusionDetectionRegion$1.1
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
            qVarN.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.b1
                @Override // df0.g
                public final void accept(Object obj) {
                    AreaIntrusionRepository$getIntrusionDetectionRegion$1.b(anonymousClass1, obj);
                }
            }).L0();
        }
        this.this$0.areaIntrusionSetting.e(arrayList);
    }
}
