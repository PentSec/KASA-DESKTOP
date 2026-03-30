package wr;

import android.view.View;

/* JADX INFO: compiled from: OnClickListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0791a f92254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f92255b;

    /* JADX INFO: renamed from: wr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OnClickListener.java */
    public interface InterfaceC0791a {
        void a(int i11, View view);
    }

    public a(InterfaceC0791a interfaceC0791a, int i11) {
        this.f92254a = interfaceC0791a;
        this.f92255b = i11;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f92254a.a(this.f92255b, view);
    }
}
