package mo;

import androidx.annotation.WorkerThread;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import com.tplinkra.network.response.ResponseHandler;
import td0.c;

/* JADX INFO: compiled from: SynchronousResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends AndroidResponseHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AsyncHelper f82997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTResponse f82998d;

    public b() {
        AsyncHelper asyncHelper = new AsyncHelper();
        this.f82997c = asyncHelper;
        asyncHelper.setCountDownLatch(1);
    }

    public static b l() {
        return new b();
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    public void h(IOTResponse iOTResponse) {
        super.h(iOTResponse);
        this.f82998d = iOTResponse;
        this.f82997c.countDown();
    }

    @WorkerThread
    public IOTResponse j() {
        return k();
    }

    @WorkerThread
    public <RES extends Response> IOTResponse<RES> k() {
        if (this.f82998d == null) {
            this.f82997c.await(19000L);
        }
        if (this.f82998d == null) {
            this.f82998d = new IOTResponse((Exception) new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Call timed out"));
        }
        return this.f82998d;
    }

    public void m(IOTResponse iOTResponse, ResponseHandler responseHandler) {
        c.f(iOTResponse, responseHandler);
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    public void d(IOTResponse iOTResponse) {
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    public void f(IOTResponse iOTResponse) {
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    public void g(IOTResponse iOTResponse) {
    }
}
