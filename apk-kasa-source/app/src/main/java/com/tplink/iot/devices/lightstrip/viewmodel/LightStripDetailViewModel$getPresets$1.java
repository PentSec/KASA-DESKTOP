package com.tplink.iot.devices.lightstrip.viewmodel;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import ze0.t;

/* JADX INFO: compiled from: LightStripDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0012\u0012\u0002\b\u0003 \u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lze0/q;", "", "kotlin.jvm.PlatformType", "it", "Lze0/t;", "invoke", "(Lze0/q;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class LightStripDetailViewModel$getPresets$1 extends Lambda implements yf0.l<ze0.q<Throwable>, t<?>> {
    final /* synthetic */ LightStripDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightStripDetailViewModel$getPresets$1(LightStripDetailViewModel lightStripDetailViewModel) {
        super(1);
        this.this$0 = lightStripDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<?> invoke(ze0.q<Throwable> it) {
        kotlin.jvm.internal.j.h(it, "it");
        final LightStripDetailViewModel lightStripDetailViewModel = this.this$0;
        final yf0.l<Throwable, t<? extends Long>> lVar = new yf0.l<Throwable, t<? extends Long>>() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel$getPresets$1.1
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends Long> invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                List<LightStateBean> value = lightStripDetailViewModel.c1().getValue();
                boolean z11 = false;
                if ((value == null || value.isEmpty()) && lightStripDetailViewModel.mGetPresetRetryCount < 5) {
                    z11 = true;
                }
                if (!z11) {
                    return ze0.q.L(throwable);
                }
                lightStripDetailViewModel.mGetPresetRetryCount++;
                return ze0.q.f1(5L, TimeUnit.SECONDS);
            }
        };
        return it.P(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.viewmodel.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripDetailViewModel$getPresets$1.b(lVar, obj);
            }
        });
    }
}
