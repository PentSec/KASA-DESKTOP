package com.tplink.hellotp.features.device.quickresponse;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.device.quickresponse.InvertedTextProgressbar;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplink.hellotp.util.a0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.f;
import u7.h;
import u7.i;
import u7.r;

/* JADX INFO: compiled from: QuickResponseMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001LB'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\bJ\u0010KJ\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0006\u0010\u0014\u001a\u00020\nJ\u0006\u0010\u0015\u001a\u00020\nJ\u0010\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\bJ\u0010\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bR\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0016\u00104\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010)R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0016\u00108\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010)R\u0016\u0010;\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010F¨\u0006M"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpConstraintLayout;", "Lke/c;", "Lke/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lpf0/j;", "P", ExifInterface.LATITUDE_SOUTH, "O", "", "isInProgress", "v", "id", "setStateSuccess", "setOffDone", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "", "textStr", "setTextStr", "messageDuration", "setMessageDuration", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$c;", "callback", "setCallback", "d", "Z", "isAnimating", "e", "Ljava/lang/String;", "clickPlayAnim", "f", "clickStopAnim", "g", "Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$c;", "i", "I", "playBtnResId", "k", "stopBtnResId", "", "o", "F", "textSize", "p", "normalTextColor", "q", "playingTextColor", "r", "normalBackgroundResId", "s", "playingBackgroundResId", "Lcom/tplink/hellotp/ui/lottie/KasaLottieAnimationView;", "Lcom/tplink/hellotp/ui/lottie/KasaLottieAnimationView;", "btnPlay", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar;", "w", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar;", "tvNormal", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "x", "Lcom/github/rahatarmanahmed/cpv/CircularProgressView;", "progressView", "Landroid/animation/Animator$AnimatorListener;", "y", "Landroid/animation/Animator$AnimatorListener;", "startListener", "z", "stopListener", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class QuickResponseMessageView extends AbstractMvpConstraintLayout<ke.c, ke.b> implements ke.c {
    public Map<Integer, View> A;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimating;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String clickPlayAnim;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String clickStopAnim;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private c callback;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int playBtnResId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int stopBtnResId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float textSize;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int normalTextColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int playingTextColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int normalBackgroundResId;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int playingBackgroundResId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private KasaLottieAnimationView btnPlay;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private InvertedTextProgressbar tvNormal;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private CircularProgressView progressView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Animator.AnimatorListener startListener;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Animator.AnimatorListener stopListener;

    /* JADX INFO: compiled from: QuickResponseMessageView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            j.h(animator, "animator");
            KasaLottieAnimationView kasaLottieAnimationView = QuickResponseMessageView.this.btnPlay;
            InvertedTextProgressbar invertedTextProgressbar = null;
            if (kasaLottieAnimationView == null) {
                j.y("btnPlay");
                kasaLottieAnimationView = null;
            }
            kasaLottieAnimationView.setVisibility(4);
            InvertedTextProgressbar invertedTextProgressbar2 = QuickResponseMessageView.this.tvNormal;
            if (invertedTextProgressbar2 == null) {
                j.y("tvNormal");
            } else {
                invertedTextProgressbar = invertedTextProgressbar2;
            }
            invertedTextProgressbar.setState(InvertedTextProgressbar.State.Playing);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            j.h(animator, "animator");
        }
    }

    /* JADX INFO: compiled from: QuickResponseMessageView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            j.h(animator, "animator");
            InvertedTextProgressbar invertedTextProgressbar = QuickResponseMessageView.this.tvNormal;
            KasaLottieAnimationView kasaLottieAnimationView = null;
            if (invertedTextProgressbar == null) {
                j.y("tvNormal");
                invertedTextProgressbar = null;
            }
            invertedTextProgressbar.setState(InvertedTextProgressbar.State.Normal);
            KasaLottieAnimationView kasaLottieAnimationView2 = QuickResponseMessageView.this.btnPlay;
            if (kasaLottieAnimationView2 == null) {
                j.y("btnPlay");
            } else {
                kasaLottieAnimationView = kasaLottieAnimationView2;
            }
            kasaLottieAnimationView.setImageResource(QuickResponseMessageView.this.playBtnResId);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            j.h(animator, "animator");
        }
    }

    /* JADX INFO: compiled from: QuickResponseMessageView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$c;", "", "Lpf0/j;", "onAnimationEnd", "", "id", "setStateSuccess", "setOffDone", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void onAnimationEnd();

        void setOffDone();

        void setStateSuccess(int i11);
    }

    /* JADX INFO: compiled from: QuickResponseMessageView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/hellotp/features/device/quickresponse/QuickResponseMessageView$d", "Lcom/tplink/hellotp/features/device/quickresponse/InvertedTextProgressbar$a;", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements InvertedTextProgressbar.a {
        d() {
        }

        @Override // com.tplink.hellotp.features.device.quickresponse.InvertedTextProgressbar.a
        public void a() {
            KasaLottieAnimationView kasaLottieAnimationView = QuickResponseMessageView.this.btnPlay;
            KasaLottieAnimationView kasaLottieAnimationView2 = null;
            if (kasaLottieAnimationView == null) {
                j.y("btnPlay");
                kasaLottieAnimationView = null;
            }
            kasaLottieAnimationView.setVisibility(0);
            KasaLottieAnimationView kasaLottieAnimationView3 = QuickResponseMessageView.this.btnPlay;
            if (kasaLottieAnimationView3 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView3 = null;
            }
            kasaLottieAnimationView3.setAnimation(QuickResponseMessageView.this.clickStopAnim);
            KasaLottieAnimationView kasaLottieAnimationView4 = QuickResponseMessageView.this.btnPlay;
            if (kasaLottieAnimationView4 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView4 = null;
            }
            kasaLottieAnimationView4.r();
            KasaLottieAnimationView kasaLottieAnimationView5 = QuickResponseMessageView.this.btnPlay;
            if (kasaLottieAnimationView5 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView5 = null;
            }
            kasaLottieAnimationView5.d(QuickResponseMessageView.this.stopListener);
            KasaLottieAnimationView kasaLottieAnimationView6 = QuickResponseMessageView.this.btnPlay;
            if (kasaLottieAnimationView6 == null) {
                j.y("btnPlay");
            } else {
                kasaLottieAnimationView2 = kasaLottieAnimationView6;
            }
            kasaLottieAnimationView2.q();
            QuickResponseMessageView.this.isAnimating = false;
            c cVar = QuickResponseMessageView.this.callback;
            if (cVar != null) {
                cVar.onAnimationEnd();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickResponseMessageView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void P(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r.QuickResponseMessageView, i11, 0);
        j.g(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…         defStyleAttr, 0)");
        this.playBtnResId = typedArrayObtainStyledAttributes.getResourceId(r.QuickResponseMessageView_playBtnSrc, h.ic_btn_quick_response_play);
        this.stopBtnResId = typedArrayObtainStyledAttributes.getResourceId(r.QuickResponseMessageView_stopBtnSrc, h.ic_btn_quick_response_stop);
        this.textSize = typedArrayObtainStyledAttributes.getDimension(r.QuickResponseMessageView_normalTextSize, a0.a(14.0f, getContext()));
        int i12 = r.QuickResponseMessageView_normalTextColor;
        Resources resources = context.getResources();
        int i13 = f.black;
        this.normalTextColor = typedArrayObtainStyledAttributes.getColor(i12, resources.getColor(i13));
        this.playingTextColor = typedArrayObtainStyledAttributes.getColor(r.QuickResponseMessageView_playingTextColor, context.getResources().getColor(i13));
        this.normalBackgroundResId = typedArrayObtainStyledAttributes.getResourceId(r.QuickResponseMessageView_normalBackground, h.bg_quick_response_text_normal);
        this.playingBackgroundResId = typedArrayObtainStyledAttributes.getResourceId(r.QuickResponseMessageView_playingBackground, h.bg_quick_response_text_playing);
        this.clickPlayAnim = typedArrayObtainStyledAttributes.getString(r.QuickResponseMessageView_btnClickPlayAnimAssets);
        this.clickStopAnim = typedArrayObtainStyledAttributes.getString(r.QuickResponseMessageView_btnClickStopAnimAssets);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void S() {
        View.inflate(getContext(), u7.j.layout_quick_response_message, this);
        View viewFindViewById = findViewById(i.btn);
        j.g(viewFindViewById, "findViewById(R.id.btn)");
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) viewFindViewById;
        this.btnPlay = kasaLottieAnimationView;
        InvertedTextProgressbar invertedTextProgressbar = null;
        if (kasaLottieAnimationView == null) {
            j.y("btnPlay");
            kasaLottieAnimationView = null;
        }
        kasaLottieAnimationView.setImageResource(this.playBtnResId);
        View viewFindViewById2 = findViewById(i.text);
        j.g(viewFindViewById2, "findViewById(R.id.text)");
        this.tvNormal = (InvertedTextProgressbar) viewFindViewById2;
        Paint paint = new Paint();
        paint.setColor(this.normalTextColor);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(this.textSize);
        paint.setLinearText(true);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.LEFT);
        InvertedTextProgressbar invertedTextProgressbar2 = this.tvNormal;
        if (invertedTextProgressbar2 == null) {
            j.y("tvNormal");
            invertedTextProgressbar2 = null;
        }
        invertedTextProgressbar2.setTextPaint(paint);
        Paint paint2 = new Paint(paint);
        paint2.setColor(this.playingTextColor);
        InvertedTextProgressbar invertedTextProgressbar3 = this.tvNormal;
        if (invertedTextProgressbar3 == null) {
            j.y("tvNormal");
            invertedTextProgressbar3 = null;
        }
        invertedTextProgressbar3.setTextInvertedPaint(paint2);
        InvertedTextProgressbar invertedTextProgressbar4 = this.tvNormal;
        if (invertedTextProgressbar4 == null) {
            j.y("tvNormal");
            invertedTextProgressbar4 = null;
        }
        invertedTextProgressbar4.setBackgroundResource(this.normalBackgroundResId);
        InvertedTextProgressbar invertedTextProgressbar5 = this.tvNormal;
        if (invertedTextProgressbar5 == null) {
            j.y("tvNormal");
            invertedTextProgressbar5 = null;
        }
        invertedTextProgressbar5.setImageResource(this.playingBackgroundResId);
        InvertedTextProgressbar invertedTextProgressbar6 = this.tvNormal;
        if (invertedTextProgressbar6 == null) {
            j.y("tvNormal");
        } else {
            invertedTextProgressbar = invertedTextProgressbar6;
        }
        invertedTextProgressbar.setCallback(new d());
        View viewFindViewById3 = findViewById(i.progress_indicator);
        j.g(viewFindViewById3, "findViewById(R.id.progress_indicator)");
        this.progressView = (CircularProgressView) viewFindViewById3;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public ke.b i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new ke.f(aVarS);
    }

    public final void V() {
        if (this.isAnimating) {
            return;
        }
        InvertedTextProgressbar invertedTextProgressbar = this.tvNormal;
        KasaLottieAnimationView kasaLottieAnimationView = null;
        if (invertedTextProgressbar == null) {
            j.y("tvNormal");
            invertedTextProgressbar = null;
        }
        invertedTextProgressbar.setState(InvertedTextProgressbar.State.Start);
        KasaLottieAnimationView kasaLottieAnimationView2 = this.btnPlay;
        if (kasaLottieAnimationView2 == null) {
            j.y("btnPlay");
            kasaLottieAnimationView2 = null;
        }
        kasaLottieAnimationView2.setVisibility(0);
        KasaLottieAnimationView kasaLottieAnimationView3 = this.btnPlay;
        if (kasaLottieAnimationView3 == null) {
            j.y("btnPlay");
            kasaLottieAnimationView3 = null;
        }
        kasaLottieAnimationView3.setAnimation(this.clickPlayAnim);
        KasaLottieAnimationView kasaLottieAnimationView4 = this.btnPlay;
        if (kasaLottieAnimationView4 == null) {
            j.y("btnPlay");
            kasaLottieAnimationView4 = null;
        }
        kasaLottieAnimationView4.r();
        KasaLottieAnimationView kasaLottieAnimationView5 = this.btnPlay;
        if (kasaLottieAnimationView5 == null) {
            j.y("btnPlay");
            kasaLottieAnimationView5 = null;
        }
        kasaLottieAnimationView5.d(this.startListener);
        KasaLottieAnimationView kasaLottieAnimationView6 = this.btnPlay;
        if (kasaLottieAnimationView6 == null) {
            j.y("btnPlay");
        } else {
            kasaLottieAnimationView = kasaLottieAnimationView6;
        }
        kasaLottieAnimationView.q();
        this.isAnimating = true;
    }

    public final void W() {
        if (this.isAnimating) {
            InvertedTextProgressbar invertedTextProgressbar = this.tvNormal;
            KasaLottieAnimationView kasaLottieAnimationView = null;
            if (invertedTextProgressbar == null) {
                j.y("tvNormal");
                invertedTextProgressbar = null;
            }
            invertedTextProgressbar.setState(InvertedTextProgressbar.State.Stop);
            KasaLottieAnimationView kasaLottieAnimationView2 = this.btnPlay;
            if (kasaLottieAnimationView2 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView2 = null;
            }
            kasaLottieAnimationView2.setVisibility(0);
            KasaLottieAnimationView kasaLottieAnimationView3 = this.btnPlay;
            if (kasaLottieAnimationView3 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView3 = null;
            }
            kasaLottieAnimationView3.setImageResource(this.stopBtnResId);
            KasaLottieAnimationView kasaLottieAnimationView4 = this.btnPlay;
            if (kasaLottieAnimationView4 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView4 = null;
            }
            kasaLottieAnimationView4.setAnimation(this.clickStopAnim);
            KasaLottieAnimationView kasaLottieAnimationView5 = this.btnPlay;
            if (kasaLottieAnimationView5 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView5 = null;
            }
            kasaLottieAnimationView5.r();
            KasaLottieAnimationView kasaLottieAnimationView6 = this.btnPlay;
            if (kasaLottieAnimationView6 == null) {
                j.y("btnPlay");
                kasaLottieAnimationView6 = null;
            }
            kasaLottieAnimationView6.d(this.stopListener);
            KasaLottieAnimationView kasaLottieAnimationView7 = this.btnPlay;
            if (kasaLottieAnimationView7 == null) {
                j.y("btnPlay");
            } else {
                kasaLottieAnimationView = kasaLottieAnimationView7;
            }
            kasaLottieAnimationView.q();
            this.isAnimating = false;
        }
    }

    public final void setCallback(c cVar) {
        this.callback = cVar;
    }

    public final void setMessageDuration(int i11) {
        InvertedTextProgressbar invertedTextProgressbar = this.tvNormal;
        if (invertedTextProgressbar == null) {
            j.y("tvNormal");
            invertedTextProgressbar = null;
        }
        invertedTextProgressbar.setDurationMs(i11);
    }

    @Override // ke.c
    public void setOffDone() {
        c cVar = this.callback;
        if (cVar != null) {
            cVar.setOffDone();
        }
    }

    @Override // ke.c
    public void setStateSuccess(int i11) {
        c cVar = this.callback;
        if (cVar != null) {
            cVar.setStateSuccess(i11);
        }
    }

    public final void setTextStr(String str) {
        InvertedTextProgressbar invertedTextProgressbar = this.tvNormal;
        if (invertedTextProgressbar == null) {
            j.y("tvNormal");
            invertedTextProgressbar = null;
        }
        invertedTextProgressbar.setText(str);
    }

    @Override // ke.c
    public void v(boolean z11) {
        CircularProgressView circularProgressView = this.progressView;
        CircularProgressView circularProgressView2 = null;
        if (circularProgressView == null) {
            j.y("progressView");
            circularProgressView = null;
        }
        InvertedTextProgressbar invertedTextProgressbar = this.tvNormal;
        if (invertedTextProgressbar == null) {
            j.y("tvNormal");
            invertedTextProgressbar = null;
        }
        circularProgressView.setColor(invertedTextProgressbar.getState() == InvertedTextProgressbar.State.Normal ? this.normalTextColor : this.playingTextColor);
        CircularProgressView circularProgressView3 = this.progressView;
        if (circularProgressView3 == null) {
            j.y("progressView");
        } else {
            circularProgressView2 = circularProgressView3;
        }
        circularProgressView2.setVisibility(z11 ? 0 : 4);
        setClickable(!z11);
    }

    public View y(int i11) {
        Map<Integer, View> map = this.A;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickResponseMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickResponseMessageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.A = new LinkedHashMap();
        this.clickPlayAnim = "lottie/quickresponse/qrm_button_gray_shape_transition.json";
        this.clickStopAnim = "lottie/quickresponse/qrm_button_white_shape_transition.json";
        P(context, attributeSet, i11);
        S();
        this.startListener = new a();
        this.stopListener = new b();
    }

    public /* synthetic */ QuickResponseMessageView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
