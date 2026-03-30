package com.tplink.hellotp.features.device.detail.light_old;

import ae.g;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.tplink.hellotp.util.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbDetailCircadianView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f14438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewSwitcher f14439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f14440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f14441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f14442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f14443f;

    public SmartBulbDetailCircadianView(Context context) {
        super(context);
    }

    private void a(int i11, int i12) {
        this.f14442e.setColorFilter(h.f(i11), PorterDuff.Mode.MULTIPLY);
        this.f14443f.setText(String.valueOf(i12) + "%");
    }

    private void b(int i11, int i12) {
        this.f14441d.setColorFilter(h.f(i11), PorterDuff.Mode.MULTIPLY);
        this.f14440c.setText(String.valueOf(i12) + "%");
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14438a = (ImageView) findViewById(i.circadian_mode_graphic);
        this.f14439b = (ViewSwitcher) findViewById(i.circadian_on_off_switcher);
        this.f14441d = (ImageView) findViewById(i.circadian_currently_on_color);
        this.f14440c = (TextView) findViewById(i.circadian_currently_on_text);
        this.f14442e = (ImageView) findViewById(i.circadian_currently_off_color);
        this.f14443f = (TextView) findViewById(i.circadian_currently_off_text);
    }

    public void setCircadianModeState(g gVar) {
        b(gVar.d().intValue(), gVar.c().intValue());
        a(gVar.d().intValue(), gVar.c().intValue());
    }

    public void setCircadianRelayState(boolean z11) {
        this.f14438a.setActivated(z11);
        if (z11 && this.f14439b.getDisplayedChild() == 0) {
            this.f14439b.showNext();
        } else {
            if (z11 || this.f14439b.getDisplayedChild() != 1) {
                return;
            }
            this.f14439b.showNext();
        }
    }

    public SmartBulbDetailCircadianView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SmartBulbDetailCircadianView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
