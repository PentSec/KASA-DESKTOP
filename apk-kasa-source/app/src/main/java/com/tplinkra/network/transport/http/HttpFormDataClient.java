package com.tplinkra.network.transport.http;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HttpFormDataClient extends HttpMultipartClient {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected static SDKLogger f73412b1 = SDKLogger.v(HttpClient.class);
    private Map<String, String> Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private List<InputStreamEntity> f73413p0;

    public HttpFormDataClient(String str, String str2) {
        super(str, str2);
        this.Z = new HashMap();
        this.f73413p0 = new ArrayList();
    }

    private void w() throws IOException {
        Iterator<InputStreamEntity> it = this.f73413p0.iterator();
        while (it.hasNext()) {
            x(it.next());
        }
    }

    private void x(InputStreamEntity inputStreamEntity) throws IOException {
        this.P.append((CharSequence) "--").append((CharSequence) this.H).append((CharSequence) SSLClient.NEW_LINE);
        this.P.append((CharSequence) "Content-Disposition: ").append((CharSequence) "form-data").append((CharSequence) "; name=\"").append((CharSequence) inputStreamEntity.getName()).append((CharSequence) SSLClient.DOUBLE_QUOTATION).append((CharSequence) "; filename=\"").append((CharSequence) inputStreamEntity.getFilename()).append((CharSequence) SSLClient.DOUBLE_QUOTATION).append((CharSequence) SSLClient.NEW_LINE);
        t(inputStreamEntity.getHeaders());
        this.P.append((CharSequence) SSLClient.NEW_LINE);
        this.P.flush();
        InputStream inputStream = inputStreamEntity.getInputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                this.M.flush();
                this.P.append((CharSequence) SSLClient.NEW_LINE).flush();
                return;
            }
            this.M.write(bArr, 0, i11);
        }
    }

    private void y() throws IOException {
        for (Map.Entry<String, String> entry : this.Z.entrySet()) {
            this.P.append((CharSequence) "--").append((CharSequence) this.H).append((CharSequence) SSLClient.NEW_LINE).append((CharSequence) "Content-Disposition: ").append((CharSequence) "form-data").append((CharSequence) "; name=\"").append((CharSequence) entry.getKey()).append((CharSequence) SSLClient.DOUBLE_QUOTATION).append((CharSequence) SSLClient.NEW_LINE);
            this.P.append((CharSequence) SSLClient.NEW_LINE);
            this.P.append((CharSequence) entry.getValue()).append((CharSequence) SSLClient.NEW_LINE);
            this.P.flush();
        }
    }

    @Override // com.tplinkra.network.transport.http.HttpMultipartClient, com.tplinkra.network.transport.http.HttpClient
    public HttpResponse k() {
        try {
            try {
                s();
                y();
                w();
                l();
                HttpResponse httpResponseM = m();
                HttpURLConnection httpURLConnection = this.L;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return httpResponseM;
            } catch (Exception e11) {
                h(e11);
                HttpResponse httpResponse = new HttpResponse();
                httpResponse.setException(e11);
                HttpURLConnection httpURLConnection2 = this.L;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return httpResponse;
            }
        } catch (Throwable th2) {
            HttpURLConnection httpURLConnection3 = this.L;
            if (httpURLConnection3 != null) {
                httpURLConnection3.disconnect();
            }
            throw th2;
        }
    }

    @Override // com.tplinkra.network.transport.http.HttpMultipartClient
    protected void s() throws IOException {
        super.s();
        setContentType("multipart/form-data; boundary=" + this.H);
        b("Content-Type", this.f73385g);
    }

    public void u(String str, String str2, String str3, InputStream inputStream) {
        InputStreamEntity inputStreamEntity = new InputStreamEntity(inputStream);
        inputStreamEntity.setName(str);
        inputStreamEntity.setFilename(str2);
        inputStreamEntity.setContentType(str3);
        this.f73413p0.add(inputStreamEntity);
    }

    public void v(String str, String str2) {
        this.Z.put(str, str2);
    }
}
