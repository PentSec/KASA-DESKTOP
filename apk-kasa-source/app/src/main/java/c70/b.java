package c70;

import android.text.TextUtils;
import j70.c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: SourceDownLoadTask.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final InterfaceC0047b f1718p = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f1722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0047b f1723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HttpURLConnection f1724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f1725g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private OutputStream f1726i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f1727k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f1728o;

    /* JADX INFO: compiled from: SourceDownLoadTask.java */
    private static class a implements InterfaceC0047b {
        a() {
        }

        @Override // c70.b.InterfaceC0047b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: renamed from: c70.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SourceDownLoadTask.java */
    interface InterfaceC0047b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public b(String str, String str2, String str3, c cVar) {
        this(str, str2, 10000, str3, cVar, f1718p);
    }

    private static boolean b(int i11) {
        return i11 / 100 == 2;
    }

    private static boolean c(int i11) {
        return i11 / 100 == 3;
    }

    public void a() {
        InputStream inputStream = this.f1725g;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        OutputStream outputStream = this.f1726i;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused2) {
            }
        }
        HttpURLConnection httpURLConnection = this.f1724f;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f1724f = null;
    }

    public void d(URL url, int i11) {
        try {
            HttpURLConnection httpURLConnectionA = this.f1723e.a(url);
            this.f1724f = httpURLConnectionA;
            httpURLConnectionA.setConnectTimeout(this.f1721c);
            this.f1724f.setReadTimeout(this.f1721c);
            this.f1724f.setUseCaches(false);
            this.f1724f.setDoInput(true);
            this.f1724f.setInstanceFollowRedirects(false);
            this.f1724f.connect();
            this.f1725g = this.f1724f.getInputStream();
            if (this.f1727k) {
                return;
            }
            int responseCode = this.f1724f.getResponseCode();
            if (!b(responseCode)) {
                if (!c(responseCode)) {
                    this.f1722d.b("statusCode:" + responseCode);
                    return;
                }
                String headerField = this.f1724f.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    this.f1722d.b("statusCode:" + responseCode);
                    return;
                }
                a();
                URL url2 = new URL(url, headerField);
                if (i11 < 5) {
                    d(url2, i11 + 1);
                    return;
                }
                return;
            }
            this.f1725g = this.f1724f.getInputStream();
            File file = new File(this.f1728o);
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            this.f1726i = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int i12 = this.f1725g.read(bArr);
                if (i12 == -1) {
                    this.f1726i.flush();
                    this.f1726i.close();
                    this.f1725g.close();
                    this.f1722d.c(this.f1720b, this.f1728o);
                    return;
                }
                this.f1726i.write(bArr, 0, i12);
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            this.f1722d.b(e11.getMessage());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.isEmpty(this.f1720b) || TextUtils.isEmpty(this.f1719a)) {
            this.f1722d.b("materialId or url empty!!!");
            return;
        }
        this.f1722d.a("materialId:" + this.f1720b + " url:" + this.f1719a);
        try {
            d(new URL(this.f1719a), 0);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private b(String str, String str2, int i11, String str3, c cVar, InterfaceC0047b interfaceC0047b) {
        this.f1720b = str2;
        this.f1719a = str;
        this.f1721c = i11;
        this.f1723e = interfaceC0047b;
        this.f1728o = str3 + File.separator + str2;
        this.f1722d = cVar;
    }
}
