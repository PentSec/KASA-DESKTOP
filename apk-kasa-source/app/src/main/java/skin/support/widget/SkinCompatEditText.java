package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatEditText;
import il0.d;
import il0.e;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatEditText extends AppCompatEditText implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f89290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private il0.a f89291b;

    public SkinCompatEditText(Context context) {
        this(context, null);
    }

    public int getTextColorResId() {
        e eVar = this.f89290a;
        if (eVar != null) {
            return eVar.h();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89291b;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89290a;
        if (eVar != null) {
            eVar.j(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89290a;
        if (eVar != null) {
            eVar.k(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i11) {
        setTextAppearance(getContext(), i11);
    }

    public SkinCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        e eVar = this.f89290a;
        if (eVar != null) {
            eVar.l(context, i11);
        }
    }

    public SkinCompatEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        il0.a aVar = new il0.a(this);
        this.f89291b = aVar;
        aVar.c(attributeSet, i11);
        e eVarG = e.g(this);
        this.f89290a = eVarG;
        eVarG.i(attributeSet, i11);
    }
}
