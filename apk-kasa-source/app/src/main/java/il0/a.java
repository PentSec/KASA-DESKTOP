package il0;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: SkinCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f78596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78597b = 0;

    public a(View view) {
        this.f78596a = view;
    }

    public void b() {
        Drawable drawableD;
        int iA = b.a(this.f78597b);
        this.f78597b = iA;
        if (iA == 0 || (drawableD = fl0.d.d(this.f78596a.getContext(), this.f78597b)) == null) {
            return;
        }
        int paddingLeft = this.f78596a.getPaddingLeft();
        int paddingTop = this.f78596a.getPaddingTop();
        int paddingRight = this.f78596a.getPaddingRight();
        int paddingBottom = this.f78596a.getPaddingBottom();
        ViewCompat.setBackground(this.f78596a, drawableD);
        this.f78596a.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public void c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f78596a.getContext().obtainStyledAttributes(attributeSet, dl0.d.SkinBackgroundHelper, i11, 0);
        try {
            int i12 = dl0.d.SkinBackgroundHelper_android_background;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                this.f78597b = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            b();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void d(int i11) {
        this.f78597b = i11;
        b();
    }
}
