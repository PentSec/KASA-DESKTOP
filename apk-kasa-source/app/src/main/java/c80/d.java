package c80;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Pat.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<e> f1766l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1767m;

    public int a() {
        return this.f1763i & 1;
    }

    public int b() {
        return this.f1765k & 255;
    }

    public int c() {
        return this.f1758d & 3;
    }

    public int d() {
        return this.f1761g & 3;
    }

    public int e() {
        return this.f1759e & 4095;
    }

    public int f() {
        return this.f1764j & 255;
    }

    public int g() {
        return this.f1756b & 1;
    }

    public int h() {
        return this.f1755a & 255;
    }

    public int i() {
        return this.f1760f & 65535;
    }

    public int j() {
        return this.f1762h & 31;
    }

    public int k() {
        return this.f1757c & 1;
    }

    public void l(int crc32) {
        this.f1767m = crc32 & (-1);
    }

    public void m(int currentNextIndicator) {
        this.f1763i = currentNextIndicator & 1;
    }

    public void n(int lastSectionNumber) {
        this.f1765k = lastSectionNumber & 255;
    }

    public void o(List<e> program) {
        this.f1766l = program;
    }

    public void p(int reserved1) {
        this.f1758d = reserved1 & 3;
    }

    public void q(int reserved2) {
        this.f1761g = reserved2 & 3;
    }

    public void r(int sectionLength) {
        this.f1759e = sectionLength & 4095;
    }

    public void s(int sectionNumber) {
        this.f1764j = sectionNumber & 255;
    }

    public void t(int sectionSyntaxIndicator) {
        this.f1756b = sectionSyntaxIndicator & 1;
    }

    public void u(int tableId) {
        this.f1755a = tableId & 255;
    }

    public void v(int transportStreamId) {
        this.f1760f = transportStreamId & 65535;
    }

    public void w(int versionNumber) {
        this.f1762h = versionNumber & 31;
    }

    public void x(int zero) {
        this.f1757c = zero & 1;
    }
}
