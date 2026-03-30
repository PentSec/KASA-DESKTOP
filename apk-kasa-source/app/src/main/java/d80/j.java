package d80;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubRequest;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleRequest;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleResponse;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTTransportType;
import java.util.Collections;
import java.util.List;
import m20.e8;

/* JADX INFO: compiled from: TPIoTClientCameraHubDelegate.java */
/* JADX INFO: loaded from: classes6.dex */
public class j extends g30.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private e8 f74509i;

    public j(@NonNull e8 e8Var) {
        this.f74509i = e8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IoTSubResponse G(String str, Class cls, SubMultipleResponse subMultipleResponse) throws Exception {
        List<IoTSubResponse<?>> responses = subMultipleResponse.getResponses();
        if (responses.isEmpty()) {
            throw new IoTException(-1, "Response list is empty.");
        }
        for (IoTSubResponse<?> ioTSubResponse : responses) {
            if (TextUtils.equals(ioTSubResponse.getMethod(), str)) {
                int errorCode = ioTSubResponse.getErrorCode();
                if (errorCode != 0) {
                    throw new IoTException(errorCode, "Method failed.");
                }
                try {
                    return new IoTSubResponse(errorCode, ioTSubResponse.getMethod(), xc0.b.b(xc0.b.g(ioTSubResponse.getResult()), cls));
                } catch (Exception unused) {
                    throw new IoTException(-1, "Gson parse failed.");
                }
            }
        }
        throw new IoTException(-1, "Response list doesn't contain the response of method[" + str + "].");
    }

    public ze0.q<SubMultipleResponse> H(@NonNull String str, @NonNull SubMultipleRequest subMultipleRequest) {
        IoTSubRequest ioTSubRequest = new IoTSubRequest("multipleRequest", subMultipleRequest);
        return this.f74509i.I2().u(str, new Request(ioTSubRequest.getMethod(), (SubMultipleRequest) ioTSubRequest.getParams()), SubMultipleResponse.class).k(t20.m.i()).R0(jf0.a.c());
    }

    public <R, T> ze0.q<IoTSubResponse<R>> I(@NonNull String str, @NonNull final String str2, @Nullable T t11, @NonNull final Class<R> cls) {
        IoTSubRequest ioTSubRequest = new IoTSubRequest("multipleRequest", new SubMultipleRequest(Collections.singletonList(new IoTSubRequest(str2, t11))));
        return this.f74509i.I2().u(str, new Request(ioTSubRequest.getMethod(), (SubMultipleRequest) ioTSubRequest.getParams()), SubMultipleResponse.class).k(t20.m.i()).i0(new df0.l() { // from class: d80.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return j.G(str2, cls, (SubMultipleResponse) obj);
            }
        }).R0(jf0.a.c());
    }

    public void J(@NonNull e8 e8Var) {
        if (this.f74509i != e8Var) {
            qb0.a.d("TPIoTClientCameraHubDelegate", "TPCameraClient Update different camera client.origin: " + this.f74509i + " new: " + e8Var);
        }
        this.f74509i = e8Var;
    }

    @Override // g30.b
    public boolean s() {
        return this.f74509i.x4();
    }

    @Override // g30.b
    public <R, T> ze0.q<IoTResult<R>> y(@NonNull String str, @NonNull String str2, @Nullable T t11, @NonNull Class<R> cls, @Nullable EnumIoTTransportType enumIoTTransportType, long j11) {
        return ze0.q.K();
    }
}
