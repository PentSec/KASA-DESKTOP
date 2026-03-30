package in.myinnos.alphabetsindexfastscrollrecycler;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.SectionIndexer;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class IndexFastScrollRecyclerSection extends RecyclerView.AdapterDataObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f78661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f78662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f78663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f78664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f78665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f78667g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RecyclerView f78670j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RectF f78673m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f78674n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f78675o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f78676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f78677q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f78679s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @ColorInt
    private int f78683w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @ColorInt
    private int f78684x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @ColorInt
    private int f78685y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f78686z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78668h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f78669i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SectionIndexer f78671k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String[] f78672l = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f78678r = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Typeface f78680t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Boolean f78681u = Boolean.TRUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Boolean f78682v = Boolean.FALSE;
    private int A = -1;

    @SuppressLint({"HandlerLeak"})
    private Handler B = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                IndexFastScrollRecyclerSection.this.f78670j.invalidate();
            }
        }
    }

    public IndexFastScrollRecyclerSection(Context context, IndexFastScrollRecyclerView indexFastScrollRecyclerView) {
        this.f78670j = null;
        this.f78674n = indexFastScrollRecyclerView.f78691d;
        this.f78675o = indexFastScrollRecyclerView.f78692e;
        this.f78676p = indexFastScrollRecyclerView.f78693f;
        this.f78677q = indexFastScrollRecyclerView.f78694g;
        this.f78679s = indexFastScrollRecyclerView.f78695i;
        this.f78683w = indexFastScrollRecyclerView.f78697o;
        this.f78684x = indexFastScrollRecyclerView.f78698p;
        this.f78685y = indexFastScrollRecyclerView.f78699q;
        this.f78686z = c(indexFastScrollRecyclerView.f78696k);
        this.f78664d = context.getResources().getDisplayMetrics().density;
        this.f78665e = context.getResources().getDisplayMetrics().scaledDensity;
        this.f78670j = indexFastScrollRecyclerView;
        j(indexFastScrollRecyclerView.getAdapter());
        float f11 = this.f78675o;
        float f12 = this.f78664d;
        this.f78661a = f11 * f12;
        this.f78662b = this.f78676p * f12;
        this.f78663c = this.f78677q * f12;
    }

    private int c(float f11) {
        return (int) (f11 * 255.0f);
    }

    private void e(long j11) {
        this.B.removeMessages(0);
        this.B.sendEmptyMessageAtTime(1, SystemClock.uptimeMillis() + j11);
    }

    private int f(float f11) {
        String[] strArr = this.f78672l;
        if (strArr == null || strArr.length == 0) {
            return 0;
        }
        RectF rectF = this.f78673m;
        float f12 = rectF.top;
        if (f11 < this.f78662b + f12) {
            return 0;
        }
        float fHeight = f12 + rectF.height();
        float f13 = this.f78662b;
        if (f11 >= fHeight - f13) {
            return this.f78672l.length - 1;
        }
        RectF rectF2 = this.f78673m;
        return (int) (((f11 - rectF2.top) - f13) / ((rectF2.height() - (this.f78662b * 2.0f)) / this.f78672l.length));
    }

    private void i() {
        try {
            int positionForSection = this.f78671k.getPositionForSection(this.f78668h);
            RecyclerView.LayoutManager layoutManager = this.f78670j.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(positionForSection, 0);
            } else {
                layoutManager.scrollToPosition(positionForSection);
            }
        } catch (Exception unused) {
            Log.d("INDEX_BAR", "Data size returns null");
        }
    }

    public boolean b(float f11, float f12) {
        RectF rectF = this.f78673m;
        if (f11 >= rectF.left) {
            float f13 = rectF.top;
            if (f12 >= f13 && f12 <= f13 + rectF.height()) {
                return true;
            }
        }
        return false;
    }

    public void d(Canvas canvas) {
        int i11;
        if (this.f78681u.booleanValue()) {
            Paint paint = new Paint();
            paint.setColor(this.f78683w);
            paint.setAlpha(this.f78686z);
            paint.setAntiAlias(true);
            RectF rectF = this.f78673m;
            int i12 = this.f78679s;
            float f11 = this.f78664d;
            canvas.drawRoundRect(rectF, i12 * f11, i12 * f11, paint);
            String[] strArr = this.f78672l;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            if (this.f78678r && (i11 = this.f78668h) >= 0 && strArr[i11] != "") {
                Paint paint2 = new Paint();
                paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
                paint2.setAlpha(96);
                paint2.setAntiAlias(true);
                paint2.setShadowLayer(3.0f, 0.0f, 0.0f, Color.argb(64, 0, 0, 0));
                Paint paint3 = new Paint();
                paint3.setColor(-1);
                paint3.setAntiAlias(true);
                paint3.setTextSize(this.f78665e * 50.0f);
                paint3.setTypeface(this.f78680t);
                float fMeasureText = paint3.measureText(this.f78672l[this.f78668h]);
                float fDescent = ((this.f78663c * 2.0f) + paint3.descent()) - paint3.ascent();
                int i13 = this.f78666f;
                int i14 = this.f78667g;
                RectF rectF2 = new RectF((i13 - fDescent) / 2.0f, (i14 - fDescent) / 2.0f, ((i13 - fDescent) / 2.0f) + fDescent, ((i14 - fDescent) / 2.0f) + fDescent);
                float f12 = this.f78664d;
                canvas.drawRoundRect(rectF2, f12 * 5.0f, f12 * 5.0f, paint2);
                canvas.drawText(this.f78672l[this.f78668h], (rectF2.left + ((fDescent - fMeasureText) / 2.0f)) - 1.0f, ((rectF2.top + this.f78663c) - paint3.ascent()) + 1.0f, paint3);
                e(300L);
            }
            Paint paint4 = new Paint();
            paint4.setColor(this.f78684x);
            paint4.setAntiAlias(true);
            paint4.setTextSize(this.f78674n * this.f78665e);
            paint4.setTypeface(this.f78680t);
            float fHeight = (this.f78673m.height() - (this.f78662b * 2.0f)) / this.f78672l.length;
            float fDescent2 = (fHeight - (paint4.descent() - paint4.ascent())) / 2.0f;
            for (int i15 = 0; i15 < this.f78672l.length; i15++) {
                if (this.f78682v.booleanValue()) {
                    int i16 = this.f78668h;
                    if (i16 <= -1 || i15 != i16) {
                        paint4.setTypeface(this.f78680t);
                        paint4.setTextSize(this.f78674n * this.f78665e);
                        paint4.setColor(this.f78684x);
                    } else {
                        paint4.setTypeface(Typeface.create(this.f78680t, 1));
                        paint4.setTextSize((this.f78674n + 3) * this.f78665e);
                        paint4.setColor(this.f78685y);
                    }
                    float fMeasureText2 = (this.f78661a - paint4.measureText(this.f78672l[i15])) / 2.0f;
                    String str = this.f78672l[i15];
                    RectF rectF3 = this.f78673m;
                    canvas.drawText(str, rectF3.left + fMeasureText2, (((rectF3.top + this.f78662b) + (i15 * fHeight)) + fDescent2) - paint4.ascent(), paint4);
                } else {
                    float fMeasureText3 = (this.f78661a - paint4.measureText(this.f78672l[i15])) / 2.0f;
                    String str2 = this.f78672l[i15];
                    RectF rectF4 = this.f78673m;
                    canvas.drawText(str2, rectF4.left + fMeasureText3, (((rectF4.top + this.f78662b) + (i15 * fHeight)) + fDescent2) - paint4.ascent(), paint4);
                }
            }
        }
    }

    public void g(int i11, int i12, int i13, int i14) {
        this.f78666f = i11;
        this.f78667g = i12;
        float f11 = i11;
        float f12 = this.f78662b;
        this.f78673m = new RectF((f11 - f12) - this.f78661a, f12, f11 - f12, i12 - f12);
    }

    public boolean h(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.f78669i) {
                    if (b(motionEvent.getX(), motionEvent.getY())) {
                        this.f78668h = f(motionEvent.getY());
                        i();
                    }
                    return true;
                }
            } else if (this.f78669i) {
                this.f78669i = false;
                this.f78668h = -1;
            }
        } else if (b(motionEvent.getX(), motionEvent.getY())) {
            this.f78669i = true;
            this.f78668h = f(motionEvent.getY());
            i();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(RecyclerView.Adapter adapter) {
        if (adapter instanceof SectionIndexer) {
            adapter.registerAdapterDataObserver(this);
            SectionIndexer sectionIndexer = (SectionIndexer) adapter;
            this.f78671k = sectionIndexer;
            this.f78672l = (String[]) sectionIndexer.getSections();
        }
    }

    public void k(@ColorInt int i11) {
        this.f78683w = i11;
    }

    public void l(int i11) {
        this.f78679s = i11;
    }

    public void m(@ColorInt int i11) {
        this.f78685y = i11;
    }

    public void n(boolean z11) {
        this.f78682v = Boolean.valueOf(z11);
    }

    public void o(@ColorInt int i11) {
        this.f78684x = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onChanged() {
        super.onChanged();
        this.f78672l = (String[]) this.f78671k.getSections();
    }

    public void p(float f11) {
        this.f78686z = c(f11);
    }

    public void q(boolean z11) {
        this.f78681u = Boolean.valueOf(z11);
    }

    public void r(int i11) {
        this.f78674n = i11;
    }

    public void s(float f11) {
        this.f78662b = f11;
    }

    public void t(float f11) {
        this.f78661a = f11;
    }

    public void u(int i11) {
        this.f78677q = i11;
    }

    public void v(boolean z11) {
        this.f78678r = z11;
    }

    public void w(Typeface typeface) {
        this.f78680t = typeface;
    }
}
