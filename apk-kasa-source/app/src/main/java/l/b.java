package l;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.util.Pair;
import com.airbnb.lottie.e;
import com.airbnb.lottie.f;
import com.airbnb.lottie.m;
import com.airbnb.lottie.network.FileExtension;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f81656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final a f81658c;

    private b(Context context, String str, @Nullable String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f81656a = applicationContext;
        this.f81657b = str;
        if (str2 == null) {
            this.f81658c = null;
        } else {
            this.f81658c = new a(applicationContext);
        }
    }

    @Nullable
    @WorkerThread
    private e a() {
        Pair<FileExtension, InputStream> pairA;
        a aVar = this.f81658c;
        if (aVar == null || (pairA = aVar.a(this.f81657b)) == null) {
            return null;
        }
        FileExtension fileExtension = pairA.first;
        InputStream inputStream = pairA.second;
        m<e> mVarS = fileExtension == FileExtension.ZIP ? f.s(new ZipInputStream(inputStream), this.f81657b) : f.i(inputStream, this.f81657b);
        if (mVarS.b() != null) {
            return mVarS.b();
        }
        return null;
    }

    @WorkerThread
    private m<e> b() {
        try {
            return c();
        } catch (IOException e11) {
            return new m<>((Throwable) e11);
        }
    }

    @WorkerThread
    private m<e> c() throws IOException {
        n.f.a("Fetching " + this.f81657b);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f81657b).openConnection();
        httpURLConnection.setRequestMethod(SSLClient.HTTP_GET);
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                m<e> mVarG = g(httpURLConnection);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Completed fetch from network. Success: ");
                sb2.append(mVarG.b() != null);
                n.f.a(sb2.toString());
                return mVarG;
            }
            return new m<>((Throwable) new IllegalArgumentException("Unable to fetch " + this.f81657b + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + f(httpURLConnection)));
        } catch (Exception e11) {
            return new m<>((Throwable) e11);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static m<e> e(Context context, String str, @Nullable String str2) {
        return new b(context, str, str2).d();
    }

    private String f(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } finally {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception e11) {
                throw e11;
            }
        }
        return sb2.toString();
    }

    @Nullable
    private m<e> g(HttpURLConnection httpURLConnection) throws IOException {
        FileExtension fileExtension;
        m<e> mVarI;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = HttpHeaders.Values.APPLICATION_JSON;
        }
        if (contentType.contains("application/zip")) {
            n.f.a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            a aVar = this.f81658c;
            mVarI = aVar == null ? f.s(new ZipInputStream(httpURLConnection.getInputStream()), null) : f.s(new ZipInputStream(new FileInputStream(aVar.f(this.f81657b, httpURLConnection.getInputStream(), fileExtension))), this.f81657b);
        } else {
            n.f.a("Received json response.");
            fileExtension = FileExtension.JSON;
            a aVar2 = this.f81658c;
            mVarI = aVar2 == null ? f.i(httpURLConnection.getInputStream(), null) : f.i(new FileInputStream(new File(aVar2.f(this.f81657b, httpURLConnection.getInputStream(), fileExtension).getAbsolutePath())), this.f81657b);
        }
        if (this.f81658c != null && mVarI.b() != null) {
            this.f81658c.e(this.f81657b, fileExtension);
        }
        return mVarI;
    }

    @WorkerThread
    public m<e> d() {
        e eVarA = a();
        if (eVarA != null) {
            return new m<>(eVarA);
        }
        n.f.a("Animation for " + this.f81657b + " not found in cache. Fetching from network.");
        return b();
    }
}
