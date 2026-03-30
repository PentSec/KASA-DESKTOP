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
import com.tplink.libbaseui.base.core.m;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class PowerStripBottomDots extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<ImageView> f62708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f62710c;

    public PowerStripBottomDots(Context context) {
        this(context, null);
    }

    private void a(Context context, ViewGroup viewGroup, int i11) {
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(a30.d.a(i11, context));
        imageView.setLayoutParams(layoutParams);
        if (m.i()) {
            imageView.setImageResource(R.drawable.power_strip_plug_unselect_kasaui);
        } else {
            imageView.setImageResource(R.drawable.power_strip_plug_unselected);
        }
        this.f62708a.add(imageView);
        viewGroup.addView(imageView);
    }

    private void b(Context context) {
        this.f62710c = (LinearLayout) View.inflate(context, R.layout.layout_power_strip_bottom_dots, this).findViewById(R.id.ll_root);
        this.f62708a = new ArrayList<>();
        if (this.f62709b > 0) {
            a(context, this.f62710c, 0);
        }
        for (int i11 = 1; i11 < this.f62709b; i11++) {
            a(context, this.f62710c, 12);
        }
    }

    public void c(int i11) {
        for (int i12 = 0; i12 < this.f62709b; i12++) {
            if (i11 == i12) {
                if (m.i()) {
                    this.f62708a.get(i12).setImageResource(R.drawable.power_strip_plug_select_kasaui);
                } else {
                    this.f62708a.get(i12).setImageResource(R.drawable.power_strip_plug_selected);
                }
            } else if (m.i()) {
                this.f62708a.get(i12).setImageResource(R.drawable.power_strip_plug_unselect_kasaui);
            } else {
                this.f62708a.get(i12).setImageResource(R.drawable.power_strip_plug_unselected);
            }
        }
    }

    public void setDotsNum(int i11) {
        if (i11 == 1 || i11 == 0) {
            setVisibility(4);
        } else {
            setVisibility(0);
        }
        this.f62709b = i11;
        this.f62710c.removeAllViews();
        this.f62708a.clear();
        if (i11 > 0) {
            a(this.f62710c.getContext(), this.f62710c, 0);
        }
        for (int i12 = 1; i12 < i11; i12++) {
            a(this.f62710c.getContext(), this.f62710c, 12);
        }
    }

    public PowerStripBottomDots(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PowerStripBottomDots(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.BottomDotsView, i11, 0);
        this.f62709b = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        b(context);
    }
}
