package com.tplink.hellotp.data.cvr.cvrstatus;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/o0;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$fromSource$2", f = "CameraCVRStatusRepository.kt", l = {}, m = "invokeSuspend")
final class CameraCVRStatusRepositoryImpl$fromSource$2 extends SuspendLambda implements l<c<? super o0<? extends CVRStatus>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CameraCVRStatusRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$fromSource$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$fromSource$2$1", f = "CameraCVRStatusRepository.kt", l = {102}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super CVRStatus>, Object> {
        final /* synthetic */ DeviceContext $deviceContext;
        int label;
        final /* synthetic */ CameraCVRStatusRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl, DeviceContext deviceContext, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = cameraCVRStatusRepositoryImpl;
            this.$deviceContext = deviceContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$deviceContext, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl = this.this$0;
                DeviceContext deviceContext = this.$deviceContext;
                this.label = 1;
                obj = cameraCVRStatusRepositoryImpl.W0(deviceContext, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return obj;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super CVRStatus> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRStatusRepositoryImpl$fromSource$2(CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl, DeviceContext deviceContext, c<? super CameraCVRStatusRepositoryImpl$fromSource$2> cVar) {
        super(1, cVar);
        this.this$0 = cameraCVRStatusRepositoryImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(c<?> cVar) {
        return new CameraCVRStatusRepositoryImpl$fromSource$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ Object invoke(c<? super o0<? extends CVRStatus>> cVar) {
        return invoke2((c<? super o0<CVRStatus>>) cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return kotlinx.coroutines.l.b(this.this$0.L0(), v0.b(), null, new AnonymousClass1(this.this$0, this.$deviceContext, null), 2, null);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(c<? super o0<CVRStatus>> cVar) {
        return ((CameraCVRStatusRepositoryImpl$fromSource$2) create(cVar)).invokeSuspend(j.f86523a);
    }
}
