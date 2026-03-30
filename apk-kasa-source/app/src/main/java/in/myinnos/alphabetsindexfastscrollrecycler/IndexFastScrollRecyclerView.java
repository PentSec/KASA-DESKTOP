package in.myinnos.alphabetsindexfastscrollrecycler;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class IndexFastScrollRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IndexFastScrollRecyclerSection f78688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GestureDetector f78689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f78691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f78692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f78693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f78694g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f78695i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f78696k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @ColorInt
    public int f78697o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @ColorInt
    public int f78698p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @ColorInt
    public int f78699q;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return super.onFling(motionEvent, motionEvent2, f11, f12);
        }
    }

    public IndexFastScrollRecyclerView(Context context) {
        super(context);
        this.f78688a = null;
        this.f78689b = null;
        this.f78690c = true;
        this.f78691d = 12;
        this.f78692e = 20.0f;
        this.f78693f = 5.0f;
        this.f78694g = 5;
        this.f78695i = 5;
        this.f78696k = 0.6f;
        this.f78697o = ViewCompat.MEASURED_STATE_MASK;
        this.f78698p = -1;
        this.f78699q = ViewCompat.MEASURED_STATE_MASK;
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        if (attributeSet != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ye0.a.IndexFastScrollRecyclerView, 0, 0)) != null) {
            try {
                this.f78691d = typedArrayObtainStyledAttributes.getInt(ye0.a.IndexFastScrollRecyclerView_setIndexTextSize, this.f78691d);
                this.f78692e = typedArrayObtainStyledAttributes.getFloat(ye0.a.IndexFastScrollRecyclerView_setIndexbarWidth, this.f78692e);
                this.f78693f = typedArrayObtainStyledAttributes.getFloat(ye0.a.IndexFastScrollRecyclerView_setIndexbarMargin, this.f78693f);
                this.f78694g = typedArrayObtainStyledAttributes.getInt(ye0.a.IndexFastScrollRecyclerView_setPreviewPadding, this.f78694g);
                this.f78695i = typedArrayObtainStyledAttributes.getInt(ye0.a.IndexFastScrollRecyclerView_setIndexBarCornerRadius, this.f78695i);
                this.f78696k = typedArrayObtainStyledAttributes.getFloat(ye0.a.IndexFastScrollRecyclerView_setIndexBarTransparentValue, this.f78696k);
                int i11 = ye0.a.IndexFastScrollRecyclerView_setIndexBarColor;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    this.f78697o = Color.parseColor(typedArrayObtainStyledAttributes.getString(i11));
                }
                int i12 = ye0.a.IndexFastScrollRecyclerView_setIndexBarTextColor;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    this.f78698p = Color.parseColor(typedArrayObtainStyledAttributes.getString(i12));
                }
                int i13 = ye0.a.IndexFastScrollRecyclerView_setIndexBarHighlightTextColor;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    this.f78699q = Color.parseColor(typedArrayObtainStyledAttributes.getString(i13));
                }
                int i14 = ye0.a.IndexFastScrollRecyclerView_setIndexBarColorRes;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    this.f78697o = typedArrayObtainStyledAttributes.getColor(i14, this.f78697o);
                }
                int i15 = ye0.a.IndexFastScrollRecyclerView_setIndexBarTextColorRes;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    this.f78698p = typedArrayObtainStyledAttributes.getColor(i15, this.f78698p);
                }
                if (typedArrayObtainStyledAttributes.hasValue(ye0.a.IndexFastScrollRecyclerView_setIndexBarHighlightTextColorRes)) {
                    this.f78699q = typedArrayObtainStyledAttributes.getColor(i13, this.f78699q);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f78688a = new IndexFastScrollRecyclerSection(context, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.f78688a;
        if (indexFastScrollRecyclerSection != null) {
            indexFastScrollRecyclerSection.d(canvas);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection;
        if (this.f78690c && (indexFastScrollRecyclerSection = this.f78688a) != null && indexFastScrollRecyclerSection.b(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.f78688a;
        if (indexFastScrollRecyclerSection != null) {
            indexFastScrollRecyclerSection.g(i11, i12, i13, i14);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f78690c) {
            IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.f78688a;
            if (indexFastScrollRecyclerSection != null && indexFastScrollRecyclerSection.h(motionEvent)) {
                return true;
            }
            if (this.f78689b == null) {
                this.f78689b = new GestureDetector(getContext(), new a());
            }
            this.f78689b.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.f78688a;
        if (indexFastScrollRecyclerSection != null) {
            indexFastScrollRecyclerSection.j(adapter);
        }
    }

    public void setIndexBarColor(String str) {
        this.f78688a.k(Color.parseColor(str));
    }

    public void setIndexBarCornerRadius(int i11) {
        this.f78688a.l(i11);
    }

    public void setIndexBarHighLateTextVisibility(boolean z11) {
        this.f78688a.n(z11);
    }

    public void setIndexBarTextColor(String str) {
        this.f78688a.o(Color.parseColor(str));
    }

    public void setIndexBarTransparentValue(float f11) {
        this.f78688a.p(f11);
    }

    public void setIndexBarVisibility(boolean z11) {
        this.f78688a.q(z11);
        this.f78690c = z11;
    }

    public void setIndexTextSize(int i11) {
        this.f78688a.r(i11);
    }

    public void setIndexbarHighLateTextColor(String str) {
        this.f78688a.m(Color.parseColor(str));
    }

    public void setIndexbarMargin(float f11) {
        this.f78688a.s(f11);
    }

    public void setIndexbarWidth(float f11) {
        this.f78688a.t(f11);
    }

    public void setPreviewPadding(int i11) {
        this.f78688a.u(i11);
    }

    public void setPreviewVisibility(boolean z11) {
        this.f78688a.v(z11);
    }

    public void setTypeface(Typeface typeface) {
        this.f78688a.w(typeface);
    }

    public void setIndexBarColor(@ColorRes int i11) {
        this.f78688a.k(getContext().getResources().getColor(i11));
    }

    public void setIndexBarTextColor(@ColorRes int i11) {
        this.f78688a.o(getContext().getResources().getColor(i11));
    }

    public void setIndexbarHighLateTextColor(@ColorRes int i11) {
        this.f78688a.m(getContext().getResources().getColor(i11));
    }

    public IndexFastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78688a = null;
        this.f78689b = null;
        this.f78690c = true;
        this.f78691d = 12;
        this.f78692e = 20.0f;
        this.f78693f = 5.0f;
        this.f78694g = 5;
        this.f78695i = 5;
        this.f78696k = 0.6f;
        this.f78697o = ViewCompat.MEASURED_STATE_MASK;
        this.f78698p = -1;
        this.f78699q = ViewCompat.MEASURED_STATE_MASK;
        a(context, attributeSet);
    }

    public IndexFastScrollRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f78688a = null;
        this.f78689b = null;
        this.f78690c = true;
        this.f78691d = 12;
        this.f78692e = 20.0f;
        this.f78693f = 5.0f;
        this.f78694g = 5;
        this.f78695i = 5;
        this.f78696k = 0.6f;
        this.f78697o = ViewCompat.MEASURED_STATE_MASK;
        this.f78698p = -1;
        this.f78699q = ViewCompat.MEASURED_STATE_MASK;
        a(context, attributeSet);
    }
}
