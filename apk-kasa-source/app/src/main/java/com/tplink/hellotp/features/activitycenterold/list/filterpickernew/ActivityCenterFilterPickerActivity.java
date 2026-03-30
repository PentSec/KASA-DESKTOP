package com.tplink.hellotp.features.activitycenterold.list.filterpickernew;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.FilterPickerHelper;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import r9.b;
import r9.c;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCenterFilterPickerActivity extends TPActivity implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f11677k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11678o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private on.c f11679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f11680g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a f11681i = new a();

    class a implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a {
        a() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a
        public void a(List<z9.a> list) {
            Intent intent = new Intent();
            intent.putExtra(ActivityCenterFilterPickerActivity.f11678o, Utils.A0(list));
            ActivityCenterFilterPickerActivity.this.setResult(-1, intent);
            ActivityCenterFilterPickerActivity.this.finish();
        }
    }

    static {
        String simpleName = ActivityCenterFilterPickerActivity.class.getSimpleName();
        f11677k = pn.a.a();
        f11678o = simpleName + "_EXTRA_SEARCH_CONTEXTS";
    }

    private b ph() {
        b bVar = new b();
        List<com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c> listA = FilterPickerHelper.a(this.f10589a.c(), rh(getIntent()));
        if (!listA.isEmpty()) {
            Iterator<com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c> it = listA.iterator();
            while (it.hasNext()) {
                bVar.c(it.next());
            }
        }
        return bVar;
    }

    private void qh() {
        this.f11680g = ph();
        ActivityCenterFilterPickerFragment activityCenterFilterPickerFragmentEd = rh(getIntent()) == null ? ActivityCenterFilterPickerFragment.Ed(this.f11681i) : ActivityCenterFilterPickerFragment.Gd(rh(getIntent()), this.f11681i);
        activityCenterFilterPickerFragmentEd.Q2(this);
        this.f11679f.o(activityCenterFilterPickerFragmentEd, ActivityCenterFilterPickerFragment.f11683s);
    }

    public static List<z9.a> rh(Intent intent) {
        z9.a[] aVarArr;
        String stringExtra = intent.getStringExtra(f11678o);
        if (TextUtils.a(stringExtra) || (aVarArr = (z9.a[]) Utils.C(stringExtra, z9.b[].class)) == null) {
            return null;
        }
        return Arrays.asList(aVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r9.c
    public void ba(e eVar) {
        d dVarA = com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.b.INSTANCE.a(eVar);
        if (dVarA != 0) {
            dVarA.Q2(this);
            this.f11679f.o((Fragment) dVarA, dVarA.V9());
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11679f.j(i.content)) {
            return;
        }
        this.f11679f.n();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        on.c cVar = new on.c(this, ActivityCenterFilterPickerFragment.f11683s);
        this.f11679f = cVar;
        cVar.i();
        qh();
    }

    @Override // r9.c
    public b q1() {
        return this.f11680g;
    }

    @Override // r9.c
    public void t2() {
        onBackPressed();
    }
}
