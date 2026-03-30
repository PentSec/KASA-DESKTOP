package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview;

import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CVRSettingStatusPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview.CVRSettingStatusPresenter$queryCVRSetting$1", f = "CVRSettingStatusPresenter.kt", l = {34}, m = "invokeSuspend")
final class CVRSettingStatusPresenter$queryCVRSetting$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CVRSettingStatusPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CVRSettingStatusPresenter$queryCVRSetting$1(CVRSettingStatusPresenter cVRSettingStatusPresenter, DeviceContext deviceContext, c<? super CVRSettingStatusPresenter$queryCVRSetting$1> cVar) {
        super(2, cVar);
        this.this$0 = cVRSettingStatusPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CVRSettingStatusPresenter$queryCVRSetting$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.data.cvr.cvrstatus.a aVar = this.this$0.cameraCVRStatusRepository;
            DeviceContext deviceContext = this.$deviceContext;
            CachePolicy.Type type = CachePolicy.Type.NETWORK_ONLY;
            this.label = 1;
            obj = aVar.s(deviceContext, type, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        CVRStatus cVRStatus = (CVRStatus) obj;
        if (cVRStatus != null) {
            CVRSettingStatusPresenter cVRSettingStatusPresenter = this.this$0;
            if (cVRStatus.getEnabled() && cVRStatus.getSdCardStatus() == SDCardStatus.OK) {
                b bVar = (b) cVRSettingStatusPresenter.B8();
                if (bVar != null) {
                    bVar.w6(true);
                }
            } else {
                b bVar2 = (b) cVRSettingStatusPresenter.B8();
                if (bVar2 != null) {
                    bVar2.w6(false);
                }
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((CVRSettingStatusPresenter$queryCVRSetting$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
