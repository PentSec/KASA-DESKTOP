package d20;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.net.Proxy;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import org.json.JSONException;
import org.ksoap2.serialization.h;
import org.ksoap2.serialization.j;
import org.ksoap2.transport.HttpResponseException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SOAPHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static TrustManager[] f74287a;

    /* JADX INFO: compiled from: SOAPHelper.java */
    class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return !TextUtils.isEmpty(str);
        }
    }

    /* JADX INFO: renamed from: d20.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SOAPHelper.java */
    private static class C0440b implements X509TrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final X509Certificate[] f74288a = new X509Certificate[0];

        private C0440b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return f74288a;
        }

        /* synthetic */ C0440b(a aVar) {
            this();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }
    }

    private static void a() {
        NoSuchAlgorithmException e11;
        SSLContext sSLContext;
        KeyManagementException e12;
        HttpsURLConnection.setDefaultHostnameVerifier(new a());
        a aVar = null;
        if (f74287a == null) {
            f74287a = new TrustManager[]{new C0440b(aVar)};
        }
        try {
            sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
        } catch (KeyManagementException e13) {
            e12 = e13;
            sSLContext = null;
        } catch (NoSuchAlgorithmException e14) {
            e11 = e14;
            sSLContext = null;
        }
        try {
            sSLContext.init(null, f74287a, new SecureRandom());
        } catch (KeyManagementException e15) {
            e12 = e15;
            Log.e("allowAllSSL", e12.toString());
        } catch (NoSuchAlgorithmException e16) {
            e11 = e16;
            Log.e("allowAllSSL", e11.toString());
        }
        HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
    }

    private static String b(String str, String str2) {
        return "Basic " + Base64.encodeToString((str + SSLClient.COLON + str2).getBytes(), 10);
    }

    private static pk0.a c(String str) {
        pk0.a aVar = new pk0.a(Proxy.NO_PROXY, str, 15000);
        aVar.f86674d = true;
        aVar.c("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
        return aVar;
    }

    private static j d(h hVar) {
        j jVar = new j(110);
        jVar.f85834n = true;
        jVar.f85832l = true;
        jVar.u(false);
        jVar.d(hVar);
        return jVar;
    }

    public static e e(String str, String str2, h hVar, String str3, String str4) {
        Exception exc;
        Exception exc2;
        int i11;
        String message = "Error connecting to the server";
        Log.v("SOAPHelper", "****making soap request: " + str2);
        Log.v("SOAPHelper", "****url: " + str);
        j jVarD = d(hVar);
        pk0.a aVarC = c(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ok0.a("Authorization", b(str3, str4)));
        a();
        Log.v("SOAPHelper", "makeSOAPRequest");
        int statusCode = -1;
        try {
            aVarC.d(str2, jVarD, arrayList);
            Log.v("SOAPHelper", "****request dump: " + aVarC.f86675e);
            Log.v("SOAPHelper", "****response dump: " + aVarC.f86676f);
            Log.v("SOAPHelper", "****response code: " + aVarC.f().c());
            message = "OK";
            i11 = 200;
            exc2 = null;
        } catch (NullPointerException e11) {
            Log.e("SOAPHelper", e11.getMessage());
            e11.printStackTrace();
            exc = e11;
            exc2 = exc;
            i11 = statusCode;
        } catch (HttpResponseException e12) {
            Log.v("SOAPHelper", "HttpResponseException");
            statusCode = e12.getStatusCode();
            message = e12.getMessage();
            e12.printStackTrace();
            exc = e12;
            exc2 = exc;
            i11 = statusCode;
        } catch (IOException e13) {
            Log.v("SOAPHelper", "IOException");
            e13.printStackTrace();
            exc = e13;
            exc2 = exc;
            i11 = statusCode;
        } catch (XmlPullParserException e14) {
            Log.v("SOAPHelper", "XmlPullParserException");
            e14.printStackTrace();
            message = "Error processing the server response";
            exc = e14;
            exc2 = exc;
            i11 = statusCode;
        }
        String str5 = message;
        String str6 = aVarC.f86676f;
        return new e(i11, str5, jVarD.f84209a, str6 != null ? f(str6) : null, exc2);
    }

    private static org.json.b f(String str) {
        org.json.b bVarC;
        try {
            bVarC = org.json.e.c(str);
        } catch (JSONException e11) {
            e = e11;
            bVarC = null;
        }
        try {
            return bVarC.getJSONObject("Envelope").getJSONObject("Body");
        } catch (JSONException e12) {
            e = e12;
            Log.e("SOAPHelper", e.getMessage());
            e.printStackTrace();
            return bVarC;
        }
    }
}
