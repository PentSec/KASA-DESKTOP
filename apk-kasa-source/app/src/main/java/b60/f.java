package b60;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TrackRoundRectDrawable.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f1070e;

    public f(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
        this.f1070e = new RectF();
    }

    @Override // b60.b
    void a(Canvas canvas, Paint paint) {
        this.f1070e.set(getBounds());
        RectF rectF = this.f1070e;
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.f1070e.height() / 2.0f, paint);
    }
}
