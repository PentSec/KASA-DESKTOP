package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.devicefilterpicker.item;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplinkra.iot.devices.DeviceContext;
import j9.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceFilterItemView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f11593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableImageView f11594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m9.a f11595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f11596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppManager f11597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l9.b f11598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f11599g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceFilterItemView.this.f11595c.c()) {
                return;
            }
            DeviceFilterItemView.this.f11594b.toggle();
            DeviceFilterItemView.this.f11595c.f(DeviceFilterItemView.this.f11594b.isChecked());
            DeviceFilterItemView.this.G();
        }
    }

    public DeviceFilterItemView(Context context) {
        super(context);
        this.f11599g = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (this.f11596d == null || this.f11598f == null) {
            return;
        }
        if (this.f11594b.isChecked()) {
            this.f11598f.d(this.f11595c.a());
        } else {
            this.f11598f.f(this.f11595c.a());
        }
        if (this.f11598f.e()) {
            this.f11596d.c(this.f11598f);
        } else {
            this.f11596d.d(this.f11598f);
        }
    }

    public void B(m9.a aVar) {
        if (aVar.a() != null || aVar.b()) {
            this.f11595c = aVar;
            if (aVar.b()) {
                this.f11593a.setText(p.activity_center_device_picker_all);
            } else {
                DeviceContext deviceContextZ = this.f11597e.z(aVar.a());
                if (deviceContextZ != null) {
                    this.f11593a.setText(deviceContextZ.getDeviceAlias());
                }
            }
            this.f11594b.setChecked(aVar.d());
            G();
        }
    }

    public void E() {
        this.f11594b.toggle();
    }

    public boolean isChecked() {
        return this.f11594b.isChecked();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11593a = (TextView) findViewById(i.device_alias);
        this.f11594b = (CheckableImageView) findViewById(i.checkbox);
        setOnClickListener(this.f11599g);
        this.f11597e = x7.i.u().c();
    }

    public void setActivityFilterBuilder(b bVar) {
        this.f11596d = bVar;
    }

    public void setDeviceSearchContextBuilder(l9.b bVar) {
        this.f11598f = bVar;
    }

    public DeviceFilterItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11599g = new a();
    }

    public DeviceFilterItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f11599g = new a();
    }
}
