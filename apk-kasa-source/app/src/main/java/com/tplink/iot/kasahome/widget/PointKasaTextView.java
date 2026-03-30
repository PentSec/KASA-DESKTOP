package com.tplink.iot.kasahome.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import oo.b;

/* JADX INFO: loaded from: classes4.dex */
public class PointKasaTextView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f45779a;

    public PointKasaTextView(Context context) {
        this(context, null);
    }

    @NonNull
    public TextView getContentTextView() {
        return this.f45779a;
    }

    public void setContent(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f45779a.setText("");
        } else {
            this.f45779a.setText(str);
        }
    }

    public PointKasaTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PointKasaTextView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.layout_point_kasa_textview, (ViewGroup) this, true);
        setOrientation(0);
        this.f45779a = (TextView) findViewById(R.id.item_content);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.PointTextView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            setContent(typedArrayObtainStyledAttributes.getString(3));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setContent(CharSequence charSequence) {
        this.f45779a.setText(charSequence);
    }
}
