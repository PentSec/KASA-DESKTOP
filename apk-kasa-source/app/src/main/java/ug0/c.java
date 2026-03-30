package ug0;

import java.io.IOException;
import net.minidev.json.parser.ParseException;

/* JADX INFO: compiled from: JSONParserMemory.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class c extends b {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f90813w;

    public c(int i11) {
        super(i11);
    }

    @Override // ug0.b
    protected void j(boolean[] zArr) throws IOException {
        int i11 = this.f90800g;
        s(zArr);
        v(i11, this.f90800g);
    }

    @Override // ug0.b
    protected Object l(boolean[] zArr) throws ParseException, IOException {
        int i11 = this.f90800g;
        f();
        r();
        char c11 = this.f90794a;
        if (c11 != '.' && c11 != 'E' && c11 != 'e') {
            t();
            char c12 = this.f90794a;
            if (c12 < 0 || c12 >= '~' || zArr[c12] || c12 == 26) {
                v(i11, this.f90800g);
                return e(this.f90799f);
            }
            s(zArr);
            v(i11, this.f90800g);
            if (this.f90803j) {
                return this.f90799f;
            }
            throw new ParseException(this.f90800g, 1, this.f90799f);
        }
        if (c11 == '.') {
            f();
            r();
        }
        char c13 = this.f90794a;
        if (c13 != 'E' && c13 != 'e') {
            t();
            char c14 = this.f90794a;
            if (c14 < 0 || c14 >= '~' || zArr[c14] || c14 == 26) {
                v(i11, this.f90800g);
                return c();
            }
            s(zArr);
            v(i11, this.f90800g);
            if (this.f90803j) {
                return this.f90799f;
            }
            throw new ParseException(this.f90800g, 1, this.f90799f);
        }
        this.f90797d.a('E');
        f();
        char c15 = this.f90794a;
        if (c15 != '+' && c15 != '-' && (c15 < '0' || c15 > '9')) {
            s(zArr);
            v(i11, this.f90800g);
            if (!this.f90803j) {
                throw new ParseException(this.f90800g, 1, this.f90799f);
            }
            if (!this.f90801h) {
                b();
            }
            return this.f90799f;
        }
        this.f90797d.a(c15);
        f();
        r();
        t();
        char c16 = this.f90794a;
        if (c16 < 0 || c16 >= '~' || zArr[c16] || c16 == 26) {
            v(i11, this.f90800g);
            return c();
        }
        s(zArr);
        v(i11, this.f90800g);
        if (this.f90803j) {
            return this.f90799f;
        }
        throw new ParseException(this.f90800g, 1, this.f90799f);
    }

    @Override // ug0.b
    protected void o() throws ParseException, IOException {
        if (!this.f90804k && this.f90794a == '\'') {
            if (!this.f90803j) {
                throw new ParseException(this.f90800g, 0, Character.valueOf(this.f90794a));
            }
            j(b.f90789r);
            return;
        }
        int iW = w(this.f90794a, this.f90800g + 1);
        if (iW == -1) {
            throw new ParseException(this.f90813w, 3, null);
        }
        u(this.f90800g + 1, iW);
        if (this.f90799f.indexOf(92) != -1) {
            this.f90797d.b();
            p();
        } else {
            a();
            this.f90800g = iW;
            f();
        }
    }

    protected abstract void u(int i11, int i12);

    protected abstract void v(int i11, int i12);

    protected abstract int w(char c11, int i11);
}
