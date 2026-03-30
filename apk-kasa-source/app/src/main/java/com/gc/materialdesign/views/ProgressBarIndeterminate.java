package com.gc.materialdesign.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import r6.a;
import r6.g;

/* JADX INFO: loaded from: classes.dex */
public class ProgressBarIndeterminate extends ProgressBarDeterminate {
    public ProgressBarIndeterminate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        post(new a());
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProgressBarIndeterminate.this.setProgress(60);
            ProgressBarIndeterminate.this.f3726k.startAnimation(AnimationUtils.loadAnimation(ProgressBarIndeterminate.this.getContext(), l1.a.progress_indeterminate_animation));
            g gVarT = g.T(ProgressBarIndeterminate.this.f3726k, "x", r0.getWidth());
            gVarT.H(1200L);
            gVarT.d(new C0067a());
            gVarT.O();
        }

        /* JADX INFO: renamed from: com.gc.materialdesign.views.ProgressBarIndeterminate$a$a, reason: collision with other inner class name */
        class C0067a implements a.InterfaceC0699a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f3730a = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f3731b = 1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f3732c = 1200;

            C0067a() {
            }

            @Override // r6.a.InterfaceC0699a
            public void c(r6.a aVar) {
                t6.a.c(ProgressBarIndeterminate.this.f3726k, (-r6.getWidth()) / 2);
                this.f3730a += this.f3731b;
                try {
                    g gVarT = g.T(ProgressBarIndeterminate.this.f3726k, "x", r0.getWidth());
                    gVarT.H(this.f3732c / this.f3730a);
                    gVarT.d(this);
                    gVarT.O();
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                int i11 = this.f3730a;
                if (i11 == 3 || i11 == 1) {
                    this.f3731b *= -1;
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
