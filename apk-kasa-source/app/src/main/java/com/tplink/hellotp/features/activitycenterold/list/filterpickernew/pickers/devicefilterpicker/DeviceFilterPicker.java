package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.devicefilterpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import gh.b;
import r9.b;
import r9.c;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceFilterPicker extends FrameLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a<t9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t9.a f11713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f11714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t9.b f11715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gh.a f11716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f11717e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceFilterPicker.this.f11717e != null) {
                DeviceFilterPicker.this.f11717e.ba(DeviceFilterPicker.this.f11713a);
            }
        }
    }

    public DeviceFilterPicker(Context context) {
        super(context);
    }

    private void e(t9.a aVar) {
        this.f11715c.c(aVar);
        if (this.f11715c.e()) {
            this.f11714b.c(this.f11715c);
        } else {
            this.f11714b.d(this.f11715c);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(t9.a aVar) {
        this.f11713a = aVar;
        int size = aVar.c().size();
        if (size <= 0 || size == aVar.b().size()) {
            this.f11716d.x(getResources().getString(p.activity_center_device_picker_all));
        } else {
            this.f11716d.x(String.valueOf(size));
        }
        e(aVar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f11715c = new t9.b();
        gh.a aVar = new gh.a(findViewById(i.view_device_filter_row));
        this.f11716d = aVar;
        aVar.a(new b.C0502b().o(getResources().getString(p.activity_center_filter_devices)).p(new a()).n());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a
    public void setActivityFilterDelegate(c cVar) {
        this.f11717e = cVar;
        this.f11714b = cVar.q1();
    }

    public DeviceFilterPicker(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public t9.a getViewModel() {
        return this.f11713a;
    }

    public DeviceFilterPicker(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
