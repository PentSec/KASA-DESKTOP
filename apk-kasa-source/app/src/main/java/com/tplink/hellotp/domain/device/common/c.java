package com.tplink.hellotp.domain.device.common;

import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;

/* JADX INFO: compiled from: IOTDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\b\b\u0001\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\b\b\u0001\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\r\u001a\u00020\bH&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/c;", "Lv8/b;", "Lcom/tplinkra/iot/common/Request;", "REQ", "Lcom/tplinkra/iot/common/Response;", "RES", "Lcom/tplinkra/iot/IOTRequest;", "iotRequest", "Lcom/tplinkra/android/AndroidResponseHandler;", "responseHandlerToForward", "Lcom/tplinkra/iot/IOTResponse;", "p", "(Lcom/tplinkra/iot/IOTRequest;Lcom/tplinkra/android/AndroidResponseHandler;Lkotlin/coroutines/c;)Ljava/lang/Object;", "responseHandler", "Lpf0/j;", "K0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends v8.b {

    /* JADX INFO: compiled from: IOTDeviceInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(c cVar, IOTRequest iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c cVar2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeByDeviceSynchronously");
            }
            if ((i11 & 2) != 0) {
                androidResponseHandler = null;
            }
            return cVar.p(iOTRequest, androidResponseHandler, cVar2);
        }
    }

    <REQ extends Request, RES extends Response> void K0(IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler);

    <REQ extends Request, RES extends Response> Object p(IOTRequest<REQ> iOTRequest, AndroidResponseHandler androidResponseHandler, kotlin.coroutines.c<? super IOTResponse<RES>> cVar);
}
