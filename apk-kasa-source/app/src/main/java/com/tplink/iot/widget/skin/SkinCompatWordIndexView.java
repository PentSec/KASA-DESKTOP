package com.tplink.iot.widget.skin;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.kasa_android.R;
import oo.b;
import skin.support.widget.SkinCompatView;

/* JADX INFO: loaded from: classes6.dex */
public class SkinCompatWordIndexView extends SkinCompatView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f63514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f63515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f63516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Paint f63517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f63518f;

    public interface a {
        void a(String str);
    }

    public SkinCompatWordIndexView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63515c = new String[]{ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};
        this.f63516d = -1;
        this.f63517e = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.SkinCompatWordIndexView);
        this.f63518f = typedArrayObtainStyledAttributes.getResourceId(0, R.color.word_index_text_default_color);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    private int b(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // skin.support.widget.SkinCompatView
    public void a() {
        super.a();
        this.f63518f = il0.b.a(this.f63518f);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        a aVar2;
        int action = motionEvent.getAction();
        float y11 = motionEvent.getY();
        int i11 = this.f63516d;
        String[] strArr = this.f63515c;
        int height = (int) ((y11 / getHeight()) * strArr.length);
        if (action != 0) {
            if (action == 1) {
                this.f63516d = -1;
            } else if (action == 2 && i11 != height && (aVar2 = this.f63514b) != null && height >= 0 && height < strArr.length) {
                aVar2.a(strArr[height]);
                this.f63516d = height;
            }
        } else if (i11 != height && (aVar = this.f63514b) != null && height >= 0 && height < strArr.length) {
            aVar.a(strArr[height]);
            this.f63516d = height;
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        int length = height / this.f63515c.length;
        for (int i11 = 0; i11 < this.f63515c.length; i11++) {
            this.f63517e.setColor(this.f63518f);
            this.f63517e.setTextSize(b(getContext(), 12.0f));
            this.f63517e.setTypeface(Typeface.DEFAULT);
            this.f63517e.setAntiAlias(true);
            canvas.drawText(this.f63515c[i11], (width / 2) - (this.f63517e.measureText(this.f63515c[i11]) / 2.0f), (length * i11) + length, this.f63517e);
            this.f63517e.reset();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTouchingLetterChangedListener(a aVar) {
        this.f63514b = aVar;
    }

    public SkinCompatWordIndexView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatWordIndexView(Context context) {
        this(context, null);
    }
}
