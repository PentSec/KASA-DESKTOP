package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import rz.b;
import rz.d;
import rz.i;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleTextSwitcher extends TextSwitcher implements ViewSwitcher.ViewFactory {
    public SimpleTextSwitcher(Context context) {
        this(context, null);
    }

    public void a(boolean z11, int i11, boolean z12) {
        TextView textView = (TextView) getNextView();
        textView.setAllCaps(true);
        textView.setTextColor(z11 ? getResources().getColor(d.common_iot_dark_black) : -1);
        textView.setText(z11 ? String.format("%d%%", Integer.valueOf(i11)) : getContext().getString(i.status_off));
        if (!z12) {
            setInAnimation(null);
            setOutAnimation(null);
        } else if (z11) {
            setInAnimation(AnimationUtils.loadAnimation(getContext(), b.slide_in_from_bottom));
            setOutAnimation(AnimationUtils.loadAnimation(getContext(), b.slide_out_from_top));
        } else {
            textView.setText(getResources().getString(i.common_off));
            setInAnimation(AnimationUtils.loadAnimation(getContext(), b.slide_in_from_top));
            setOutAnimation(AnimationUtils.loadAnimation(getContext(), b.slide_out_from_bottom));
        }
        showNext();
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setTextSize(2, 20.0f);
        return textView;
    }

    public SimpleTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setFactory(this);
    }
}
