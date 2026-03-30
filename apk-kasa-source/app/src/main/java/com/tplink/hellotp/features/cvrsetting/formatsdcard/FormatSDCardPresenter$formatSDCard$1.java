package com.tplink.hellotp.features.cvrsetting.formatsdcard;

import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: FormatSDCardPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.cvrsetting.formatsdcard.FormatSDCardPresenter$formatSDCard$1", f = "FormatSDCardPresenter.kt", l = {62}, m = "invokeSuspend")
final class FormatSDCardPresenter$formatSDCard$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ FormatSDCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FormatSDCardPresenter$formatSDCard$1(FormatSDCardPresenter formatSDCardPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super FormatSDCardPresenter$formatSDCard$1> cVar) {
        super(2, cVar);
        this.this$0 = formatSDCardPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FormatSDCardPresenter$formatSDCard$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        boolean z11 = true;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a aVar = this.this$0.formatSDCardStatusInteractor;
                DeviceContext deviceContext = this.$deviceContext;
                this.label = 1;
                obj = aVar.t0(deviceContext, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            IOTResponse iOTResponse = (IOTResponse) obj;
            IOTUtils.a(iOTResponse);
            Object data = iOTResponse.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse");
            GetSdCardStateResponse getSdCardStateResponse = (GetSdCardStateResponse) data;
            SDCardDetectStatus.Companion companion = SDCardDetectStatus.INSTANCE;
            SDCardDetectStatus sDCardDetectStatusA = companion.a(getSdCardStateResponse.getDetect_state());
            if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
                SDCardStatus.Companion companion2 = SDCardStatus.INSTANCE;
                String state = getSdCardStateResponse.getState();
                kotlin.jvm.internal.j.g(state, "getSdCardStateResponse.state");
                SDCardStatus sDCardStatusA = companion2.a(state);
                SDCardDetectStatus sDCardDetectStatusA2 = companion.a(getSdCardStateResponse.getDetect_state());
                if (sDCardStatusA == SDCardStatus.OK) {
                    b bVar = (b) this.this$0.B8();
                    if (bVar != null) {
                        if (sDCardDetectStatusA2 != SDCardDetectStatus.DILATANT_SUSPECT) {
                            z11 = false;
                        }
                        bVar.N5(z11);
                    }
                } else if (sDCardDetectStatusA2 == SDCardDetectStatus.DILATANT_SUSPECT) {
                    b bVar2 = (b) this.this$0.B8();
                    if (bVar2 != null) {
                        bVar2.c4();
                    }
                } else {
                    b bVar3 = (b) this.this$0.B8();
                    if (bVar3 != null) {
                        bVar3.N5(false);
                    }
                }
            } else if (sDCardDetectStatusA == SDCardDetectStatus.DILATANT_SUSPECT) {
                b bVar4 = (b) this.this$0.B8();
                if (bVar4 != null) {
                    bVar4.c4();
                }
            } else {
                b bVar5 = (b) this.this$0.B8();
                if (bVar5 != null) {
                    String msg = iOTResponse.getMsg();
                    kotlin.jvm.internal.j.g(msg, "iotResponse.msg");
                    bVar5.Oc(msg);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            b bVar6 = (b) this.this$0.B8();
            if (bVar6 != null) {
                bVar6.Oc("");
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((FormatSDCardPresenter$formatSDCard$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
