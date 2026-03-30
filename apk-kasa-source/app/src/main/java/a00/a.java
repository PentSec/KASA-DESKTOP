package a00;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpvideodownloadhelper.TsToMp4Converter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import javax.crypto.CipherInputStream;
import pf0.j;
import yf0.l;
import yf0.p;
import z70.o;

/* JADX INFO: compiled from: M3U8DownloadTask.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f40s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f41t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static long f42u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c00.b f44b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f46d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f48f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f49g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f50h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f52j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f53k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f54l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f56n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Timer f57o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ExecutorService f58p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TsToMp4Converter f59q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Handler f60r;

    /* JADX INFO: renamed from: a00.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: M3U8DownloadTask.java */
    class HandlerC0000a extends Handler {
        HandlerC0000a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    a.this.f44b.onError((Throwable) message.obj);
                    break;
                case 1002:
                    a.this.f44b.a(a.this.f49g, a.this.f48f, a.f40s);
                    break;
                case 1003:
                    if (a.this.f57o != null) {
                        a.this.f57o.cancel();
                    }
                    a aVar = a.this;
                    int iE = aVar.E(aVar.D());
                    if (iE == 0) {
                        iE = (int) Math.ceil(a.this.f50h);
                    }
                    a.this.f44b.d(200, iE);
                    break;
                case 1004:
                    String string = message.getData().getString("SNAP_FILE");
                    long j11 = message.getData().getLong("SNAP_FILE_LEN");
                    int iE2 = a.this.E(string);
                    if (iE2 == 0) {
                        iE2 = (int) Math.ceil(j11 / 1000000.0f);
                    }
                    if (!o.k(string)) {
                        a.this.f44b.c(string, iE2);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: M3U8DownloadTask.java */
    class b implements c00.c {

        /* JADX INFO: renamed from: a00.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: M3U8DownloadTask.java */
        class C0001a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b00.a f63a;

            C0001a(b00.a aVar) {
                this.f63a = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ j g(String str) {
                a.this.F(new FileNotFoundException(str + " doesn't exit!"));
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ j h() {
                a.this.f60r.sendEmptyMessage(1003);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ j i(String str, Long l11) {
                a.r(a.this, l11.longValue() / 1000000.0f);
                Message messageObtainMessage = a.this.f60r.obtainMessage(1004);
                Bundle bundle = new Bundle();
                bundle.putString("SNAP_FILE", str);
                bundle.putLong("SNAP_FILE_LEN", l11.longValue());
                messageObtainMessage.setData(bundle);
                a.this.f60r.sendMessage(messageObtainMessage);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ j j(IOException iOException) {
                a.this.F(iOException);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ j k() {
                a.this.f51i = false;
                if (!a.this.f54l) {
                    return null;
                }
                d00.a.a(new File(a.this.f45c));
                return null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void l() {
                d00.a.a(new File(a.this.f45c));
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    a.this.L(this.f63a);
                    if (a.this.f58p != null) {
                        a.this.f58p.shutdown();
                    }
                    while (a.this.f58p != null && !a.this.f58p.isTerminated()) {
                        Thread.sleep(100L);
                    }
                    a.this.f59q = new TsToMp4Converter();
                    if (a.this.f51i) {
                        String str = a.this.f46d + a.this.f47e;
                        o.o(str);
                        final String str2 = a.this.f45c + "downloading.ts";
                        try {
                            a.this.f59q.b(new File(str2), new File(str), 10, new yf0.a() { // from class: a00.b
                                @Override // yf0.a
                                public final Object invoke() {
                                    return this.f69a.g(str2);
                                }
                            }, new yf0.a() { // from class: a00.c
                                @Override // yf0.a
                                public final Object invoke() {
                                    return this.f71a.h();
                                }
                            }, new p() { // from class: a00.d
                                @Override // yf0.p
                                /* JADX INFO: renamed from: invoke */
                                public final Object mo6invoke(Object obj, Object obj2) {
                                    return this.f72a.i((String) obj, (Long) obj2);
                                }
                            }, new l() { // from class: a00.e
                                @Override // yf0.l
                                public final Object invoke(Object obj) {
                                    return this.f73a.j((IOException) obj);
                                }
                            }, new yf0.a() { // from class: a00.f
                                @Override // yf0.a
                                public final Object invoke() {
                                    return this.f74a.k();
                                }
                            });
                        } catch (Throwable th2) {
                            qb0.a.f(a.this.f43a, Log.getStackTraceString(th2));
                            File file = new File(str);
                            if (file.exists()) {
                                file.delete();
                            }
                            d00.a.c(str2, str);
                            if (a.this.f54l) {
                                a.this.f60r.postDelayed(new Runnable() { // from class: a00.g
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f75a.l();
                                    }
                                }, 3000L);
                            }
                            a.this.f60r.sendEmptyMessage(1003);
                            a.this.f51i = false;
                        }
                    }
                } catch (InterruptedException e11) {
                    a.this.F(e11);
                }
            }
        }

        b() {
        }

        @Override // c00.c
        public void b(b00.a aVar) {
            new C0001a(aVar).start();
        }

        @Override // c00.a
        public void onError(Throwable th2) {
            a.this.F(th2);
        }

        @Override // c00.a
        public void onStart() {
            a.this.f44b.onStart();
            a.this.f51i = true;
        }
    }

    /* JADX INFO: compiled from: M3U8DownloadTask.java */
    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.f60r.sendEmptyMessage(1002);
        }
    }

    /* JADX INFO: compiled from: M3U8DownloadTask.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f66a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b00.a f67b;

        d(File file, b00.a aVar) {
            this.f66a = file;
            this.f67b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            boolean z11;
            File file = new File(this.f66a + File.separator + "downloading.ts");
            if (file.exists()) {
                file.delete();
            }
            Iterator<b00.b> it = this.f67b.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                } else if (it.next().d() > 0) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                qb0.a.f(a.this.f43a, "ts encryption: " + z11);
                a.this.O(file, this.f67b);
            } else {
                qb0.a.f(a.this.f43a, "ts encryption: " + z11);
                a.this.N(file, this.f67b);
            }
            a.o();
            long unused = a.f42u = file.length();
        }
    }

    public a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("cloudvideo");
        sb2.append(str2);
        sb2.append("m3u8TempDownload");
        sb2.append(str2);
        this.f45c = sb2.toString();
        this.f46d = a80.d.k() + str2 + "cloudvideo" + str2 + UriStreamType.SD_DOWNLOAD + str2;
        this.f47e = "";
        this.f48f = 0L;
        this.f49g = 0L;
        this.f50h = 0.0f;
        this.f51i = false;
        this.f52j = "0";
        this.f53k = 1;
        this.f54l = true;
        this.f55m = 1800000;
        this.f56n = 10000;
        this.f60r = new HandlerC0000a();
        this.f52j = str;
    }

    private void B(String str, String str2, String str3, String str4, boolean z11, String str5, c00.b bVar) {
        if (str == null || str.isEmpty()) {
            F(new Throwable("uuid invalid"));
            return;
        }
        this.f47e = str;
        this.f44b = bVar;
        if (new File(this.f46d + str).exists()) {
            if (o.k(this.f46d + str)) {
                bVar.d(BR.supportLanguage, 0);
                return;
            }
        }
        if (H()) {
            F(new Throwable("Task running"));
        } else {
            C(str2, str3, str4, z11, str5);
        }
    }

    private void C(String str, String str2, String str3, boolean z11, String str4) {
        h.d().e(str, str2, str3, z11, str4, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(Throwable th2) {
        if (!"Task running".equals(th2.getMessage())) {
            M();
        }
        if ("thread interrupted".equals(th2.getMessage())) {
            return;
        }
        Message messageObtainMessage = this.f60r.obtainMessage();
        messageObtainMessage.obj = th2;
        messageObtainMessage.what = 1001;
        this.f60r.sendMessage(messageObtainMessage);
    }

    private boolean G(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection I(URL url, int i11, long j11, long j12, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strY = y(j11, j12);
        if (strY != null) {
            httpURLConnection.setRequestProperty("Range", strY);
        }
        if (z11) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        }
        httpURLConnection.setRequestMethod(1 == i11 ? SSLClient.HTTP_GET : SSLClient.HTTP_POST);
        httpURLConnection.connect();
        return httpURLConnection;
    }

    private HttpURLConnection J(URL url, long j11, long j12, boolean z11) throws IOException {
        return I(url, 1, j11, j12, z11, Collections.emptyMap());
    }

    private void K(long j11, InputStream inputStream) throws IOException {
        if (j11 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j11 > 0) {
            int i11 = inputStream.read(bArr, 0, (int) Math.min(j11, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new IOException("ERROR_CODE_IO_UNSPECIFIED");
            }
            if (i11 == -1) {
                throw new IOException("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE");
            }
            j11 -= (long) i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(b00.a aVar) {
        if (aVar == null) {
            F(new Throwable("M3U8 is invalid"));
            return;
        }
        File file = new File(this.f45c);
        if (file.exists()) {
            d00.a.b(file);
        } else {
            file.mkdirs();
        }
        f41t = aVar.c().size();
        for (b00.b bVar : aVar.c()) {
            if (bVar != null) {
                this.f49g += bVar.f();
                this.f50h += bVar.h();
            }
        }
        ExecutorService executorService = this.f58p;
        if (executorService != null && executorService.isTerminated()) {
            this.f58p.shutdownNow();
            this.f58p = null;
        }
        this.f58p = Executors.newFixedThreadPool(this.f53k);
        aVar.b();
        Timer timer = new Timer();
        this.f57o = timer;
        timer.schedule(new c(), 0L, 1000L);
        this.f58p.execute(new d(file, aVar));
    }

    private void M() {
        Timer timer = this.f57o;
        if (timer != null) {
            timer.cancel();
            this.f57o = null;
        }
        this.f51i = false;
        ExecutorService executorService = this.f58p;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [b00.a] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00a2 -> B:96:0x00a5). Please report as a decompilation issue!!! */
    public void N(File file, b00.a aVar) throws Throwable {
        InputStream inputStream;
        FileOutputStream fileOutputStream = null;
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            try {
                aVar = (HttpURLConnection) new URL(aVar.b()).openConnection();
                try {
                    aVar.setConnectTimeout(this.f56n);
                    aVar.setReadTimeout(this.f55m);
                    if (aVar.getResponseCode() == 200) {
                        inputStream = aVar.getInputStream();
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[524288];
                                while (true) {
                                    int i11 = inputStream.read(bArr);
                                    if (i11 <= 0) {
                                        break;
                                    }
                                    this.f48f += (long) i11;
                                    fileOutputStream2.write(bArr, 0, i11);
                                }
                                fileOutputStream = fileOutputStream2;
                            } catch (IOException e12) {
                                e = e12;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                F(e);
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                if (aVar == 0) {
                                    return;
                                } else {
                                    aVar.disconnect();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception e16) {
                                        e16.printStackTrace();
                                    }
                                }
                                if (aVar == 0) {
                                    throw th;
                                }
                                try {
                                    aVar.disconnect();
                                    throw th;
                                } catch (Exception e17) {
                                    e17.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (IOException e18) {
                            e = e18;
                        }
                    } else {
                        F(new Throwable(String.valueOf(aVar.getResponseCode())));
                        inputStream = null;
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e19) {
                            e19.printStackTrace();
                        }
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e21) {
                            e21.printStackTrace();
                        }
                    }
                    aVar.disconnect();
                } catch (IOException e22) {
                    e = e22;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            } catch (IOException e23) {
                e = e23;
                aVar = 0;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                aVar = 0;
                inputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(File file, b00.a aVar) {
        HttpURLConnection httpURLConnectionJ;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        URL url;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2;
        FileOutputStream fileOutputStream2;
        HttpURLConnection httpURLConnection2;
        try {
            url = new URL(aVar.b());
            httpURLConnection = null;
            inputStream2 = null;
            fileOutputStream2 = null;
        } catch (IOException e11) {
            e = e11;
            httpURLConnectionJ = null;
            inputStream = null;
            fileOutputStream = null;
        }
        for (b00.b bVar : aVar.c()) {
            try {
                httpURLConnectionJ = J(url, bVar.g(), bVar.f(), bVar.d() > 0);
                try {
                    httpURLConnectionJ.setConnectTimeout(this.f56n);
                    httpURLConnectionJ.setReadTimeout(this.f55m);
                    int responseCode = httpURLConnectionJ.getResponseCode();
                    if (responseCode == 200 || responseCode == 206) {
                        boolean zG = G(httpURLConnectionJ);
                        inputStream = httpURLConnectionJ.getInputStream();
                        if (zG) {
                            try {
                                inputStream = new GZIPInputStream(inputStream);
                            } catch (IOException e12) {
                                e = e12;
                            }
                        }
                        if (responseCode == 200) {
                            K(bVar.g() != 0 ? bVar.g() : 0L, inputStream);
                        }
                        if (bVar.d() > 0) {
                            inputStream = new CipherInputStream(inputStream, h00.a.d(bVar.c(), bVar.b(), bVar.d()));
                        }
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file, true);
                        try {
                            int iF = (int) bVar.f();
                            byte[] bArr = new byte[524288];
                            int iMin = Math.min(524288, iF);
                            while (true) {
                                int i11 = inputStream.read(bArr, 0, iMin);
                                if (i11 > 0) {
                                    this.f48f += (long) i11;
                                    fileOutputStream3.write(bArr, 0, i11);
                                    fileOutputStream3.flush();
                                    iF -= i11;
                                    iMin = Math.min(524288, iF);
                                } else {
                                    try {
                                        break;
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                        fileOutputStream2 = fileOutputStream3;
                                    }
                                }
                            }
                            fileOutputStream3.close();
                            fileOutputStream2 = null;
                            try {
                                inputStream.close();
                                inputStream2 = null;
                            } catch (Exception e14) {
                                e14.printStackTrace();
                                inputStream2 = inputStream;
                            }
                            try {
                                httpURLConnectionJ.disconnect();
                                httpURLConnection = null;
                            } catch (Exception e15) {
                                e15.printStackTrace();
                                httpURLConnection = httpURLConnectionJ;
                            }
                        } catch (IOException e16) {
                            e = e16;
                            fileOutputStream = fileOutputStream3;
                        }
                    } else {
                        try {
                            httpURLConnectionJ.disconnect();
                            httpURLConnection2 = null;
                        } catch (Exception e17) {
                            e17.printStackTrace();
                            httpURLConnection2 = httpURLConnectionJ;
                        }
                        try {
                            F(new Throwable(String.valueOf(responseCode)));
                            return;
                        } catch (IOException e18) {
                            e = e18;
                            httpURLConnectionJ = httpURLConnection2;
                        }
                    }
                } catch (IOException e19) {
                    e = e19;
                }
                e = e19;
            } catch (IOException e21) {
                e = e21;
                httpURLConnectionJ = httpURLConnection;
            }
            inputStream = inputStream2;
            fileOutputStream = fileOutputStream2;
            F(e);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception e22) {
                    e22.printStackTrace();
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e23) {
                    e23.printStackTrace();
                }
            }
            if (httpURLConnectionJ != null) {
                try {
                    httpURLConnectionJ.disconnect();
                    return;
                } catch (Exception e24) {
                    e24.printStackTrace();
                    return;
                }
            }
            return;
        }
    }

    static /* synthetic */ int o() {
        int i11 = f40s;
        f40s = i11 + 1;
        return i11;
    }

    static /* synthetic */ float r(a aVar, float f11) {
        float f12 = aVar.f50h - f11;
        aVar.f50h = f12;
        return f12;
    }

    public void A(String str, String str2, String str3, String str4, c00.b bVar) {
        B(str, str2, str3, str4, false, "", bVar);
    }

    public String D() {
        String str = this.f47e;
        if (str == null || str.isEmpty()) {
            return "";
        }
        return this.f46d + this.f47e;
    }

    public int E(String str) {
        return a80.d.w(str) / 1000;
    }

    public boolean H() {
        return this.f51i;
    }

    public String y(long j11, long j12) {
        if (j11 == 0 && j12 == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("bytes=");
        sb2.append(j11);
        sb2.append("-");
        if (j12 != -1) {
            sb2.append((j11 + j12) - 1);
        }
        return sb2.toString();
    }

    public void z() {
        if (this.f51i) {
            F(new Throwable("Download task cancelled by user"));
        }
    }

    public a(String str, FileMemoryInfo.FileCategory fileCategory) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("cloudvideo");
        sb2.append(str2);
        sb2.append("m3u8TempDownload");
        sb2.append(str2);
        this.f45c = sb2.toString();
        this.f46d = a80.d.k() + str2 + "cloudvideo" + str2 + UriStreamType.SD_DOWNLOAD + str2;
        this.f47e = "";
        this.f48f = 0L;
        this.f49g = 0L;
        this.f50h = 0.0f;
        this.f51i = false;
        this.f52j = "0";
        this.f53k = 1;
        this.f54l = true;
        this.f55m = 1800000;
        this.f56n = 10000;
        this.f60r = new HandlerC0000a();
        if (fileCategory == FileMemoryInfo.FileCategory.CATEGORY_SUMMARY_VIDEO) {
            this.f46d = a80.d.k() + str2 + "videosummary" + str2 + str2;
        }
        this.f52j = str;
    }
}
