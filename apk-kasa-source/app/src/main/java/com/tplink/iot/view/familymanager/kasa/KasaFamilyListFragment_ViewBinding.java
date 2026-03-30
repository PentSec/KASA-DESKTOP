package com.tplink.iot.view.familymanager.kasa;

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
public class KasaFamilyListFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KasaFamilyListFragment f50012b;

    @UiThread
    public KasaFamilyListFragment_ViewBinding(KasaFamilyListFragment kasaFamilyListFragment, View view) {
        this.f50012b = kasaFamilyListFragment;
        kasaFamilyListFragment.mToolbar = (Toolbar) c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        kasaFamilyListFragment.mToolbarTitle = (TextView) c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        kasaFamilyListFragment.mHomeListRecyclerView = (RecyclerView) c.d(view, R.id.recycle_home_list, "field 'mHomeListRecyclerView'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        KasaFamilyListFragment kasaFamilyListFragment = this.f50012b;
        if (kasaFamilyListFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f50012b = null;
        kasaFamilyListFragment.mToolbar = null;
        kasaFamilyListFragment.mToolbarTitle = null;
        kasaFamilyListFragment.mHomeListRecyclerView = null;
    }
}
