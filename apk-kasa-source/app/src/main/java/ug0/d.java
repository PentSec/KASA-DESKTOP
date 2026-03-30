package ug0;

import net.minidev.json.parser.ParseException;
import wg0.f;

/* JADX INFO: compiled from: JSONParserString.java */
/* JADX INFO: loaded from: classes8.dex */
class d extends c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f90814x;

    public d(int i11) {
        super(i11);
    }

    @Override // ug0.b
    protected void f() {
        int i11 = this.f90800g + 1;
        this.f90800g = i11;
        if (i11 >= this.f90813w) {
            this.f90794a = (char) 26;
        } else {
            this.f90794a = this.f90814x.charAt(i11);
        }
    }

    @Override // ug0.b
    protected void k() throws ParseException {
        int i11 = this.f90800g + 1;
        this.f90800g = i11;
        if (i11 < this.f90813w) {
            this.f90794a = this.f90814x.charAt(i11);
        } else {
            this.f90794a = (char) 26;
            throw new ParseException(this.f90800g - 1, 3, "EOF");
        }
    }

    @Override // ug0.b
    protected void n() {
        int i11 = this.f90800g + 1;
        this.f90800g = i11;
        if (i11 >= this.f90813w) {
            this.f90794a = (char) 26;
        } else {
            this.f90794a = this.f90814x.charAt(i11);
        }
    }

    @Override // ug0.c
    protected void u(int i11, int i12) {
        this.f90799f = this.f90814x.substring(i11, i12);
    }

    @Override // ug0.c
    protected void v(int i11, int i12) {
        u(i11, i12);
        this.f90799f = this.f90799f.trim();
    }

    @Override // ug0.c
    protected int w(char c11, int i11) {
        return this.f90814x.indexOf(c11, i11);
    }

    public <T> T x(String str, f<T> fVar) throws ParseException {
        this.f90795b = fVar.f92111a;
        this.f90814x = str;
        this.f90813w = str.length();
        return (T) d(fVar);
    }
}
