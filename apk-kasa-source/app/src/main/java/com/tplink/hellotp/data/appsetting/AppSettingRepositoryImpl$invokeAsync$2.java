package com.tplink.hellotp.data.appsetting;

import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/o0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invokeAsync$2", f = "AppSettingRepositoryImpl.kt", l = {}, m = "invokeSuspend")
final class AppSettingRepositoryImpl$invokeAsync$2 extends SuspendLambda implements l<c<? super o0<? extends IOTResponse<?>>>, Object> {

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ Request $request;
    int label;
    final /* synthetic */ AppSettingRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invokeAsync$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/tplinkra/iot/common/Request;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invokeAsync$2$1", f = "AppSettingRepositoryImpl.kt", l = {BR.sortMode}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super IOTResponse<?>>, Object> {

        /* JADX INFO: Incorrect field signature: TT; */
        final /* synthetic */ Request $request;
        int label;
        final /* synthetic */ AppSettingRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl;TT;Lkotlin/coroutines/c<-Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl$invokeAsync$2$1;>;)V */
        AnonymousClass1(AppSettingRepositoryImpl appSettingRepositoryImpl, Request request, c cVar) {
            super(2, cVar);
            this.this$0 = appSettingRepositoryImpl;
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$request, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                AppSettingRepositoryImpl appSettingRepositoryImpl = this.this$0;
                Request request = this.$request;
                this.label = 1;
                obj = appSettingRepositoryImpl.Z0(request, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            IOTResponse iOTResponse = (IOTResponse) obj;
            this.this$0.c1(iOTResponse);
            return iOTResponse;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<?>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl;TT;Lkotlin/coroutines/c<-Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl$invokeAsync$2;>;)V */
    AppSettingRepositoryImpl$invokeAsync$2(AppSettingRepositoryImpl appSettingRepositoryImpl, Request request, c cVar) {
        super(1, cVar);
        this.this$0 = appSettingRepositoryImpl;
        this.$request = request;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(c<?> cVar) {
        return new AppSettingRepositoryImpl$invokeAsync$2(this.this$0, this.$request, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return kotlinx.coroutines.l.b(this.this$0.L0(), v0.b(), null, new AnonymousClass1(this.this$0, this.$request, null), 2, null);
    }

    @Override // yf0.l
    public final Object invoke(c<? super o0<? extends IOTResponse<?>>> cVar) {
        return ((AppSettingRepositoryImpl$invokeAsync$2) create(cVar)).invokeSuspend(j.f86523a);
    }
}
