package com.tplink.iot.view.familymanager;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import b.b;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes5.dex */
public class AddFamilyActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AddFamilyActivity f49944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49945c;

    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AddFamilyActivity f49946c;

        a(AddFamilyActivity addFamilyActivity) {
            this.f49946c = addFamilyActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f49946c.addHome();
        }
    }

    @UiThread
    public AddFamilyActivity_ViewBinding(AddFamilyActivity addFamilyActivity, View view) {
        this.f49944b = addFamilyActivity;
        View viewC = c.c(view, R.id.btn_add_home, "field 'mAddHomeBtn' and method 'addHome'");
        addFamilyActivity.mAddHomeBtn = (TPRefreshableButton2) c.b(viewC, R.id.btn_add_home, "field 'mAddHomeBtn'", TPRefreshableButton2.class);
        this.f49945c = viewC;
        viewC.setOnClickListener(new a(addFamilyActivity));
        addFamilyActivity.mAddHomeEditText = (DrawableEditText) c.d(view, R.id.add_home_et, "field 'mAddHomeEditText'", DrawableEditText.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        AddFamilyActivity addFamilyActivity = this.f49944b;
        if (addFamilyActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49944b = null;
        addFamilyActivity.mAddHomeBtn = null;
        addFamilyActivity.mAddHomeEditText = null;
        this.f49945c.setOnClickListener(null);
        this.f49945c = null;
    }
}
