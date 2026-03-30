package b60;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TrackOvalDrawable.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f1069e;

    public d(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
        this.f1069e = new RectF();
    }

    @Override // b60.b
    void a(Canvas canvas, Paint paint) {
        this.f1069e.set(getBounds());
        canvas.drawOval(this.f1069e, paint);
    }
}
