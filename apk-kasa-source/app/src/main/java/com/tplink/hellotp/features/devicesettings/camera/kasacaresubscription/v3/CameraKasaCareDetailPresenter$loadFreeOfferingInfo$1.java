package com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3;

import com.tplink.hellotp.data.kasacare.b;
import com.tplink.hellotp.data.kasacare.model.KasaCareFreeStorageInfo;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraKasaCareDetailPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1", f = "CameraKasaCareDetailPresenter.kt", l = {110}, m = "invokeSuspend")
final class CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CameraKasaCareDetailPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1(CameraKasaCareDetailPresenter cameraKasaCareDetailPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraKasaCareDetailPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            try {
                if (i11 == 0) {
                    g.b(obj);
                    b bVar = (b) this.this$0.B8();
                    if (bVar != null) {
                        bVar.g(true);
                    }
                    com.tplink.hellotp.data.kasacare.b bVar2 = this.this$0.kasaCareFreeStorageInfoRepository;
                    String deviceId = this.$deviceContext.getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId, "deviceContext.deviceId");
                    this.label = 1;
                    obj = b.a.a(bVar2, deviceId, null, this, 2, null);
                    if (obj == objD) {
                        return objD;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.b(obj);
                }
                IsFreeCloudStorageSupportedResponse isFreeCloudStorageSupportedResponse = (IsFreeCloudStorageSupportedResponse) obj;
                b bVar3 = (b) this.this$0.B8();
                if (bVar3 != null) {
                    bVar3.l1(KasaCareFreeStorageInfo.INSTANCE.convert(isFreeCloudStorageSupportedResponse));
                }
            } catch (Exception e11) {
                r.b(CameraKasaCareDetailPresenter.INSTANCE.a(), r.d(e11));
                b bVar4 = (b) this.this$0.B8();
                if (bVar4 != null) {
                }
            }
            return j.f86523a;
        } finally {
            b bVar5 = (b) this.this$0.B8();
            if (bVar5 != null) {
                bVar5.g(false);
            }
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
