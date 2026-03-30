package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.cct.d;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.cct.internal.i;
import com.google.android.datatransport.cct.internal.j;
import com.google.android.datatransport.cct.internal.k;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import u1.h;
import v1.k;

/* JADX INFO: compiled from: CctTransportBackend.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataEncoder f3897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f3898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final URL f3900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f2.a f3901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f2.a f3902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3903g;

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final URL f3904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i f3905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        final String f3906c;

        a(URL url, i iVar, @Nullable String str) {
            this.f3904a = url;
            this.f3905b = iVar;
            this.f3906c = str;
        }

        a a(URL url) {
            return new a(url, this.f3905b, this.f3906c);
        }
    }

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f3907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        final URL f3908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f3909c;

        b(int i11, @Nullable URL url, long j11) {
            this.f3907a = i11;
            this.f3908b = url;
            this.f3909c = j11;
        }
    }

    d(Context context, f2.a aVar, f2.a aVar2, int i11) {
        this.f3897a = i.b();
        this.f3899c = context;
        this.f3898b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f3900d = n(com.google.android.datatransport.cct.a.f3888c);
        this.f3901e = aVar2;
        this.f3902f = aVar;
        this.f3903g = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) throws IOException {
        z1.a.a("CctTransportBackend", "Making request to: %s", aVar.f3904a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f3904a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f3903g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(SSLClient.HTTP_POST);
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.1"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f3906c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f3897a.encode(aVar.f3905b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    z1.a.e("CctTransportBackend", "Status Code: " + responseCode);
                    z1.a.e("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    z1.a.e("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, t1.b.b(new BufferedReader(new InputStreamReader(inputStreamM))).c());
                            if (inputStreamM != null) {
                                inputStreamM.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } finally {
                }
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (EncodingException e11) {
            e = e11;
            z1.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e12) {
            e = e12;
            z1.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e13) {
            e = e13;
            z1.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e14) {
            e = e14;
            z1.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int g(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e11) {
            z1.a.c("CctTransportBackend", "Unable to find version code for package", e11);
            return -1;
        }
    }

    private i i(v1.e eVar) {
        j.a aVarJ;
        HashMap map = new HashMap();
        for (u1.i iVar : eVar.b()) {
            String strJ = iVar.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(iVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(iVar);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            u1.i iVar2 = (u1.i) ((List) entry.getValue()).get(0);
            k.a aVarB = com.google.android.datatransport.cct.internal.k.a().f(QosTier.DEFAULT).g(this.f3902f.a()).h(this.f3901e.a()).b(ClientInfo.a().c(ClientInfo.ClientType.ANDROID_FIREBASE).b(com.google.android.datatransport.cct.internal.a.a().m(Integer.valueOf(iVar2.g("sdk-version"))).j(iVar2.b("model")).f(iVar2.b("hardware")).d(iVar2.b("device")).l(iVar2.b("product")).k(iVar2.b("os-uild")).h(iVar2.b(Device.MANUFACTURER)).e(iVar2.b("fingerprint")).c(iVar2.b(AuthenticationConstants.FACET_COUNTRY)).g(iVar2.b(AuthenticationConstants.FACET_LOCALE)).i(iVar2.b("mcc_mnc")).b(iVar2.b("application_build")).a()).a());
            try {
                aVarB.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarB.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (u1.i iVar3 : (List) entry.getValue()) {
                h hVarE = iVar3.e();
                s1.b bVarB = hVarE.b();
                if (bVarB.equals(s1.b.b("proto"))) {
                    aVarJ = j.j(hVarE.a());
                } else if (bVarB.equals(s1.b.b("json"))) {
                    aVarJ = j.i(new String(hVarE.a(), Charset.forName("UTF-8")));
                } else {
                    z1.a.f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", bVarB);
                }
                aVarJ.c(iVar3.f()).d(iVar3.k()).h(iVar3.h("tz-offset")).e(NetworkConnectionInfo.a().c(NetworkConnectionInfo.NetworkType.forNumber(iVar3.g("net-type"))).b(NetworkConnectionInfo.MobileSubtype.forNumber(iVar3.g("mobile-subtype"))).a());
                if (iVar3.d() != null) {
                    aVarJ.b(iVar3.d());
                }
                arrayList3.add(aVarJ.a());
            }
            aVarB.c(arrayList3);
            arrayList2.add(aVarB.a());
        }
        return i.a(arrayList2);
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    @VisibleForTesting
    static long k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a l(a aVar, b bVar) {
        URL url = bVar.f3908b;
        if (url == null) {
            return null;
        }
        z1.a.a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f3908b);
    }

    private static InputStream m(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e11) {
            throw new IllegalArgumentException("Invalid url: " + str, e11);
        }
    }

    @Override // v1.k
    public u1.i a(u1.i iVar) {
        NetworkInfo activeNetworkInfo = this.f3898b.getActiveNetworkInfo();
        return iVar.l().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c(Device.MANUFACTURER, Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c(AuthenticationConstants.FACET_COUNTRY, Locale.getDefault().getCountry()).c(AuthenticationConstants.FACET_LOCALE, Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.f3899c).getSimOperator()).c("application_build", Integer.toString(h(this.f3899c))).d();
    }

    @Override // v1.k
    public BackendResponse b(v1.e eVar) {
        i iVarI = i(eVar);
        URL urlN = this.f3900d;
        if (eVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a aVarC = com.google.android.datatransport.cct.a.c(eVar.c());
                strD = aVarC.d() != null ? aVarC.d() : null;
                if (aVarC.e() != null) {
                    urlN = n(aVarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.a();
            }
        }
        try {
            b bVar = (b) a2.b.a(5, new a(urlN, iVarI, strD), new a2.a() { // from class: com.google.android.datatransport.cct.b
                @Override // a2.a
                public final Object apply(Object obj) {
                    return this.f3896a.e((d.a) obj);
                }
            }, new a2.c() { // from class: com.google.android.datatransport.cct.c
                @Override // a2.c
                public final Object a(Object obj, Object obj2) {
                    return d.l((d.a) obj, (d.b) obj2);
                }
            });
            int i11 = bVar.f3907a;
            if (i11 == 200) {
                return BackendResponse.e(bVar.f3909c);
            }
            if (i11 < 500 && i11 != 404) {
                return i11 == 400 ? BackendResponse.d() : BackendResponse.a();
            }
            return BackendResponse.f();
        } catch (IOException e11) {
            z1.a.c("CctTransportBackend", "Could not make request to the backend", e11);
            return BackendResponse.f();
        }
    }

    d(Context context, f2.a aVar, f2.a aVar2) {
        this(context, aVar, aVar2, 40000);
    }
}
