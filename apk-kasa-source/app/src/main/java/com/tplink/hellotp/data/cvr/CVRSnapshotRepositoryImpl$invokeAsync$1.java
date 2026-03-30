package com.tplink.hellotp.data.cvr;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import pf0.g;
import pf0.j;
import r8.SnapshotDownloadRequest;
import r8.b;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/o0;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$invokeAsync$1", f = "CVRSnapshotRepositoryImpl.kt", l = {}, m = "invokeSuspend")
final class CVRSnapshotRepositoryImpl$invokeAsync$1 extends SuspendLambda implements l<c<? super o0<? extends IOTResponse<b>>>, Object> {
    final /* synthetic */ IOTRequest<SnapshotDownloadRequest> $request;
    int label;
    final /* synthetic */ CVRSnapshotRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$invokeAsync$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$invokeAsync$1$1", f = "CVRSnapshotRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super IOTResponse<b>>, Object> {
        final /* synthetic */ IOTRequest<SnapshotDownloadRequest> $request;
        int label;
        final /* synthetic */ CVRSnapshotRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CVRSnapshotRepositoryImpl cVRSnapshotRepositoryImpl, IOTRequest<SnapshotDownloadRequest> iOTRequest, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = cVRSnapshotRepositoryImpl;
            this.$request = iOTRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$request, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            try {
                return this.this$0.snapshotDownloader.d(this.$request);
            } catch (Exception unused) {
                return this.$request.clone(IOTResponseStatus.FAILED, "Failed to download image");
            }
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<b>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CVRSnapshotRepositoryImpl$invokeAsync$1(CVRSnapshotRepositoryImpl cVRSnapshotRepositoryImpl, IOTRequest<SnapshotDownloadRequest> iOTRequest, c<? super CVRSnapshotRepositoryImpl$invokeAsync$1> cVar) {
        super(1, cVar);
        this.this$0 = cVRSnapshotRepositoryImpl;
        this.$request = iOTRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(c<?> cVar) {
        return new CVRSnapshotRepositoryImpl$invokeAsync$1(this.this$0, this.$request, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return kotlinx.coroutines.l.b(this.this$0.L0(), this.this$0.downloadImageThreadPool, null, new AnonymousClass1(this.this$0, this.$request, null), 2, null);
    }

    @Override // yf0.l
    public final Object invoke(c<? super o0<? extends IOTResponse<b>>> cVar) {
        return ((CVRSnapshotRepositoryImpl$invokeAsync$1) create(cVar)).invokeSuspend(j.f86523a);
    }
}
