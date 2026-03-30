package com.tplink.iot.widget.colorbulb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class SmallBulbTintView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f63277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f63278b;

    public SmallBulbTintView(Context context) {
        this(context, null);
    }

    public void setTintColor(int i11) {
        if (i11 == 0) {
            this.f63277a.setImageResource(R.mipmap.iot_bulb_36);
        } else if (i11 == -2147483647) {
            this.f63277a.setImageResource(R.mipmap.small_bulb_color_temp);
        } else {
            DrawableCompat.setTint(this.f63278b, i11);
            this.f63277a.setImageDrawable(this.f63278b);
        }
    }

    public SmallBulbTintView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmallBulbTintView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.view_small_bulb_tint_layout, (ViewGroup) this, true);
        this.f63277a = (ImageView) findViewById(R.id.iv_bulb);
        this.f63278b = DrawableCompat.wrap(getResources().getDrawable(R.mipmap.small_bulb_up, context.getTheme()).mutate());
    }
}
