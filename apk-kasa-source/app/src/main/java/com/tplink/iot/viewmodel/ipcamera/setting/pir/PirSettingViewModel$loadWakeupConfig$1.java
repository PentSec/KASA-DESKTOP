package com.tplink.iot.viewmodel.ipcamera.setting.pir;

import com.tplink.libtapocameranetwork.model.CameraComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import yf0.p;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: PirSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "it", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtapocameranetwork/model/CameraComponent;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PirSettingViewModel$loadWakeupConfig$1 extends Lambda implements yf0.l<CameraComponent, t<? extends Boolean>> {
    final /* synthetic */ PirSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PirSettingViewModel$loadWakeupConfig$1(PirSettingViewModel pirSettingViewModel) {
        super(1);
        this.this$0 = pirSettingViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b(p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.mo6invoke(obj, obj2);
    }

    @Override // yf0.l
    public final t<? extends Boolean> invoke(CameraComponent it) {
        kotlin.jvm.internal.j.h(it, "it");
        this.this$0.N().postValue(Boolean.valueOf(it.isSupportWakeUp()));
        if (!it.isSupportWakeUp()) {
            return this.this$0.pirRepository.k2();
        }
        q<Boolean> qVarK2 = this.this$0.pirRepository.k2();
        q<Boolean> qVarO2 = this.this$0.pirRepository.o2();
        final AnonymousClass1 anonymousClass1 = new p<Boolean, Boolean, Boolean>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel$loadWakeupConfig$1.1
            public final Boolean invoke(boolean z11, boolean z12) {
                return Boolean.valueOf(z11 && z12);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Boolean mo6invoke(Boolean bool, Boolean bool2) {
                return invoke(bool.booleanValue(), bool2.booleanValue());
            }
        };
        return q.m1(qVarK2, qVarO2, new df0.c() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pir.n
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return PirSettingViewModel$loadWakeupConfig$1.b(anonymousClass1, obj, obj2);
            }
        });
    }
}
