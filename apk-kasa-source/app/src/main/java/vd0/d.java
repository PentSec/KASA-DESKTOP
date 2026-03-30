package vd0;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: compiled from: MultiCommandUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91391a = "d";

    @Nullable
    public static IOTResponse a(c cVar, String str) {
        if (cVar == null || cVar.a() == null) {
            return null;
        }
        return c(cVar.a(), str);
    }

    @Nullable
    public static <T extends Response> T b(c cVar, String str) {
        IOTResponse iOTResponseA = a(cVar, str);
        if (iOTResponseA == null) {
            return null;
        }
        return (T) d(iOTResponseA);
    }

    @Nullable
    private static IOTResponse c(List<IOTResponse> list, String str) {
        for (IOTResponse iOTResponse : list) {
            IOTRequest request = iOTResponse.getRequest();
            if (request != null && str.equalsIgnoreCase(request.getMethod())) {
                return iOTResponse;
            }
        }
        return null;
    }

    @Nullable
    private static <T extends Response> T d(IOTResponse<T> iOTResponse) {
        try {
            return iOTResponse.getData();
        } catch (Exception e11) {
            r.b(f91391a, r.d(e11));
            return null;
        }
    }
}
