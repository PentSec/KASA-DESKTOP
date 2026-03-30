package com.tplink.hellotp.ui.tab;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.ui.o;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.hellotp.util.r;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingSelectorTabLayout extends CustomizableTabLayout implements CustomizableTabLayout.c {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f22850y1 = "SlidingSelectorTabLayout";

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private String f22851v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private String f22852x1;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22855a;

        a(int i11) {
            this.f22855a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CustomizableTabLayout.e eVarV = SlidingSelectorTabLayout.this.v(this.f22855a);
                if (eVarV == null) {
                    return;
                }
                eVarV.h();
            } catch (IndexOutOfBoundsException e11) {
                r.b(SlidingSelectorTabLayout.f22850y1, r.d(e11));
            }
        }
    }

    public SlidingSelectorTabLayout(Context context) {
        super(context);
        Q(context, null, 0);
    }

    private void K() {
        ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        int childCount = viewGroup.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            M((ViewGroup) viewGroup.getChildAt(i11), getSelectedTabPosition() == i11);
            i11++;
        }
    }

    private void M(ViewGroup viewGroup, boolean z11) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof TextView) {
                Typeface typefaceO = O(this.f22852x1);
                Typeface typefaceO2 = O(this.f22851v1);
                if (z11 && typefaceO != null) {
                    ((TextView) childAt).setTypeface(typefaceO);
                } else if (typefaceO2 != null) {
                    ((TextView) childAt).setTypeface(typefaceO2);
                }
            }
        }
    }

    private void N(CustomizableTabLayout.e eVar, boolean z11) {
        M((ViewGroup) ((ViewGroup) getChildAt(0)).getChildAt(eVar.d()), z11);
    }

    @Nullable
    private Typeface O(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return o.a(getContext(), str);
    }

    private void P(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u7.r.SlidingSelectorTabLayout, i11, 0);
        try {
            try {
                this.f22851v1 = typedArrayObtainStyledAttributes.getString(u7.r.SlidingSelectorTabLayout_sstl_customFont);
                this.f22852x1 = typedArrayObtainStyledAttributes.getString(u7.r.SlidingSelectorTabLayout_sstl_customFontSelected);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void Q(Context context, AttributeSet attributeSet, int i11) {
        a(this);
        if (attributeSet != null) {
            P(context, attributeSet, i11);
        }
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void G6(CustomizableTabLayout.e eVar) {
        Typeface typefaceO = O(this.f22852x1);
        if (typefaceO != null) {
            ((TextView) ((LinearLayout) ((ViewGroup) getChildAt(0)).getChildAt(eVar.d())).getChildAt(1)).setTypeface(typefaceO);
        }
    }

    public void L(int i11) {
        Typeface typefaceO = O(this.f22852x1);
        if (typefaceO != null) {
            ((TextView) ((LinearLayout) ((ViewGroup) getChildAt(0)).getChildAt(i11)).getChildAt(1)).setTypeface(typefaceO);
        }
    }

    public void R(int i11) {
        post(new a(i11));
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout
    public void b(@NonNull CustomizableTabLayout.e eVar) {
        super.b(eVar);
        N(eVar, false);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout
    public void d(@NonNull CustomizableTabLayout.e eVar, boolean z11) {
        super.d(eVar, z11);
        N(eVar, z11);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void n7(CustomizableTabLayout.e eVar) {
        Typeface typefaceO = O(this.f22851v1);
        if (typefaceO != null) {
            ((TextView) ((LinearLayout) ((ViewGroup) getChildAt(0)).getChildAt(eVar.d())).getChildAt(1)).setTypeface(typefaceO);
        }
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout
    public CustomizableTabLayout.SlidingTabStrip o(Context context, AttributeSet attributeSet, int i11) {
        return new SlidingSelectorTabStrip(context, attributeSet, i11);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            K();
        }
    }

    public SlidingSelectorTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Q(context, attributeSet, 0);
    }

    public SlidingSelectorTabLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Q(context, attributeSet, i11);
    }

    protected class SlidingSelectorTabStrip extends CustomizableTabLayout.SlidingTabStrip {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Drawable f22853k;

        SlidingSelectorTabStrip(Context context, AttributeSet attributeSet, int i11) {
            super(context);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u7.r.SlidingSelectorTabLayout, i11, 0);
            try {
                try {
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(u7.r.SlidingSelectorTabLayout_sstl_slidingBackground);
                    this.f22853k = drawable;
                    if (drawable == null) {
                        this.f22853k = ContextCompat.getDrawable(getContext(), R.color.transparent);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        private void g(Canvas canvas) {
            int i11;
            int i12;
            Drawable drawable = this.f22853k;
            if (drawable == null || (i11 = this.f22884e) < 0 || (i12 = this.f22885f) <= i11) {
                return;
            }
            drawable.setBounds(i11, 0, i12, getHeight());
            this.f22853k.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            g(canvas);
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.SlidingTabStrip
        protected void c(Canvas canvas) {
        }
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void U9(CustomizableTabLayout.e eVar) {
    }
}
