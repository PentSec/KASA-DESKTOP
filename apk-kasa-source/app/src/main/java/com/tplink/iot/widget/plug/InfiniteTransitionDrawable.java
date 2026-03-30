package com.tplink.iot.widget.plug;

import android.graphics.drawable.TransitionDrawable;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: InfiniteTransitionDrawable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/widget/plug/InfiniteTransitionDrawable;", "", "Lpf0/j;", "e", "c", "Landroid/graphics/drawable/TransitionDrawable;", "a", "Landroid/graphics/drawable/TransitionDrawable;", "transDrawable", "", "b", "J", "d", "()J", "setDuration", "(J)V", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lio/reactivex/disposables/b;", "Lio/reactivex/disposables/b;", "disposable", "<init>", "(Landroid/graphics/drawable/TransitionDrawable;J)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class InfiniteTransitionDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TransitionDrawable transDrawable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long duration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b disposable;

    public InfiniteTransitionDrawable(TransitionDrawable transDrawable, long j11) {
        kotlin.jvm.internal.j.h(transDrawable, "transDrawable");
        this.transDrawable = transDrawable;
        this.duration = j11;
        transDrawable.setCrossFadeEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void c() {
        this.transDrawable.resetTransition();
        io.reactivex.disposables.b bVar = this.disposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    public final void e() {
        this.transDrawable.startTransition((int) this.duration);
        q<Long> qVarO0 = q.e0(this.duration + 50, TimeUnit.MILLISECONDS).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.widget.plug.InfiniteTransitionDrawable$startAnimation$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.transDrawable.reverseTransition((int) this.this$0.getDuration());
            }
        };
        this.disposable = qVarO0.M0(new df0.g() { // from class: com.tplink.iot.widget.plug.h
            @Override // df0.g
            public final void accept(Object obj) {
                InfiniteTransitionDrawable.f(lVar, obj);
            }
        });
    }
}
