package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;
import kotlin.Metadata;

/* JADX INFO: compiled from: Picture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"Landroid/graphics/Picture;", "", "width", "height", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "Lpf0/j;", "block", "record", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class PictureKt {
    public static final Picture record(Picture picture, int i11, int i12, yf0.l<? super Canvas, pf0.j> block) {
        kotlin.jvm.internal.j.h(picture, "<this>");
        kotlin.jvm.internal.j.h(block, "block");
        Canvas canvasBeginRecording = picture.beginRecording(i11, i12);
        kotlin.jvm.internal.j.g(canvasBeginRecording, "beginRecording(width, height)");
        try {
            block.invoke(canvasBeginRecording);
            return picture;
        } finally {
            kotlin.jvm.internal.i.b(1);
            picture.endRecording();
            kotlin.jvm.internal.i.a(1);
        }
    }
}
