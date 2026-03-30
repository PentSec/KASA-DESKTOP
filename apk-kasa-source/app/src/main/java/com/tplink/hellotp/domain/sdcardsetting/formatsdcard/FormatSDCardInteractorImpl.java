package com.tplink.hellotp.domain.sdcardsetting.formatsdcard;

import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: FormatSDCardInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u001f\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\r\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/domain/sdcardsetting/formatsdcard/FormatSDCardInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/sdcardsetting/formatsdcard/a;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetSdCardStateResponse;", "querySDCardStatusIOTResponse", "", "S0", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "t0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "n", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "querySDCardStatusInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;)V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FormatSDCardInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardStatusInteractor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSDCardInteractorImpl(zd0.a appConfig, com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardStatusInteractor) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        j.h(querySDCardStatusInteractor, "querySDCardStatusInteractor");
        this.appConfig = appConfig;
        this.querySDCardStatusInteractor = querySDCardStatusInteractor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean S0(IOTResponse<GetSdCardStateResponse> querySDCardStatusIOTResponse) {
        return t.r(SDCardStatus.FORMATTING.getStatus(), querySDCardStatusIOTResponse.getData().getState(), true) || t.r(SDCardStatus.UNMOUNT.getStatus(), querySDCardStatusIOTResponse.getData().getState(), true);
    }

    @Override // com.tplink.hellotp.domain.device.common.a, v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.querySDCardStatusInteractor.c(scope);
    }

    @Override // com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a
    public Object t0(DeviceContext deviceContext, c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new FormatSDCardInteractorImpl$formatSDCard$2(deviceContext, this, null), cVar);
    }
}
