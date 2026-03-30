package com.tplink.hellotp.domain.sdcardsetting.formatsdcard;

import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: FormatSDCardInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/common/Response;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.sdcardsetting.formatsdcard.FormatSDCardInteractorImpl$formatSDCard$2", f = "FormatSDCardInteractor.kt", l = {71, 77, 80, 81}, m = "invokeSuspend")
final class FormatSDCardInteractorImpl$formatSDCard$2 extends SuspendLambda implements p<j0, c<? super IOTResponse<? extends Response>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int I$0;
    int label;
    final /* synthetic */ FormatSDCardInteractorImpl this$0;

    /* JADX INFO: compiled from: FormatSDCardInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/sdcardsetting/formatsdcard/FormatSDCardInteractorImpl$formatSDCard$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FormatSDCardInteractorImpl$formatSDCard$2(DeviceContext deviceContext, FormatSDCardInteractorImpl formatSDCardInteractorImpl, c<? super FormatSDCardInteractorImpl$formatSDCard$2> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.this$0 = formatSDCardInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new FormatSDCardInteractorImpl$formatSDCard$2(this.$deviceContext, this.this$0, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0123  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f0 -> B:36:0x00f3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.sdcardsetting.formatsdcard.FormatSDCardInteractorImpl$formatSDCard$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<? extends Response>> cVar) {
        return ((FormatSDCardInteractorImpl$formatSDCard$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
