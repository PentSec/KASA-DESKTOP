package com.tplink.libtapoiotapi.repository.parent;

import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DimmerPlugRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DimmerPlugRepository$setBrightnessPresets$1 extends Lambda implements yf0.l<Throwable, ze0.t<? extends Boolean>> {
    final /* synthetic */ BrightnessPresetsBean.PresetBean $presetBean;
    final /* synthetic */ DimmerPlugRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DimmerPlugRepository$setBrightnessPresets$1(DimmerPlugRepository dimmerPlugRepository, BrightnessPresetsBean.PresetBean presetBean) {
        super(1);
        this.this$0 = dimmerPlugRepository;
        this.$presetBean = presetBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(DimmerPlugRepository this$0, BrightnessPresetsBean.PresetBean presetBean, final ze0.r it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(presetBean, "$presetBean");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.updatePresets(presetBean).l(new df0.a() { // from class: com.tplink.libtapoiotapi.repository.parent.v3
            @Override // df0.a
            public final void run() {
                DimmerPlugRepository$setBrightnessPresets$1.d(it);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ze0.r it) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.onComplete();
    }

    @Override // yf0.l
    public final ze0.t<? extends Boolean> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this.this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        final DimmerPlugRepository dimmerPlugRepository = this.this$0;
        final BrightnessPresetsBean.PresetBean presetBean = this.$presetBean;
        return ze0.q.o(new ze0.s() { // from class: com.tplink.libtapoiotapi.repository.parent.u3
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                DimmerPlugRepository$setBrightnessPresets$1.c(dimmerPlugRepository, presetBean, rVar);
            }
        });
    }
}
