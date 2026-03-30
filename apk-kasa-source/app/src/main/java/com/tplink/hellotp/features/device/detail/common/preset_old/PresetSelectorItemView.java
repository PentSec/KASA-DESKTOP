package com.tplink.hellotp.features.device.detail.common.preset_old;

import ae.d;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.LightState;
import org.apache.commons.lang.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PresetSelectorItemView extends RelativeLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f13506i = "PresetSelectorItemView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableImageView f13507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f13508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f13509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f13510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PresetSelectorItemViewModel f13511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f13512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.device.detail.light.preset.a f13513g;

    public PresetSelectorItemView(Context context) {
        super(context);
    }

    private void setEditButtonVisibility(PresetSelectorItemViewModel presetSelectorItemViewModel) {
        this.f13510d.setVisibility(presetSelectorItemViewModel.g().booleanValue() ? 0 : 4);
    }

    private void setPresetSelectorColor(int i11) {
        try {
            LayerDrawable layerDrawable = (LayerDrawable) ((StateListDrawable) this.f13508b.getBackground()).mutate().getCurrent();
            GradientDrawable gradientDrawable = (GradientDrawable) layerDrawable.findDrawableByLayerId(i.fill_shape);
            if (gradientDrawable == null) {
                gradientDrawable = (GradientDrawable) layerDrawable.findDrawableByLayerId(i.shape_fill);
            }
            gradientDrawable.mutate();
            GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getCurrent();
            gradientDrawable2.mutate();
            gradientDrawable2.setColor(i11);
        } catch (ClassCastException e11) {
            r.b(f13506i, Log.getStackTraceString(e11));
        }
    }

    private void setPresetSelectorView(PresetSelectorItemViewModel presetSelectorItemViewModel) {
        LightState lightStateD = presetSelectorItemViewModel.d();
        if (lightStateD != null && d.e(lightStateD)) {
            this.f13508b.setVisibility(8);
            ImageView imageView = this.f13512f;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.f13513g.d(this.f13512f, null, lightStateD, null, null);
                return;
            }
            return;
        }
        this.f13508b.setVisibility(0);
        ImageView imageView2 = this.f13512f;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        this.f13508b.setText(presetSelectorItemViewModel.c());
        this.f13508b.setBackgroundResource(presetSelectorItemViewModel.a().intValue());
        if (presetSelectorItemViewModel.b() == null || presetSelectorItemViewModel.b().intValue() == 0) {
            return;
        }
        setPresetSelectorColor(presetSelectorItemViewModel.b().intValue());
    }

    private void setSelectedStateView(PresetSelectorItemViewModel presetSelectorItemViewModel) {
        setItemSelected(b.d(presetSelectorItemViewModel.h()));
    }

    private void setSubTextView(PresetSelectorItemViewModel presetSelectorItemViewModel) {
        String strE = presetSelectorItemViewModel.e();
        this.f13509c.setVisibility(TextUtils.isEmpty(strE) ? 4 : 0);
        this.f13509c.setText(strE);
    }

    public void a(PresetSelectorItemViewModel presetSelectorItemViewModel) {
        this.f13511e = presetSelectorItemViewModel;
        setPresetSelectorView(presetSelectorItemViewModel);
        setSubTextView(presetSelectorItemViewModel);
        setSelectedStateView(presetSelectorItemViewModel);
        setEditButtonVisibility(presetSelectorItemViewModel);
        setButtonDescription(presetSelectorItemViewModel);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13507a = (CheckableImageView) findViewById(i.radio_button);
        this.f13508b = (Button) findViewById(i.preset_selector);
        this.f13509c = (TextView) findViewById(i.sub_text_view);
        this.f13510d = (ImageView) findViewById(i.edit_selector);
        this.f13512f = (ImageView) findViewById(i.preset_selector_image_view);
        this.f13513g = new com.tplink.hellotp.features.device.detail.light.preset.a();
    }

    public void setButtonDescription(PresetSelectorItemViewModel presetSelectorItemViewModel) {
        if (this.f13508b != null) {
            String strC = presetSelectorItemViewModel.c();
            if (strC == null || strC.isEmpty()) {
                this.f13508b.setContentDescription(getContext().getString(p.talkback_brightness_value, presetSelectorItemViewModel.e()));
            } else {
                this.f13508b.setContentDescription(strC);
            }
        }
        ImageView imageView = this.f13510d;
        if (imageView != null) {
            imageView.setContentDescription(getContext().getString(p.talkback_widget_edit_preset_button));
        }
    }

    public void setItemSelected(boolean z11) {
        this.f13507a.setChecked(z11);
        PresetSelectorItemViewModel presetSelectorItemViewModel = this.f13511e;
        if (presetSelectorItemViewModel != null) {
            this.f13507a.setVisibility(Utils.O(presetSelectorItemViewModel.i(), true) ? 0 : 8);
            this.f13511e.j(Boolean.valueOf(z11));
        }
    }

    public PresetSelectorItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PresetSelectorItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
