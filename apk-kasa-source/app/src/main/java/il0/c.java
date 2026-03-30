package il0;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: SkinCompatImageHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f78598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78599b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78600c = 0;

    public c(ImageView imageView) {
        this.f78598a = imageView;
    }

    public void b() {
        Drawable drawableD;
        int iA = b.a(this.f78600c);
        this.f78600c = iA;
        if (iA != 0) {
            Drawable drawableD2 = fl0.d.d(this.f78598a.getContext(), this.f78600c);
            if (drawableD2 != null) {
                this.f78598a.setImageDrawable(drawableD2);
                return;
            }
            return;
        }
        int iA2 = b.a(this.f78599b);
        this.f78599b = iA2;
        if (iA2 == 0 || (drawableD = fl0.d.d(this.f78598a.getContext(), this.f78599b)) == null) {
            return;
        }
        this.f78598a.setImageDrawable(drawableD);
    }

    public void c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = this.f78598a.getContext().obtainStyledAttributes(attributeSet, dl0.d.SkinCompatImageView, i11, 0);
            this.f78599b = typedArrayObtainStyledAttributes.getResourceId(dl0.d.SkinCompatImageView_android_src, 0);
            this.f78600c = typedArrayObtainStyledAttributes.getResourceId(dl0.d.SkinCompatImageView_srcCompat, 0);
            typedArrayObtainStyledAttributes.recycle();
            b();
        } catch (Throwable th2) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th2;
        }
    }

    public void d(int i11) {
        this.f78599b = i11;
        b();
    }
}
