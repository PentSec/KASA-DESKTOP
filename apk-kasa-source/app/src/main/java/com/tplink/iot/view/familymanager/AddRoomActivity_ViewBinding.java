package com.tplink.iot.view.familymanager;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import b.b;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.LineBreakLayout;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes5.dex */
public class AddRoomActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AddRoomActivity f49955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49956c;

    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AddRoomActivity f49957c;

        a(AddRoomActivity addRoomActivity) {
            this.f49957c = addRoomActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f49957c.addRoom();
        }
    }

    @UiThread
    public AddRoomActivity_ViewBinding(AddRoomActivity addRoomActivity, View view) {
        this.f49955b = addRoomActivity;
        View viewC = c.c(view, R.id.btn_add_room, "field 'mAddRoomBtn' and method 'addRoom'");
        addRoomActivity.mAddRoomBtn = (TPRefreshableButton2) c.b(viewC, R.id.btn_add_room, "field 'mAddRoomBtn'", TPRefreshableButton2.class);
        this.f49956c = viewC;
        viewC.setOnClickListener(new a(addRoomActivity));
        addRoomActivity.mAddRoomEditText = (DrawableEditText) c.d(view, R.id.add_room_name_et, "field 'mAddRoomEditText'", DrawableEditText.class);
        addRoomActivity.mLineBreakLayout = (LineBreakLayout) c.d(view, R.id.lineBreakLayout, "field 'mLineBreakLayout'", LineBreakLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        AddRoomActivity addRoomActivity = this.f49955b;
        if (addRoomActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49955b = null;
        addRoomActivity.mAddRoomBtn = null;
        addRoomActivity.mAddRoomEditText = null;
        addRoomActivity.mLineBreakLayout = null;
        this.f49956c.setOnClickListener(null);
        this.f49956c = null;
    }
}
