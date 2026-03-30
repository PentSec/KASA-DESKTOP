package com.tplink.iot.view.familymanager;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyListFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FamilyListFragment f49993b;

    @UiThread
    public FamilyListFragment_ViewBinding(FamilyListFragment familyListFragment, View view) {
        this.f49993b = familyListFragment;
        familyListFragment.mToolbar = (Toolbar) c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        familyListFragment.mToolbarTitle = (TextView) c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        familyListFragment.mHomeListRecyclerView = (RecyclerView) c.d(view, R.id.recycle_home_list, "field 'mHomeListRecyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        FamilyListFragment familyListFragment = this.f49993b;
        if (familyListFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49993b = null;
        familyListFragment.mToolbar = null;
        familyListFragment.mToolbarTitle = null;
        familyListFragment.mHomeListRecyclerView = null;
    }
}
