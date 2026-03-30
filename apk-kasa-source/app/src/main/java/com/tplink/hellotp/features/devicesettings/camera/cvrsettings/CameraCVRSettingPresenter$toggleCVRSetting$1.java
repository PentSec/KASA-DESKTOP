package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraCVRSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.cvrsettings.CameraCVRSettingPresenter$toggleCVRSetting$1", f = "CameraCVRSettingPresenter.kt", l = {82, 96}, m = "invokeSuspend")
final class CameraCVRSettingPresenter$toggleCVRSetting$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $enable;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CameraCVRSettingPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRSettingPresenter$toggleCVRSetting$1(CameraCVRSettingPresenter cameraCVRSettingPresenter, DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super CameraCVRSettingPresenter$toggleCVRSetting$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraCVRSettingPresenter;
        this.$deviceContext = deviceContext;
        this.$enable = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraCVRSettingPresenter$toggleCVRSetting$1(this.this$0, this.$deviceContext, this.$enable, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1 A[Catch: IOTRuntimeException -> 0x002e, TryCatch #0 {IOTRuntimeException -> 0x002e, blocks: (B:7:0x001a, B:35:0x00a6, B:37:0x00d1, B:12:0x002a, B:20:0x0045, B:22:0x0061, B:24:0x0065, B:26:0x0069, B:28:0x0073, B:29:0x0076, B:31:0x0079, B:38:0x00d5, B:39:0x00dc, B:17:0x0034), top: B:47:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.CameraCVRSettingPresenter$toggleCVRSetting$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CameraCVRSettingPresenter$toggleCVRSetting$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
