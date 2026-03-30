package ik0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class e extends BufferedReader {
    public e(Reader reader) {
        super(reader);
    }

    private b a(String str) throws IOException {
        String line;
        String str2 = "-----END " + str;
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        while (true) {
            line = readLine();
            if (line == null) {
                break;
            }
            if (line.indexOf(SSLClient.COLON) >= 0) {
                int iIndexOf = line.indexOf(58);
                arrayList.add(new a(line.substring(0, iIndexOf), line.substring(iIndexOf + 1).trim()));
            } else {
                if (line.indexOf(str2) != -1) {
                    break;
                }
                stringBuffer.append(line.trim());
            }
        }
        if (line != null) {
            return new b(str, arrayList, org.bouncycastle.util.encoders.a.a(stringBuffer.toString()));
        }
        throw new IOException(str2 + " not found");
    }

    public b b() throws IOException {
        String line;
        do {
            line = readLine();
            if (line == null) {
                break;
            }
        } while (!line.startsWith("-----BEGIN "));
        if (line == null) {
            return null;
        }
        String strSubstring = line.substring(11);
        int iIndexOf = strSubstring.indexOf(45);
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        if (iIndexOf > 0) {
            return a(strSubstring2);
        }
        return null;
    }
}
