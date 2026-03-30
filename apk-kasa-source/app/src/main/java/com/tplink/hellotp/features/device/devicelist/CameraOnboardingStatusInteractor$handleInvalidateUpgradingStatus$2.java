package com.tplink.hellotp.features.device.devicelist;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraOnboardingStatusInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lkotlinx/coroutines/o1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.device.devicelist.CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2", f = "CameraOnboardingStatusInteractor.kt", l = {}, m = "invokeSuspend")
final class CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super o1>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CameraOnboardingStatusInteractor this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelist.CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraOnboardingStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.features.device.devicelist.CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2$1", f = "CameraOnboardingStatusInteractor.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
        final /* synthetic */ DeviceContext $deviceContext;
        int label;
        final /* synthetic */ CameraOnboardingStatusInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DeviceContext deviceContext, CameraOnboardingStatusInteractor cameraOnboardingStatusInteractor, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$deviceContext = deviceContext;
            this.this$0 = cameraOnboardingStatusInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.$deviceContext, this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            DeviceContext deviceContext = this.$deviceContext;
            if (deviceContext != null) {
                CameraOnboardingStatusInteractor cameraOnboardingStatusInteractor = this.this$0;
                DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
                DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) deviceContext;
                new DeviceContextImpl().copy(deviceContextImpl, deviceContextImpl2);
                deviceContextImpl.setIsLocal(kotlin.coroutines.jvm.internal.a.a(false));
                deviceContextImpl.setIsRemote(kotlin.coroutines.jvm.internal.a.a(true));
                SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
                setOnboardingStatusRequest.setStatus("done");
                IOTRequest iOTRequestBuild = IOTRequest.builder().request(setOnboardingStatusRequest).iotContext(td0.c.i(cameraOnboardingStatusInteractor.appConfig, deviceContextImpl)).build();
                SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContextImpl);
                if (smartDeviceM != null && td0.c.c(smartDeviceM.invoke(iOTRequestBuild), SetOnboardingStatusResponse.class)) {
                    deviceContextImpl2.setOnboardingStatus(OnboardingStatus.CONFIGURED);
                }
            }
            return j.f86523a;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2(DeviceContext deviceContext, CameraOnboardingStatusInteractor cameraOnboardingStatusInteractor, kotlin.coroutines.c<? super CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = cameraOnboardingStatusInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2 cameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2 = new CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2(this.$deviceContext, this.this$0, cVar);
        cameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2.L$0 = obj;
        return cameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return l.d((j0) this.L$0, null, null, new AnonymousClass1(this.$deviceContext, this.this$0, null), 3, null);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super o1> cVar) {
        return ((CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatus$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
