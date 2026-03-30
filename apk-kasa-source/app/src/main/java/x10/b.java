package x10;

import com.tplinkra.iot.IOTResponse;

/* JADX INFO: compiled from: IOTUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static boolean a(IOTResponse iOTResponse, Class cls) {
        return (iOTResponse == null || iOTResponse.getData() == null || !cls.isInstance(iOTResponse.getData())) ? false : true;
    }
}
