package com.gc.materialdesign.views;

import android.content.Context;
import android.util.AttributeSet;
import r6.a;
import r6.g;

/* JADX INFO: loaded from: classes.dex */
public class ProgressBarIndeterminateDeterminate extends ProgressBarDeterminate {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f3734p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f3735q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    g f3736r;

    public ProgressBarIndeterminateDeterminate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3734p = true;
        this.f3735q = true;
        post(new a());
    }

    private void b() {
        this.f3736r.cancel();
        t6.a.c(this.f3726k, 0.0f);
        this.f3735q = false;
    }

    @Override // com.gc.materialdesign.views.ProgressBarDeterminate
    public void setProgress(int i11) {
        if (this.f3734p) {
            this.f3734p = false;
        } else {
            b();
        }
        super.setProgress(i11);
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProgressBarIndeterminateDeterminate.this.setProgress(60);
            t6.a.c(ProgressBarIndeterminateDeterminate.this.f3726k, r0.getWidth() + (ProgressBarIndeterminateDeterminate.this.f3726k.getWidth() / 2));
            ProgressBarIndeterminateDeterminate progressBarIndeterminateDeterminate = ProgressBarIndeterminateDeterminate.this;
            progressBarIndeterminateDeterminate.f3736r = g.T(progressBarIndeterminateDeterminate.f3726k, "x", (-r1.getWidth()) / 2);
            ProgressBarIndeterminateDeterminate.this.f3736r.H(1200L);
            ProgressBarIndeterminateDeterminate.this.f3736r.d(new C0068a());
            ProgressBarIndeterminateDeterminate.this.f3736r.O();
        }

        /* JADX INFO: renamed from: com.gc.materialdesign.views.ProgressBarIndeterminateDeterminate$a$a, reason: collision with other inner class name */
        class C0068a implements a.InterfaceC0699a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f3738a = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f3739b = 1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f3740c = 1200;

            C0068a() {
            }

            @Override // r6.a.InterfaceC0699a
            public void c(r6.a aVar) {
                ProgressBarIndeterminateDeterminate progressBarIndeterminateDeterminate = ProgressBarIndeterminateDeterminate.this;
                if (progressBarIndeterminateDeterminate.f3735q) {
                    t6.a.c(progressBarIndeterminateDeterminate.f3726k, progressBarIndeterminateDeterminate.getWidth() + (ProgressBarIndeterminateDeterminate.this.f3726k.getWidth() / 2));
                    this.f3738a += this.f3739b;
                    ProgressBarIndeterminateDeterminate progressBarIndeterminateDeterminate2 = ProgressBarIndeterminateDeterminate.this;
                    progressBarIndeterminateDeterminate2.f3736r = g.T(progressBarIndeterminateDeterminate2.f3726k, "x", (-r0.getWidth()) / 2);
                    ProgressBarIndeterminateDeterminate.this.f3736r.H(this.f3740c / this.f3738a);
                    ProgressBarIndeterminateDeterminate.this.f3736r.d(this);
                    ProgressBarIndeterminateDeterminate.this.f3736r.O();
                    int i11 = this.f3738a;
                    if (i11 == 3 || i11 == 1) {
                        this.f3739b *= -1;
                    }
                }
            }

            @Override // r6.a.InterfaceC0699a
            public void a(r6.a aVar) {
            }

            @Override // r6.a.InterfaceC0699a
            public void b(r6.a aVar) {
            }

            @Override // r6.a.InterfaceC0699a
            public void d(r6.a aVar) {
            }
        }
    }
}
