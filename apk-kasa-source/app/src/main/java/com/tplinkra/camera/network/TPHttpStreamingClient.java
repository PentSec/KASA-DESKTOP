package com.tplinkra.camera.network;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.common.DeviceCipherHelper;
import com.tplinkra.iot.exceptions.IOTIOException;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.network.transport.URLConnectionProvider;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TPHttpStreamingClient implements TPStreamingClient {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static SDKLogger f72261h = SDKLogger.v(TPHttpStreamingClient.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final int f72262i = Configuration.getConfig().getNetwork().getHttpConfig().getConnectionTimeout().intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final int f72263j = Configuration.getConfig().getNetwork().getHttpConfig().getReadTimeout().intValue();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected TPStreamingContext f72264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected IOTContext f72265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected HttpURLConnection f72266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected DataInputStream f72267d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected BufferedOutputStream f72268e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f72269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f72270g;

    public TPHttpStreamingClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        this.f72264a = tPStreamingContext;
        this.f72265b = iOTContext;
    }

    private boolean h(MediaData mediaData) {
        return (mediaData == null || mediaData.getTimeLeft() == null || mediaData.getTimeLeft().intValue() != 0) ? false : true;
    }

    @Override // com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse a(byte[] bArr) {
        if (this.f72268e == null) {
            return new MediaStreamResponse(IOTResponseStatus.ERROR, new IOTIOException("stream is unavailable", null), f());
        }
        if (bArr == null) {
            return new MediaStreamResponse(IOTResponseStatus.FAILED, new InvalidRequestException("rawData is empty."), f());
        }
        try {
            this.f72268e.write(("--audio-boundary--\r\nContent-Length: " + bArr.length + "\r\nContent-Type: audio/" + this.f72264a.getAudio().toLowerCase() + SSLClient.THE_END).getBytes());
            if (bArr.length > 0) {
                this.f72268e.write(bArr);
            }
            this.f72268e.flush();
            return new MediaStreamResponse(IOTResponseStatus.SUCCESS, null, f());
        } catch (IOException | IllegalStateException e11) {
            f72261h.n(e11.getMessage(), e11);
            return new MediaStreamResponse(IOTResponseStatus.ERROR, new IOTIOException("stream postData error.", e11), f());
        }
    }

    @Override // com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse b() {
        MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(f());
        BufferedOutputStream bufferedOutputStream = this.f72268e;
        if (bufferedOutputStream == null) {
            f72261h.m("postHeartbeat: outputStream not available.");
            mediaStreamResponse.setResponseStatus(IOTResponseStatus.ERROR);
            return mediaStreamResponse;
        }
        try {
            bufferedOutputStream.write("--audio-boundary--\r\nContent-Length: 0\r\nContent-Type: audio/heartbeat\r\n\r\n".getBytes());
            this.f72268e.flush();
            mediaStreamResponse.setResponseStatus(IOTResponseStatus.SUCCESS);
            return mediaStreamResponse;
        } catch (IOException e11) {
            f72261h.n(e11.getMessage(), e11);
            mediaStreamResponse.setResponseStatus(IOTResponseStatus.ERROR);
            return mediaStreamResponse;
        }
    }

    @Override // com.tplinkra.camera.network.TPStreamingClient
    public void close() {
        DataInputStream dataInputStream = this.f72267d;
        if (dataInputStream != null) {
            try {
                dataInputStream.close();
            } catch (Exception e11) {
                f72261h.n(e11.getMessage(), e11);
            }
        }
        BufferedOutputStream bufferedOutputStream = this.f72268e;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Exception e12) {
                f72261h.n(e12.getMessage(), e12);
            }
        }
        HttpURLConnection httpURLConnection = this.f72266c;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    @Override // com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() {
        try {
            if (TextUtils.a(getUrl())) {
                throw new InvalidRequestException("url is empty.");
            }
            URL url = new URL(getUrl());
            a.j("connection url: " + getUrl());
            URLConnectionProvider uRLConnectionProviderG = g();
            if (uRLConnectionProviderG != null) {
                uRLConnectionProviderG.setURL(url);
                this.f72266c = (HttpURLConnection) uRLConnectionProviderG.getUrlConnection();
            } else {
                this.f72266c = (HttpURLConnection) url.openConnection();
            }
            Map<String, String> headers = getHeaders();
            if (headers != null && headers.size() > 0) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    this.f72266c.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            this.f72266c.setRequestProperty("Connection", "keep-alive");
            MediaStreamResponse mediaStreamResponse = new MediaStreamResponse(f());
            if (this.f72264a.getStreamType() != StreamType.SPEAKER) {
                this.f72266c.setRequestMethod(SSLClient.HTTP_GET);
                this.f72266c.setConnectTimeout(f72262i);
                this.f72266c.setReadTimeout(f72263j);
                if (this.f72266c.getResponseCode() == 200) {
                    this.f72267d = new DataInputStream(this.f72266c.getInputStream());
                    mediaStreamResponse.setResponseStatus(IOTResponseStatus.SUCCESS);
                } else {
                    mediaStreamResponse.setResponseStatus(IOTResponseStatus.FAILED);
                }
                mediaStreamResponse.setResponseCode(Integer.valueOf(this.f72266c.getResponseCode()));
                mediaStreamResponse.setResponseMessage(this.f72266c.getResponseMessage());
                a.j("responseCode: " + this.f72266c.getResponseCode());
                a.j("responseMessage: " + this.f72266c.getResponseMessage());
                return mediaStreamResponse;
            }
            this.f72266c.setRequestMethod(SSLClient.HTTP_POST);
            this.f72266c.setDoOutput(true);
            this.f72266c.setDoInput(true);
            this.f72266c.setUseCaches(false);
            if (StreamNetworkType.RELAY != f()) {
                if (this.f72264a.d()) {
                    this.f72266c.setChunkedStreamingMode(0);
                } else {
                    this.f72266c.setFixedLengthStreamingMode(3000000);
                }
                this.f72268e = new BufferedOutputStream(this.f72266c.getOutputStream());
            } else {
                this.f72266c.setChunkedStreamingMode(0);
                this.f72268e = new BufferedOutputStream(this.f72266c.getOutputStream());
                this.f72268e.write(("--audio-boundary--\r\nContent-Length: 98\r\nContent-Type: text/http-header\r\n\r\n").getBytes());
                this.f72268e.write("HTTP/1.0 200 OK\r\nServer:Streamd\r\nContent-Type: multipart/x-mixed-replace;boundary=audio-boundary--".getBytes());
            }
            this.f72268e.flush();
            if (this.f72268e != null) {
                mediaStreamResponse.setResponseStatus(IOTResponseStatus.SUCCESS);
                return mediaStreamResponse;
            }
            mediaStreamResponse.setResponseStatus(IOTResponseStatus.FAILED);
            return mediaStreamResponse;
        } catch (Exception e11) {
            f72261h.n(e11.getMessage(), e11);
            return new MediaStreamResponse(IOTResponseStatus.ERROR, e11, f());
        }
    }

    protected void d(Map<String, String> map, DeviceContext deviceContext) {
        if (deviceContext == null) {
            return;
        }
        map.put("Authorization", "Basic " + new DeviceCipherHelper().getBasicAuthorizationHeaderCredentials(deviceContext.getUsername(), deviceContext.getPassword(), deviceContext.getDeviceCipher(), true));
    }

    protected String e(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return "";
        }
        return "Basic " + new DeviceCipherHelper().getBasicAuthorizationHeaderCredentials(deviceContext.getUsername(), deviceContext.getPassword(), deviceContext.getDeviceCipher(), true);
    }

    protected abstract StreamNetworkType f();

    protected URLConnectionProvider g() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String httpUrlConnectionProvider = Configuration.getConfig().getNetwork().getHttpConfig().getHttpUrlConnectionProvider();
        a.j("urlConnectionProviderPath: " + httpUrlConnectionProvider);
        if (Utils.h0(httpUrlConnectionProvider)) {
            return null;
        }
        return (URLConnectionProvider) Class.forName(httpUrlConnectionProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a2 A[Catch: IOException | IllegalStateException -> 0x0390, IOException -> 0x0392, TryCatch #12 {IOException | IllegalStateException -> 0x0390, blocks: (B:6:0x0035, B:8:0x003b, B:11:0x0043, B:13:0x0076, B:16:0x0080, B:19:0x0090, B:26:0x00af, B:28:0x00bd, B:33:0x00d8, B:36:0x00ed, B:42:0x0109, B:44:0x011a, B:47:0x0133, B:48:0x013d, B:50:0x014f, B:54:0x015b, B:56:0x0161, B:57:0x0167, B:62:0x017c, B:64:0x0182, B:65:0x0188, B:70:0x019d, B:72:0x01a3, B:73:0x01a9, B:78:0x01be, B:80:0x01c4, B:82:0x01cc, B:87:0x01d7, B:97:0x01ee, B:99:0x01f4, B:101:0x01fc, B:108:0x0214, B:110:0x021a, B:112:0x022b, B:114:0x0231, B:116:0x0242, B:118:0x024e, B:120:0x0257, B:122:0x0262, B:123:0x0268, B:129:0x0286, B:131:0x028e, B:136:0x02a2, B:138:0x02b5, B:140:0x02c4, B:142:0x02d0, B:144:0x030d, B:146:0x031f, B:148:0x0327, B:126:0x0276, B:104:0x0206, B:93:0x01e0, B:76:0x01b4, B:68:0x0193, B:60:0x0172, B:40:0x00f5, B:32:0x00c9, B:23:0x0098, B:153:0x0342, B:155:0x0359, B:157:0x0360, B:161:0x0379, B:160:0x0373, B:156:0x035c, B:163:0x037d), top: B:190:0x0035, inners: #0, #1, #2, #3, #5, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b5 A[Catch: IOException | IllegalStateException -> 0x0390, IOException -> 0x0392, TryCatch #12 {IOException | IllegalStateException -> 0x0390, blocks: (B:6:0x0035, B:8:0x003b, B:11:0x0043, B:13:0x0076, B:16:0x0080, B:19:0x0090, B:26:0x00af, B:28:0x00bd, B:33:0x00d8, B:36:0x00ed, B:42:0x0109, B:44:0x011a, B:47:0x0133, B:48:0x013d, B:50:0x014f, B:54:0x015b, B:56:0x0161, B:57:0x0167, B:62:0x017c, B:64:0x0182, B:65:0x0188, B:70:0x019d, B:72:0x01a3, B:73:0x01a9, B:78:0x01be, B:80:0x01c4, B:82:0x01cc, B:87:0x01d7, B:97:0x01ee, B:99:0x01f4, B:101:0x01fc, B:108:0x0214, B:110:0x021a, B:112:0x022b, B:114:0x0231, B:116:0x0242, B:118:0x024e, B:120:0x0257, B:122:0x0262, B:123:0x0268, B:129:0x0286, B:131:0x028e, B:136:0x02a2, B:138:0x02b5, B:140:0x02c4, B:142:0x02d0, B:144:0x030d, B:146:0x031f, B:148:0x0327, B:126:0x0276, B:104:0x0206, B:93:0x01e0, B:76:0x01b4, B:68:0x0193, B:60:0x0172, B:40:0x00f5, B:32:0x00c9, B:23:0x0098, B:153:0x0342, B:155:0x0359, B:157:0x0360, B:161:0x0379, B:160:0x0373, B:156:0x035c, B:163:0x037d), top: B:190:0x0035, inners: #0, #1, #2, #3, #5, #6, #7, #8 }] */
    @Override // com.tplinkra.camera.network.TPStreamingClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplinkra.camera.network.MediaStreamResponse getData() {
        /*
            Method dump skipped, instruction units count: 943
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.camera.network.TPHttpStreamingClient.getData():com.tplinkra.camera.network.MediaStreamResponse");
    }

    protected abstract Map<String, String> getHeaders();

    @Override // com.tplinkra.camera.network.TPStreamingClient
    public TPStreamingContext getStreamingContext() {
        return this.f72264a;
    }

    protected abstract String getUrl();

    public void setTpStreamingContext(TPStreamingContext tPStreamingContext) {
        this.f72264a = tPStreamingContext;
    }
}
