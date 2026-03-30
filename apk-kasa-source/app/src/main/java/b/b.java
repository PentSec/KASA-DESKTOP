package b;

import android.view.View;

/* JADX INFO: compiled from: DebouncingOnClickListener.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f907a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Runnable f908b = new Runnable() { // from class: b.a
        @Override // java.lang.Runnable
        public final void run() {
            b.f907a = true;
        }
    };

    public abstract void b(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (f907a) {
            f907a = false;
            view.post(f908b);
            b(view);
        }
    }
}
