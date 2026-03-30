package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.devicefilterpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.discovery.c;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.devicefilterpicker.item.DeviceFilterItemView;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import j9.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceFilterPicker extends FrameLayout implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a<l9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f11585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l9.a f11586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceFilterItemView f11587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<m9.a> f11588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f11589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l9.b f11590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f11591g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceFilterPicker.this.f11587c.E();
            DeviceFilterPicker deviceFilterPicker = DeviceFilterPicker.this;
            deviceFilterPicker.h(deviceFilterPicker.f11587c.isChecked());
        }
    }

    public DeviceFilterPicker(Context context) {
        super(context);
        this.f11591g = new a();
    }

    private void d() {
        LinearLayout linearLayout = this.f11585a;
        if (linearLayout == null || linearLayout.getChildCount() <= 0) {
            return;
        }
        this.f11585a.removeAllViews();
    }

    private List<DeviceContext> e(List<String> list) {
        i iVarU = i.u();
        ArrayList arrayList = new ArrayList();
        AppManager appManagerC = iVarU.c();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            DeviceContext deviceContextZ = appManagerC.z(it.next());
            if (deviceContextZ != null) {
                arrayList.add(deviceContextZ);
            }
        }
        Collections.sort(arrayList, new c());
        return arrayList;
    }

    private List<m9.a> g(l9.a aVar) {
        ArrayList arrayList = new ArrayList();
        if (aVar.b() != null) {
            for (DeviceContext deviceContext : e(aVar.b())) {
                arrayList.add(new m9.a(deviceContext.getDeviceId(), aVar.c(deviceContext.getDeviceId())));
            }
        }
        return arrayList;
    }

    private m9.a getSelectAllDevicesViewModel() {
        return new m9.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(boolean z11) {
        if (this.f11588d == null || this.f11585a.getChildCount() == 0) {
            return;
        }
        for (m9.a aVar : this.f11588d) {
            aVar.f(z11);
            aVar.e(z11);
            if (z11) {
                this.f11590f.d(aVar.a());
            } else {
                this.f11590f.f(aVar.a());
            }
        }
        if (this.f11590f.e()) {
            this.f11589e.c(this.f11590f);
        } else {
            this.f11589e.d(this.f11590f);
        }
        for (int i11 = 0; i11 < this.f11585a.getChildCount(); i11++) {
            View childAt = this.f11585a.getChildAt(i11);
            if (childAt instanceof DeviceFilterItemView) {
                ((DeviceFilterItemView) childAt).B(this.f11588d.get(i11));
            }
        }
    }

    private void i(l9.a aVar) {
        this.f11590f.c(aVar);
        if (this.f11590f.e()) {
            this.f11589e.c(this.f11590f);
        } else {
            this.f11589e.d(this.f11590f);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void f(l9.a aVar) {
        this.f11586b = aVar;
        d();
        List<m9.a> listG = g(aVar);
        this.f11588d = listG;
        for (m9.a aVar2 : listG) {
            DeviceFilterItemView deviceFilterItemView = (DeviceFilterItemView) View.inflate(getContext(), j.view_device_filter_item, null);
            deviceFilterItemView.setActivityFilterBuilder(this.f11589e);
            deviceFilterItemView.setDeviceSearchContextBuilder(this.f11590f);
            deviceFilterItemView.B(aVar2);
            this.f11585a.addView(deviceFilterItemView);
        }
        i(aVar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11585a = (LinearLayout) findViewById(u7.i.devices_container);
        DeviceFilterItemView deviceFilterItemView = (DeviceFilterItemView) findViewById(u7.i.select_all_devices);
        this.f11587c = deviceFilterItemView;
        deviceFilterItemView.B(getSelectAllDevicesViewModel());
        this.f11587c.setOnClickListener(this.f11591g);
        this.f11590f = new l9.b();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a
    public void setActivityFilterDelegate(j9.c cVar) {
        this.f11589e = cVar.q1();
    }

    public l9.a getViewModel() {
        return this.f11586b;
    }

    public DeviceFilterPicker(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11591g = new a();
    }

    public DeviceFilterPicker(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f11591g = new a();
    }
}
