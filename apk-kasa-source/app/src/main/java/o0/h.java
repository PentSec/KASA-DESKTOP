package o0;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: PreloadTarget.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<Z> extends c<Z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f83757e = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.i f83758d;

    /* JADX INFO: compiled from: PreloadTarget.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((h) message.obj).a();
            return true;
        }
    }

    private h(com.bumptech.glide.i iVar, int i11, int i12) {
        super(i11, i12);
        this.f83758d = iVar;
    }

    public static <Z> h<Z> c(com.bumptech.glide.i iVar, int i11, int i12) {
        return new h<>(iVar, i11, i12);
    }

    void a() {
        this.f83758d.m(this);
    }

    @Override // o0.k
    public void h(@NonNull Z z11, @Nullable p0.d<? super Z> dVar) {
        f83757e.obtainMessage(1, this).sendToTarget();
    }

    @Override // o0.k
    public void b(@Nullable Drawable drawable) {
    }
}
