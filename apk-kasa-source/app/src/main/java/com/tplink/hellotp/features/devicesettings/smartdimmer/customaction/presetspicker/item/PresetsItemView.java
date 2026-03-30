package com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.presetspicker.item;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import u7.i;
import ug.a;

/* JADX INFO: loaded from: classes3.dex */
public class PresetsItemView extends ConstraintLayout implements Checkable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17256e = "PresetsItemView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Checkable f17257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f17258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f17259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f17260d;

    public PresetsItemView(Context context) {
        super(context);
    }

    private void A() {
        int iJ = Utils.J(this.f17260d.a(), 0);
        this.f17259c.setText(iJ + "%");
    }

    @Nullable
    private View B() {
        View viewFindViewById = findViewById(i.checkbox);
        if (viewFindViewById == null || !(viewFindViewById instanceof Checkable)) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof Checkable) {
                    viewFindViewById = childAt;
                }
            }
        }
        return viewFindViewById;
    }

    private void setPresetSelectorColor(int i11) {
        try {
            GradientDrawable gradientDrawable = (GradientDrawable) ((LayerDrawable) ((StateListDrawable) this.f17258b.getBackground()).mutate().getCurrent()).findDrawableByLayerId(i.fill_shape);
            gradientDrawable.mutate();
            GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
            gradientDrawable2.mutate();
            gradientDrawable2.setColor(i11);
        } catch (ClassCastException e11) {
            r.b(f17256e, Log.getStackTraceString(e11));
        }
    }

    private void y() {
        if (this.f17260d.b() != null) {
            setPresetSelectorColor(this.f17260d.b().intValue());
        }
    }

    public CharSequence getBrightnessText() {
        return this.f17259c.getText();
    }

    public a getPresetsItemViewViewModel() {
        return this.f17260d;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        Checkable checkable = this.f17257a;
        return checkable != null && checkable.isChecked();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17257a = (Checkable) B();
        this.f17258b = (Button) findViewById(i.preset_color_view);
        this.f17259c = (TextView) findViewById(i.brightness_view);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        Checkable checkable = this.f17257a;
        if (checkable != null) {
            checkable.setChecked(z11);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        Checkable checkable = this.f17257a;
        setChecked(!(checkable != null && checkable.isChecked()));
    }

    public void w(a aVar) {
        this.f17260d = aVar;
        A();
        y();
    }

    public PresetsItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PresetsItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
