package com.tplink.iot.view.familymanager;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class EditRoomNameActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditRoomNameActivity f49972b;

    @UiThread
    public EditRoomNameActivity_ViewBinding(EditRoomNameActivity editRoomNameActivity, View view) {
        this.f49972b = editRoomNameActivity;
        editRoomNameActivity.mRoomNameEditText = (DrawableEditText) c.d(view, R.id.edit_room_name_et, "field 'mRoomNameEditText'", DrawableEditText.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        EditRoomNameActivity editRoomNameActivity = this.f49972b;
        if (editRoomNameActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49972b = null;
        editRoomNameActivity.mRoomNameEditText = null;
    }
}
