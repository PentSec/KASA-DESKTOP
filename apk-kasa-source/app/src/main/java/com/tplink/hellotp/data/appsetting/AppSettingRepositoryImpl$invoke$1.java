package com.tplink.hellotp.data.appsetting;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.common.Request;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@d(c = "com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl", f = "AppSettingRepositoryImpl.kt", l = {BR.resolutionEventSubject}, m = "invoke")
final class AppSettingRepositoryImpl$invoke$1<T extends Request> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSettingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppSettingRepositoryImpl$invoke$1(AppSettingRepositoryImpl appSettingRepositoryImpl, c<? super AppSettingRepositoryImpl$invoke$1> cVar) {
        super(cVar);
        this.this$0 = appSettingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Z0(null, this);
    }
}
