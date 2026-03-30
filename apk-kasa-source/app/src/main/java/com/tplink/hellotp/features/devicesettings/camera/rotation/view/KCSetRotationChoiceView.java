package com.tplink.hellotp.features.devicesettings.camera.rotation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import gh.b;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSetRotationChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private gh.a f16596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gh.a f16597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f16598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CheckableContainerLayout f16599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f16600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f16601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f16602g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == i.radio_normal) {
                KCSetRotationChoiceView.this.d();
            } else if (view.getId() == i.radio_upside_down) {
                KCSetRotationChoiceView.this.e();
            }
        }
    }

    public KCSetRotationChoiceView(Context context) {
        super(context);
        this.f16602g = new a();
    }

    private void c() {
        this.f16596a.a(new b.C0502b().o(getResources().getString(p.kc_video_rotation_normal)).t(getResources().getString(p.VideoRotation_NormalDesc)).n());
        this.f16598c.setOnClickListener(this.f16602g);
        this.f16597b.a(new b.C0502b().o(getResources().getString(p.kc_video_rotation_upside_down)).t(getResources().getString(p.VideoRotation_UpsideDownDesc)).n());
        this.f16599d.setOnClickListener(this.f16602g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f16600e.setImageResource(h.normal);
        this.f16598c.setChecked(true);
        this.f16599d.setChecked(false);
        this.f16601f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f16600e.setImageResource(h.upside_down);
        this.f16598c.setChecked(false);
        this.f16599d.setChecked(true);
        this.f16601f = 180;
    }

    public Integer getRotationDegree() {
        return this.f16601f;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f16598c = (CheckableContainerLayout) findViewById(i.radio_normal);
        this.f16599d = (CheckableContainerLayout) findViewById(i.radio_upside_down);
        this.f16600e = (ImageView) findViewById(i.image_preview);
        this.f16596a = new gh.a(this.f16598c);
        this.f16597b = new gh.a(this.f16599d);
        c();
    }

    public void setRotationDegree(Integer num) {
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            d();
        } else {
            if (iIntValue != 180) {
                return;
            }
            e();
        }
    }

    public KCSetRotationChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16602g = new a();
    }

    public KCSetRotationChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16602g = new a();
    }
}
