package d5;

import com.jayway.jsonpath.InvalidPathException;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import x4.g;

/* JADX INFO: compiled from: ArrayIndexOperation.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f74403b = Pattern.compile("\\s*,\\s*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Integer> f74404a;

    private a(List<Integer> list) {
        this.f74404a = Collections.unmodifiableList(list);
    }

    public static a c(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (!Character.isDigit(cCharAt) && cCharAt != ',' && cCharAt != ' ') {
                throw new InvalidPathException("Failed to parse ArrayIndexOperation: " + str);
            }
        }
        String[] strArrSplit = f74403b.split(str, -1);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            arrayList.add(d(str2));
        }
        return new a(arrayList);
    }

    private static Integer d(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e11) {
            throw new InvalidPathException("Failed to parse token in ArrayIndexOperation: " + str, e11);
        }
    }

    public List<Integer> a() {
        return this.f74404a;
    }

    public boolean b() {
        return this.f74404a.size() == 1;
    }

    public String toString() {
        return "[" + g.d(SSLClient.COMMA, this.f74404a) + "]";
    }
}
