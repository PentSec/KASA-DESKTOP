package com.tplink.hellotp.features.device.detail.dimmer.smartmode;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.CircleTimePickerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartModeView extends LinearLayout implements CircleTimePickerView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextViewPlus f13598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircleTimePickerView f13599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f13600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f13601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f13602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f13603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f13604g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13605i;

    public interface a {
        void b();

        void c(int i11);

        void s0(int i11);
    }

    public SmartModeView(Context context) {
        super(context);
        this.f13605i = true;
    }

    private void c(Context context) {
        this.f13603f = context;
        this.f13598a = (TextViewPlus) findViewById(i.tv_smart_mode_status);
        f(true, null);
        this.f13599b = (CircleTimePickerView) findViewById(i.timer_selector);
        this.f13600c = (ImageView) findViewById(i.iv_manual_mode);
        this.f13601d = (ImageView) findViewById(i.iv_smart_mode);
        this.f13602e = (TextView) findViewById(i.tv_manual_mode);
        this.f13599b.setOnTimeChanged(this);
        this.f13600c.setOnClickListener(new View.OnClickListener() { // from class: oc.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84040a.d(view);
            }
        });
        this.f13601d.setOnClickListener(new View.OnClickListener() { // from class: oc.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84041a.e(view);
            }
        });
        this.f13599b.setDragAble(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        a aVar = this.f13604g;
        if (aVar != null) {
            aVar.c(this.f13599b.getSelectedPos());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        a aVar = this.f13604g;
        if (aVar != null) {
            aVar.b();
        }
    }

    private void f(boolean z11, Routine routine) {
        this.f13598a.setText(oc.a.k(this.f13603f, z11, routine));
    }

    @Override // com.tplink.hellotp.ui.CircleTimePickerView.a
    public void e0(int i11) {
        a aVar = this.f13604g;
        if (aVar != null) {
            aVar.s0(i11);
        }
    }

    public void setShouldAutoChangeSelected(boolean z11) {
        this.f13605i = z11;
    }

    public void setSmartModeChangeListener(a aVar) {
        this.f13604g = aVar;
    }

    public SmartModeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13605i = true;
        View.inflate(context, j.view_smart_mode_control, this);
        c(context);
    }

    public SmartModeView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13605i = true;
    }

    @Override // com.tplink.hellotp.ui.CircleTimePickerView.a
    public void J6(int i11, int i12, int i13) {
    }
}
