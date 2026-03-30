package com.tplink.iot.view.login;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CloudRegionChooseActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudRegionChooseActivity f55377b;

    @UiThread
    public CloudRegionChooseActivity_ViewBinding(CloudRegionChooseActivity cloudRegionChooseActivity, View view) {
        this.f55377b = cloudRegionChooseActivity;
        cloudRegionChooseActivity.mToolbar = (Toolbar) c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        CloudRegionChooseActivity cloudRegionChooseActivity = this.f55377b;
        if (cloudRegionChooseActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f55377b = null;
        cloudRegionChooseActivity.mToolbar = null;
    }
}
