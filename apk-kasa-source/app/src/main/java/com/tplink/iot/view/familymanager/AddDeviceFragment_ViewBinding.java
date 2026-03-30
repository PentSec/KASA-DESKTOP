package com.tplink.iot.view.familymanager;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes5.dex */
public class AddDeviceFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AddDeviceFragment f49933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49934c;

    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AddDeviceFragment f49935c;

        a(AddDeviceFragment addDeviceFragment) {
            this.f49935c = addDeviceFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49935c.addDevices();
        }
    }

    @UiThread
    public AddDeviceFragment_ViewBinding(AddDeviceFragment addDeviceFragment, View view) {
        this.f49933b = addDeviceFragment;
        addDeviceFragment.mToolbar = (Toolbar) c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        addDeviceFragment.mToolbarTitle = (TextView) c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        addDeviceFragment.mAddDeviceRecyclerView = (RecyclerView) c.d(view, R.id.recycle_add_device_list, "field 'mAddDeviceRecyclerView'", RecyclerView.class);
        View viewC = c.c(view, R.id.btn_add_device, "field 'mAddDeviceBtn' and method 'addDevices'");
        addDeviceFragment.mAddDeviceBtn = (TPRefreshableButton2) c.b(viewC, R.id.btn_add_device, "field 'mAddDeviceBtn'", TPRefreshableButton2.class);
        this.f49934c = viewC;
        viewC.setOnClickListener(new a(addDeviceFragment));
        addDeviceFragment.mNoDeviceAddedTv = (TextView) c.d(view, R.id.tv_no_device_added, "field 'mNoDeviceAddedTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        AddDeviceFragment addDeviceFragment = this.f49933b;
        if (addDeviceFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49933b = null;
        addDeviceFragment.mToolbar = null;
        addDeviceFragment.mToolbarTitle = null;
        addDeviceFragment.mAddDeviceRecyclerView = null;
        addDeviceFragment.mAddDeviceBtn = null;
        addDeviceFragment.mNoDeviceAddedTv = null;
        this.f49934c.setOnClickListener(null);
        this.f49934c = null;
    }
}
