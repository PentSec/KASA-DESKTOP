package com.tplink.hellotp.ui.tab.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.hellotp.ui.tab.impl.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@ViewPager.DecorView
public class CustomizableTabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final Pools.Pool<e> f22857i1 = new Pools.SynchronizedPool(16);

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int[] f22858p1 = {R.attr.colorPrimary};
    private c A;
    private final ArrayList<c> B;
    private c H;
    private com.tplink.hellotp.ui.tab.impl.b I;
    ViewPager L;
    private PagerAdapter M;
    private DataSetObserver P;
    private TabLayoutOnPageChangeListener Q;
    private b W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<e> f22859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f22860b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final Pools.Pool<f> f22861b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SlidingTabStrip f22862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f22863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f22864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f22865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f22866g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f22867i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ColorStateList f22868k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f22869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f22870p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f22871p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f22872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f22873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f22874s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f22875v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f22876w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f22877x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f22878y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f22879z;

    /* JADX INFO: Access modifiers changed from: protected */
    public class SlidingTabStrip extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Paint f22881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f22882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f22883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f22884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f22885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.tplink.hellotp.ui.tab.impl.b f22886g;

        class a implements b.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f22888a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f22889b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f22890c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f22891d;

            a(int i11, int i12, int i13, int i14) {
                this.f22888a = i11;
                this.f22889b = i12;
                this.f22890c = i13;
                this.f22891d = i14;
            }

            @Override // com.tplink.hellotp.ui.tab.impl.b.e
            public void a(com.tplink.hellotp.ui.tab.impl.b bVar) {
                float fD = bVar.d();
                SlidingTabStrip.this.d(com.tplink.hellotp.ui.tab.impl.a.a(this.f22888a, this.f22889b, fD), com.tplink.hellotp.ui.tab.impl.a.a(this.f22890c, this.f22891d, fD));
            }
        }

        class b extends b.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f22893a;

            b(int i11) {
                this.f22893a = i11;
            }

            @Override // com.tplink.hellotp.ui.tab.impl.b.c
            public void a(com.tplink.hellotp.ui.tab.impl.b bVar) {
                SlidingTabStrip slidingTabStrip = SlidingTabStrip.this;
                slidingTabStrip.f22882c = this.f22893a;
                slidingTabStrip.f22883d = 0.0f;
            }
        }

        protected SlidingTabStrip(Context context) {
            super(context);
            this.f22882c = -1;
            this.f22884e = -1;
            this.f22885f = -1;
            setWillNotDraw(false);
            this.f22881b = new Paint();
        }

        private void f() {
            int left;
            int right;
            View childAt = getChildAt(this.f22882c);
            if (childAt == null || childAt.getWidth() <= 0) {
                left = -1;
                right = -1;
            } else {
                left = childAt.getLeft();
                right = childAt.getRight();
                if (this.f22883d > 0.0f && this.f22882c < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f22882c + 1);
                    float left2 = this.f22883d * childAt2.getLeft();
                    float f11 = this.f22883d;
                    left = (int) (left2 + ((1.0f - f11) * left));
                    right = (int) ((f11 * childAt2.getRight()) + ((1.0f - this.f22883d) * right));
                }
            }
            d(left, right);
        }

        void a(int i11, int i12) {
            int i13;
            int i14;
            com.tplink.hellotp.ui.tab.impl.b bVar = this.f22886g;
            if (bVar != null && bVar.g()) {
                this.f22886g.c();
            }
            boolean z11 = ViewCompat.getLayoutDirection(this) == 1;
            View childAt = getChildAt(i11);
            if (childAt == null) {
                f();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (Math.abs(i11 - this.f22882c) <= 1) {
                i13 = this.f22884e;
                i14 = this.f22885f;
            } else {
                int iT = CustomizableTabLayout.this.t(24);
                i13 = (i11 >= this.f22882c ? !z11 : z11) ? left - iT : iT + right;
                i14 = i13;
            }
            if (i13 == left && i14 == right) {
                return;
            }
            com.tplink.hellotp.ui.tab.impl.b bVarA = com.tplink.hellotp.ui.tab.impl.d.a();
            this.f22886g = bVarA;
            bVarA.k(com.tplink.hellotp.ui.tab.impl.a.f22923b);
            bVarA.h(i12);
            bVarA.i(0.0f, 1.0f);
            bVarA.b(new a(i13, left, i14, right));
            bVarA.a(new b(i11));
            bVarA.l();
        }

        boolean b() {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (getChildAt(i11).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        protected void c(Canvas canvas) {
            int i11 = this.f22884e;
            if (i11 < 0 || this.f22885f <= i11) {
                return;
            }
            canvas.drawRect(i11, getHeight() - this.f22880a, this.f22885f, getHeight(), this.f22881b);
        }

        void d(int i11, int i12) {
            if (i11 == this.f22884e && i12 == this.f22885f) {
                return;
            }
            this.f22884e = i11;
            this.f22885f = i12;
            ViewCompat.postInvalidateOnAnimation(this);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            c(canvas);
        }

        void e(int i11, float f11) {
            com.tplink.hellotp.ui.tab.impl.b bVar = this.f22886g;
            if (bVar != null && bVar.g()) {
                this.f22886g.c();
            }
            this.f22882c = i11;
            this.f22883d = f11;
            f();
        }

        float getIndicatorPosition() {
            return this.f22882c + this.f22883d;
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            super.onLayout(z11, i11, i12, i13, i14);
            com.tplink.hellotp.ui.tab.impl.b bVar = this.f22886g;
            if (bVar == null || !bVar.g()) {
                f();
                return;
            }
            this.f22886g.c();
            a(this.f22882c, Math.round((1.0f - this.f22886g.d()) * this.f22886g.f()));
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            if (View.MeasureSpec.getMode(i11) != 1073741824) {
                return;
            }
            CustomizableTabLayout customizableTabLayout = CustomizableTabLayout.this;
            boolean z11 = true;
            if (customizableTabLayout.f22879z == 1 && customizableTabLayout.f22878y == 1) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (CustomizableTabLayout.this.t(16) * 2)) {
                    boolean z12 = false;
                    for (int i14 = 0; i14 < childCount; i14++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i14).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z12 = true;
                        }
                    }
                    z11 = z12;
                } else {
                    CustomizableTabLayout customizableTabLayout2 = CustomizableTabLayout.this;
                    customizableTabLayout2.f22878y = 0;
                    customizableTabLayout2.I(false);
                }
                if (z11) {
                    super.onMeasure(i11, i12);
                }
            }
        }

        void setSelectedIndicatorColor(int i11) {
            if (this.f22881b.getColor() != i11) {
                this.f22881b.setColor(i11);
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        void setSelectedIndicatorHeight(int i11) {
            if (this.f22880a != i11) {
                this.f22880a = i11;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
    }

    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<CustomizableTabLayout> f22895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f22897c;

        public TabLayoutOnPageChangeListener(CustomizableTabLayout customizableTabLayout) {
            this.f22895a = new WeakReference<>(customizableTabLayout);
        }

        void a() {
            this.f22897c = 0;
            this.f22896b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            this.f22896b = this.f22897c;
            this.f22897c = i11;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
            CustomizableTabLayout customizableTabLayout = this.f22895a.get();
            if (customizableTabLayout != null) {
                int i13 = this.f22897c;
                customizableTabLayout.E(i11, f11, i13 != 2 || this.f22896b == 1, (i13 == 2 && this.f22896b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            CustomizableTabLayout customizableTabLayout = this.f22895a.get();
            if (customizableTabLayout == null || customizableTabLayout.getSelectedTabPosition() == i11 || i11 >= customizableTabLayout.getTabCount()) {
                return;
            }
            int i12 = this.f22897c;
            customizableTabLayout.C(customizableTabLayout.v(i11), i12 == 0 || (i12 == 2 && this.f22896b == 0));
        }
    }

    class a implements b.e {
        a() {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.e
        public void a(com.tplink.hellotp.ui.tab.impl.b bVar) {
            CustomizableTabLayout.this.scrollTo(bVar.e(), 0);
        }
    }

    private class b implements ViewPager.OnAdapterChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f22899a;

        b() {
        }

        void a(boolean z11) {
            this.f22899a = z11;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2) {
            CustomizableTabLayout customizableTabLayout = CustomizableTabLayout.this;
            if (customizableTabLayout.L == viewPager) {
                customizableTabLayout.D(pagerAdapter2, this.f22899a);
            }
        }
    }

    public interface c {
        void G6(e eVar);

        void U9(e eVar);

        void n7(e eVar);
    }

    private class d extends DataSetObserver {
        d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CustomizableTabLayout.this.x();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CustomizableTabLayout.this.x();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f22902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Drawable f22903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f22904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f22905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f22906e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f22907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        CustomizableTabLayout f22908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f f22909h;

        e() {
        }

        @Nullable
        public CharSequence a() {
            return this.f22905d;
        }

        @Nullable
        public View b() {
            return this.f22907f;
        }

        @Nullable
        public Drawable c() {
            return this.f22903b;
        }

        public int d() {
            return this.f22906e;
        }

        @Nullable
        public CharSequence e() {
            return this.f22904c;
        }

        public boolean f() {
            CustomizableTabLayout customizableTabLayout = this.f22908g;
            if (customizableTabLayout != null) {
                return customizableTabLayout.getSelectedTabPosition() == this.f22906e;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void g() {
            this.f22908g = null;
            this.f22909h = null;
            this.f22902a = null;
            this.f22903b = null;
            this.f22904c = null;
            this.f22905d = null;
            this.f22906e = -1;
            this.f22907f = null;
        }

        public void h() {
            CustomizableTabLayout customizableTabLayout = this.f22908g;
            if (customizableTabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            customizableTabLayout.B(this);
        }

        @NonNull
        public e i(@Nullable CharSequence charSequence) {
            this.f22905d = charSequence;
            o();
            return this;
        }

        @NonNull
        public e j(@LayoutRes int i11) {
            return k(LayoutInflater.from(this.f22909h.getContext()).inflate(i11, (ViewGroup) this.f22909h, false));
        }

        @NonNull
        public e k(@Nullable View view) {
            this.f22907f = view;
            o();
            return this;
        }

        @NonNull
        public e l(@Nullable Drawable drawable) {
            this.f22903b = drawable;
            o();
            return this;
        }

        void m(int i11) {
            this.f22906e = i11;
        }

        @NonNull
        public e n(@Nullable CharSequence charSequence) {
            this.f22904c = charSequence;
            o();
            return this;
        }

        void o() {
            f fVar = this.f22909h;
            if (fVar != null) {
                fVar.e();
            }
        }
    }

    class f extends LinearLayout implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f22910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f22911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f22912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View f22913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f22914e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ImageView f22915f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22916g;

        public f(Context context) {
            super(context);
            this.f22916g = 2;
            int i11 = CustomizableTabLayout.this.f22872q;
            if (i11 != 0) {
                ViewCompat.setBackground(this, AppCompatResources.getDrawable(context, i11));
            }
            ViewCompat.setPaddingRelative(this, CustomizableTabLayout.this.f22863d, CustomizableTabLayout.this.f22864e, CustomizableTabLayout.this.f22865f, CustomizableTabLayout.this.f22866g);
            setGravity(17);
            setOrientation(1);
            setClickable(true);
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
        }

        private void a(TextView textView) {
            me.grantland.widget.a.e(textView).o(1);
        }

        private float b(Layout layout, int i11, float f11) {
            return layout.getLineWidth(i11) * (f11 / layout.getPaint().getTextSize());
        }

        private void f(@Nullable TextView textView, @Nullable ImageView imageView) {
            e eVar = this.f22910a;
            Drawable drawableC = eVar != null ? eVar.c() : null;
            e eVar2 = this.f22910a;
            CharSequence charSequenceE = eVar2 != null ? eVar2.e() : null;
            e eVar3 = this.f22910a;
            CharSequence charSequenceA = eVar3 != null ? eVar3.a() : null;
            if (imageView != null) {
                if (drawableC != null) {
                    imageView.setImageDrawable(drawableC);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
                imageView.setContentDescription(charSequenceA);
            }
            boolean z11 = !TextUtils.isEmpty(charSequenceE);
            if (textView != null) {
                if (z11) {
                    textView.setText(charSequenceE);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
                textView.setContentDescription(charSequenceA);
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iT = (z11 && imageView.getVisibility() == 0) ? CustomizableTabLayout.this.t(8) : 0;
                if (iT != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iT;
                    imageView.requestLayout();
                }
            }
            if (!z11 && !TextUtils.isEmpty(charSequenceA)) {
                setOnLongClickListener(this);
            } else {
                setOnLongClickListener(null);
                setLongClickable(false);
            }
        }

        void c() {
            d(null);
            setSelected(false);
        }

        void d(@Nullable e eVar) {
            if (eVar != this.f22910a) {
                this.f22910a = eVar;
                e();
            }
        }

        final void e() {
            e eVar = this.f22910a;
            View viewB = eVar != null ? eVar.b() : null;
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f22913d = viewB;
                TextView textView = this.f22911b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f22912c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f22912c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewB.findViewById(android.R.id.text1);
                this.f22914e = textView2;
                if (textView2 != null) {
                    this.f22916g = TextViewCompat.getMaxLines(textView2);
                }
                this.f22915f = (ImageView) viewB.findViewById(android.R.id.icon);
            } else {
                View view = this.f22913d;
                if (view != null) {
                    removeView(view);
                    this.f22913d = null;
                }
                this.f22914e = null;
                this.f22915f = null;
            }
            boolean z11 = false;
            if (this.f22913d == null) {
                if (this.f22912c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.google.android.material.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f22912c = imageView2;
                }
                if (this.f22911b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.google.android.material.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    a(textView3);
                    addView(textView3);
                    this.f22911b = textView3;
                    this.f22916g = TextViewCompat.getMaxLines(textView3);
                }
                TextViewCompat.setTextAppearance(this.f22911b, CustomizableTabLayout.this.f22867i);
                ColorStateList colorStateList = CustomizableTabLayout.this.f22868k;
                if (colorStateList != null) {
                    this.f22911b.setTextColor(colorStateList);
                }
                f(this.f22911b, this.f22912c);
            } else {
                TextView textView4 = this.f22914e;
                if (textView4 != null || this.f22915f != null) {
                    f(textView4, this.f22915f);
                }
            }
            if (eVar != null && eVar.f()) {
                z11 = true;
            }
            setSelected(z11);
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            int[] iArr = new int[2];
            Rect rect = new Rect();
            getLocationOnScreen(iArr);
            getWindowVisibleDisplayFrame(rect);
            Context context = getContext();
            int width = getWidth();
            int height = getHeight();
            int i11 = iArr[1] + (height / 2);
            int i12 = iArr[0] + (width / 2);
            if (ViewCompat.getLayoutDirection(view) == 0) {
                i12 = context.getResources().getDisplayMetrics().widthPixels - i12;
            }
            Toast toastMakeText = Toast.makeText(context, this.f22910a.a(), 0);
            if (i11 < rect.height()) {
                toastMakeText.setGravity(BadgeDrawable.TOP_END, i12, (iArr[1] + height) - rect.top);
            } else {
                toastMakeText.setGravity(81, 0, height);
            }
            toastMakeText.show();
            return true;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i11, int i12) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            int tabMaxWidth = CustomizableTabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i11 = View.MeasureSpec.makeMeasureSpec(CustomizableTabLayout.this.f22873r, Integer.MIN_VALUE);
            }
            super.onMeasure(i11, i12);
            if (this.f22911b != null) {
                getResources();
                float f11 = CustomizableTabLayout.this.f22869o;
                int i13 = this.f22916g;
                ImageView imageView = this.f22912c;
                boolean z11 = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f22911b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f11 = CustomizableTabLayout.this.f22870p;
                    }
                } else {
                    i13 = 1;
                }
                float textSize = this.f22911b.getTextSize();
                int lineCount = this.f22911b.getLineCount();
                int maxLines = TextViewCompat.getMaxLines(this.f22911b);
                if (f11 != textSize || (maxLines >= 0 && i13 != maxLines)) {
                    if (CustomizableTabLayout.this.f22879z == 1 && f11 > textSize && lineCount == 1 && ((layout = this.f22911b.getLayout()) == null || b(layout, 0, f11) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z11 = false;
                    }
                    if (z11) {
                        this.f22911b.setTextSize(0, f11);
                        this.f22911b.setMaxLines(i13);
                        super.onMeasure(i11, i12);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f22910a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f22910a.h();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z11) {
            isSelected();
            super.setSelected(z11);
            TextView textView = this.f22911b;
            if (textView != null) {
                textView.setSelected(z11);
            }
            ImageView imageView = this.f22912c;
            if (imageView != null) {
                imageView.setSelected(z11);
            }
            View view = this.f22913d;
            if (view != null) {
                view.setSelected(z11);
            }
        }
    }

    public CustomizableTabLayout(Context context) {
        this(context, null);
    }

    private void A(int i11) {
        f fVar = (f) this.f22862c.getChildAt(i11);
        this.f22862c.removeViewAt(i11);
        if (fVar != null) {
            fVar.c();
            this.f22861b1.release(fVar);
        }
        requestLayout();
    }

    private void F(@Nullable ViewPager viewPager, boolean z11, boolean z12) {
        ViewPager viewPager2 = this.L;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.Q;
            if (tabLayoutOnPageChangeListener != null) {
                viewPager2.removeOnPageChangeListener(tabLayoutOnPageChangeListener);
            }
            b bVar = this.W;
            if (bVar != null) {
                this.L.removeOnAdapterChangeListener(bVar);
            }
        }
        c cVar = this.H;
        if (cVar != null) {
            z(cVar);
            this.H = null;
        }
        if (viewPager != null) {
            this.L = viewPager;
            if (this.Q == null) {
                this.Q = new TabLayoutOnPageChangeListener(this);
            }
            this.Q.a();
            viewPager.addOnPageChangeListener(this.Q);
            g gVar = new g(viewPager);
            this.H = gVar;
            a(gVar);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                D(adapter, z11);
            }
            if (this.W == null) {
                this.W = new b();
            }
            this.W.a(z11);
            viewPager.addOnAdapterChangeListener(this.W);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.L = null;
            D(null, false);
        }
        this.f22871p0 = z12;
    }

    private void G() {
        int size = this.f22859a.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f22859a.get(i11).o();
        }
    }

    private void H(LinearLayout.LayoutParams layoutParams) {
        if (this.f22879z == 1 && this.f22878y == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    private void e(@NonNull TabItem tabItem) {
        e eVarW = w();
        CharSequence charSequence = tabItem.f22919a;
        if (charSequence != null) {
            eVarW.n(charSequence);
        }
        Drawable drawable = tabItem.f22920b;
        if (drawable != null) {
            eVarW.l(drawable);
        }
        int i11 = tabItem.f22921c;
        if (i11 != 0) {
            eVarW.j(i11);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            eVarW.i(tabItem.getContentDescription());
        }
        b(eVarW);
    }

    private void f(e eVar) {
        this.f22862c.addView(eVar.f22909h, eVar.d(), n());
    }

    private void g(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        e((TabItem) view);
    }

    private int getDefaultHeight() {
        int size = this.f22859a.size();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                e eVar = this.f22859a.get(i11);
                if (eVar != null && eVar.c() != null && !TextUtils.isEmpty(eVar.e())) {
                    z11 = true;
                    break;
                }
                i11++;
            } else {
                break;
            }
        }
        return z11 ? 72 : 48;
    }

    private float getScrollPosition() {
        return this.f22862c.getIndicatorPosition();
    }

    private int getTabMinWidth() {
        int i11 = this.f22874s;
        if (i11 != -1) {
            return i11;
        }
        if (this.f22879z == 0) {
            return this.f22876w;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f22862c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h(int i11) {
        if (i11 == -1) {
            return;
        }
        if (getWindowToken() == null || !ViewCompat.isLaidOut(this) || this.f22862c.b()) {
            setScrollPosition(i11, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iJ = j(i11, 0.0f);
        if (scrollX != iJ) {
            u();
            this.I.j(scrollX, iJ);
            this.I.l();
        }
        this.f22862c.a(i11, 300);
    }

    private void i() {
        ViewCompat.setPaddingRelative(this.f22862c, this.f22879z == 0 ? Math.max(0, this.f22877x - this.f22863d) : 0, 0, 0, 0);
        int i11 = this.f22879z;
        if (i11 == 0) {
            this.f22862c.setGravity(GravityCompat.START);
        } else if (i11 == 1) {
            this.f22862c.setGravity(1);
        }
        I(true);
    }

    private int j(int i11, float f11) {
        if (this.f22879z != 0) {
            return 0;
        }
        View childAt = this.f22862c.getChildAt(i11);
        int i12 = i11 + 1;
        View childAt2 = i12 < this.f22862c.getChildCount() ? this.f22862c.getChildAt(i12) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f11);
        return ViewCompat.getLayoutDirection(this) == 0 ? left + i13 : left - i13;
    }

    static void k(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f22858p1);
        boolean z11 = !typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (z11) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }

    private void l(e eVar, int i11) {
        eVar.m(i11);
        this.f22859a.add(i11, eVar);
        int size = this.f22859a.size();
        while (true) {
            i11++;
            if (i11 >= size) {
                return;
            } else {
                this.f22859a.get(i11).m(i11);
            }
        }
    }

    private static ColorStateList m(int i11, int i12) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i12, i11});
    }

    private LinearLayout.LayoutParams n() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        H(layoutParams);
        return layoutParams;
    }

    private f p(@NonNull e eVar) {
        Pools.Pool<f> pool = this.f22861b1;
        f fVarAcquire = pool != null ? pool.acquire() : null;
        if (fVarAcquire == null) {
            fVarAcquire = new f(getContext());
        }
        fVarAcquire.d(eVar);
        fVarAcquire.setFocusable(true);
        fVarAcquire.setMinimumWidth(getTabMinWidth());
        return fVarAcquire;
    }

    private void q(@NonNull e eVar) {
        for (int size = this.B.size() - 1; size >= 0; size--) {
            this.B.get(size).U9(eVar);
        }
    }

    private void r(@NonNull e eVar) {
        for (int size = this.B.size() - 1; size >= 0; size--) {
            this.B.get(size).G6(eVar);
        }
    }

    private void s(@NonNull e eVar) {
        for (int size = this.B.size() - 1; size >= 0; size--) {
            this.B.get(size).n7(eVar);
        }
    }

    private void setSelectedTabView(int i11) {
        int childCount = this.f22862c.getChildCount();
        if (i11 < childCount) {
            int i12 = 0;
            while (i12 < childCount) {
                this.f22862c.getChildAt(i12).setSelected(i12 == i11);
                i12++;
            }
        }
    }

    private void u() {
        if (this.I == null) {
            com.tplink.hellotp.ui.tab.impl.b bVarA = com.tplink.hellotp.ui.tab.impl.d.a();
            this.I = bVarA;
            bVarA.k(com.tplink.hellotp.ui.tab.impl.a.f22923b);
            this.I.h(300);
            this.I.b(new a());
        }
    }

    void B(e eVar) {
        C(eVar, true);
    }

    void C(e eVar, boolean z11) {
        e eVar2 = this.f22860b;
        if (eVar2 == eVar) {
            if (eVar2 != null) {
                q(eVar);
                h(eVar.d());
                return;
            }
            return;
        }
        int iD = eVar != null ? eVar.d() : -1;
        if (z11) {
            if ((eVar2 == null || eVar2.d() == -1) && iD != -1) {
                setScrollPosition(iD, 0.0f, true);
            } else {
                h(iD);
            }
            if (iD != -1) {
                setSelectedTabView(iD);
            }
        }
        if (eVar2 != null) {
            s(eVar2);
        }
        this.f22860b = eVar;
        if (eVar != null) {
            r(eVar);
        }
    }

    void D(@Nullable PagerAdapter pagerAdapter, boolean z11) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.M;
        if (pagerAdapter2 != null && (dataSetObserver = this.P) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.M = pagerAdapter;
        if (z11 && pagerAdapter != null) {
            if (this.P == null) {
                this.P = new d();
            }
            pagerAdapter.registerDataSetObserver(this.P);
        }
        x();
    }

    void E(int i11, float f11, boolean z11, boolean z12) {
        int iRound = Math.round(i11 + f11);
        if (iRound < 0 || iRound >= this.f22862c.getChildCount()) {
            return;
        }
        if (z12) {
            this.f22862c.e(i11, f11);
        }
        com.tplink.hellotp.ui.tab.impl.b bVar = this.I;
        if (bVar != null && bVar.g()) {
            this.I.c();
        }
        scrollTo(j(i11, f11), 0);
        if (z11) {
            setSelectedTabView(iRound);
        }
    }

    void I(boolean z11) {
        for (int i11 = 0; i11 < this.f22862c.getChildCount(); i11++) {
            View childAt = this.f22862c.getChildAt(i11);
            childAt.setMinimumWidth(getTabMinWidth());
            H((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z11) {
                childAt.requestLayout();
            }
        }
    }

    public void a(@NonNull c cVar) {
        if (this.B.contains(cVar)) {
            return;
        }
        this.B.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        g(view);
    }

    public void b(@NonNull e eVar) {
        d(eVar, this.f22859a.isEmpty());
    }

    public void c(@NonNull e eVar, int i11, boolean z11) {
        if (eVar.f22908g != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        l(eVar, i11);
        f(eVar);
        if (z11) {
            eVar.h();
        }
    }

    public void d(@NonNull e eVar, boolean z11) {
        c(eVar, this.f22859a.size(), z11);
    }

    public int getSelectedTabPosition() {
        e eVar = this.f22860b;
        if (eVar != null) {
            return eVar.d();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f22859a.size();
    }

    public int getTabGravity() {
        return this.f22878y;
    }

    int getTabMaxWidth() {
        return this.f22873r;
    }

    public int getTabMode() {
        return this.f22879z;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f22868k;
    }

    public SlidingTabStrip o(Context context, AttributeSet attributeSet, int i11) {
        return new SlidingTabStrip(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.L == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                F((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f22871p0) {
            setupWithViewPager(null);
            this.f22871p0 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.getDefaultHeight()
            int r0 = r5.t(r0)
            int r1 = r5.getPaddingTop()
            int r0 = r0 + r1
            int r1 = r5.getPaddingBottom()
            int r0 = r0 + r1
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 == r2) goto L24
            if (r1 == 0) goto L1f
            goto L30
        L1f:
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L30
        L24:
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            int r7 = java.lang.Math.min(r0, r7)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r3)
        L30:
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            if (r1 == 0) goto L49
            int r1 = r5.f22875v
            if (r1 <= 0) goto L3f
            goto L47
        L3f:
            r1 = 56
            int r1 = r5.t(r1)
            int r1 = r0 - r1
        L47:
            r5.f22873r = r1
        L49:
            super.onMeasure(r6, r7)
            int r6 = r5.getChildCount()
            r0 = 1
            if (r6 != r0) goto L97
            r6 = 0
            android.view.View r1 = r5.getChildAt(r6)
            int r2 = r5.f22879z
            if (r2 == 0) goto L6a
            if (r2 == r0) goto L5f
            goto L77
        L5f:
            int r2 = r1.getMeasuredWidth()
            int r4 = r5.getMeasuredWidth()
            if (r2 == r4) goto L75
            goto L76
        L6a:
            int r2 = r1.getMeasuredWidth()
            int r4 = r5.getMeasuredWidth()
            if (r2 >= r4) goto L75
            goto L76
        L75:
            r0 = r6
        L76:
            r6 = r0
        L77:
            if (r6 == 0) goto L97
            int r6 = r5.getPaddingTop()
            int r0 = r5.getPaddingBottom()
            int r6 = r6 + r0
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            int r0 = r0.height
            int r6 = android.view.ViewGroup.getChildMeasureSpec(r7, r6, r0)
            int r7 = r5.getMeasuredWidth()
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r3)
            r1.measure(r7, r6)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.onMeasure(int, int):void");
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable c cVar) {
        c cVar2 = this.A;
        if (cVar2 != null) {
            z(cVar2);
        }
        this.A = cVar;
        if (cVar != null) {
            a(cVar);
        }
    }

    void setScrollAnimatorListener(b.c cVar) {
        u();
        this.I.a(cVar);
    }

    public void setScrollPosition(int i11, float f11, boolean z11) {
        E(i11, f11, z11, true);
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i11) {
        this.f22862c.setSelectedIndicatorColor(i11);
    }

    public void setSelectedTabIndicatorHeight(int i11) {
        this.f22862c.setSelectedIndicatorHeight(i11);
    }

    public void setTabGravity(int i11) {
        if (this.f22878y != i11) {
            this.f22878y = i11;
            i();
        }
    }

    public void setTabMode(int i11) {
        if (i11 != this.f22879z) {
            this.f22879z = i11;
            i();
        }
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f22868k != colorStateList) {
            this.f22868k = colorStateList;
            G();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        D(pagerAdapter, false);
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    int t(int i11) {
        return Math.round(getResources().getDisplayMetrics().density * i11);
    }

    @Nullable
    public e v(int i11) {
        if (i11 < 0 || i11 >= getTabCount()) {
            return null;
        }
        return this.f22859a.get(i11);
    }

    @NonNull
    public e w() {
        e eVarAcquire = f22857i1.acquire();
        if (eVarAcquire == null) {
            eVarAcquire = new e();
        }
        eVarAcquire.f22908g = this;
        eVarAcquire.f22909h = p(eVarAcquire);
        return eVarAcquire;
    }

    void x() {
        int currentItem;
        y();
        PagerAdapter pagerAdapter = this.M;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i11 = 0; i11 < count; i11++) {
                d(w().n(this.M.getPageTitle(i11)), false);
            }
            ViewPager viewPager = this.L;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            B(v(currentItem));
        }
    }

    public void y() {
        for (int childCount = this.f22862c.getChildCount() - 1; childCount >= 0; childCount--) {
            A(childCount);
        }
        Iterator<e> it = this.f22859a.iterator();
        while (it.hasNext()) {
            e next = it.next();
            it.remove();
            next.g();
            f22857i1.release(next);
        }
        this.f22860b = null;
    }

    public void z(@NonNull c cVar) {
        this.B.remove(cVar);
    }

    public CustomizableTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i11) {
        g(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z11) {
        F(viewPager, z11, false);
    }

    public CustomizableTabLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22859a = new ArrayList<>();
        this.f22873r = Integer.MAX_VALUE;
        this.B = new ArrayList<>();
        this.f22861b1 = new Pools.SimplePool(12);
        k(context);
        setHorizontalScrollBarEnabled(false);
        SlidingTabStrip slidingTabStripO = o(context, attributeSet, i11);
        this.f22862c = slidingTabStripO;
        super.addView(slidingTabStripO, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.TabLayout, i11, com.google.android.material.R.style.Widget_Design_TabLayout);
        slidingTabStripO.setSelectedIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabIndicatorHeight, 0));
        slidingTabStripO.setSelectedIndicatorColor(typedArrayObtainStyledAttributes.getColor(com.google.android.material.R.styleable.TabLayout_tabIndicatorColor, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabPadding, 0);
        this.f22866g = dimensionPixelSize;
        this.f22865f = dimensionPixelSize;
        this.f22864e = dimensionPixelSize;
        this.f22863d = dimensionPixelSize;
        this.f22863d = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f22864e = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabPaddingTop, this.f22864e);
        this.f22865f = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabPaddingEnd, this.f22865f);
        this.f22866g = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabPaddingBottom, this.f22866g);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.TabLayout_tabTextAppearance, com.google.android.material.R.style.TextAppearance_Design_Tab);
        this.f22867i = resourceId;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, R.styleable.TextAppearance);
        try {
            this.f22869o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, 0);
            this.f22868k = typedArrayObtainStyledAttributes2.getColorStateList(R.styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            int i12 = com.google.android.material.R.styleable.TabLayout_tabTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                this.f22868k = typedArrayObtainStyledAttributes.getColorStateList(i12);
            }
            int i13 = com.google.android.material.R.styleable.TabLayout_tabSelectedTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                this.f22868k = m(this.f22868k.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(i13, 0));
            }
            this.f22874s = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabMinWidth, -1);
            this.f22875v = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabMaxWidth, -1);
            this.f22872q = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.TabLayout_tabBackground, 0);
            this.f22877x = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R.styleable.TabLayout_tabContentStart, 0);
            this.f22879z = typedArrayObtainStyledAttributes.getInt(com.google.android.material.R.styleable.TabLayout_tabMode, 1);
            this.f22878y = typedArrayObtainStyledAttributes.getInt(com.google.android.material.R.styleable.TabLayout_tabGravity, 0);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.f22870p = resources.getDimensionPixelSize(com.google.android.material.R.dimen.design_tab_text_size_2line);
            this.f22876w = resources.getDimensionPixelSize(com.google.android.material.R.dimen.design_tab_scrollable_min_width);
            i();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        g(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        g(view);
    }

    public void setTabTextColors(int i11, int i12) {
        setTabTextColors(m(i11, i12));
    }

    public static class g implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager f22918a;

        public g(ViewPager viewPager) {
            this.f22918a = viewPager;
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void G6(e eVar) {
            this.f22918a.setCurrentItem(eVar.d());
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void U9(e eVar) {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void n7(e eVar) {
        }
    }
}
