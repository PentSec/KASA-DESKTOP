package pk0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: Transport.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Proxy f86671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f86672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f86673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f86675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f86676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f86677g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f86678h = 262144;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap f86679i = new HashMap();

    public d(Proxy proxy, String str, int i11) {
        this.f86673c = 20000;
        this.f86671a = proxy;
        this.f86672b = str;
        this.f86673c = i11;
    }

    protected byte[] a(ok0.b bVar, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(this.f86678h);
        byteArrayOutputStream.write(this.f86677g.getBytes());
        XmlSerializer bVar2 = new qk0.b();
        bVar2.setOutput(byteArrayOutputStream, str);
        for (String str2 : this.f86679i.keySet()) {
            bVar2.setPrefix(str2, (String) this.f86679i.get(str2));
        }
        bVar.f(bVar2);
        bVar2.flush();
        byteArrayOutputStream.write(13);
        byteArrayOutputStream.write(10);
        byteArrayOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected void b(ok0.b bVar, InputStream inputStream) throws XmlPullParserException, IOException {
        qk0.a aVar = new qk0.a();
        aVar.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true);
        aVar.setInput(inputStream, null);
        bVar.a(aVar);
        inputStream.close();
    }

    public void c(String str) {
        this.f86677g = str;
    }
}
