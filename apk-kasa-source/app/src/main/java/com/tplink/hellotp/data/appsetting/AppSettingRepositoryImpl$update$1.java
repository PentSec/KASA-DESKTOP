package com.tplink.hellotp.data.appsetting;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.appsetting.impl.UpdateAppSettingRequest;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$update$1", f = "AppSettingRepositoryImpl.kt", l = {BR.mapNumber}, m = "invokeSuspend")
final class AppSettingRepositoryImpl$update$1 extends SuspendLambda implements p<j0, c<? super IOTResponse<?>>, Object> {
    final /* synthetic */ AppSetting $appSetting;
    int label;
    final /* synthetic */ AppSettingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppSettingRepositoryImpl$update$1(AppSetting appSetting, AppSettingRepositoryImpl appSettingRepositoryImpl, c<? super AppSettingRepositoryImpl$update$1> cVar) {
        super(2, cVar);
        this.$appSetting = appSetting;
        this.this$0 = appSettingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new AppSettingRepositoryImpl$update$1(this.$appSetting, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            UpdateAppSettingRequest updateAppSettingRequest = new UpdateAppSettingRequest();
            updateAppSettingRequest.setAppSetting(this.$appSetting);
            AppSettingRepositoryImpl appSettingRepositoryImpl = this.this$0;
            this.label = 1;
            obj = appSettingRepositoryImpl.Z0(updateAppSettingRequest, this);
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
        this.this$0.e1(iOTResponse);
        return iOTResponse;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<?>> cVar) {
        return ((AppSettingRepositoryImpl$update$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
