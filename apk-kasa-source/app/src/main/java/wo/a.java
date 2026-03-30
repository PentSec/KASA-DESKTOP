package wo;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.CipherInputStream;
import r0.e;

/* JADX INFO: compiled from: AesImageFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataSource f92232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f92233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f92234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f92235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HttpURLConnection f92236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f92237g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f92238i;

    public a(c cVar) {
        this(cVar, 5000);
    }

    private HttpURLConnection b(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnection.setConnectTimeout(this.f92235e);
            httpURLConnection.setReadTimeout(this.f92235e);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            return httpURLConnection;
        } catch (IOException e11) {
            throw new HttpException("URL.openConnection threw", 0, e11);
        }
    }

    private int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e11) {
            if (!Log.isLoggable(this.f92231a, 3)) {
                return -1;
            }
            Log.d(this.f92231a, "Failed to get a response code", e11);
            return -1;
        }
    }

    private InputStream f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f92237g = r0.b.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable(this.f92231a, 3)) {
                    Log.d(this.f92231a, "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f92237g = httpURLConnection.getInputStream();
            }
            return this.f92237g;
        } catch (IOException e11) {
            throw new HttpException("Failed to obtain InputStream", c(httpURLConnection), e11);
        }
    }

    private static boolean g(int i11) {
        return i11 / 100 == 2;
    }

    private static boolean h(int i11) {
        return i11 / 100 == 3;
    }

    private InputStream i(URL url, int i11, URL url2, Map<String, String> map) throws HttpException {
        if (i11 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionB = b(url, map);
        this.f92236f = httpURLConnectionB;
        try {
            httpURLConnectionB.connect();
            this.f92237g = this.f92236f.getInputStream();
            if (this.f92238i) {
                return null;
            }
            int iC = c(this.f92236f);
            if (g(iC)) {
                return f(this.f92236f);
            }
            if (!h(iC)) {
                if (iC == -1) {
                    throw new HttpException(iC);
                }
                try {
                    throw new HttpException(this.f92236f.getResponseMessage(), iC);
                } catch (IOException e11) {
                    throw new HttpException("Failed to get a response message", iC, e11);
                }
            }
            String headerField = this.f92236f.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iC);
            }
            try {
                URL url3 = new URL(url, headerField);
                a();
                return i(url3, i11 + 1, url, map);
            } catch (MalformedURLException e12) {
                throw new HttpException("Bad redirect url: " + headerField, iC, e12);
            }
        } catch (IOException e13) {
            throw new HttpException("Failed to connect or obtain data", c(this.f92236f), e13);
        }
    }

    private void j(@NonNull d.a<? super InputStream> aVar) {
        String str;
        StringBuilder sb2;
        long jB = e.b();
        try {
            try {
                InputStream inputStreamI = i(this.f92234d.h(), 0, null, new HashMap());
                c cVar = this.f92234d;
                if (cVar.f92243k != null && cVar.f92244l != null && cVar.f92245m > 0) {
                    c cVar2 = this.f92234d;
                    inputStreamI = new CipherInputStream(inputStreamI, h00.a.e(cVar2.f92243k, cVar2.f92244l, cVar2.f92245m));
                }
                aVar.b(inputStreamI);
            } catch (IOException e11) {
                if (Log.isLoggable(this.f92231a, 3)) {
                    Log.d(this.f92231a, "Failed to load data for url: ", e11);
                }
                aVar.c(e11);
                if (!Log.isLoggable(this.f92231a, 2)) {
                    return;
                }
                str = this.f92231a;
                sb2 = new StringBuilder();
            }
            if (Log.isLoggable(this.f92231a, 2)) {
                str = this.f92231a;
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(e.a(jB));
                Log.v(str, sb2.toString());
            }
        } catch (Throwable th2) {
            if (Log.isLoggable(this.f92231a, 2)) {
                Log.v(this.f92231a, "Finished http url fetcher fetch in " + e.a(jB));
            }
            throw th2;
        }
    }

    private void k(@NonNull d.a<? super InputStream> aVar) {
        try {
            InputStream fileInputStream = new FileInputStream(this.f92233c.getPath());
            c cVar = this.f92234d;
            if (cVar.f92243k != null && cVar.f92244l != null && cVar.f92245m > 0) {
                c cVar2 = this.f92234d;
                fileInputStream = new CipherInputStream(fileInputStream, h00.a.e(cVar2.f92243k, cVar2.f92244l, cVar2.f92245m));
            }
            aVar.b(fileInputStream);
        } catch (IOException e11) {
            if (Log.isLoggable(this.f92231a, 3)) {
                Log.d(this.f92231a, "Failed to load data for local file: ", e11);
            }
            aVar.c(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void a() {
        InputStream inputStream = this.f92237g;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f92236f;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f92236f = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f92238i = true;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource d() {
        return this.f92232b;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        if (DataSource.REMOTE == this.f92232b) {
            j(aVar);
        } else {
            k(aVar);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    public a(c cVar, int i11) {
        this.f92231a = getClass().getSimpleName();
        this.f92234d = cVar;
        Uri uri = Uri.parse(cVar.f92242j);
        this.f92233c = uri;
        this.f92235e = i11;
        this.f92232b = ("http".equals(uri.getScheme()) || "https".equals(uri.getScheme())) ? DataSource.REMOTE : DataSource.LOCAL;
    }
}
