package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import androidx.annotation.DrawableRes;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatScrollView extends ScrollView implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89309a;

    public SkinCompatScrollView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89309a;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        il0.a aVar = new il0.a(this);
        this.f89309a = aVar;
        aVar.c(attributeSet, i11);
    }
}
