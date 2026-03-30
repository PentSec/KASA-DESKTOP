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
public class RoomDetailFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RoomDetailFragment f50004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50005c;

    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RoomDetailFragment f50006c;

        a(RoomDetailFragment roomDetailFragment) {
            this.f50006c = roomDetailFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f50006c.deleteRoom();
        }
    }

    @UiThread
    public RoomDetailFragment_ViewBinding(RoomDetailFragment roomDetailFragment, View view) {
        this.f50004b = roomDetailFragment;
        roomDetailFragment.mToolbar = (Toolbar) c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        roomDetailFragment.mToolbarTitle = (TextView) c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        roomDetailFragment.mRoomDeviceListRecyclerView = (RecyclerView) c.d(view, R.id.recycle_room_device_list, "field 'mRoomDeviceListRecyclerView'", RecyclerView.class);
        View viewC = c.c(view, R.id.btn_delete_room, "field 'mDeleteRoomButton' and method 'deleteRoom'");
        roomDetailFragment.mDeleteRoomButton = (Button) c.b(viewC, R.id.btn_delete_room, "field 'mDeleteRoomButton'", Button.class);
        this.f50005c = viewC;
        viewC.setOnClickListener(new a(roomDetailFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        RoomDetailFragment roomDetailFragment = this.f50004b;
        if (roomDetailFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f50004b = null;
        roomDetailFragment.mToolbar = null;
        roomDetailFragment.mToolbarTitle = null;
        roomDetailFragment.mRoomDeviceListRecyclerView = null;
        roomDetailFragment.mDeleteRoomButton = null;
        this.f50005c.setOnClickListener(null);
        this.f50005c = null;
    }
}
