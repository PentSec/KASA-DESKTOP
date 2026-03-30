package cb0;

import android.text.TextUtils;
import android.util.Pair;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import m40.c;
import v40.b;
import v70.d;

/* JADX INFO: compiled from: HttpMediaClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1876d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1878f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BufferedOutputStream f1880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputStream f1881i;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private InterfaceC0048a f1893u;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Socket f1879g = new Socket();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1877e = SSLClient.HTTP_GET;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private StringBuilder f1883k = new StringBuilder();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f1885m = new byte[1024];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1887o = 524288;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f1886n = new byte[524288];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1888p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map<String, String> f1889q = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Queue<Pair<String, Map<String, String>>> f1884l = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1882j = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AtomicBoolean f1891s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AtomicBoolean f1892t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f1890r = 0;

    /* JADX INFO: renamed from: cb0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpMediaClient.java */
    public interface InterfaceC0048a {
        void a(String content, int remain);
    }

    public a(String ip2, int port) {
        this.f1873a = ip2;
        this.f1874b = port;
    }

    private void A(int contentLength) throws IOException {
        if (contentLength > this.f1887o) {
            d.e("HttpMediaClient", "readBufferSize " + this.f1887o + " contentLength " + contentLength);
            int i11 = this.f1887o;
            this.f1887o = i11 * ((contentLength / i11) + 1);
            d.e("HttpMediaClient", "newBufferSize " + this.f1887o + " contentLength " + contentLength);
            this.f1886n = new byte[this.f1887o];
        }
        if (this.f1879g.isClosed() || this.f1879g.isInputShutdown()) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(this.f1881i);
        this.f1888p = 0;
        int iMin = Math.min(contentLength, 1024);
        while (contentLength > 0) {
            int i12 = dataInputStream.read(this.f1885m, 0, iMin);
            if (i12 < 0) {
                return;
            }
            System.arraycopy(this.f1885m, 0, this.f1886n, this.f1888p, i12);
            this.f1888p += i12;
            contentLength -= i12;
            iMin = Math.min(contentLength, 1024);
        }
    }

    private String B() throws IOException {
        return (this.f1879g.isClosed() || this.f1879g.isInputShutdown()) ? "" : new DataInputStream(this.f1881i).readLine();
    }

    private void C(String request) throws IOException {
        if (this.f1880h == null || this.f1879g.isInputShutdown() || this.f1879g.isClosed()) {
            return;
        }
        this.f1880h.write(request.getBytes());
        this.f1880h.flush();
    }

    private void D(boolean skipRespond) throws Exception {
        String strO = o();
        c();
        if (TextUtils.isEmpty(strO)) {
            Pair<String, Map<String, String>> pairPoll = this.f1884l.poll();
            if (pairPoll != null) {
                C(v(pairPoll));
                InterfaceC0048a interfaceC0048a = this.f1893u;
                if (interfaceC0048a != null) {
                    interfaceC0048a.a((String) pairPoll.first, this.f1884l.size());
                }
                if (this.f1892t.get()) {
                    this.f1892t.set(false);
                    this.f1882j = BR.talkVM;
                    this.f1889q.clear();
                    return;
                }
            }
        } else {
            C(strO);
            if (skipRespond) {
                this.f1882j = BR.talkVM;
                this.f1889q.clear();
                return;
            } else if (this.f1892t.get()) {
                this.f1892t.set(false);
                this.f1882j = BR.talkVM;
                this.f1889q.clear();
                return;
            }
        }
        if (this.f1891s.get()) {
            this.f1882j = BR.talkVM;
            this.f1889q.clear();
            return;
        }
        this.f1889q.clear();
        int iW = w();
        this.f1882j = iW;
        if (iW == -1) {
            throw new Exception("unknown respond code");
        }
        Map<String, String> mapJ = j();
        this.f1889q = mapJ;
        if (!(mapJ.containsKey("Transfer-Encoding") && "chunked".equals(this.f1889q.get("Transfer-Encoding"))) && this.f1889q.containsKey("Content-Length")) {
            int iL = l(this.f1889q.get("Content-Length"));
            this.f1890r += (long) iL;
            if (iL > 0) {
                A(iL);
            }
        }
    }

    private void N(String header, byte[] rawData) throws IOException {
        if (this.f1880h == null || this.f1879g.isInputShutdown() || this.f1879g.isClosed()) {
            return;
        }
        this.f1880h.write(header.getBytes());
        this.f1880h.write(rawData);
        this.f1880h.write(SSLClient.NEW_LINE.getBytes());
        this.f1880h.flush();
    }

    private a a(Map<String, String> property) {
        this.f1883k.append(m(property));
        return this;
    }

    private a b(String content) {
        this.f1883k.append(content);
        return this;
    }

    private void c() {
        StringBuilder sb2 = this.f1883k;
        sb2.delete(0, sb2.length());
    }

    private long i(String string) {
        if (TextUtils.isEmpty(string)) {
            return 0L;
        }
        return string.getBytes().length;
    }

    private Map<String, String> j() throws IOException {
        HashMap map = new HashMap();
        if (!this.f1879g.isClosed() && !this.f1879g.isInputShutdown()) {
            DataInputStream dataInputStream = new DataInputStream(this.f1881i);
            while (true) {
                String line = dataInputStream.readLine();
                if ("".equals(line) || line == null) {
                    break;
                }
                String[] strArrSplit = line.split(SSLClient.COLON, 2);
                if (strArrSplit.length >= 2) {
                    map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                }
                this.f1890r += i(line);
            }
        }
        return map;
    }

    private int l(String s11) {
        try {
            return Integer.parseInt(s11.trim());
        } catch (Exception unused) {
            return 0;
        }
    }

    private String m(Map<String, String> property) {
        if (property == null || property.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : property.keySet()) {
            String str2 = property.get(str);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                sb2.append(str);
                sb2.append(SSLClient.COLON);
                sb2.append(SSLClient.WHITE_SPACE);
                sb2.append(str2);
                sb2.append(SSLClient.NEW_LINE);
            }
        }
        return sb2.toString();
    }

    private String o() {
        this.f1883k.append(SSLClient.THE_END);
        String string = this.f1883k.toString();
        return SSLClient.THE_END.equals(string) ? "" : string;
    }

    private String r() {
        String str = this.f1878f;
        return str != null ? str : "";
    }

    private int s(String message) {
        String[] strArrSplit = message.split(SSLClient.WHITE_SPACE, 3);
        if (strArrSplit.length < 2) {
            return -1;
        }
        return l(strArrSplit[1]);
    }

    private String v(Pair<String, Map<String, String>> multipart) {
        String str = (String) multipart.first;
        Map<String, String> map = (Map) multipart.second;
        return "----client-stream-boundary--\r\n".concat((map == null || map.isEmpty()) ? "" : m(map)).concat("Content-Type: application/json\r\n").concat("Content-Length: ").concat(String.valueOf(str.getBytes().length)).concat(SSLClient.THE_END).concat(str).concat(SSLClient.NEW_LINE);
    }

    private int w() throws IOException {
        String strB = B();
        this.f1890r += i(strB);
        return x(strB);
    }

    private int x(String message) {
        if (message == null || message.equals("")) {
            return 0;
        }
        if (message.contains("--device-stream-boundary--")) {
            return 1;
        }
        return s(message);
    }

    private String y(String ip2, int port) {
        return this.f1877e.concat(" /stream").concat(r()).concat(" HTTP/1.1\r\n").concat("Host: ").concat(ip2).concat(SSLClient.COLON).concat(String.valueOf(port)).concat(SSLClient.NEW_LINE);
    }

    private void z(String auth) {
        String strConcat = "multipart/mixed".concat("; ").concat("boundary=").concat("--client-stream-boundary--");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Content-Type", strConcat);
        if (!TextUtils.isEmpty(auth)) {
            linkedHashMap.put("Authorization", auth);
        }
        linkedHashMap.put("User-Agent", System.getProperty("http.agent"));
        linkedHashMap.put("Connection", "keep-alive");
        linkedHashMap.put("Content-Length", String.valueOf(0));
        b(y(this.f1873a, this.f1874b));
        a(linkedHashMap);
    }

    public void E(Map<String, String> property, String content) throws IOException {
        if (TextUtils.isEmpty(content)) {
            return;
        }
        C("----client-stream-boundary--\r\n".concat((property == null || property.isEmpty()) ? "" : m(property)).concat("Content-Length: ").concat(String.valueOf(content.getBytes().length)).concat(SSLClient.THE_END).concat(content).concat(SSLClient.NEW_LINE));
    }

    public void F() throws Exception {
        C("----client-stream-boundary----\r\n");
    }

    public void G(Map<String, String> property, byte[] raw) throws Exception {
        if (raw == null || raw.length <= 0) {
            return;
        }
        N("----client-stream-boundary--\r\n".concat((property == null || property.isEmpty()) ? "" : m(property)).concat("Content-Length: ").concat(String.valueOf(raw.length)).concat(SSLClient.THE_END), raw);
    }

    public a H(int timeout) {
        this.f1875c = timeout;
        return this;
    }

    public a I(String method) {
        this.f1877e = method;
        return this;
    }

    public a J(int timeout) {
        this.f1876d = timeout;
        return this;
    }

    public a K(boolean isSendOnly) {
        this.f1891s.set(isSendOnly);
        return this;
    }

    public a L(boolean skipOnce) {
        this.f1892t.set(skipOnce);
        return this;
    }

    public void M(String streamQueryParams) {
        this.f1878f = streamQueryParams;
    }

    public a d() throws IOException {
        if (this.f1875c <= 0) {
            this.f1875c = 15000;
        }
        if (this.f1876d <= 0) {
            this.f1876d = 15000;
        }
        this.f1879g.connect(new InetSocketAddress(this.f1873a, this.f1874b), this.f1875c);
        this.f1879g.setSoTimeout(this.f1876d);
        this.f1880h = new BufferedOutputStream(this.f1879g.getOutputStream());
        this.f1881i = this.f1879g.getInputStream();
        this.f1890r = 0L;
        return this;
    }

    public a e(String deviceIdMd5) throws IOException {
        b bVar = new b();
        bVar.c(c.g(deviceIdMd5));
        bVar.d(c.h(deviceIdMd5));
        d.c("HttpMediaClient", "upnp psk  " + bVar.a() + "  " + bVar.b());
        u40.d dVar = new u40.d(v40.a.f91220a, v40.a.f91221b, bVar);
        if (this.f1875c <= 0) {
            this.f1875c = 15000;
        }
        if (this.f1876d <= 0) {
            this.f1876d = 15000;
        }
        dVar.b(this.f1875c);
        dVar.c(this.f1876d);
        Socket socketCreateSocket = dVar.createSocket(this.f1873a, this.f1874b);
        this.f1879g = socketCreateSocket;
        ((u40.c) socketCreateSocket).connect();
        this.f1880h = new BufferedOutputStream(this.f1879g.getOutputStream());
        this.f1881i = this.f1879g.getInputStream();
        this.f1890r = 0L;
        return this;
    }

    public String f(String username, String password) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Content-Type", "multipart/mixed; boundary=--client-stream-boundary--");
        linkedHashMap.put("User-Agent", System.getProperty("http.agent"));
        linkedHashMap.put("Host", this.f1873a + SSLClient.COLON + this.f1874b);
        linkedHashMap.put("Connection", "Keep-Alive");
        linkedHashMap.put("Accept-Encoding", "gzip");
        linkedHashMap.put("Content-Length", "0");
        C(SSLClient.HTTP_POST.concat(" /stream").concat(r()).concat(" HTTP/1.1\r\n").concat(m(linkedHashMap)).concat(SSLClient.NEW_LINE));
        String strB = B();
        d.c("HttpMediaClient", "digest: " + strB);
        if (Integer.parseInt(strB.split(SSLClient.WHITE_SPACE)[1]) != 401) {
            return "";
        }
        Map<String, String> mapJ = j();
        int iL = l(mapJ.get("Content-Length"));
        if (iL > 0) {
            A(iL);
            n();
        }
        String str = mapJ.get("WWW-Authenticate");
        if (str == null) {
            return "";
        }
        return new bb0.d(new bb0.c(username, password, SSLClient.HTTP_PREFIX + this.f1873a + SSLClient.COLON + this.f1874b + "/stream" + r(), SSLClient.HTTP_POST), bb0.a.j(str)).k();
    }

    public void g() {
        BufferedOutputStream bufferedOutputStream = this.f1880h;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        InputStream inputStream = this.f1881i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        Socket socket = this.f1879g;
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    public void h() throws Exception {
        D(false);
    }

    public long k() {
        return this.f1890r;
    }

    public byte[] n() {
        int i11 = this.f1888p;
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f1886n, 0, bArr, 0, i11);
        this.f1888p = 0;
        return bArr;
    }

    public Map<String, String> p() {
        return this.f1889q;
    }

    public int q(String auth, boolean skipRespond) throws Exception {
        z(auth);
        D(skipRespond);
        return this.f1882j;
    }

    public boolean t() {
        return this.f1891s.get();
    }

    public void u(String multipartContent, Map<String, String> multipartProperty) {
        if (TextUtils.isEmpty(multipartContent)) {
            return;
        }
        if (multipartProperty == null) {
            multipartProperty = new HashMap<>();
        }
        this.f1884l.offer(new Pair<>(multipartContent, multipartProperty));
    }
}
