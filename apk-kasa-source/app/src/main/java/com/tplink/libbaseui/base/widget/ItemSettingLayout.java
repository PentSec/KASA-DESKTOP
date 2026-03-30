package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.TimeModel;

/* JADX INFO: loaded from: classes6.dex */
public class ItemSettingLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f64600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f64603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f64604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f64605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f64606g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f64607i;

    public ItemSettingLayout(Context context) {
        this(context, null);
    }

    public TextView getItemInfoTextView() {
        return this.f64601b;
    }

    public TextView getItemRightTextView() {
        return this.f64602c;
    }

    public void setItemInfo(CharSequence charSequence) {
        if (this.f64600a.getText().toString().equals(getContext().getString(rz.i.setting_mac_address)) || this.f64600a.getText().toString().equals(getContext().getString(rz.i.setting_firmware_version)) || this.f64600a.getText().toString().equals(getContext().getString(rz.i.quicksetup_plug_firmware_title))) {
            this.f64601b.setTextDirection(3);
        }
        if (TextUtils.isEmpty(charSequence) && !this.f64606g) {
            this.f64601b.setVisibility(8);
            this.f64601b.setText("");
            return;
        }
        this.f64601b.setVisibility(0);
        if (!this.f64600a.getText().toString().equals(getContext().getString(rz.i.groups))) {
            this.f64601b.setText(charSequence);
            return;
        }
        int numericValue = 0;
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            numericValue += Character.getNumericValue(new Character(charSequence.charAt(length)).charValue()) * ((int) Math.pow(10.0d, (r0 - length) - 1));
        }
        this.f64601b.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(numericValue)));
    }

    public void setItemInfoColor(int i11) {
        this.f64601b.setTextColor(i11);
    }

    public void setItemTitleHint(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f64600a.setText("");
        } else {
            this.f64600a.setText(str);
        }
    }

    public void setItem_right_annotation(String str) {
        this.f64602c.setText(str);
    }

    public void setNotificationVisible(boolean z11) {
        this.f64605f.setVisibility(z11 ? 0 : 8);
    }

    public void setRightAnnotation(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f64602c.setText("");
        } else {
            this.f64602c.setText(str);
        }
    }

    public void setRightAnnotationVisible(boolean z11) {
        this.f64602c.setVisibility(z11 ? 0 : 8);
    }

    public void setRightArrowResource(@DrawableRes int i11) {
        this.f64604e.setImageResource(i11);
    }

    public void setRightArrowVisible(boolean z11) {
        this.f64604e.setVisibility(z11 ? 0 : 8);
    }

    public void setShowBeta(boolean z11) {
        this.f64607i = z11;
        TextView textView = this.f64603d;
        if (textView != null) {
            textView.setVisibility(z11 ? 0 : 8);
        }
    }

    public void setTitleHintColor(int i11) {
        this.f64600a.setTextColor(i11);
    }

    public ItemSettingLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemSettingLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(rz.g.view_item_setting_title_layout, (ViewGroup) this, true);
        this.f64600a = (TextView) findViewById(rz.f.item_title_hint);
        this.f64601b = (TextView) findViewById(rz.f.item_info);
        this.f64602c = (TextView) findViewById(rz.f.tv_right_annotation);
        this.f64604e = (ImageView) findViewById(rz.f.right_arrow);
        this.f64605f = (ImageView) findViewById(rz.f.iv_notification);
        this.f64603d = (TextView) findViewById(rz.f.tv_beta);
        this.f64602c.setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.ItemSettingLayout, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(rz.k.ItemSettingLayout_item_set_title_hint);
            String string2 = typedArrayObtainStyledAttributes.getString(rz.k.ItemSettingLayout_item_set_info);
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(rz.k.ItemSettingLayout_item_right_arrow_visible, false);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(rz.k.ItemSettingLayout_item_bottom_divider_visible, true);
            this.f64607i = typedArrayObtainStyledAttributes.getBoolean(rz.k.ItemSettingLayout_item_show_beta, false);
            String string3 = typedArrayObtainStyledAttributes.getString(rz.k.ItemSettingLayout_itemRightAnnotation);
            boolean z13 = typedArrayObtainStyledAttributes.getBoolean(rz.k.ItemSettingLayout_item_right_annotation_visible, false);
            int color = typedArrayObtainStyledAttributes.getColor(rz.k.ItemSettingLayout_item_set_title_hint_color, ViewCompat.MEASURED_STATE_MASK);
            this.f64606g = typedArrayObtainStyledAttributes.getBoolean(rz.k.ItemSettingLayout_item_set_info_visible, false);
            setItemTitleHint(string);
            setItemInfo(string2);
            setRightArrowVisible(z11);
            findViewById(rz.f.bottom_divider).setVisibility(z12 ? 0 : 4);
            setRightAnnotation(string3);
            setRightAnnotationVisible(z13);
            setTitleHintColor(color);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f64603d.setVisibility(this.f64607i ? 0 : 8);
    }
}
