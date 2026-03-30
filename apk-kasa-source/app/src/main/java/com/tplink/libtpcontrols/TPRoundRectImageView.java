package com.tplink.libtpcontrols;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes6.dex */
public class TPRoundRectImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Xfermode f68533b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68534a;

    public TPRoundRectImageView(Context context) {
        super(context);
        this.f68534a = null;
    }

    private Bitmap a() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(getResources().getColor(f.white));
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), 21.0f, 21.0f, paint);
        return bitmapCreateBitmap;
    }

    private Bitmap b(Bitmap bitmap, int i11, int i12, boolean z11) {
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = i11 / width;
        float f12 = i12 / height;
        if (f11 > f12) {
            matrix.setScale(f11, f11);
        } else {
            matrix.setScale(f12, f12);
        }
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, z11);
    }

    private Bitmap c(Drawable drawable) {
        return b(((BitmapDrawable) drawable).getBitmap(), getWidth(), getHeight(), true);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68534a == null) {
            this.f68534a = new Paint();
        }
        if (getDrawable() == null) {
            return;
        }
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        canvas.drawBitmap(c(getDrawable()), 0.0f, 0.0f, this.f68534a);
        this.f68534a.setXfermode(f68533b);
        canvas.drawBitmap(a(), 0.0f, 0.0f, this.f68534a);
        this.f68534a.setXfermode(null);
        canvas.restore();
        Paint paint = new Paint(1);
        paint.setColor(Color.rgb(11, BR.onBoardingViewModel, 240));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), 10.0f, 10.0f, paint);
    }

    public TPRoundRectImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68534a = null;
    }

    public TPRoundRectImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68534a = null;
    }
}
