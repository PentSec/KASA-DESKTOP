package com.tplink.hellotp.ui.svg;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.caverock.androidsvg.SVGImageView;

/* JADX INFO: loaded from: classes3.dex */
public class AppSVGImageView extends SVGImageView {
    public AppSVGImageView(Context context) {
        super(context);
    }

    private void d() {
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        d();
        super.setImageDrawable(drawable);
    }

    public AppSVGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AppSVGImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
