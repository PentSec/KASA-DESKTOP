package com.tplinkra.network.transport.http;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HttpMultipartClient extends HttpClient {
    private static SDKLogger Y = SDKLogger.v(HttpMultipartClient.class);
    protected String H;
    protected String I;
    protected HttpURLConnection L;
    protected OutputStream M;
    protected Writer P;
    protected TextEntity Q;
    private List<InputStreamEntity> W;
    private List<InputStreamEntity> X;

    public HttpMultipartClient(String str, String str2) {
        super(str, str2);
        this.W = new ArrayList();
        this.X = new ArrayList();
    }

    private void p(InputStreamEntity inputStreamEntity, String str) throws Exception {
        this.P.append((CharSequence) ("--" + this.H)).append((CharSequence) SSLClient.NEW_LINE);
        t(inputStreamEntity.getHeaders());
        this.P.append((CharSequence) "Content-Disposition:").append((CharSequence) str).append((CharSequence) "; filename=\"").append((CharSequence) inputStreamEntity.getFilename()).append((CharSequence) SSLClient.DOUBLE_QUOTATION).append((CharSequence) SSLClient.NEW_LINE);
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

    private String r(String str, String str2) {
        return str + SSLClient.COLON + str2;
    }

    @Override // com.tplinkra.network.transport.http.HttpClient
    public HttpResponse k() {
        try {
            try {
                s();
                q();
                o();
                n();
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

    protected void l() throws IOException {
        this.P.append((CharSequence) SSLClient.NEW_LINE);
        this.P.append((CharSequence) "--").append((CharSequence) this.H).append((CharSequence) "--").append((CharSequence) SSLClient.NEW_LINE);
        this.P.flush();
        this.P.close();
    }

    protected HttpResponse m() throws Throwable {
        Throwable th2;
        InputStream inputStream;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            inputStream = this.L.getResponseCode() == 200 ? this.L.getInputStream() : this.L.getErrorStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Throwable th4) {
            th2 = th4;
            inputStream = null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
            bufferedReader.close();
            String string = sb2.toString();
            bufferedReader.close();
            if (inputStream != null) {
                inputStream.close();
            }
            Y.x("[%s] Response Code: %d, Response: %s", this.f73388o, Integer.valueOf(this.L.getResponseCode()), string);
            return new HttpResponse(this.L.getResponseCode(), this.L.getResponseMessage(), string);
        } catch (Throwable th5) {
            th2 = th5;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th2;
        }
    }

    protected void n() throws Exception {
        Iterator<InputStreamEntity> it = this.X.iterator();
        while (it.hasNext()) {
            p(it.next(), "attachment");
        }
    }

    protected void o() throws Exception {
        Iterator<InputStreamEntity> it = this.W.iterator();
        while (it.hasNext()) {
            p(it.next(), "inline");
        }
    }

    protected void q() throws IOException {
        if (this.Q != null) {
            this.P.append((CharSequence) "--").append((CharSequence) this.H).append((CharSequence) SSLClient.NEW_LINE);
            t(this.Q.getHeaders());
            this.P.append((CharSequence) SSLClient.NEW_LINE);
            this.P.append((CharSequence) this.Q.getText()).append((CharSequence) SSLClient.NEW_LINE);
            this.P.append((CharSequence) SSLClient.NEW_LINE).flush();
        }
    }

    protected void s() throws IOException {
        if (this.H == null) {
            this.H = "multipart-boundary-" + System.currentTimeMillis();
        }
        if (Utils.h0(this.f73385g)) {
            setContentType("multipart/x-mixed-form; boundary=" + this.H);
        } else {
            setContentType(this.f73385g + "; boundary=" + this.H);
        }
        b("Host", this.I);
        b("Content-Type", this.f73385g);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f73379a).openConnection();
        this.L = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.L.setDoOutput(true);
        this.L.setDoInput(true);
        this.L.setRequestMethod(SSLClient.HTTP_POST);
        this.L.setConnectTimeout(this.f73381c);
        this.L.setReadTimeout(this.f73382d);
        setRequestMethod(SSLClient.HTTP_POST);
        Map<String, String> map = this.f73386i;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.f73386i.entrySet()) {
                this.L.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        this.M = this.L.getOutputStream();
        this.P = new PrintWriter((Writer) new OutputStreamWriter(this.M, "UTF-8"), true);
    }

    public void setBoundary(String str) {
        this.H = str;
    }

    public void setHost(String str) {
        this.I = str;
    }

    protected void t(Map<String, String> map) throws IOException {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.P.append((CharSequence) r(entry.getKey(), entry.getValue())).append((CharSequence) SSLClient.NEW_LINE);
        }
    }
}
