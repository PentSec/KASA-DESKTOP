package b60;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TrackRectDrawable.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends b {
    public e(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
    }

    @Override // b60.b
    void a(Canvas canvas, Paint paint) {
        canvas.drawRect(getBounds(), paint);
    }
}
