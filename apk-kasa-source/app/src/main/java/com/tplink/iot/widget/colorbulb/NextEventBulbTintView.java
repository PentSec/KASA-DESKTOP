package com.tplink.iot.widget.colorbulb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class NextEventBulbTintView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f63275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f63276b;

    public NextEventBulbTintView(Context context) {
        this(context, null);
    }

    public void setTintColor(int i11) {
        if (i11 == Integer.MAX_VALUE) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (i11 == 0) {
            this.f63275a.setImageResource(R.mipmap.ic_next_event_bulb_auto);
        } else if (i11 == -2147483647) {
            this.f63275a.setImageResource(R.mipmap.ic_next_event_bulb_white);
        } else {
            DrawableCompat.setTint(this.f63276b, i11);
            this.f63275a.setImageDrawable(this.f63276b);
        }
    }

    public NextEventBulbTintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NextEventBulbTintView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63275a = new ImageView(context);
        ImageView imageView = new ImageView(context);
        this.f63275a.setImageResource(R.mipmap.ic_next_event_bulb_white);
        imageView.setImageResource(R.mipmap.ic_next_event_bulb_outline);
        addView(this.f63275a, new RelativeLayout.LayoutParams(-2, -2));
        addView(imageView, new RelativeLayout.LayoutParams(-2, -2));
        this.f63276b = DrawableCompat.wrap(getResources().getDrawable(R.mipmap.ic_next_event_bulb, context.getTheme()).mutate());
    }
}
