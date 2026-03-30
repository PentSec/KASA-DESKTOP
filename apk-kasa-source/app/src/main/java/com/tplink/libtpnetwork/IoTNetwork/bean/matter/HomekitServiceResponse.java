package com.tplink.libtpnetwork.IoTNetwork.bean.matter;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;

/* JADX INFO: compiled from: HomekitModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/HomekitServiceResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", StreamControlType.RESPONSE, "Lcom/tplink/libtapoiotnetwork/bean/common/IoTResult;", "(Lcom/tplink/libtapoiotnetwork/bean/common/IoTResult;)V", "getResponse", "()Lcom/tplink/libtapoiotnetwork/bean/common/IoTResult;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomekitServiceResponse<T> {
    private final IoTResult<T> response;

    public HomekitServiceResponse(IoTResult<T> ioTResult) {
        this.response = ioTResult;
    }

    public final IoTResult<T> getResponse() {
        return this.response;
    }
}
