package com.tplink.iot.dailysummary.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisHorizontalScrollView;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisScaleView;
import com.tplink.iot.databinding.LayoutSummaryTimeAxisBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import eq.SummaryPlayerThumbnail;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryTimeAxisLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0011'+B'\b\u0007\u0012\u0006\u0010G\u001a\u00020F\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H\u0012\b\b\u0002\u0010J\u001a\u00020\t¢\u0006\u0004\bK\u0010LJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J(\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004J\u0014\u0010\u001f\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0014\u0010\"\u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040 R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0016\u0010;\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0016\u0010?\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00106R*\u0010E\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006N"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout;", "Landroid/widget/FrameLayout;", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisHorizontalScrollView$a;", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView$b;", "", "currentTime", "Lpf0/j;", "g", "setTimeByPlayer", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "a", "x", "y", "oldX", "oldY", "onScrollChanged", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnTimeChangedListener", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "setSummaryDuration", "Ljava/util/LinkedList;", "Leq/b;", "thumbnailList", "setThumbnailList", "Ljava/util/ArrayList;", "splitPointList", "setClipSplitPointList", "Lcom/tplink/iot/databinding/LayoutSummaryTimeAxisBinding;", "Lcom/tplink/iot/databinding/LayoutSummaryTimeAxisBinding;", "mBinding", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisHorizontalScrollView;", "b", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisHorizontalScrollView;", "mScrollView", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView;", "c", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisScaleView;", "mScaleView", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "mHandler", "e", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout$b;", "mOnTimeChangedListener", "f", "Z", "mIsScrolling", "mToScrollByPlayer", "i", "J", "mCursorTime", "k", "mShowClipHighlight", "o", "mUserTouching", "p", "getPlayerCurrentTime", "()J", "setPlayerCurrentTime", "(J)V", "playerCurrentTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "r", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryTimeAxisLayout extends FrameLayout implements SummaryTimeAxisHorizontalScrollView.a, SummaryTimeAxisScaleView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private LayoutSummaryTimeAxisBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SummaryTimeAxisHorizontalScrollView mScrollView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SummaryTimeAxisScaleView mScaleView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Handler mHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b mOnTimeChangedListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsScrolling;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mToScrollByPlayer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long mCursorTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mShowClipHighlight;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mUserTouching;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long playerCurrentTime;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f25385q;

    /* JADX INFO: compiled from: SummaryTimeAxisLayout.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout$b;", "", "", "millisecond", "Lpf0/j;", "Lc", "d9", "", "isTouching", "x4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Lc(long j11);

        void d9(long j11);

        void x4(boolean z11);
    }

    /* JADX INFO: compiled from: SummaryTimeAxisLayout.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout$c;", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "Lpf0/j;", "handleMessage", "<init>", "(Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            j.h(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 0) {
                Object obj = msg.obj;
                j.f(obj, "null cannot be cast to non-null type kotlin.Pair<*, *>");
                Pair pair = (Pair) obj;
                Object first = pair.getFirst();
                Object second = pair.getSecond();
                if ((first instanceof Integer) && (second instanceof Long) && j.c(first, Integer.valueOf(SummaryTimeAxisLayout.this.mScrollView.getScrollX()))) {
                    removeCallbacksAndMessages(null);
                    b bVar = SummaryTimeAxisLayout.this.mOnTimeChangedListener;
                    if (bVar != null) {
                        bVar.d9(((Number) second).longValue());
                    }
                    SummaryTimeAxisLayout.this.mIsScrolling = false;
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SummaryTimeAxisLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(SummaryTimeAxisLayout this$0, int i11) {
        j.h(this$0, "this$0");
        this$0.mScrollView.scrollTo(i11, 0);
    }

    private final void g(long j11) {
        this.mCursorTime = j11;
        this.mScaleView.j(this.mShowClipHighlight, j11);
    }

    private final void setTimeByPlayer(long j11) {
        g(j11);
        if (this.mIsScrolling) {
            return;
        }
        int iH = this.mScaleView.h(this.mCursorTime);
        this.mToScrollByPlayer = true;
        if (iH != this.mScaleView.getScrollX()) {
            this.mScrollView.scrollTo(iH, 0);
        }
        Log.d("scroll", "setTimeByPlayer secount" + this.mCursorTime + "scroll x" + iH);
    }

    @Override // com.tplink.iot.dailysummary.widget.SummaryTimeAxisScaleView.b
    public void a() {
        final int iH = this.mScaleView.h(this.mCursorTime);
        if (iH != this.mScaleView.getScrollX()) {
            this.mToScrollByPlayer = true;
            this.mScrollView.post(new Runnable() { // from class: fq.c
                @Override // java.lang.Runnable
                public final void run() {
                    SummaryTimeAxisLayout.f(this.f76140a, iH);
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        b bVar;
        j.h(ev2, "ev");
        int action = ev2.getAction();
        if (action == 0) {
            this.mUserTouching = true;
        } else if (action == 1 || action == 3) {
            this.mUserTouching = false;
        }
        if (!this.mIsScrolling && (bVar = this.mOnTimeChangedListener) != null) {
            bVar.x4(this.mUserTouching);
        }
        return super.dispatchTouchEvent(ev2);
    }

    public final long getPlayerCurrentTime() {
        return this.playerCurrentTime;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != 0) {
            this.mScaleView.setBlankWidth(size / 2);
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View, com.tplink.iot.dailysummary.widget.SummaryTimeAxisHorizontalScrollView.a
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        this.mIsScrolling = true;
        g(this.mScaleView.g(i11));
        b bVar = this.mOnTimeChangedListener;
        if (bVar != null) {
            bVar.Lc(this.mCursorTime);
        }
        if (this.mToScrollByPlayer) {
            this.mToScrollByPlayer = false;
            this.mIsScrolling = false;
        } else {
            long j11 = this.mUserTouching ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 200;
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(0, new Pair(Integer.valueOf(i11), Long.valueOf(this.mCursorTime))), j11);
        }
    }

    public final void setClipSplitPointList(ArrayList<Long> splitPointList) {
        j.h(splitPointList, "splitPointList");
        this.mScaleView.setClipSplitPointList(splitPointList);
    }

    public final void setOnTimeChangedListener(b bVar) {
        if (bVar != null) {
            this.mOnTimeChangedListener = bVar;
        }
    }

    public final void setPlayerCurrentTime(long j11) {
        setTimeByPlayer(j11);
    }

    public final void setSummaryDuration(long j11) {
        this.mScaleView.setSummaryDuration(j11);
    }

    public final void setThumbnailList(LinkedList<SummaryPlayerThumbnail> thumbnailList) {
        j.h(thumbnailList, "thumbnailList");
        this.mScaleView.setThumbnailList(thumbnailList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SummaryTimeAxisLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryTimeAxisLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f25385q = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_summary_time_axis, this, true);
        LayoutSummaryTimeAxisBinding layoutSummaryTimeAxisBinding = (LayoutSummaryTimeAxisBinding) viewDataBindingInflate;
        SummaryTimeAxisHorizontalScrollView timeAxisScrollview = layoutSummaryTimeAxisBinding.f38139b;
        j.g(timeAxisScrollview, "timeAxisScrollview");
        this.mScrollView = timeAxisScrollview;
        SummaryTimeAxisScaleView timeAxisScaleview = layoutSummaryTimeAxisBinding.f38138a;
        j.g(timeAxisScaleview, "timeAxisScaleview");
        this.mScaleView = timeAxisScaleview;
        j.g(viewDataBindingInflate, "inflate<LayoutSummaryTim…meAxisScaleview\n        }");
        this.mBinding = layoutSummaryTimeAxisBinding;
        this.mHandler = new c();
        this.mScrollView.setScrollViewListener(this);
        this.mScaleView.setScaleViewListener(this);
    }

    public /* synthetic */ SummaryTimeAxisLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
