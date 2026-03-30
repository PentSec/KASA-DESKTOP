package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class PointTextView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f64711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f64712b;

    public PointTextView(Context context) {
        this(context, null);
    }

    @NonNull
    public TextView getContentTextView() {
        return this.f64711a;
    }

    public void setContent(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f64711a.setText("");
        } else {
            this.f64711a.setText(str);
        }
    }

    public void setPointTextSize(float f11) {
        TextView textView = this.f64711a;
        if (textView != null) {
            textView.setTextSize(0, f11);
        }
    }

    public void setViewPointVisible(boolean z11) {
        View view = this.f64712b;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
        }
    }

    public PointTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PointTextView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(rz.g.layout_point_textview, (ViewGroup) this, true);
        setOrientation(0);
        this.f64711a = (TextView) findViewById(rz.f.item_content);
        this.f64712b = findViewById(rz.f.view_point);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.PointTextView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            setContent(typedArrayObtainStyledAttributes.getString(rz.k.PointTextView_text_content));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(rz.k.PointTextView_point_text_appearance, -1);
            if (resourceId != -1) {
                this.f64711a.setTextAppearance(resourceId);
            }
            float integer = typedArrayObtainStyledAttributes.getInteger(rz.k.PointTextView_point_text_size, -1);
            if (integer != -1.0f) {
                this.f64711a.setTextSize(integer);
            }
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(rz.k.PointTextView_point_text_color);
            if (colorStateList != null) {
                this.f64711a.setTextColor(colorStateList);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setContent(CharSequence charSequence) {
        this.f64711a.setText(charSequence);
    }
}
