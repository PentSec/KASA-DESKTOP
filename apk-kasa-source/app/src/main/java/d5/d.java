package d5;

import com.jayway.jsonpath.InvalidPathException;
import com.jayway.jsonpath.internal.function.ParamType;
import com.jayway.jsonpath.internal.path.ArraySliceOperation;
import com.jayway.jsonpath.internal.path.g;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

/* JADX INFO: compiled from: PathCompiler.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList<w4.e> f74422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x4.a f74423b;

    /* JADX INFO: compiled from: PathCompiler.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74424a;

        static {
            int[] iArr = new int[ParamType.values().length];
            f74424a = iArr;
            try {
                iArr[ParamType.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74424a[ParamType.PATH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private d(String str, LinkedList<w4.e> linkedList) {
        this.f74422a = linkedList;
        this.f74423b = new x4.a(str);
    }

    private x4.e a() {
        g gVarI = i();
        return new b(gVarI, gVarI.c().equals("$"));
    }

    public static x4.e b(String str, w4.e... eVarArr) {
        try {
            String strTrim = str.trim();
            if (strTrim.charAt(0) != '$' && strTrim.charAt(0) != '@') {
                strTrim = "$." + strTrim;
            }
            if (strTrim.endsWith(".")) {
                c("Path must not end with a '.' or '..'");
            }
            return new d(strTrim.trim(), new LinkedList(Arrays.asList(eVarArr))).a();
        } catch (Exception e11) {
            if (e11 instanceof InvalidPathException) {
                throw ((InvalidPathException) e11);
            }
            throw new InvalidPathException(e11);
        }
    }

    public static boolean c(String str) {
        throw new InvalidPathException(str);
    }

    private Boolean d(char c11) {
        return Boolean.valueOf(c11 == '$' || c11 == '@');
    }

    private boolean e(char c11) {
        return c11 == ' ' || c11 == '\t' || c11 == '\r' || c11 == '\r';
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<z4.a> f(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.d.f(java.lang.String):java.util.List");
    }

    private boolean g(e eVar) {
        int iZ;
        int iS;
        if (!this.f74423b.c('[')) {
            return false;
        }
        char cV = this.f74423b.v();
        if ((!Character.isDigit(cV) && cV != '-' && cV != ':') || (iS = this.f74423b.s((iZ = this.f74423b.z() + 1), ']')) == -1) {
            return false;
        }
        String strTrim = this.f74423b.G(iZ, iS).toString().trim();
        if ("*".equals(strTrim)) {
            return false;
        }
        for (int i11 = 0; i11 < strTrim.length(); i11++) {
            char cCharAt = strTrim.charAt(i11);
            if (!Character.isDigit(cCharAt) && cCharAt != ',' && cCharAt != '-' && cCharAt != ':' && cCharAt != ' ') {
                return false;
            }
        }
        if (strTrim.contains(SSLClient.COLON)) {
            eVar.a(com.jayway.jsonpath.internal.path.d.i(ArraySliceOperation.c(strTrim)));
        } else {
            eVar.a(com.jayway.jsonpath.internal.path.d.c(d5.a.c(strTrim)));
        }
        this.f74423b.E(iS + 1);
        return this.f74423b.d() || l(eVar);
    }

    private boolean h(e eVar) {
        if (!this.f74423b.c('[')) {
            return false;
        }
        char cV = this.f74423b.v();
        if (cV != '\'' && cV != '\"') {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int iZ = this.f74423b.z() + 1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int i11 = 0;
        int i12 = iZ;
        while (true) {
            if (!this.f74423b.g(iZ)) {
                break;
            }
            char cA = this.f74423b.a(iZ);
            if (z11) {
                z11 = false;
            } else if ('\\' == cA) {
                z11 = true;
            } else if (cA != ']' || z12) {
                if (cA == cV) {
                    if (!z12 || z11) {
                        i12 = iZ + 1;
                        z13 = false;
                        z12 = true;
                    } else {
                        arrayList.add(x4.g.h(this.f74423b.G(i12, iZ).toString()));
                        z12 = false;
                        i11 = iZ;
                    }
                } else if (cA == ',') {
                    if (z13) {
                        c("Found empty property at index " + iZ);
                    }
                    z13 = true;
                }
            } else if (z13) {
                c("Found empty property at index " + iZ);
            }
            iZ++;
        }
        this.f74423b.E(this.f74423b.l(i11, ']') + 1);
        eVar.a(com.jayway.jsonpath.internal.path.d.f(arrayList, cV));
        return this.f74423b.d() || l(eVar);
    }

    private g i() {
        o();
        if (!d(this.f74423b.b()).booleanValue()) {
            throw new InvalidPathException("Path must start with '$' or '@'");
        }
        g gVarG = com.jayway.jsonpath.internal.path.d.g(this.f74423b.b());
        e eVarO = gVarG.o();
        if (this.f74423b.d()) {
            return gVarG;
        }
        this.f74423b.h(1);
        if (this.f74423b.b() != '.' && this.f74423b.b() != '[') {
            c("Illegal character at position " + this.f74423b.z() + " expected '.' or '[");
        }
        l(eVarO);
        return gVarG;
    }

    private boolean j(e eVar) {
        if (this.f74423b.c('.') && this.f74423b.r('.')) {
            eVar.a(com.jayway.jsonpath.internal.path.d.a());
            this.f74423b.h(2);
        } else {
            if (!this.f74423b.e()) {
                throw new InvalidPathException("Path must not end with a '.");
            }
            this.f74423b.h(1);
        }
        if (!this.f74423b.c('.')) {
            return l(eVar);
        }
        throw new InvalidPathException("Character '.' on position " + this.f74423b.z() + " is not valid.");
    }

    private boolean k(e eVar) {
        int iL;
        int i11;
        if (!this.f74423b.c('[') && !this.f74423b.x('?')) {
            return false;
        }
        int iZ = this.f74423b.z();
        int iK = this.f74423b.k('?');
        if (iK == -1 || (iL = this.f74423b.l(iK, '(')) == -1 || (i11 = this.f74423b.i(iL, true, true)) == -1 || !this.f74423b.y(i11, ']')) {
            return false;
        }
        int iL2 = this.f74423b.l(i11, ']') + 1;
        eVar.a(com.jayway.jsonpath.internal.path.d.e(y4.d.a(this.f74423b.G(iZ, iL2).toString())));
        this.f74423b.E(iL2);
        return this.f74423b.d() || l(eVar);
    }

    private boolean l(e eVar) {
        char cB = this.f74423b.b();
        if (cB == '*') {
            if (!p(eVar)) {
                if (!c("Could not parse token starting at position " + this.f74423b.z())) {
                    return false;
                }
            }
            return true;
        }
        if (cB == '.') {
            if (!j(eVar)) {
                if (!c("Could not parse token starting at position " + this.f74423b.z())) {
                    return false;
                }
            }
            return true;
        }
        if (cB != '[') {
            if (!n(eVar)) {
                if (!c("Could not parse token starting at position " + this.f74423b.z())) {
                    return false;
                }
            }
            return true;
        }
        if (!h(eVar) && !g(eVar) && !p(eVar) && !k(eVar) && !m(eVar)) {
            if (!c("Could not parse token starting at position " + this.f74423b.z() + ". Expected ?, ', 0-9, * ")) {
                return false;
            }
        }
        return true;
    }

    private boolean m(e eVar) {
        int iK;
        int iZ;
        int iS;
        if (!this.f74423b.c('[') || (iK = this.f74423b.k('?')) == -1) {
            return false;
        }
        char cW = this.f74423b.w(iK);
        if ((cW != ']' && cW != ',') || (iS = this.f74423b.s((iZ = this.f74423b.z() + 1), ']')) == -1) {
            return false;
        }
        String string = this.f74423b.G(iZ, iS).toString();
        String[] strArrSplit = string.split(SSLClient.COMMA);
        if (this.f74422a.size() < strArrSplit.length) {
            throw new InvalidPathException("Not enough predicates supplied for filter [" + string + "] at position " + this.f74423b.z());
        }
        ArrayList arrayList = new ArrayList();
        int length = strArrSplit.length;
        for (int i11 = 0; i11 < length; i11++) {
            String strTrim = strArrSplit[i11];
            if (strTrim != null) {
                strTrim = strTrim.trim();
            }
            if (!"?".equals(strTrim == null ? "" : strTrim)) {
                throw new InvalidPathException("Expected '?' but found " + strTrim);
            }
            arrayList.add(this.f74422a.pop());
        }
        eVar.a(com.jayway.jsonpath.internal.path.d.d(arrayList));
        this.f74423b.E(iS + 1);
        return this.f74423b.d() || l(eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        r3 = false;
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r5 != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        r5 = r9.f74423b.q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r3 == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        r8 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r9.f74423b.g(r8) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r9.f74423b.a(r8) == ')') goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        r9.f74423b.E(r5 + 1);
        r4 = f(r9.f74423b.G(r0, r5).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        r9.f74423b.E(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        r9.f74423b.E(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        r9.f74423b.E(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bc, code lost:
    
        r0 = r9.f74423b.G(r0, r5).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (r3 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c8, code lost:
    
        r10.a(com.jayway.jsonpath.internal.path.d.b(r0, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        r10.a(com.jayway.jsonpath.internal.path.d.h(r0, '\''));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        if (r9.f74423b.d() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e5, code lost:
    
        if (l(r10) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean n(d5.e r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.d.n(d5.e):boolean");
    }

    private void o() {
        while (this.f74423b.f() && e(this.f74423b.b())) {
            this.f74423b.h(1);
        }
    }

    private boolean p(e eVar) {
        boolean zC = this.f74423b.c('[');
        if (zC && !this.f74423b.x('*')) {
            return false;
        }
        if (!this.f74423b.c('*')) {
            x4.a aVar = this.f74423b;
            if (aVar.p(aVar.z() + 1)) {
                return false;
            }
        }
        if (zC) {
            int iK = this.f74423b.k('*');
            if (!this.f74423b.y(iK, ']')) {
                throw new InvalidPathException("Expected wildcard token to end with ']' on position " + iK + 1);
            }
            this.f74423b.E(this.f74423b.l(iK, ']') + 1);
        } else {
            this.f74423b.h(1);
        }
        eVar.a(com.jayway.jsonpath.internal.path.d.j());
        return this.f74423b.d() || l(eVar);
    }
}
