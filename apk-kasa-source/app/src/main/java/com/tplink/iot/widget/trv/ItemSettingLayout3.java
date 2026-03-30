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
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class ItemSettingLayout3 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f63705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f63706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f63707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f63708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f63709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f63710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f63711g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63712i;

    public ItemSettingLayout3(Context context) {
        this(context, null);
    }

    public TextView getItemInfoTextView() {
        return this.f63706b;
    }

    public TextView getRightAnnotationTv() {
        return this.f63707c;
    }

    public ImageView getRightIv() {
        return this.f63711g;
    }

    public void setBottomLineVisible(boolean z11) {
        findViewById(R.id.bottom_divider).setVisibility(z11 ? 0 : 4);
    }

    public void setItemInfoColor(int i11) {
        this.f63706b.setTextColor(i11);
    }

    public void setItemLeftInfoTv(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f63708d.setText("");
        } else {
            this.f63708d.setText(charSequence);
        }
    }

    public void setItemLeftInfoVisible(boolean z11) {
        this.f63708d.setVisibility(z11 ? 0 : 8);
    }

    public void setItemRightInfo(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) || this.f63712i) {
            this.f63706b.setVisibility(0);
            this.f63706b.setText(charSequence);
        } else {
            this.f63706b.setVisibility(8);
            this.f63706b.setText("");
        }
    }

    public void setItemTitleHint(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f63705a.setText("");
        } else {
            this.f63705a.setText(str);
        }
    }

    public void setNotificationVisible(boolean z11) {
        this.f63710f.setVisibility(z11 ? 0 : 8);
    }

    public void setRightAnnotationColor(int i11) {
        this.f63707c.setTextColor(i11);
    }

    public void setRightAnnotationTv(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f63707c.setText("");
        } else {
            this.f63707c.setText(charSequence);
        }
    }

    public void setRightArrowVisible(boolean z11) {
        this.f63709e.setVisibility(z11 ? 0 : 8);
    }

    public void setRightImage(int i11) {
        this.f63711g.setActivated(true);
        this.f63711g.setImageResource(i11);
        this.f63711g.setVisibility(0);
    }

    public ItemSettingLayout3(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemSettingLayout3(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.view_item_setting_title_layout3, (ViewGroup) this, true);
        this.f63705a = (TextView) findViewById(R.id.item_title_hint);
        this.f63708d = (TextView) findViewById(R.id.item_left_info_tv);
        this.f63707c = (TextView) findViewById(R.id.right_annotation_tv);
        this.f63706b = (TextView) findViewById(R.id.item_info);
        this.f63711g = (ImageView) findViewById(R.id.right_iv);
        this.f63709e = (ImageView) findViewById(R.id.right_arrow);
        this.f63710f = (ImageView) findViewById(R.id.iv_notification);
        this.f63706b.setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ItemSettingLayout2, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(8);
            String string2 = typedArrayObtainStyledAttributes.getString(4);
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(5, false);
            String string3 = typedArrayObtainStyledAttributes.getString(6);
            this.f63712i = typedArrayObtainStyledAttributes.getBoolean(7, false);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(3, false);
            boolean z13 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            String string4 = typedArrayObtainStyledAttributes.getString(1);
            int color = typedArrayObtainStyledAttributes.getColor(2, ContextCompat.getColor(getContext(), R.color.color_7C7C7C));
            setItemTitleHint(string);
            if (this.f63707c != null) {
                setRightAnnotationTv(string4);
                this.f63707c.setTextColor(color);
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
