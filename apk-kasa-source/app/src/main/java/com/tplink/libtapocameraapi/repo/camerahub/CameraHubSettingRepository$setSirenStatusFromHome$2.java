package com.tplink.libtapocameraapi.repo.camerahub;

import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CameraHubSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "it", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class CameraHubSettingRepository$setSirenStatusFromHome$2 extends Lambda implements yf0.l<SetSirenStatusResult, ze0.t<? extends Long>> {
    final /* synthetic */ CameraHubSettingRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraHubSettingRepository$setSirenStatusFromHome$2(CameraHubSettingRepository cameraHubSettingRepository) {
        super(1);
        this.this$0 = cameraHubSettingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends Long> invoke(SetSirenStatusResult it) {
        kotlin.jvm.internal.j.h(it, "it");
        if (it.getTimeLeft() != null) {
            return ze0.q.f1(r3.intValue(), TimeUnit.SECONDS);
        }
        ze0.q<SirenStatusResult> qVarJ0 = this.this$0.J0();
        final AnonymousClass1 anonymousClass1 = new yf0.l<SirenStatusResult, ze0.t<? extends Long>>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenStatusFromHome$2.1
            @Override // yf0.l
            public final ze0.t<? extends Long> invoke(SirenStatusResult sirenStatusResult) {
                kotlin.jvm.internal.j.h(sirenStatusResult, "sirenStatusResult");
                return ze0.q.f1(sirenStatusResult.getTimeLeft(), TimeUnit.SECONDS);
            }
        };
        return qVarJ0.P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository$setSirenStatusFromHome$2.b(anonymousClass1, obj);
            }
        });
    }
}
