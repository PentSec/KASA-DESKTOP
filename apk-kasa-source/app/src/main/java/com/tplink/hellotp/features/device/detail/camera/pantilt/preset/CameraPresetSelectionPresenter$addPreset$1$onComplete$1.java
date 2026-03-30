package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.AddPresetResponse;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionPresenter$addPreset$1$onComplete$1", f = "CameraPresetSelectionPresenter.kt", l = {BR.setting}, m = "invokeSuspend")
final class CameraPresetSelectionPresenter$addPreset$1$onComplete$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $defaultName;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ IOTResponse<AddPresetResponse> $iotResponse;
    final /* synthetic */ int $position;
    final /* synthetic */ Ref$ObjectRef<String> $refreshSignature;
    final /* synthetic */ PresetAttribute $updatedPresetAttribute;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ CameraPresetSelectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraPresetSelectionPresenter$addPreset$1$onComplete$1(PresetAttribute presetAttribute, Ref$ObjectRef<String> ref$ObjectRef, CameraPresetSelectionPresenter cameraPresetSelectionPresenter, int i11, String str, IOTResponse<AddPresetResponse> iOTResponse, DeviceContext deviceContext, kotlin.coroutines.c<? super CameraPresetSelectionPresenter$addPreset$1$onComplete$1> cVar) {
        super(2, cVar);
        this.$updatedPresetAttribute = presetAttribute;
        this.$refreshSignature = ref$ObjectRef;
        this.this$0 = cameraPresetSelectionPresenter;
        this.$position = i11;
        this.$defaultName = str;
        this.$iotResponse = iOTResponse;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraPresetSelectionPresenter$addPreset$1$onComplete$1(this.$updatedPresetAttribute, this.$refreshSignature, this.this$0, this.$position, this.$defaultName, this.$iotResponse, this.$deviceContext, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        PresetAttribute presetAttribute;
        Ref$ObjectRef<String> ref$ObjectRef;
        CameraPresetSelectionPresenter cameraPresetSelectionPresenter;
        String str;
        IOTResponse<AddPresetResponse> iOTResponse;
        DeviceContext deviceContext;
        int i11;
        T t11;
        Ref$ObjectRef<String> ref$ObjectRef2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i12 = this.label;
        if (i12 == 0) {
            g.b(obj);
            presetAttribute = this.$updatedPresetAttribute;
            if (presetAttribute != null) {
                ref$ObjectRef = this.$refreshSignature;
                cameraPresetSelectionPresenter = this.this$0;
                int i13 = this.$position;
                str = this.$defaultName;
                iOTResponse = this.$iotResponse;
                deviceContext = this.$deviceContext;
                String presetSnapshotUrl = presetAttribute.getPresetSnapshotUrl();
                this.L$0 = ref$ObjectRef;
                this.L$1 = cameraPresetSelectionPresenter;
                this.L$2 = presetAttribute;
                this.L$3 = str;
                this.L$4 = iOTResponse;
                this.L$5 = deviceContext;
                this.L$6 = ref$ObjectRef;
                this.I$0 = i13;
                this.label = 1;
                Object objR8 = cameraPresetSelectionPresenter.R8(presetSnapshotUrl, this);
                if (objR8 == objD) {
                    return objD;
                }
                i11 = i13;
                t11 = objR8;
                ref$ObjectRef2 = ref$ObjectRef;
            }
            return j.f86523a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i11 = this.I$0;
        ref$ObjectRef = (Ref$ObjectRef) this.L$6;
        deviceContext = (DeviceContext) this.L$5;
        iOTResponse = (IOTResponse) this.L$4;
        str = (String) this.L$3;
        presetAttribute = (PresetAttribute) this.L$2;
        cameraPresetSelectionPresenter = (CameraPresetSelectionPresenter) this.L$1;
        ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
        g.b(obj);
        t11 = obj;
        ref$ObjectRef.element = t11;
        b bVar = (b) cameraPresetSelectionPresenter.B8();
        if (bVar != null) {
            bVar.o0(false, i11);
        }
        b bVar2 = (b) cameraPresetSelectionPresenter.B8();
        if (bVar2 != null) {
            bVar2.J3(i11, presetAttribute, ref$ObjectRef2.element);
        }
        cameraPresetSelectionPresenter.U8(i11 + 1, str, iOTResponse, deviceContext);
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CameraPresetSelectionPresenter$addPreset$1$onComplete$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
