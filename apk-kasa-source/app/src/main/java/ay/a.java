package ay;

import com.tplink.iot.view.smart.model.DeleteSmartResult;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import g80.u;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeleteSmartResult.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "", "dataWrapper", "Lcom/tplink/iot/view/smart/model/DeleteSmartResult;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final DeleteSmartResult a(IoTDataWrapper<Integer> ioTDataWrapper) {
        Integer data;
        boolean z11 = false;
        if (ioTDataWrapper != null && (data = ioTDataWrapper.getData()) != null && data.intValue() == 0) {
            z11 = true;
        }
        return z11 ? DeleteSmartResult.SUCCESS : ioTDataWrapper == null ? DeleteSmartResult.FAILURE : u.a(ioTDataWrapper.getThrowable()) == 15006 ? DeleteSmartResult.ERROR_DEVICE_OFFLINE : DeleteSmartResult.FAILURE;
    }
}
