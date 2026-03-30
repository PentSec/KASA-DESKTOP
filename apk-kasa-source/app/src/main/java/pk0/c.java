package pk0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ServiceConnectionSE.java */
/* JADX INFO: loaded from: classes8.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpURLConnection f86670a;

    public c(Proxy proxy, String str, int i11) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? new URL(str).openConnection() : new URL(str).openConnection(proxy));
        this.f86670a = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.f86670a.setDoOutput(true);
        this.f86670a.setDoInput(true);
        this.f86670a.setConnectTimeout(i11);
        this.f86670a.setReadTimeout(i11);
    }

    @Override // pk0.b
    public InputStream a() {
        return this.f86670a.getErrorStream();
    }

    @Override // pk0.b
    public List b() throws IOException {
        LinkedList linkedList = new LinkedList();
        Map<String, List<String>> headerFields = this.f86670a.getHeaderFields();
        if (headerFields != null) {
            for (String str : headerFields.keySet()) {
                List<String> list = headerFields.get(str);
                for (int i11 = 0; i11 < list.size(); i11++) {
                    linkedList.add(new ok0.a(str, list.get(i11)));
                }
            }
        }
        return linkedList;
    }

    @Override // pk0.b
    public int c() throws IOException {
        return this.f86670a.getResponseCode();
    }

    @Override // pk0.b
    public void d(String str, String str2) {
        this.f86670a.setRequestProperty(str, str2);
    }

    @Override // pk0.b
    public void disconnect() {
        this.f86670a.disconnect();
    }

    @Override // pk0.b
    public void e(String str) throws IOException {
        this.f86670a.setRequestMethod(str);
    }

    @Override // pk0.b
    public void f(int i11) {
        this.f86670a.setFixedLengthStreamingMode(i11);
    }

    @Override // pk0.b
    public InputStream g() throws IOException {
        return this.f86670a.getInputStream();
    }

    @Override // pk0.b
    public OutputStream h() throws IOException {
        return this.f86670a.getOutputStream();
    }
}
