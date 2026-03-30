package com.tplink.iot.view.familymanager;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class EditFamilyNameActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditFamilyNameActivity f49965b;

    @UiThread
    public EditFamilyNameActivity_ViewBinding(EditFamilyNameActivity editFamilyNameActivity, View view) {
        this.f49965b = editFamilyNameActivity;
        editFamilyNameActivity.mHomeNameEditText = (DrawableEditText) c.d(view, R.id.edit_home_name_et, "field 'mHomeNameEditText'", DrawableEditText.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        EditFamilyNameActivity editFamilyNameActivity = this.f49965b;
        if (editFamilyNameActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49965b = null;
        editFamilyNameActivity.mHomeNameEditText = null;
    }
}
