package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatRadioGroup extends RadioGroup implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89306a;

    public SkinCompatRadioGroup(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89306a;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    public SkinCompatRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        il0.a aVar = new il0.a(this);
        this.f89306a = aVar;
        aVar.c(attributeSet, 0);
    }
}
