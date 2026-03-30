package g6;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: IndentedWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends FilterWriter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f76370d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f76371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f76372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f76373c;

    static {
        String property = System.getProperty("line.separator");
        if (property == null) {
            property = SSLClient.NEW_LINE;
        }
        f76370d = property;
    }

    public a(Writer writer, String str) {
        super(writer);
        this.f76371a = 0;
        this.f76372b = true;
        this.f76373c = str;
    }

    private boolean b(char c11) {
        return c11 == '\r' || c11 == '\n';
    }

    private void e() throws IOException {
        for (int i11 = 0; i11 < this.f76371a; i11++) {
            ((FilterWriter) this).out.write(this.f76373c);
        }
    }

    public void a() {
        this.f76371a--;
    }

    public void c(Object obj) throws IOException {
        d(String.valueOf(obj));
    }

    public void d(String str) throws IOException {
        if (this.f76372b) {
            e();
        }
        ((FilterWriter) this).out.write(str);
        this.f76372b = b(str.charAt(str.length() - 1));
    }

    public void g(char c11) throws IOException {
        k(String.valueOf(c11));
    }

    public void i(int i11) throws IOException {
        k(String.valueOf(i11));
    }

    public void j(Object obj) throws IOException {
        k(String.valueOf(obj));
    }

    public void k(String str) throws IOException {
        if (this.f76372b) {
            e();
        }
        ((FilterWriter) this).out.write(str);
        ((FilterWriter) this).out.write(f76370d);
        this.f76372b = true;
    }

    public void l() {
        this.f76371a++;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i11) throws IOException {
        ((FilterWriter) this).out.write(i11);
        this.f76372b = b((char) i11);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i11, int i12) throws IOException {
        ((FilterWriter) this).out.write(cArr, i11, i12);
        this.f76372b = b(cArr[(i11 + i12) - 1]);
    }

    public a(Writer writer) {
        this(writer, "\t");
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i11, int i12) throws IOException {
        if (i12 > 0) {
            ((FilterWriter) this).out.write(str, i11, i12);
            this.f76372b = b(str.charAt((i11 + i12) - 1));
        }
    }
}
