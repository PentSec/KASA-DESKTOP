package b60;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: StateDrawable.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ColorStateList f1060a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1063d = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f1061b = new Paint(1);

    public b(@NonNull ColorStateList colorStateList) {
        this.f1060a = colorStateList;
        this.f1062c = colorStateList.getDefaultColor();
    }

    private boolean d(int[] iArr) {
        int colorForState = this.f1060a.getColorForState(iArr, this.f1062c);
        if (colorForState == this.f1062c) {
            return false;
        }
        this.f1062c = colorForState;
        invalidateSelf();
        return true;
    }

    abstract void a(Canvas canvas, Paint paint);

    int b(int i11) {
        int i12 = this.f1063d;
        return (i11 * (i12 + (i12 >> 7))) >> 8;
    }

    public void c(@NonNull ColorStateList colorStateList) {
        this.f1060a = colorStateList;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f1061b.setColor(this.f1062c);
        this.f1061b.setAlpha(b(Color.alpha(this.f1062c)));
        a(canvas, this.f1061b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1063d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f1060a.isStateful() || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f1063d = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1061b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return d(iArr) || super.setState(iArr);
    }
}
