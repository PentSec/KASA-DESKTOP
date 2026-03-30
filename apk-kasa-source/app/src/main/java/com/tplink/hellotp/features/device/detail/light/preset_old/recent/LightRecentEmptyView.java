package com.tplink.hellotp.features.device.detail.light.preset_old.recent;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.hellotp.features.device.b;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LightRecentEmptyView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f14388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f14389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f14390c;

    public LightRecentEmptyView(Context context) {
        super(context);
        a();
    }

    private void a() {
        if (isInEditMode()) {
            return;
        }
        b bVar = new b();
        this.f14390c = bVar;
        bVar.c();
    }

    private void setEmptyImageView(int i11) {
        this.f14388a.setImageResource(i11);
    }

    private void setEmptyTextView(String str) {
        this.f14389b.setText(str);
    }

    public void b(DeviceContext deviceContext) {
        b.C0246b c0246bA = this.f14390c.a(deviceContext);
        if (c0246bA instanceof b.d) {
            setEmptyImageView(h.lb_color_presets);
            setEmptyTextView(getResources().getString(p.presets_and_recents_no_recents_color));
        } else if (c0246bA instanceof b.f) {
            setEmptyImageView(h.lb_white_presets);
            setEmptyTextView(getResources().getString(p.presets_and_recents_no_recents_temp));
        } else if (c0246bA instanceof b.e) {
            setEmptyImageView(h.lb_brightness_presets);
            setEmptyTextView(getResources().getString(p.presets_and_recents_no_recents_brightness));
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f14388a = (ImageView) findViewById(i.empty_view_icon);
        this.f14389b = (TextView) findViewById(i.empty_view_text);
    }

    public LightRecentEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public LightRecentEmptyView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a();
    }
}
