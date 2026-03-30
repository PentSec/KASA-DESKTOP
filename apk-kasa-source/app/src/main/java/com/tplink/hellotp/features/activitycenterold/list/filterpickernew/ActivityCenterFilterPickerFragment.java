package com.tplink.hellotp.features.activitycenterold.list.filterpickernew;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.FilterPickerAdapter;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.FilterPickerHelper;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import java.util.Arrays;
import java.util.List;
import r9.c;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCenterFilterPickerFragment extends TPFragment implements d, on.b, r9.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f11683s = "ActivityCenterFilterPickerFragment";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f11684v = ActivityCenterFilterPickerFragment.class.getSimpleName() + "_EXTRA_NOTIFICATION_SEARCH_CONTEXTS";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a f11685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView f11686g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FilterPickerAdapter f11687i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r9.b f11688k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f11689o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f11690p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f11691q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f11692r = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ActivityCenterFilterPickerFragment.this.f11685f != null) {
                ActivityCenterFilterPickerFragment.this.Ld();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityCenterFilterPickerFragment.this.f11687i.p(FilterPickerHelper.d(((TPFragment) ActivityCenterFilterPickerFragment.this).f21517a.c(), null));
            ActivityCenterFilterPickerFragment.this.f11687i.notifyDataSetChanged();
        }
    }

    @Nullable
    private List<e> Cd() {
        int iF = this.f11688k.f();
        if (iF == 1) {
            return FilterPickerHelper.d(this.f21517a.c(), this.f11688k.a());
        }
        ce(iF);
        return null;
    }

    private void Dd() {
        r9.b bVarQ1 = this.f11690p.q1();
        this.f11688k = bVarQ1;
        bVarQ1.e(this);
        this.f11686g.setLayoutManager(new LinearLayoutManager(getContext()));
        FilterPickerAdapter filterPickerAdapter = new FilterPickerAdapter(w0(), this.f11690p);
        this.f11687i = filterPickerAdapter;
        this.f11686g.setAdapter(filterPickerAdapter);
    }

    public static ActivityCenterFilterPickerFragment Ed(com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a aVar) {
        ActivityCenterFilterPickerFragment activityCenterFilterPickerFragment = new ActivityCenterFilterPickerFragment();
        activityCenterFilterPickerFragment.Wd(aVar);
        return activityCenterFilterPickerFragment;
    }

    public static ActivityCenterFilterPickerFragment Gd(List<z9.a> list, com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a aVar) {
        ActivityCenterFilterPickerFragment activityCenterFilterPickerFragmentEd = Ed(aVar);
        Bundle bundle = new Bundle();
        bundle.putString(f11684v, Utils.A0(list));
        activityCenterFilterPickerFragmentEd.setArguments(bundle);
        return activityCenterFilterPickerFragmentEd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        int iF = this.f11688k.f();
        if (iF == 1) {
            this.f11685f.a(this.f11688k.a());
        } else {
            ce(iF);
        }
    }

    @Nullable
    private List<z9.a> Od() {
        z9.a[] aVarArr;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String string = arguments.getString(f11684v, "");
        if (TextUtils.a(string) || (aVarArr = (z9.a[]) Utils.C(string, z9.b[].class)) == null) {
            return null;
        }
        return Arrays.asList(aVarArr);
    }

    private String Sd(int i11) {
        Resources resources = getResources();
        return (resources != null && i11 == -1001) ? resources.getString(p.activity_center_time_travel_paradox_msg) : "";
    }

    private void ce(int i11) {
        String strSd = Sd(i11);
        if (getView() == null) {
            return;
        }
        Snackbar.make(getView(), strSd, 0).show();
    }

    private void de() {
        List<e> listCd = Cd();
        if (listCd != null) {
            this.f11687i.p(listCd);
            this.f11687i.notifyDataSetChanged();
        }
    }

    private List<e> w0() {
        return FilterPickerHelper.d(this.f21517a.c(), Od());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d
    public void Q2(c cVar) {
        this.f11690p = cVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d
    public String V9() {
        return f11683s;
    }

    public void Wd(com.tplink.hellotp.features.activitycenterold.list.filterpickernew.a aVar) {
        this.f11685f = aVar;
    }

    @Override // on.b
    public void X() {
        de();
    }

    @Override // r9.d
    public void Y0(int i11) {
        this.f11689o.setEnabled(i11 > 0);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_activity_filter_picker, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f11686g = (RecyclerView) view.findViewById(i.picker_list);
        TextView textView = (TextView) view.findViewById(i.text_nav_action);
        View viewFindViewById = view.findViewById(i.button_apply);
        this.f11689o = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f11691q);
        textView.setOnClickListener(this.f11692r);
        this.f11689o.setEnabled(false);
        Dd();
    }
}
