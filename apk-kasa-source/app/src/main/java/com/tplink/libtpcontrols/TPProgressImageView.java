package com.tplink.libtpcontrols;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public class TPProgressImageView extends AppCompatImageView {
    public TPProgressImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setBackgroundColor(-7829368);
    }

    private Bitmap a(int i11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-7829368);
        canvas.drawRect(0.0f, 0.0f, getWidth(), (getHeight() * i11) / 100, paint);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawRect(0.0f, (getHeight() * i11) / 100.0f, getWidth(), getHeight(), paint);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setProgressBackGround(int i11) {
        if (i11 > 100 || i11 < 0) {
            i11 = 0;
        }
        setBackground(new BitmapDrawable(a(100 - i11)));
    }

    public TPProgressImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPProgressImageView(Context context) {
        this(context, null);
    }
}
