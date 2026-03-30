package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatRadioButton;
import il0.d;
import il0.e;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatRadioButton extends AppCompatRadioButton implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f89303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f89304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private il0.a f89305c;

    public SkinCompatRadioButton(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89305c;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i11) {
        super.setButtonDrawable(i11);
        a aVar = this.f89304b;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89303a;
        if (eVar != null) {
            eVar.j(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89303a;
        if (eVar != null) {
            eVar.k(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i11) {
        setTextAppearance(getContext(), i11);
    }

    public SkinCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.radioButtonStyle);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        e eVar = this.f89303a;
        if (eVar != null) {
            eVar.l(context, i11);
        }
    }

    public SkinCompatRadioButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a aVar = new a(this);
        this.f89304b = aVar;
        aVar.c(attributeSet, i11);
        e eVarG = e.g(this);
        this.f89303a = eVarG;
        eVarG.i(attributeSet, i11);
        il0.a aVar2 = new il0.a(this);
        this.f89305c = aVar2;
        aVar2.c(attributeSet, i11);
    }
}
