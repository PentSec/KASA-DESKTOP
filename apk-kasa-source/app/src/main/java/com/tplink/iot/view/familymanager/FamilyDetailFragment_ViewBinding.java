package com.tplink.iot.view.familymanager;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class FamilyDetailFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FamilyDetailFragment f49985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49986c;

    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FamilyDetailFragment f49987c;

        a(FamilyDetailFragment familyDetailFragment) {
            this.f49987c = familyDetailFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49987c.deleteHome();
        }
    }

    @UiThread
    public FamilyDetailFragment_ViewBinding(FamilyDetailFragment familyDetailFragment, View view) {
        this.f49985b = familyDetailFragment;
        familyDetailFragment.mToolbar = (Toolbar) c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        familyDetailFragment.mToolbarTitle = (TextView) c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        familyDetailFragment.mRoomListRecyclerView = (RecyclerView) c.d(view, R.id.recycle_room_list, "field 'mRoomListRecyclerView'", RecyclerView.class);
        View viewC = c.c(view, R.id.btn_delete_home, "field 'mDeleteHomeButton' and method 'deleteHome'");
        familyDetailFragment.mDeleteHomeButton = (Button) c.b(viewC, R.id.btn_delete_home, "field 'mDeleteHomeButton'", Button.class);
        this.f49986c = viewC;
        viewC.setOnClickListener(new a(familyDetailFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        FamilyDetailFragment familyDetailFragment = this.f49985b;
        if (familyDetailFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49985b = null;
        familyDetailFragment.mToolbar = null;
        familyDetailFragment.mToolbarTitle = null;
        familyDetailFragment.mRoomListRecyclerView = null;
        familyDetailFragment.mDeleteHomeButton = null;
        this.f49986c.setOnClickListener(null);
        this.f49986c = null;
    }
}
