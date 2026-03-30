package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatRelativeLayout extends RelativeLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89308a;

    public SkinCompatRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89308a;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    public SkinCompatRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        il0.a aVar = new il0.a(this);
        this.f89308a = aVar;
        aVar.c(attributeSet, i11);
    }
}
