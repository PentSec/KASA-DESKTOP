package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;

/* JADX INFO: loaded from: classes6.dex */
public class ItemSunriseSunsetSetting extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPCheckboxCompat f62620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f62621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f62622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f62623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f62624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f62626g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ItemSunriseSunsetSetting.this.f62626g != null) {
                ItemSunriseSunsetSetting.this.f62626g.onOffsetSettingClick(ItemSunriseSunsetSetting.this);
            }
        }
    }

    public interface b {
        void onOffsetSettingClick(View view);
    }

    public ItemSunriseSunsetSetting(Context context) {
        this(context, null);
    }

    public boolean b() {
        return this.f62620a.isChecked();
    }

    public ImageView getOffsetSettingImageView() {
        return this.f62623d;
    }

    public void setChecked(boolean z11) {
        this.f62620a.setChecked(z11);
        if (this.f62625f == 1) {
            return;
        }
        if (z11) {
            this.f62622c.setVisibility(0);
            this.f62623d.setVisibility(0);
        } else {
            this.f62622c.setVisibility(8);
            this.f62623d.setVisibility(4);
        }
    }

    public void setItemTitle(int i11) {
        this.f62621b.setText(i11);
    }

    public void setItemType(int i11) {
        this.f62625f = i11;
    }

    public void setOffset(String str) {
        this.f62622c.setText(str);
    }

    public void setOnOffsetSettingClickListener(b bVar) {
        this.f62626g = bVar;
    }

    public ItemSunriseSunsetSetting(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemSunriseSunsetSetting(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62625f = 0;
        LayoutInflater.from(context).inflate(R.layout.view_sunrise_sunset_setting, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ItemSunriseSunsetSetting, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f62624e = typedArrayObtainStyledAttributes.getString(0);
            this.f62625f = typedArrayObtainStyledAttributes.getInt(1, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f62620a = (TPCheckboxCompat) findViewById(R.id.cb_check);
        this.f62621b = (TextView) findViewById(R.id.tv_title);
        this.f62622c = (TextView) findViewById(R.id.tv_offset);
        this.f62623d = (ImageView) findViewById(R.id.iv_offset_setting);
        this.f62620a.setClickable(false);
        this.f62622c.setVisibility(8);
        this.f62623d.setVisibility(4);
        String str = this.f62624e;
        if (str != null) {
            this.f62621b.setText(str);
        }
        this.f62623d.setOnClickListener(new a());
    }
}
