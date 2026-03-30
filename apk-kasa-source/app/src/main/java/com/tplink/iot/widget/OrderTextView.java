package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class OrderTextView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f62676b;

    public OrderTextView(Context context) {
        this(context, null);
    }

    public void setContent(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f62676b.setText("");
        } else {
            this.f62676b.setText(str);
        }
    }

    public OrderTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OrderTextView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.layout_order_textview, (ViewGroup) this, true);
        setOrientation(0);
        this.f62675a = (TextView) findViewById(R.id.tv_order);
        this.f62676b = (TextView) findViewById(R.id.item_content);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.OrderTextView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f62675a.setText(typedArrayObtainStyledAttributes.getInteger(0, 1) + ".");
            setContent(typedArrayObtainStyledAttributes.getString(1));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            if (resourceId != 0) {
                this.f62675a.setTextAppearance(context, resourceId);
                this.f62676b.setTextAppearance(context, resourceId);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setContent(CharSequence charSequence) {
        this.f62676b.setText(charSequence);
    }
}
