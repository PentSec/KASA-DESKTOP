package z50;

import a60.c;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import b60.a;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.libtpcontrols.materialnormalcompat.seekbar.internal.Marker;

/* JADX INFO: compiled from: PopupIndicator.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowManager f93620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0821a f93622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.b f93623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f93624e = new int[2];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Point f93625f = new Point();

    /* JADX INFO: renamed from: z50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PopupIndicator.java */
    private class C0821a extends FrameLayout implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Marker f93626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93627b;

        public C0821a(Context context, AttributeSet attributeSet, int i11, String str) {
            super(context);
            Marker marker = new Marker(context, attributeSet, i11, str);
            this.f93626a = marker;
            addView(marker, new FrameLayout.LayoutParams(-2, -2, 51));
        }

        @Override // b60.a.b
        public void a() {
            if (a.this.f93623d != null) {
                a.this.f93623d.a();
            }
            a.this.e();
        }

        @Override // b60.a.b
        public void b() {
            if (a.this.f93623d != null) {
                a.this.f93623d.b();
            }
        }

        public void d(int i11, int i12) {
            this.f93626a.setColors(i11, i12);
        }

        public void e(int i11) {
            this.f93627b = i11;
            int measuredWidth = i11 - (this.f93626a.getMeasuredWidth() / 2);
            Marker marker = this.f93626a;
            marker.offsetLeftAndRight(measuredWidth - marker.getLeft());
            if (c.b(this)) {
                return;
            }
            invalidate();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            int measuredWidth = this.f93627b - (this.f93626a.getMeasuredWidth() / 2);
            Marker marker = this.f93626a;
            marker.layout(measuredWidth, 0, marker.getMeasuredWidth() + measuredWidth, this.f93626a.getMeasuredHeight());
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i11, int i12) {
            measureChildren(i11, i12);
            setMeasuredDimension(View.MeasureSpec.getSize(i11), this.f93626a.getMeasuredHeight());
        }
    }

    public a(Context context, AttributeSet attributeSet, int i11, String str) {
        this.f93620a = (WindowManager) context.getSystemService("window");
        this.f93622c = new C0821a(context, attributeSet, i11, str);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f93625f.set(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    private int b(int i11) {
        return (i11 & (-426521)) | 32768 | 8 | 16 | 512;
    }

    private WindowManager.LayoutParams c(IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.flags = b(layoutParams.flags);
        layoutParams.type = 1000;
        layoutParams.token = iBinder;
        layoutParams.softInputMode = 3;
        layoutParams.setTitle("DiscreteSeekBar Indicator:" + Integer.toHexString(hashCode()));
        return layoutParams;
    }

    private void f(WindowManager.LayoutParams layoutParams) {
        this.f93620a.addView(this.f93622c, layoutParams);
        this.f93622c.f93626a.d();
    }

    private void h() {
        this.f93622c.measure(View.MeasureSpec.makeMeasureSpec(this.f93625f.x, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f93625f.y, Integer.MIN_VALUE));
    }

    private void n(int i11) {
        this.f93622c.e(i11 + this.f93624e[0]);
    }

    private void o(View view, WindowManager.LayoutParams layoutParams, int i11) {
        h();
        int measuredHeight = this.f93622c.getMeasuredHeight();
        int paddingBottom = this.f93622c.f93626a.getPaddingBottom();
        view.getLocationInWindow(this.f93624e);
        layoutParams.x = 0;
        layoutParams.y = (this.f93624e[1] - measuredHeight) + i11 + paddingBottom;
        layoutParams.width = this.f93625f.x;
        layoutParams.height = measuredHeight;
    }

    public void d() {
        this.f93622c.f93626a.c();
    }

    public void e() {
        if (g()) {
            this.f93621b = false;
            this.f93620a.removeViewImmediate(this.f93622c);
        }
    }

    public boolean g() {
        return this.f93621b;
    }

    public void i(int i11) {
        if (g()) {
            n(i11);
        }
    }

    public void j(int i11, int i12) {
        this.f93622c.d(i11, i12);
    }

    public void k(a.b bVar) {
        this.f93623d = bVar;
    }

    public void l(CharSequence charSequence) {
        this.f93622c.f93626a.setValue(charSequence);
    }

    public void m(View view, Rect rect) {
        if (g()) {
            this.f93622c.f93626a.d();
            return;
        }
        IBinder windowToken = view.getWindowToken();
        if (windowToken != null) {
            WindowManager.LayoutParams layoutParamsC = c(windowToken);
            layoutParamsC.gravity = BadgeDrawable.TOP_START;
            o(view, layoutParamsC, rect.bottom);
            this.f93621b = true;
            n(rect.centerX());
            f(layoutParamsC);
        }
    }

    public void p(String str) {
        e();
        C0821a c0821a = this.f93622c;
        if (c0821a != null) {
            c0821a.f93626a.e(str);
        }
    }
}
