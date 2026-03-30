package x4;

import com.jayway.jsonpath.InvalidPathException;

/* JADX INFO: compiled from: CharacterIndex.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f92458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f92459b = 0;

    public a(CharSequence charSequence) {
        this.f92458a = charSequence;
    }

    public char A() {
        return B(this.f92459b);
    }

    public char B(int i11) {
        int iN = n(i11);
        if (iN == -1) {
            return ' ';
        }
        return a(iN);
    }

    public void C(char c11) {
        if (F().b() != c11) {
            throw new InvalidPathException(String.format("Expected character: %c", Character.valueOf(c11)));
        }
        h(1);
    }

    public void D(CharSequence charSequence) {
        F();
        if (!g((this.f92459b + charSequence.length()) - 1)) {
            throw new InvalidPathException(String.format("End of string reached while expecting: %s", charSequence));
        }
        int i11 = this.f92459b;
        if (!G(i11, charSequence.length() + i11).equals(charSequence)) {
            throw new InvalidPathException(String.format("Expected: %s", charSequence));
        }
        h(charSequence.length());
    }

    public int E(int i11) {
        this.f92459b = i11;
        return i11;
    }

    public a F() {
        while (f() && b() == ' ') {
            h(1);
        }
        return this;
    }

    public CharSequence G(int i11, int i12) {
        return this.f92458a.subSequence(i11, i12);
    }

    public char a(int i11) {
        return this.f92458a.charAt(i11);
    }

    public char b() {
        return this.f92458a.charAt(this.f92459b);
    }

    public boolean c(char c11) {
        return this.f92458a.charAt(this.f92459b) == c11;
    }

    public boolean d() {
        return this.f92459b >= this.f92458a.length() - 1;
    }

    public boolean e() {
        return g(this.f92459b + 1);
    }

    public boolean f() {
        return g(this.f92459b);
    }

    public boolean g(int i11) {
        return i11 >= 0 && i11 < this.f92458a.length();
    }

    public int h(int i11) {
        return E(this.f92459b + i11);
    }

    public int i(int i11, boolean z11, boolean z12) {
        return j(i11, '(', ')', z11, z12);
    }

    public int j(int i11, char c11, char c12, boolean z11, boolean z12) {
        char cA;
        if (a(i11) != c11) {
            throw new InvalidPathException("Expected " + c11 + " but found " + a(i11));
        }
        int i12 = 1;
        int i13 = i11 + 1;
        while (g(i13)) {
            if (z11 && ((cA = a(i13)) == '\'' || cA == '\"')) {
                int iU = u(i13, cA);
                if (iU == -1) {
                    throw new InvalidPathException("Could not find matching close quote for " + cA + " when parsing : " + ((Object) this.f92458a));
                }
                i13 = iU + 1;
            }
            if (z12 && a(i13) == '/') {
                int iU2 = u(i13, '/');
                if (iU2 == -1) {
                    throw new InvalidPathException("Could not find matching close for / when parsing regex in : " + ((Object) this.f92458a));
                }
                i13 = iU2 + 1;
            }
            if (a(i13) == c11) {
                i12++;
            }
            if (a(i13) == c12 && i12 - 1 == 0) {
                return i13;
            }
            i13++;
        }
        return -1;
    }

    public int k(char c11) {
        return l(this.f92459b, c11);
    }

    public int l(int i11, char c11) {
        do {
            i11++;
            if (p(i11)) {
                break;
            }
        } while (a(i11) == ' ');
        if (a(i11) == c11) {
            return i11;
        }
        return -1;
    }

    public int m() {
        return n(this.f92459b);
    }

    public int n(int i11) {
        do {
            i11--;
            if (p(i11)) {
                break;
            }
        } while (a(i11) == ' ');
        if (p(i11)) {
            return -1;
        }
        return i11;
    }

    public boolean o(int i11) {
        char cA = a(i11);
        return Character.isDigit(cA) || cA == '-' || cA == '.';
    }

    public boolean p(int i11) {
        return !g(i11);
    }

    public int q() {
        return this.f92458a.length();
    }

    public boolean r(char c11) {
        return g(this.f92459b + 1) && this.f92458a.charAt(this.f92459b + 1) == c11;
    }

    public int s(int i11, char c11) {
        while (!p(i11)) {
            if (a(i11) == c11) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public int t(char c11) {
        return u(this.f92459b, c11);
    }

    public String toString() {
        return this.f92458a.toString();
    }

    public int u(int i11, char c11) {
        boolean z11 = false;
        for (int i12 = i11 + 1; !p(i12); i12++) {
            if (z11) {
                z11 = false;
            } else if ('\\' == a(i12)) {
                z11 = true;
            } else if (c11 == a(i12) && !z11) {
                return i12;
            }
        }
        return -1;
    }

    public char v() {
        return w(this.f92459b);
    }

    public char w(int i11) {
        do {
            i11++;
            if (p(i11)) {
                break;
            }
        } while (a(i11) == ' ');
        if (p(i11)) {
            return ' ';
        }
        return a(i11);
    }

    public boolean x(char c11) {
        return y(this.f92459b, c11);
    }

    public boolean y(int i11, char c11) {
        int i12 = i11 + 1;
        while (!p(i12) && a(i12) == ' ') {
            i12++;
        }
        return !p(i12) && a(i12) == c11;
    }

    public int z() {
        return this.f92459b;
    }
}
