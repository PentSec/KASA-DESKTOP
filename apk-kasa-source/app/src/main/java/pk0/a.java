package pk0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.util.List;
import java.util.zip.GZIPInputStream;
import org.ksoap2.transport.HttpResponseException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: HttpTransportSE.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends d {
    public a(Proxy proxy, String str, int i11) {
        super(proxy, str, i11);
    }

    private InputStream g(InputStream inputStream) throws IOException {
        try {
            return (GZIPInputStream) inputStream;
        } catch (ClassCastException unused) {
            return new GZIPInputStream(inputStream);
        }
    }

    private InputStream i(InputStream inputStream, int i11, File file) throws IOException {
        OutputStream byteArrayOutputStream;
        if (file != null) {
            byteArrayOutputStream = new FileOutputStream(file);
        } else {
            if (i11 <= 0) {
                i11 = 262144;
            }
            byteArrayOutputStream = new ByteArrayOutputStream(i11);
        }
        byte[] byteArray = new byte[256];
        while (true) {
            int i12 = inputStream.read(byteArray, 0, 256);
            if (i12 == -1) {
                break;
            }
            byteArrayOutputStream.write(byteArray, 0, i12);
        }
        byteArrayOutputStream.flush();
        if (byteArrayOutputStream instanceof ByteArrayOutputStream) {
            byteArray = ((ByteArrayOutputStream) byteArrayOutputStream).toByteArray();
        }
        this.f86676f = new String(byteArray);
        inputStream.close();
        return file != null ? new FileInputStream(file) : new ByteArrayInputStream(byteArray);
    }

    public List d(String str, ok0.b bVar, List list) throws XmlPullParserException, IOException {
        return e(str, bVar, list, null);
    }

    public List e(String str, ok0.b bVar, List list, File file) throws XmlPullParserException, IOException {
        boolean z11;
        int i11;
        List listB;
        InputStream inputStreamG;
        int i12;
        int i13;
        String str2 = str == null ? "\"\"" : str;
        byte[] bArrA = a(bVar, "UTF-8");
        this.f86675e = this.f86674d ? new String(bArrA) : null;
        this.f86676f = null;
        b bVarF = f();
        bVarF.d("User-Agent", "ksoap2-android/2.6.0+");
        if (bVar.f84214f != 120) {
            bVarF.d("SOAPAction", str2);
        }
        if (bVar.f84214f == 120) {
            bVarF.d("Content-Type", "application/soap+xml;charset=utf-8");
        } else {
            bVarF.d("Content-Type", "text/xml;charset=utf-8");
        }
        bVarF.d("Accept-Encoding", "gzip");
        int i14 = 0;
        if (list != null) {
            for (int i15 = 0; i15 < list.size(); i15++) {
                ok0.a aVar = (ok0.a) list.get(i15);
                bVarF.d(aVar.a(), aVar.b());
            }
        }
        bVarF.e(SSLClient.HTTP_POST);
        j(bArrA, bVarF, bVar);
        int iC = bVarF.c();
        try {
            listB = bVarF.b();
            i13 = 0;
            z11 = false;
            i12 = 8192;
            while (i14 < listB.size()) {
                try {
                    ok0.a aVar2 = (ok0.a) listB.get(i14);
                    if (aVar2.a() != null) {
                        if (aVar2.a().equalsIgnoreCase("content-length") && aVar2.b() != null) {
                            try {
                                i12 = Integer.parseInt(aVar2.b());
                            } catch (NumberFormatException unused) {
                                i12 = 8192;
                            }
                        }
                        if (aVar2.a().equalsIgnoreCase("Content-Type") && aVar2.b().contains("xml")) {
                            z11 = true;
                        }
                        if (aVar2.a().equalsIgnoreCase("Content-Encoding") && aVar2.b().equalsIgnoreCase("gzip")) {
                            i13 = 1;
                        }
                    }
                    i14++;
                } catch (IOException e11) {
                    e = e11;
                    i14 = i13;
                    i11 = i12;
                    inputStreamG = i11 > 0 ? i14 != 0 ? g(new BufferedInputStream(bVarF.a(), i11)) : new BufferedInputStream(bVarF.a(), i11) : null;
                    if ((e instanceof HttpResponseException) && !z11) {
                        if (this.f86674d && inputStreamG != null) {
                            i(inputStreamG, i11, file);
                        }
                        bVarF.disconnect();
                        throw e;
                    }
                    i12 = i11;
                }
            }
        } catch (IOException e12) {
            e = e12;
            z11 = false;
            i11 = 8192;
            listB = null;
        }
        if (iC != 200) {
            throw new HttpResponseException("HTTP request failed, HTTP status: " + iC, iC, listB);
        }
        inputStreamG = i12 > 0 ? i13 != 0 ? g(new BufferedInputStream(bVarF.g(), i12)) : new BufferedInputStream(bVarF.g(), i12) : null;
        if (this.f86674d) {
            inputStreamG = i(inputStreamG, i12, file);
        }
        h(bVar, inputStreamG, listB);
        bVarF.disconnect();
        return listB;
    }

    public b f() throws IOException {
        return new c(this.f86671a, this.f86672b, this.f86673c);
    }

    protected void h(ok0.b bVar, InputStream inputStream, List list) throws XmlPullParserException, IOException {
        b(bVar, inputStream);
    }

    protected void j(byte[] bArr, b bVar, ok0.b bVar2) throws IOException {
        bVar.d("Content-Length", "" + bArr.length);
        bVar.f(bArr.length);
        OutputStream outputStreamH = bVar.h();
        outputStreamH.write(bArr, 0, bArr.length);
        outputStreamH.flush();
        outputStreamH.close();
    }
}
