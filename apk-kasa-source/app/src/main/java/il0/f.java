package il0;

import android.annotation.TargetApi;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: SkinCompatTextHelperV17.java */
/* JADX INFO: loaded from: classes8.dex */
@RequiresApi(17)
@TargetApi(17)
public class f extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78609i;

    public f(TextView textView) {
        super(textView);
        this.f78608h = 0;
        this.f78609i = 0;
    }

    @Override // il0.e
    protected void b() {
        int iA = b.a(this.f78605e);
        this.f78605e = iA;
        Drawable drawableD = iA != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78605e) : null;
        int iA2 = b.a(this.f78607g);
        this.f78607g = iA2;
        Drawable drawableD2 = iA2 != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78607g) : null;
        int iA3 = b.a(this.f78606f);
        this.f78606f = iA3;
        Drawable drawableD3 = iA3 != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78606f) : null;
        int iA4 = b.a(this.f78604d);
        this.f78604d = iA4;
        Drawable drawableD4 = iA4 != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78604d) : null;
        Drawable drawableD5 = this.f78608h != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78608h) : null;
        if (drawableD5 != null) {
            drawableD = drawableD5;
        }
        Drawable drawableD6 = this.f78609i != 0 ? fl0.d.d(this.f78601a.getContext(), this.f78609i) : null;
        if (drawableD6 != null) {
            drawableD3 = drawableD6;
        }
        if (this.f78605e == 0 && this.f78607g == 0 && this.f78606f == 0 && this.f78604d == 0 && this.f78608h == 0 && this.f78609i == 0) {
            return;
        }
        this.f78601a.setCompoundDrawablesWithIntrinsicBounds(drawableD, drawableD2, drawableD3, drawableD4);
    }

    @Override // il0.e
    public void i(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f78601a.getContext().obtainStyledAttributes(attributeSet, dl0.d.SkinCompatTextHelper, i11, 0);
        int i12 = dl0.d.SkinCompatTextHelper_android_drawableStart;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
            this.f78608h = resourceId;
            this.f78608h = b.a(resourceId);
        }
        int i13 = dl0.d.SkinCompatTextHelper_android_drawableEnd;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
            this.f78609i = resourceId2;
            this.f78609i = b.a(resourceId2);
        }
        typedArrayObtainStyledAttributes.recycle();
        super.i(attributeSet, i11);
    }

    @Override // il0.e
    public void j(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        this.f78608h = i11;
        this.f78607g = i12;
        this.f78609i = i13;
        this.f78604d = i14;
        b();
    }
}
