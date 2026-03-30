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
public class DialogPointTextView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62495a;

    public DialogPointTextView(Context context) {
        this(context, null);
    }

    public void setContent(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f62495a.setText("");
        } else {
            this.f62495a.setText(str);
        }
    }

    public DialogPointTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DialogPointTextView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.dialog_layout_point_textview, (ViewGroup) this, true);
        setOrientation(0);
        this.f62495a = (TextView) findViewById(R.id.item_content);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.DialogPointTextView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            setContent(typedArrayObtainStyledAttributes.getString(0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
