package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter$getAllPreset$1$1", f = "CameraPresetSelectionPresenter.kt", l = {60, 63}, m = "invokeSuspend")
final class CameraPresetSelectionPresenter$getAllPreset$1$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ DeviceContext $it;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CameraPresetSelectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraPresetSelectionPresenter$getAllPreset$1$1(CameraPresetSelectionPresenter cameraPresetSelectionPresenter, DeviceContext deviceContext, DeviceContext deviceContext2, kotlin.coroutines.c<? super CameraPresetSelectionPresenter$getAllPreset$1$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraPresetSelectionPresenter;
        this.$it = deviceContext;
        this.$deviceContext = deviceContext2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraPresetSelectionPresenter$getAllPreset$1$1(this.this$0, this.$it, this.$deviceContext, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:7:0x0017, B:23:0x005b, B:25:0x0065, B:27:0x006f, B:28:0x0072, B:29:0x0075, B:31:0x007f, B:33:0x0089, B:11:0x0023, B:19:0x003d, B:16:0x002c), top: B:49:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r6.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r6.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r6.L$0
            com.tplinkra.iot.IOTResponse r1 = (com.tplinkra.iot.IOTResponse) r1
            pf0.g.b(r7)     // Catch: java.lang.Exception -> L27
            goto L5b
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L23:
            pf0.g.b(r7)     // Catch: java.lang.Exception -> L27
            goto L3d
        L27:
            r7 = move-exception
            goto L8d
        L29:
            pf0.g.b(r7)
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r7 = r6.this$0     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.domain.device.camera.preset.a r7 = r7.getGetCameraPresetsInteractor()     // Catch: java.lang.Exception -> L27
            com.tplinkra.iot.devices.DeviceContext r1 = r6.$it     // Catch: java.lang.Exception -> L27
            r6.label = r4     // Catch: java.lang.Exception -> L27
            java.lang.Object r7 = r7.v0(r1, r6)     // Catch: java.lang.Exception -> L27
            if (r7 != r0) goto L3d
            return r0
        L3d:
            r1 = r7
            com.tplinkra.iot.IOTResponse r1 = (com.tplinkra.iot.IOTResponse) r1     // Catch: java.lang.Exception -> L27
            com.tplinkra.iot.util.IOTUtils.a(r1)     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r7 = r6.this$0     // Catch: java.lang.Exception -> L27
            com.tplinkra.iot.devices.DeviceContext r5 = r6.$deviceContext     // Catch: java.lang.Exception -> L27
            java.util.List r7 = com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter.D8(r7, r1, r5)     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r5 = r6.this$0     // Catch: java.lang.Exception -> L27
            r6.L$0 = r1     // Catch: java.lang.Exception -> L27
            r6.L$1 = r7     // Catch: java.lang.Exception -> L27
            r6.label = r2     // Catch: java.lang.Exception -> L27
            java.lang.Object r2 = com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter.F8(r5, r7, r6)     // Catch: java.lang.Exception -> L27
            if (r2 != r0) goto L5a
            return r0
        L5a:
            r0 = r7
        L5b:
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r7 = r6.this$0     // Catch: java.lang.Exception -> L27
            int r7 = com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter.H8(r7, r1)     // Catch: java.lang.Exception -> L27
            int r7 = r7 - r4
            r1 = r3
        L63:
            if (r1 >= r7) goto L75
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r2 = r6.this$0     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.ui.mvp.c r2 = r2.B8()     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b r2 = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) r2     // Catch: java.lang.Exception -> L27
            if (r2 == 0) goto L72
            r2.o0(r3, r1)     // Catch: java.lang.Exception -> L27
        L72:
            int r1 = r1 + 1
            goto L63
        L75:
            r7 = r0
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Exception -> L27
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Exception -> L27
            r7 = r7 ^ r4
            if (r7 == 0) goto Lb4
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r7 = r6.this$0     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.ui.mvp.c r7 = r7.B8()     // Catch: java.lang.Exception -> L27
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b r7 = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) r7     // Catch: java.lang.Exception -> L27
            if (r7 == 0) goto Lb4
            r7.Qg(r0)     // Catch: java.lang.Exception -> L27
            goto Lb4
        L8d:
            r0 = r3
        L8e:
            r1 = 3
            if (r0 >= r1) goto La1
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r1 = r6.this$0
            com.tplink.hellotp.ui.mvp.c r1 = r1.B8()
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b r1 = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) r1
            if (r1 == 0) goto L9e
            r1.o0(r3, r0)
        L9e:
            int r0 = r0 + 1
            goto L8e
        La1:
            java.lang.String r7 = r7.getMessage()
            if (r7 == 0) goto Lb4
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter r0 = r6.this$0
            com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
            com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b r0 = (com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b) r0
            if (r0 == 0) goto Lb4
            r0.C(r7)
        Lb4:
            pf0.j r7 = pf0.j.f86523a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter$getAllPreset$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CameraPresetSelectionPresenter$getAllPreset$1$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
