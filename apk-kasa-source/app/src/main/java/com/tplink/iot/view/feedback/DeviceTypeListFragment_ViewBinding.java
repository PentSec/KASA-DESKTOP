package com.tplink.iot.view.feedback;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceTypeListFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceTypeListFragment f50125b;

    @UiThread
    public DeviceTypeListFragment_ViewBinding(DeviceTypeListFragment deviceTypeListFragment, View view) {
        this.f50125b = deviceTypeListFragment;
        deviceTypeListFragment.mToolbar = (Toolbar) b.c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        deviceTypeListFragment.mToolbarTitle = (TextView) b.c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        deviceTypeListFragment.mDeviceTypeListRecyclerView = (RecyclerView) b.c.d(view, R.id.recycle_device_type_list, "field 'mDeviceTypeListRecyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        DeviceTypeListFragment deviceTypeListFragment = this.f50125b;
        if (deviceTypeListFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f50125b = null;
        deviceTypeListFragment.mToolbar = null;
        deviceTypeListFragment.mToolbarTitle = null;
        deviceTypeListFragment.mDeviceTypeListRecyclerView = null;
    }
}
