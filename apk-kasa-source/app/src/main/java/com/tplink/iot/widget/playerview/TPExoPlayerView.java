package com.tplink.iot.widget.playerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.ui.PlayerView;
import df0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: TPExoPlayerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0002!\"B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0014J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/tplink/iot/widget/playerview/TPExoPlayerView;", "Lcom/google/android/exoplayer2/ui/PlayerView;", "Lcom/google/android/exoplayer2/i1$e;", "Lpf0/j;", "y0", "Lcom/google/android/exoplayer2/i1;", "player", "setPlayer", "onDetachedFromWindow", "Lcom/google/android/exoplayer2/u1;", "timeline", "", "reason", "f", "", "playWhenReady", "playbackState", "g0", "Lio/reactivex/disposables/b;", "Q", "Lio/reactivex/disposables/b;", "mTimerDisposable", ExifInterface.LONGITUDE_WEST, "Z", "mShowedControllerRecord", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "b1", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPExoPlayerView extends PlayerView implements i1.e {

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private io.reactivex.disposables.b mTimerDisposable;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean mShowedControllerRecord;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Map<Integer, View> f63393p0;

    /* JADX INFO: compiled from: TPExoPlayerView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/iot/widget/playerview/TPExoPlayerView$b;", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TPExoPlayerView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ b v0(TPExoPlayerView tPExoPlayerView) {
        tPExoPlayerView.getClass();
        return null;
    }

    private final void y0() {
        io.reactivex.disposables.b bVar = this.mTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        q<Long> qVarO0 = q.e0(300L, TimeUnit.MILLISECONDS).R0(jf0.a.d()).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.iot.widget.playerview.TPExoPlayerView$startTimer$1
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
                i1 player = this.this$0.getPlayer();
                if (player != null) {
                    TPExoPlayerView tPExoPlayerView = this.this$0;
                    boolean z11 = player.isPlaying() && player.getDuration() - player.getCurrentPosition() < 2000;
                    if (tPExoPlayerView.mShowedControllerRecord || !z11) {
                        return;
                    }
                    tPExoPlayerView.i0();
                    TPExoPlayerView.v0(tPExoPlayerView);
                    tPExoPlayerView.mShowedControllerRecord = true;
                }
            }
        };
        q<Long> qVarG = qVarO0.G(new g() { // from class: com.tplink.iot.widget.playerview.a
            @Override // df0.g
            public final void accept(Object obj) {
                TPExoPlayerView.z0(lVar, obj);
            }
        });
        final TPExoPlayerView$startTimer$2 tPExoPlayerView$startTimer$2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.widget.playerview.TPExoPlayerView$startTimer$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("startTimer failed: " + th2.getMessage());
                th2.printStackTrace();
            }
        };
        this.mTimerDisposable = qVarG.E(new g() { // from class: com.tplink.iot.widget.playerview.b
            @Override // df0.g
            public final void accept(Object obj) {
                TPExoPlayerView.A0(tPExoPlayerView$startTimer$2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
    public void f(u1 timeline, int i11) {
        j.h(timeline, "timeline");
        y0();
    }

    @Override // com.google.android.exoplayer2.i1.c
    public void g0(boolean z11, int i11) {
        if (i11 == 3) {
            this.mShowedControllerRecord = false;
        } else {
            if (i11 != 4) {
                return;
            }
            this.mShowedControllerRecord = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        io.reactivex.disposables.b bVar = this.mTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // com.google.android.exoplayer2.ui.PlayerView
    public void setPlayer(i1 i1Var) {
        super.setPlayer(i1Var);
        if (i1Var != null) {
            i1Var.V(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TPExoPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPExoPlayerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f63393p0 = new LinkedHashMap();
    }

    public /* synthetic */ TPExoPlayerView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
