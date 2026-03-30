package mo;

import com.tplink.hellotp.util.c;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;

/* JADX INFO: compiled from: FutureCallbackAppResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends c implements p000do.c<IOTResponse> {
    public a(com.tplink.hellotp.util.b bVar) {
        super(bVar);
    }

    @Override // p000do.c
    public void a(Throwable th2) {
        handle(new IOTResponse(IOTResponseStatus.ERROR, (Exception) new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), th2)));
    }

    @Override // p000do.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onSuccess(IOTResponse iOTResponse) {
        handle(iOTResponse);
    }
}
