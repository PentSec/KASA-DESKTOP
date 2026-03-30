package com.tplink.iot.view.ipcamera.sound;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.res.ResourcesCompat;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class AutoProgressView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f54846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f54847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ObjectAnimator f54848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f54849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f54850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54852g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54853i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f54854k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f54855o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f54856p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f54857q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f54858r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final View f54859s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final TextView f54860v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final TextView f54861w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f54862x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ViewOutlineProvider f54863y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Animator.AnimatorListener f54864z;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, (int) ((AutoProgressView.this.getWidth() / AutoProgressView.this.f54846a) * AutoProgressView.this.f54847b), AutoProgressView.this.getHeight());
        }
    }

    public interface c {
        void a();

        void onAnimationEnd();
    }

    public AutoProgressView(Context context) {
        this(context, null);
    }

    public static int f(Context context, float f11) {
        return (int) ((f11 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void setProgress(float f11) {
        this.f54847b = f11;
        this.f54860v.setClipToOutline(true);
        this.f54860v.setOutlineProvider(this.f54863y);
        this.f54860v.setVisibility(0);
    }

    public void e() {
        if (this.f54848c.isRunning()) {
            this.f54848c.cancel();
        }
        this.f54860v.setVisibility(4);
        invalidate();
    }

    public void g(int i11) {
        e();
        this.f54847b = 0.0f;
        float f11 = i11 / 40.0f;
        this.f54846a = f11;
        this.f54860v.setClipToOutline(true);
        this.f54848c.setTarget(this);
        this.f54848c.setPropertyName(NotificationCompat.CATEGORY_PROGRESS);
        this.f54848c.setFloatValues(0.0f, f11);
        this.f54848c.addListener(this.f54864z);
        this.f54848c.setDuration(i11);
        this.f54848c.start();
    }

    public c getAnimListener() {
        return this.f54862x;
    }

    public void setAnimListener(c cVar) {
        this.f54862x = cVar;
    }

    public void setBackgroundTextColor(int i11) {
        this.f54861w.setTextColor(i11);
    }

    public void setForegroundTextColor(int i11) {
        this.f54860v.setTextColor(i11);
    }

    public void setText(String str) {
        this.f54849d = str;
        this.f54861w.setText(str);
        this.f54860v.setText(this.f54849d);
    }

    public AutoProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f54846a = 100.0f;
        this.f54863y = new a();
        this.f54864z = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.AutoProgressView);
        this.f54849d = typedArrayObtainStyledAttributes.getString(7);
        this.f54850e = typedArrayObtainStyledAttributes.getDimension(0, f(context, 14.0f));
        this.f54851f = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f54852g = typedArrayObtainStyledAttributes.getColor(4, -16776961);
        this.f54853i = typedArrayObtainStyledAttributes.getColor(2, -16776961);
        this.f54854k = typedArrayObtainStyledAttributes.getColor(6, -16776961);
        this.f54855o = typedArrayObtainStyledAttributes.getResourceId(3, 2131236016);
        this.f54856p = typedArrayObtainStyledAttributes.getResourceId(5, 2131236016);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.item_auto_progress, (ViewGroup) this, true);
        this.f54859s = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_foreground);
        this.f54860v = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_background);
        this.f54861w = textView2;
        textView2.setText(this.f54849d);
        textView2.setTextSize(f(context, this.f54850e));
        textView2.setTextColor(this.f54853i);
        textView2.setBackgroundColor(this.f54851f);
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), this.f54855o, null);
        this.f54857q = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.f54857q.getMinimumHeight());
            textView2.setCompoundDrawables(this.f54857q, null, null, null);
        }
        textView.setText(this.f54849d);
        textView.setTextSize(f(context, this.f54850e));
        textView.setTextColor(this.f54854k);
        textView.setBackgroundColor(this.f54852g);
        Drawable drawable2 = ResourcesCompat.getDrawable(getResources(), this.f54856p, null);
        this.f54858r = drawable2;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), this.f54858r.getMinimumHeight());
            textView.setCompoundDrawables(this.f54858r, null, null, null);
        }
        textView.setVisibility(4);
        this.f54848c = new ObjectAnimator();
    }

    public void setProgress(float f11, float f12) {
        this.f54846a = f12;
        setProgress(f11);
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AutoProgressView.this.f54860v.setVisibility(4);
            AutoProgressView.this.invalidate();
            if (AutoProgressView.this.f54862x != null) {
                AutoProgressView.this.f54862x.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (AutoProgressView.this.f54862x != null) {
                AutoProgressView.this.f54862x.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
