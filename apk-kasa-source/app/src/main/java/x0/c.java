package x0;

import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BrvahAsyncDifferConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0004B'\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\u0004\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\t\u0010\r¨\u0006\u0011"}, d2 = {"Lx0/c;", ExifInterface.GPS_DIRECTION_TRUE, "", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "c", "()Ljava/util/concurrent/Executor;", "mainThreadExecutor", "b", "backgroundThreadExecutor", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffCallback", "<init>", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    private final Executor mainThreadExecutor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Executor backgroundThreadExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DiffUtil.ItemCallback<T> diffCallback;

    /* JADX INFO: compiled from: BrvahAsyncDifferConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0010*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u0011"}, d2 = {"Lx0/c$a;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lx0/c;", "a", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "mDiffCallback", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "mMainThreadExecutor", "c", "mBackgroundThreadExecutor", "<init>", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "d", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
    public static final class a<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Object f92425e = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Executor f92426f;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final DiffUtil.ItemCallback<T> mDiffCallback;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Executor mMainThreadExecutor;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private Executor mBackgroundThreadExecutor;

        public a(DiffUtil.ItemCallback<T> mDiffCallback) {
            j.h(mDiffCallback, "mDiffCallback");
            this.mDiffCallback = mDiffCallback;
        }

        public final c<T> a() {
            if (this.mBackgroundThreadExecutor == null) {
                synchronized (f92425e) {
                    if (f92426f == null) {
                        f92426f = Executors.newFixedThreadPool(2);
                    }
                    pf0.j jVar = pf0.j.f86523a;
                }
                this.mBackgroundThreadExecutor = f92426f;
            }
            Executor executor = this.mMainThreadExecutor;
            Executor executor2 = this.mBackgroundThreadExecutor;
            j.e(executor2);
            return new c<>(executor, executor2, this.mDiffCallback);
        }
    }

    public c(Executor executor, Executor backgroundThreadExecutor, DiffUtil.ItemCallback<T> diffCallback) {
        j.h(backgroundThreadExecutor, "backgroundThreadExecutor");
        j.h(diffCallback, "diffCallback");
        this.mainThreadExecutor = executor;
        this.backgroundThreadExecutor = backgroundThreadExecutor;
        this.diffCallback = diffCallback;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Executor getBackgroundThreadExecutor() {
        return this.backgroundThreadExecutor;
    }

    public final DiffUtil.ItemCallback<T> b() {
        return this.diffCallback;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Executor getMainThreadExecutor() {
        return this.mainThreadExecutor;
    }
}
