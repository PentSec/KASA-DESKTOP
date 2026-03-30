package ik0;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class f extends BufferedWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f78594b;

    public f(Writer writer) {
        super(writer);
        this.f78594b = new char[64];
        String strD = i.d();
        this.f78593a = strD != null ? strD.length() : 2;
    }

    private void a(byte[] bArr) throws IOException {
        char[] cArr;
        int i11;
        byte[] bArrB = org.bouncycastle.util.encoders.a.b(bArr);
        int length = 0;
        while (length < bArrB.length) {
            int i12 = 0;
            while (true) {
                cArr = this.f78594b;
                if (i12 == cArr.length || (i11 = length + i12) >= bArrB.length) {
                    break;
                }
                cArr[i12] = (char) bArrB[i11];
                i12++;
            }
            write(cArr, 0, i12);
            newLine();
            length += this.f78594b.length;
        }
    }

    private void c(String str) throws IOException {
        write("-----END " + str + "-----");
        newLine();
    }

    private void d(String str) throws IOException {
        write("-----BEGIN " + str + "-----");
        newLine();
    }

    public void b(c cVar) throws IOException {
        b bVarA = cVar.a();
        d(bVarA.d());
        if (!bVarA.c().isEmpty()) {
            for (a aVar : bVarA.c()) {
                write(aVar.b());
                write(": ");
                write(aVar.c());
                newLine();
            }
            newLine();
        }
        a(bVarA.b());
        c(bVarA.d());
    }
}
