package com.tplink.libbaseui.base.widget.colorbulb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import rz.e;
import rz.f;
import rz.g;
import rz.h;
import rz.i;

/* JADX INFO: loaded from: classes6.dex */
public class DetailBottomRuleViewV2 extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f65008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f65009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f65010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f65011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f65012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f65013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f65014g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f65015i;

    public interface a {
        void onBottomRuleClick(View view);
    }

    public DetailBottomRuleViewV2(Context context) {
        this(context, null);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private void a(int i11) {
        if (i11 == 0) {
            this.f65009b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getContext().getResources().getDrawable(h.ic_mode), (Drawable) null, (Drawable) null);
            this.f65012e.setVisibility(0);
            this.f65013f.setVisibility(8);
            this.f65009b.setText(i.scene_theme);
            return;
        }
        this.f65012e.setVisibility(8);
        this.f65013f.setVisibility(0);
        this.f65009b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getContext().getResources().getDrawable(e.ic_mode_back), (Drawable) null, (Drawable) null);
        this.f65009b.setText("");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == f.item_mode) {
            int i11 = this.f65014g == 0 ? 1 : 0;
            this.f65014g = i11;
            a(i11);
        } else {
            a aVar = this.f65015i;
            if (aVar != null) {
                aVar.onBottomRuleClick(view);
            }
        }
    }

    public void setLightEffectListNames(String str, int i11, String str2, int i12) {
        this.f65010c.setText(str);
        this.f65011d.setText(str2);
        this.f65010c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getContext().getResources().getDrawable(i11), (Drawable) null, (Drawable) null);
        this.f65011d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getContext().getResources().getDrawable(i12), (Drawable) null, (Drawable) null);
    }

    public void setOnBottomRuleClickListener(a aVar) {
        this.f65015i = aVar;
    }

    public void setSupportLightEffect(boolean z11) {
        this.f65008a = z11;
        if (z11) {
            this.f65009b.setVisibility(0);
        } else {
            this.f65009b.setVisibility(8);
            this.f65013f.setVisibility(8);
        }
    }

    public DetailBottomRuleViewV2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DetailBottomRuleViewV2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65008a = false;
        this.f65014g = 0;
        LayoutInflater.from(context).inflate(g.view_color_detail_bottom_rule_layout_v2, (ViewGroup) this, true);
        this.f65012e = findViewById(f.ll_rules);
        this.f65013f = findViewById(f.ll_mode_light_effect);
        this.f65009b = (TextView) findViewById(f.item_mode);
        this.f65010c = (TextView) findViewById(f.mode_direct);
        this.f65011d = (TextView) findViewById(f.mode_breath);
        this.f65009b.setOnClickListener(this);
        this.f65010c.setOnClickListener(this);
        this.f65011d.setOnClickListener(this);
        findViewById(f.mode_schedule).setOnClickListener(this);
        findViewById(f.mode_away).setOnClickListener(this);
        findViewById(f.mode_timer).setOnClickListener(this);
        setSupportLightEffect(false);
    }
}
