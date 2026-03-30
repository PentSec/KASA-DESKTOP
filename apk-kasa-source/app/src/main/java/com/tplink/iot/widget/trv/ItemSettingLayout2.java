package com.tplink.iot.widget.trv;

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
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class ItemSettingLayout2 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f63697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f63698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f63699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f63700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f63701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f63702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f63703g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63704i;

    public ItemSettingLayout2(Context context) {
        this(context, null);
    }

    public TextView getItemInfoTextView() {
        return this.f63698b;
    }

    public TextView getRightAnnotationTv() {
        return this.f63699c;
    }

    public ImageView getRightIv() {
        return this.f63703g;
    }

    public void setBottomLineVisible(boolean z11) {
        findViewById(R.id.bottom_divider).setVisibility(z11 ? 0 : 4);
    }

    public void setItemInfoColor(int i11) {
        this.f63698b.setTextColor(i11);
    }

    public void setItemLeftInfoTv(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f63700d.setText("");
        } else {
            this.f63700d.setText(charSequence);
        }
    }

    public void setItemLeftInfoVisible(boolean z11) {
        this.f63700d.setVisibility(z11 ? 0 : 8);
    }

    public void setItemRightInfo(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) || this.f63704i) {
            this.f63698b.setVisibility(0);
            this.f63698b.setText(charSequence);
        } else {
            this.f63698b.setVisibility(8);
            this.f63698b.setText("");
        }
    }

    public void setItemTitleHint(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f63697a.setText("");
        } else {
            this.f63697a.setText(str);
        }
    }

    public void setNotificationVisible(boolean z11) {
        this.f63702f.setVisibility(z11 ? 0 : 8);
    }

    public void setRightAnnotationColor(int i11) {
        this.f63699c.setTextColor(i11);
    }

    public void setRightAnnotationTv(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f63699c.setText("");
        } else {
            this.f63699c.setText(charSequence);
        }
    }

    public void setRightAnnotationTvStartDrawable(@DrawableRes int i11) {
        this.f63699c.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, 0, 0, 0);
    }

    public void setRightAnnotationTvVisible(boolean z11) {
        this.f63699c.setVisibility(z11 ? 0 : 8);
    }

    public void setRightArrowVisible(boolean z11) {
        this.f63701e.setVisibility(z11 ? 0 : 8);
    }

    public void setRightImage(int i11) {
        this.f63703g.setActivated(true);
        this.f63703g.setImageResource(i11);
        this.f63703g.setVisibility(0);
    }

    public ItemSettingLayout2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemSettingLayout2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.view_item_setting_title_layout2, (ViewGroup) this, true);
        this.f63697a = (TextView) findViewById(R.id.item_title_hint);
        this.f63700d = (TextView) findViewById(R.id.item_left_info_tv);
        this.f63699c = (TextView) findViewById(R.id.right_annotation_tv);
        this.f63698b = (TextView) findViewById(R.id.item_info);
        this.f63703g = (ImageView) findViewById(R.id.right_iv);
        this.f63701e = (ImageView) findViewById(R.id.right_arrow);
        this.f63702f = (ImageView) findViewById(R.id.iv_notification);
        this.f63698b.setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ItemSettingLayout2, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(8);
            String string2 = typedArrayObtainStyledAttributes.getString(4);
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(5, false);
            String string3 = typedArrayObtainStyledAttributes.getString(6);
            this.f63704i = typedArrayObtainStyledAttributes.getBoolean(7, false);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(3, false);
            boolean z13 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            String string4 = typedArrayObtainStyledAttributes.getString(1);
            int color = typedArrayObtainStyledAttributes.getColor(2, ContextCompat.getColor(getContext(), R.color.color_7C7C7C));
            setItemTitleHint(string);
            if (this.f63699c != null) {
                setRightAnnotationTv(string4);
                this.f63699c.setTextColor(color);
            }
            setItemLeftInfoVisible(z11);
            setItemLeftInfoTv(string2);
            setItemRightInfo(string3);
            setRightArrowVisible(z12);
            findViewById(R.id.bottom_divider).setVisibility(z13 ? 0 : 4);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
