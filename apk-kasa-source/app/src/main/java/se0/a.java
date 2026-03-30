package se0;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: compiled from: FinishListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f88907a;

    public a(Activity activity) {
        this.f88907a = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        run();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        run();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f88907a.finish();
    }
}
