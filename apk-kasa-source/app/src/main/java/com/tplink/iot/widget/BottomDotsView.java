package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class BottomDotsView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<ImageView> f62447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f62449c;

    public BottomDotsView(Context context) {
        this(context, null);
    }

    private void a(Context context, ViewGroup viewGroup, int i11) {
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(wb0.a.a(context, i11));
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(R.drawable.bottom_dots_unselected);
        this.f62447a.add(imageView);
        viewGroup.addView(imageView);
    }

    private void b(Context context) {
        LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.layout_bottom_dots, this).findViewById(R.id.ll_root);
        this.f62447a = new ArrayList<>();
        if (this.f62448b > 0) {
            a(context, linearLayout, 0);
        }
        for (int i11 = 1; i11 < this.f62448b; i11++) {
            a(context, linearLayout, 8);
        }
        c(0);
    }

    public void c(int i11) {
        for (int i12 = 0; i12 < this.f62448b; i12++) {
            if (i11 == i12) {
                this.f62447a.get(i12).setBackgroundResource(R.drawable.bottom_dots_selected);
            } else {
                this.f62447a.get(i12).setBackgroundResource(R.drawable.bottom_dots_unselected);
            }
        }
    }

    public void setDotsNum(int i11) {
        this.f62448b = i11;
        b(this.f62449c);
    }

    public BottomDotsView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomDotsView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.BottomDotsView, i11, 0);
        this.f62448b = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        b(context);
        this.f62449c = context;
    }
}
