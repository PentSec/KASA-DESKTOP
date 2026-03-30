package com.tplink.hellotp.features.accountmanagement.electiveconsent;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import on.a;
import on.c;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ElectiveConsentsActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f11459f;

    public static void oh(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) ElectiveConsentsActivity.class));
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        this.f11459f.o(fragment, str);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        String str = ElectiveConsentsFragment.f11460v;
        ElectiveConsentsFragment electiveConsentsFragmentCe = ElectiveConsentsFragment.ce(true);
        c cVar = new c(this, str);
        this.f11459f = cVar;
        cVar.i();
        L2(electiveConsentsFragmentCe, str);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
