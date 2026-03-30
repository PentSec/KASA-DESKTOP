package com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting;

import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraClipAudioSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.CameraClipAudioSettingPresenter$updateClipAudioSetting$1", f = "CameraClipAudioSettingPresenter.kt", l = {70}, m = "invokeSuspend")
final class CameraClipAudioSettingPresenter$updateClipAudioSetting$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $enabled;
    int label;
    final /* synthetic */ CameraClipAudioSettingPresenter this$0;

    /* JADX INFO: compiled from: CameraClipAudioSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/CameraClipAudioSettingPresenter$updateClipAudioSetting$1$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraClipAudioSettingPresenter f16261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f16262e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, CameraClipAudioSettingPresenter cameraClipAudioSettingPresenter, boolean z11) {
            super(bVar);
            this.f16261d = cameraClipAudioSettingPresenter;
            this.f16262e = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            c cVar = (c) this.f16261d.B8();
            if (cVar != null) {
                cVar.v(false);
            }
            c cVar2 = (c) this.f16261d.B8();
            if (cVar2 != null) {
                cVar2.d7(this.f16262e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            String strK = td0.c.k(iOTResponse);
            r.b(CameraClipAudioSettingPresenter.INSTANCE.a(), "Failed to update Camera Clip Audio Setting " + strK);
            c cVar = (c) this.f16261d.B8();
            if (cVar != null) {
                cVar.v(false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            String strJ = td0.c.j(iOTResponse);
            r.b(CameraClipAudioSettingPresenter.INSTANCE.a(), "Failed to update Camera Clip Audio Setting " + strJ);
            c cVar = (c) this.f16261d.B8();
            if (cVar != null) {
                cVar.v(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraClipAudioSettingPresenter$updateClipAudioSetting$1(CameraClipAudioSettingPresenter cameraClipAudioSettingPresenter, boolean z11, DeviceContext deviceContext, kotlin.coroutines.c<? super CameraClipAudioSettingPresenter$updateClipAudioSetting$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraClipAudioSettingPresenter;
        this.$enabled = z11;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraClipAudioSettingPresenter$updateClipAudioSetting$1(this.this$0, this.$enabled, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.domain.device.camera.clipaudiosetting.b bVar = this.this$0.updateClipAudioSettingInteractor;
            boolean z11 = this.$enabled;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = bVar.l0(z11, deviceContext, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        new a(com.tplink.hellotp.util.b.a().g(this.$deviceContext).j(td0.c.o(this.this$0.appConfig)).i(kotlin.coroutines.jvm.internal.a.a(false)).f(), this.this$0, this.$enabled).handle((IOTResponse) obj);
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CameraClipAudioSettingPresenter$updateClipAudioSetting$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
