package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.tplinkra.common.utils.TextUtils;
import rz.d;
import rz.f;
import rz.g;

/* JADX INFO: loaded from: classes6.dex */
public class TitleSelectorView extends LinearLayout implements RadioGroup.OnCheckedChangeListener, ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RadioButton f65042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioButton f65043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewPager f65044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioGroup f65045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f65046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f65047f;

    public interface a {
        void i2(int i11);
    }

    public TitleSelectorView(Context context) {
        this(context, null);
    }

    public void a(String str, String str2, int i11) {
        RadioButton radioButton;
        if (TextUtils.a(str) || TextUtils.a(str2) || (radioButton = this.f65042a) == null || this.f65043b == null) {
            return;
        }
        radioButton.setMinWidth(i11);
        this.f65043b.setMinWidth(i11);
        this.f65042a.setText(str);
        this.f65043b.setText(str2);
    }

    public int getCurrentSelectedTitleIndex() {
        return this.f65047f;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (i11 == f.tv_title_1) {
            this.f65047f = 0;
            this.f65042a.setTextColor(getContext().getResources().getColor(d.white));
            this.f65043b.setTextColor(getContext().getResources().getColor(d.color_999999));
            ViewPager viewPager = this.f65044c;
            if (viewPager != null) {
                viewPager.setCurrentItem(0);
            }
            a aVar = this.f65046e;
            if (aVar != null) {
                aVar.i2(0);
                return;
            }
            return;
        }
        if (i11 == f.tv_title_2) {
            this.f65047f = 1;
            this.f65042a.setTextColor(getContext().getResources().getColor(d.color_999999));
            this.f65043b.setTextColor(getContext().getResources().getColor(d.white));
            ViewPager viewPager2 = this.f65044c;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(1);
            }
            a aVar2 = this.f65046e;
            if (aVar2 != null) {
                aVar2.i2(1);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        this.f65045d.check(i11 == 0 ? f.tv_title_1 : f.tv_title_2);
    }

    public void setOnSelectedTitleListener(a aVar) {
        this.f65046e = aVar;
    }

    public void setSelectedTitleIndex(int i11) {
        this.f65045d.check(i11 == 0 ? f.tv_title_1 : f.tv_title_2);
    }

    public void setShowColorTemperature(boolean z11) {
        this.f65042a.setVisibility(z11 ? 0 : 8);
    }

    public TitleSelectorView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TitleSelectorView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65047f = 0;
        LayoutInflater.from(context).inflate(g.view_title_selector, (ViewGroup) this, true);
        setOrientation(0);
        RadioGroup radioGroup = (RadioGroup) findViewById(f.f88505rg);
        this.f65045d = radioGroup;
        radioGroup.setOnCheckedChangeListener(this);
        int i12 = f.tv_title_1;
        this.f65042a = (RadioButton) findViewById(i12);
        this.f65043b = (RadioButton) findViewById(f.tv_title_2);
        this.f65045d.check(i12);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}
