package com.tplink.libtapoiotnetwork.transport.klap;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: IotKLAPTransport.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u000b\u001aZ\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007 \b*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00050\u0005 \b*,\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007 \b*\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "", RtspHeaders.Values.SEQ, "Lze0/t;", "Lkotlin/Pair;", "Lokhttp3/ResponseBody;", "Lcom/tplink/libtapoiotnetwork/transport/klap/IotKLAPTransport$b;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IotKLAPTransport$klapRequest$2 extends Lambda implements yf0.l<IoTDataWrapper<Integer>, t<? extends Pair<? extends ResponseBody, ? extends IotKLAPTransport.SessionInfo>>> {
    final /* synthetic */ TPIoTRequest<T> $request;
    final /* synthetic */ IotKLAPTransport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IotKLAPTransport$klapRequest$2(IotKLAPTransport iotKLAPTransport, TPIoTRequest<T> tPIoTRequest) {
        super(1);
        this.this$0 = iotKLAPTransport;
        this.$request = tPIoTRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Pair) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<? extends Pair<ResponseBody, IotKLAPTransport.SessionInfo>> invoke(IoTDataWrapper<Integer> seq) {
        kotlin.jvm.internal.j.h(seq, "seq");
        Throwable throwable = seq.getThrowable();
        Integer data = seq.getData();
        if (throwable != null) {
            qb0.a.g("IotKLAPTransport", throwable, "klapRequest flatMap error!!!", new Object[0]);
            return q.L(seq.getThrowable());
        }
        if (data == null) {
            return q.L(new IoTTransportException(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL, "klap handshake unknown error"));
        }
        int iIntValue = data.intValue();
        if (iIntValue == -1) {
            return q.L(new IoTTransportException(1100, "klap handshake1 failed"));
        }
        if (iIntValue != 0) {
            return q.L(new IoTTransportException(1300, "Unknown seqCode"));
        }
        int iIncrementAndGet = this.this$0.mSeq.incrementAndGet();
        byte[] lsk = this.this$0.mSessionInfo.getLsk();
        byte[] bArrCopyOf = Arrays.copyOf(lsk, lsk.length);
        kotlin.jvm.internal.j.g(bArrCopyOf, "copyOf(this, size)");
        byte[] ldk = this.this$0.mSessionInfo.getLdk();
        byte[] bArrCopyOf2 = Arrays.copyOf(ldk, ldk.length);
        kotlin.jvm.internal.j.g(bArrCopyOf2, "copyOf(this, size)");
        byte[] ivb = this.this$0.mSessionInfo.getIvb();
        byte[] bArrCopyOf3 = Arrays.copyOf(ivb, ivb.length);
        kotlin.jvm.internal.j.g(bArrCopyOf3, "copyOf(this, size)");
        final IotKLAPTransport.SessionInfo sessionInfo = new IotKLAPTransport.SessionInfo(bArrCopyOf, bArrCopyOf2, bArrCopyOf3, iIncrementAndGet, false, 16, null);
        try {
            this.this$0.q0(this.$request, iIncrementAndGet);
            MediaType mediaType = MediaType.parse(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            IotKLAPTransport iotKLAPTransport = this.this$0;
            String strG = xc0.b.g(this.$request);
            kotlin.jvm.internal.j.g(strG, "toJson(request)");
            RequestBody requestBodyCreate = RequestBody.create(mediaType, iotKLAPTransport.Q(strG, sessionInfo));
            kotlin.jvm.internal.j.g(requestBodyCreate, "create(MediaType.parse(\"…n(request), sessionInfo))");
            q<ResponseBody> qVarA = this.this$0.asyncIoTHttpApi.a(iIncrementAndGet, requestBodyCreate);
            final yf0.l<ResponseBody, Pair<? extends ResponseBody, ? extends IotKLAPTransport.SessionInfo>> lVar = new yf0.l<ResponseBody, Pair<? extends ResponseBody, ? extends IotKLAPTransport.SessionInfo>>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$klapRequest$2.1
                {
                    super(1);
                }

                @Override // yf0.l
                public final Pair<ResponseBody, IotKLAPTransport.SessionInfo> invoke(ResponseBody it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return new Pair<>(it, sessionInfo);
                }
            };
            return qVarA.i0(new df0.l() { // from class: com.tplink.libtapoiotnetwork.transport.klap.k
                @Override // df0.l
                public final Object apply(Object obj) {
                    return IotKLAPTransport$klapRequest$2.b(lVar, obj);
                }
            });
        } catch (Exception e11) {
            return q.L(new IoTTransportException(1300, "build request failed", e11));
        }
    }
}
