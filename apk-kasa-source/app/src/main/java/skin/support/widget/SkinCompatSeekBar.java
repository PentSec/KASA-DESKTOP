package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatSeekBar extends AppCompatSeekBar implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f89310a;

    public SkinCompatSeekBar(Context context) {
        this(context, null);
    }

    public SkinCompatSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.seekBarStyle);
    }

    public SkinCompatSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        c cVar = new c(this);
        this.f89310a = cVar;
        cVar.e(attributeSet, i11);
    }
}
