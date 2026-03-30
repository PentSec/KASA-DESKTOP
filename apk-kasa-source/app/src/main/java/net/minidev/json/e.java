package net.minidev.json;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import net.minidev.json.h;

/* JADX INFO: compiled from: JSONStyle.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f83433h = new e(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f83434i = new e(-1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f83435j = new e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.g f83440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h.g f83441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h.InterfaceC0622h f83442g;

    public e(int i11) {
        boolean z11 = (i11 & 1) == 0;
        this.f83436a = z11;
        boolean z12 = (i11 & 4) == 0;
        this.f83438c = z12;
        boolean z13 = (i11 & 2) == 0;
        this.f83437b = z13;
        this.f83439d = (i11 & 16) > 0;
        h.g gVar = (i11 & 8) > 0 ? h.f83449c : h.f83447a;
        if (z12) {
            this.f83441f = h.f83448b;
        } else {
            this.f83441f = gVar;
        }
        if (z11) {
            this.f83440e = h.f83448b;
        } else {
            this.f83440e = gVar;
        }
        if (z13) {
            this.f83442g = h.f83451e;
        } else {
            this.f83442g = h.f83450d;
        }
    }

    public void a(Appendable appendable) throws IOException {
        appendable.append(StringUtil.COMMA);
    }

    public void c(Appendable appendable) throws IOException {
        appendable.append('[');
    }

    public void d(Appendable appendable) throws IOException {
        appendable.append(']');
    }

    public void f(String str, Appendable appendable) {
        this.f83442g.a(str, appendable);
    }

    public boolean g() {
        return this.f83439d;
    }

    public boolean h(String str) {
        return this.f83440e.a(str);
    }

    public boolean i(String str) {
        return this.f83441f.a(str);
    }

    public void k(Appendable appendable) throws IOException {
        appendable.append(':');
    }

    public void m(Appendable appendable) throws IOException {
        appendable.append(StringUtil.COMMA);
    }

    public void n(Appendable appendable) throws IOException {
        appendable.append('{');
    }

    public void o(Appendable appendable) throws IOException {
        appendable.append('}');
    }

    public void p(Appendable appendable, String str) throws IOException {
        if (!i(str)) {
            appendable.append(str);
            return;
        }
        appendable.append(StringUtil.DOUBLE_QUOTE);
        g.c(str, appendable, this);
        appendable.append(StringUtil.DOUBLE_QUOTE);
    }

    public void b(Appendable appendable) throws IOException {
    }

    public void e(Appendable appendable) throws IOException {
    }

    public void j(Appendable appendable) throws IOException {
    }

    public void l(Appendable appendable) throws IOException {
    }
}
