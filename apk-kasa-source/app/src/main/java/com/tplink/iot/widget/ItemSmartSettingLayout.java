package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class ItemSmartSettingLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f62616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f62617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f62618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f62619e;

    public ItemSmartSettingLayout(Context context) {
        this(context, null);
    }

    public void a(boolean z11) {
        TextView textView = (TextView) findViewById(R.id.tv_beta_tag);
        if (z11) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public void setBottomDividerVisible(boolean z11) {
        this.f62619e.setVisibility(z11 ? 0 : 4);
    }

    public void setItemEnable(boolean z11) {
        findViewById(R.id.rl_smart_settings).setAlpha(z11 ? 1.0f : 0.4f);
        findViewById(R.id.rl_smart_settings).setEnabled(z11);
    }

    public void setItemIcon(@DrawableRes int i11) {
        this.f62618d.setImageResource(i11);
    }

    public void setItemIconVisible(boolean z11) {
        this.f62618d.setVisibility(z11 ? 0 : 8);
    }

    public void setItemInfo(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f62616b.setVisibility(8);
            this.f62616b.setText("");
        } else {
            this.f62616b.setVisibility(0);
            this.f62616b.setText(charSequence);
        }
    }

    public void setItemTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f62615a.setText("");
        } else {
            this.f62615a.setText(str);
        }
    }

    public void setItemTitleTextColor(@ColorInt int i11) {
        this.f62615a.setTextColor(i11);
    }

    public void setRightArrowVisible(boolean z11) {
        this.f62617c.setVisibility(z11 ? 0 : 8);
    }

    public ItemSmartSettingLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemSmartSettingLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.view_item_smart_setting_layout, (ViewGroup) this, true);
        this.f62615a = (TextView) findViewById(R.id.item_title_hint);
        this.f62616b = (TextView) findViewById(R.id.item_info);
        this.f62618d = (ImageView) findViewById(R.id.iv_setting_item_icon);
        this.f62617c = (ImageView) findViewById(R.id.iv_item_right_icon);
        this.f62619e = findViewById(R.id.bottom_divider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ItemSmartSettingLayout, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(4);
            String string2 = typedArrayObtainStyledAttributes.getString(5);
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(2, true);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(3, true);
            boolean z13 = typedArrayObtainStyledAttributes.getBoolean(0, false);
            int color = typedArrayObtainStyledAttributes.getColor(6, ContextCompat.getColor(getContext(), R.color.common_iot_dark_black));
            setItemTitle(string);
            setItemInfo(string2);
            setItemIconVisible(z11);
            setRightArrowVisible(z12);
            setBottomDividerVisible(z13);
            setItemTitleTextColor(color);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
