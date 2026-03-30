package com.chad.library.adapter.base.diff;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.diff.BrvahAsyncDiffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import x0.c;
import x0.d;

/* JADX INFO: compiled from: BrvahAsyncDiffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0010B'\u0012\u0010\u0010\u0012\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000f\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b&\u0010'J(\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J \u0010\r\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J$\u0010\u000e\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007R\u001e\u0010\u0012\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "newList", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "diffResult", "Ljava/lang/Runnable;", "commitCallback", "Lpf0/j;", "d", "", "previousList", "e", "f", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "a", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "Lx0/c;", "b", "Lx0/c;", "config", "Landroidx/recyclerview/widget/ListUpdateCallback;", "c", "Landroidx/recyclerview/widget/ListUpdateCallback;", "mUpdateCallback", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "mMainThreadExecutor", "sMainThreadExecutor", "Lx0/d;", "Ljava/util/List;", "mListeners", "", "g", "I", "mMaxScheduledGeneration", "<init>", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Lx0/c;)V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public final class BrvahAsyncDiffer<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final BaseQuickAdapter<T, ?> adapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c<T> config;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ListUpdateCallback mUpdateCallback;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Executor mMainThreadExecutor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Executor sMainThreadExecutor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<d<T>> mListeners;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mMaxScheduledGeneration;

    /* JADX INFO: compiled from: BrvahAsyncDiffer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer$a;", "Ljava/util/concurrent/Executor;", "Ljava/lang/Runnable;", "command", "Lpf0/j;", "execute", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "<init>", "()V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
    private static final class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Handler mHandler = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            j.h(command, "command");
            this.mHandler.post(command);
        }
    }

    public BrvahAsyncDiffer(BaseQuickAdapter<T, ?> adapter, c<T> config) {
        j.h(adapter, "adapter");
        j.h(config, "config");
        this.adapter = adapter;
        this.config = config;
        this.mUpdateCallback = new BrvahListUpdateCallback(adapter);
        Executor aVar = new a();
        this.sMainThreadExecutor = aVar;
        Executor mainThreadExecutor = config.getMainThreadExecutor();
        this.mMainThreadExecutor = mainThreadExecutor != null ? mainThreadExecutor : aVar;
        this.mListeners = new CopyOnWriteArrayList();
    }

    private final void d(List<T> list, DiffUtil.DiffResult diffResult, Runnable runnable) {
        List<? extends T> listZ = this.adapter.z();
        this.adapter.g0(list);
        diffResult.dispatchUpdatesTo(this.mUpdateCallback);
        e(listZ, runnable);
    }

    private final void e(List<? extends T> list, Runnable runnable) {
        Iterator<d<T>> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onCurrentListChanged(list, this.adapter.z());
        }
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final BrvahAsyncDiffer this$0, final List oldList, final List list, final int i11, final Runnable runnable) {
        j.h(this$0, "this$0");
        j.h(oldList, "$oldList");
        final DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.chad.library.adapter.base.diff.BrvahAsyncDiffer$submitList$1$result$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                Object obj = oldList.get(oldItemPosition);
                Object obj2 = list.get(newItemPosition);
                if (obj != null && obj2 != null) {
                    return ((BrvahAsyncDiffer) this$0).config.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                Object obj = oldList.get(oldItemPosition);
                Object obj2 = list.get(newItemPosition);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : ((BrvahAsyncDiffer) this$0).config.b().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public Object getChangePayload(int oldItemPosition, int newItemPosition) {
                Object obj = oldList.get(oldItemPosition);
                Object obj2 = list.get(newItemPosition);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return ((BrvahAsyncDiffer) this$0).config.b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* JADX INFO: renamed from: getNewListSize */
            public int getNewItemCount() {
                return list.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /* JADX INFO: renamed from: getOldListSize */
            public int getOldItemCount() {
                return oldList.size();
            }
        });
        j.g(diffResultCalculateDiff, "@JvmOverloads\n    fun su…        }\n        }\n    }");
        this$0.mMainThreadExecutor.execute(new Runnable() { // from class: x0.b
            @Override // java.lang.Runnable
            public final void run() {
                BrvahAsyncDiffer.h(this.f92416a, i11, list, diffResultCalculateDiff, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(BrvahAsyncDiffer this$0, int i11, List list, DiffUtil.DiffResult result, Runnable runnable) {
        j.h(this$0, "this$0");
        j.h(result, "$result");
        if (this$0.mMaxScheduledGeneration == i11) {
            this$0.d(list, result, runnable);
        }
    }

    public final void f(final List<T> list, final Runnable runnable) {
        final int i11 = this.mMaxScheduledGeneration + 1;
        this.mMaxScheduledGeneration = i11;
        if (list == this.adapter.z()) {
            if (runnable == null) {
                return;
            }
            runnable.run();
            return;
        }
        final List<? extends T> listZ = this.adapter.z();
        if (list == null) {
            int size = this.adapter.z().size();
            this.adapter.g0(new ArrayList());
            this.mUpdateCallback.onRemoved(0, size);
            e(listZ, runnable);
            return;
        }
        if (!this.adapter.z().isEmpty()) {
            this.config.getBackgroundThreadExecutor().execute(new Runnable() { // from class: x0.a
                @Override // java.lang.Runnable
                public final void run() {
                    BrvahAsyncDiffer.g(this.f92411a, listZ, list, i11, runnable);
                }
            });
            return;
        }
        this.adapter.g0(list);
        this.mUpdateCallback.onInserted(0, list.size());
        e(listZ, runnable);
    }
}
