package me.grantland.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class AutofitLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f82815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f82816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f82817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakHashMap<View, a> f82818d;

    public AutofitLayout(Context context) {
        super(context);
        this.f82818d = new WeakHashMap<>();
        a(context, null, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i11) {
        boolean z11 = true;
        int dimensionPixelSize = -1;
        float f11 = -1.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ig0.a.AutofitTextView, i11, 0);
            z11 = typedArrayObtainStyledAttributes.getBoolean(ig0.a.AutofitTextView_sizeToFit, true);
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(ig0.a.AutofitTextView_minTextSize, -1);
            f11 = typedArrayObtainStyledAttributes.getFloat(ig0.a.AutofitTextView_precision, -1.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f82815a = z11;
        this.f82816b = dimensionPixelSize;
        this.f82817c = f11;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
        TextView textView = (TextView) view;
        a aVarN = a.e(textView).n(this.f82815a);
        float f11 = this.f82817c;
        if (f11 > 0.0f) {
            aVarN.s(f11);
        }
        float f12 = this.f82816b;
        if (f12 > 0.0f) {
            aVarN.r(0, f12);
        }
        this.f82818d.put(textView, aVarN);
    }

    public AutofitLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f82818d = new WeakHashMap<>();
        a(context, attributeSet, 0);
    }

    public AutofitLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f82818d = new WeakHashMap<>();
        a(context, attributeSet, i11);
    }
}
