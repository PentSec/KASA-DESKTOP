package com.tplink.hellotp.features.devicesettings.camera.rotation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSetRotationChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListItemViewWithCheckBox f16588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListItemViewWithCheckBox f16589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f16590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f16591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f16592e;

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
        this.f16592e = new a();
    }

    private void c() {
        this.f16588a.setItemTitle(getResources().getString(p.kc_video_rotation_normal));
        this.f16588a.setItemText(getResources().getString(p.VideoRotation_NormalDesc));
        this.f16588a.setOnClickListener(this.f16592e);
        this.f16589b.setItemTitle(getResources().getString(p.kc_video_rotation_upside_down));
        this.f16589b.setItemText(getResources().getString(p.VideoRotation_UpsideDownDesc));
        this.f16589b.setOnClickListener(this.f16592e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f16590c.setImageResource(h.normal);
        this.f16588a.setChecked(true);
        this.f16589b.setChecked(false);
        this.f16591d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f16590c.setImageResource(h.upside_down);
        this.f16588a.setChecked(false);
        this.f16589b.setChecked(true);
        this.f16591d = 180;
    }

    public Integer getRotationDegree() {
        return this.f16591d;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f16588a = (ListItemViewWithCheckBox) findViewById(i.radio_normal);
        this.f16589b = (ListItemViewWithCheckBox) findViewById(i.radio_upside_down);
        this.f16590c = (ImageView) findViewById(i.image_preview);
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
        this.f16592e = new a();
    }

    public KCSetRotationChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16592e = new a();
    }
}
