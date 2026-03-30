package com.tplinkra.camera.network.downloadimage;

import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPHttpStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.camera.network.TPStreamingUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import com.tplinkra.iot.devices.camera.impl.SendHeartbeatRequest;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.exceptions.IOTIOException;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractImageStreamClient extends TPHttpStreamingClient {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final SDKLogger f72288m = SDKLogger.v(AbstractImageStreamClient.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f72289k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f72290l;

    public AbstractImageStreamClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
        this.f72289k = false;
        this.f72290l = "";
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse b() {
        if (TextUtils.a(this.f72290l)) {
            MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(f());
            mediaStreamResponse.setResponseStatus(IOTResponseStatus.FAILED);
            mediaStreamResponse.setResponseMessage("Failed to send heartbeat, because there is not valid user id");
            return mediaStreamResponse;
        }
        SendHeartbeatRequest sendHeartbeatRequest = new SendHeartbeatRequest();
        sendHeartbeatRequest.setUserId(this.f72290l);
        sendHeartbeatRequest.setAppId(this.f72264a.getPlayerId());
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(sendHeartbeatRequest).iotContext(this.f72265b).build();
        IOTResponse iOTResponseInvoke = DeviceFactory.resolve(iOTRequestBuild, this.f72265b.getDeviceContext()).invoke(iOTRequestBuild);
        MediaStreamResponse mediaStreamResponse2 = new MediaStreamResponse(f());
        mediaStreamResponse2.setResponseStatus(iOTResponseInvoke.getStatus());
        mediaStreamResponse2.setResponseMessage(iOTResponseInvoke.getMsg());
        mediaStreamResponse2.setException(iOTResponseInvoke.getException());
        return mediaStreamResponse2;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public void close() {
        this.f72289k = false;
        super.close();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() {
        MediaStreamResponse mediaStreamResponseConnect = super.connect();
        HttpURLConnection httpURLConnection = this.f72266c;
        String headerField = (httpURLConnection == null || TextUtils.a(httpURLConnection.getHeaderField("User-Id"))) ? null : this.f72266c.getHeaderField("User-Id");
        if (headerField != null) {
            this.f72290l = headerField;
            MediaData mediaData = new MediaData();
            mediaData.setUsersId(headerField);
            mediaStreamResponseConnect.setData(mediaData);
        }
        if (mediaStreamResponseConnect.getResponseStatus() == IOTResponseStatus.SUCCESS) {
            this.f72289k = true;
        }
        return mediaStreamResponseConnect;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse getData() {
        int i11;
        MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(f());
        MediaData mediaData = new MediaData();
        mediaStreamResponse.setData(mediaData);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            if (!this.f72289k) {
                return new MediaStreamResponse(IOTResponseStatus.FAILED, null, f());
            }
            DataInputStream dataInputStream = this.f72267d;
            if (dataInputStream == null) {
                f72288m.k("stream is unavailable");
                return new MediaStreamResponse(IOTResponseStatus.ERROR, new IOTIOException("stream is unavailable", null), f());
            }
            try {
                Map<String, String> mapE = TPStreamingUtils.e(dataInputStream);
                if (mapE != null && mapE.size() > 0) {
                    mediaData.setStreamType(StreamType.DOWNLOAD_SNAPSHOT);
                    mediaData.setMediaDataFormat(MediaDataFormat.IMAGE_JPEG);
                    String str = mapE.get("Content-Length");
                    boolean zEqualsIgnoreCase = false;
                    if (TextUtils.a(str)) {
                        i11 = 0;
                    } else {
                        try {
                            i11 = Integer.parseInt(str);
                        } catch (NumberFormatException e11) {
                            f72288m.n(e11.getMessage(), e11);
                            return new MediaStreamResponse(IOTResponseStatus.FAILED, e11, f());
                        }
                    }
                    if (i11 <= 0) {
                        return new MediaStreamResponse(IOTResponseStatus.FAILED, new GeneralException("content length is 0"), f());
                    }
                    String headerField = TextUtils.a(this.f72266c.getHeaderField("User-Id")) ? null : this.f72266c.getHeaderField("User-Id");
                    if (mapE.containsKey("X-PacketType")) {
                        f72288m.info(mapE.get("X-PacketType"));
                        String str2 = mapE.get("X-PacketType");
                        if (!"file-fragment-alive".equalsIgnoreCase(str2)) {
                            zEqualsIgnoreCase = "file-fragment-end".equalsIgnoreCase(str2);
                        }
                    }
                    mediaData.setUsersId(headerField);
                    byte[] bArr = new byte[i11];
                    if (TPStreamingUtils.a(this.f72267d, bArr, i11) > 0) {
                        byteArrayOutputStream.write(bArr);
                        if (zEqualsIgnoreCase) {
                            mediaStreamResponse.setResponseStatus(IOTResponseStatus.SUCCESS);
                            mediaData.setRawData(byteArrayOutputStream.toByteArray());
                            byteArrayOutputStream.close();
                            return mediaStreamResponse;
                        }
                    } else {
                        continue;
                    }
                }
            } catch (IOException e12) {
                f72288m.n(e12.getMessage(), e12);
                return new MediaStreamResponse(IOTResponseStatus.ERROR, new IOTIOException("stream getData error.", e12), f());
            }
        }
    }
}
