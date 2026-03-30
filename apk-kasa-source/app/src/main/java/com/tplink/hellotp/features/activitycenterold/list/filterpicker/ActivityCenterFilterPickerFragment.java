package com.tplink.hellotp.features.activitycenterold.list.filterpicker;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.FilterPickerAdapter;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.FilterPickerHelper;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import j9.b;
import j9.c;
import j9.d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCenterFilterPickerFragment extends TPFragment implements d, c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f11562q = "ActivityCenterFilterPickerFragment";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f11563r = ActivityCenterFilterPickerFragment.class.getSimpleName() + "_EXTRA_NOTIFICATION_SEARCH_CONTEXTS";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.list.filterpicker.a f11564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView f11565g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FilterPickerAdapter f11566i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f11567k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f11568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f11569p = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ActivityCenterFilterPickerFragment.this.f11564f != null) {
                ActivityCenterFilterPickerFragment.this.Ed();
            }
        }
    }

    private void Ad() {
        this.f11567k = yd();
        this.f11565g.setLayoutManager(new LinearLayoutManager(getContext()));
        FilterPickerAdapter filterPickerAdapter = new FilterPickerAdapter(w0(), this);
        this.f11566i = filterPickerAdapter;
        this.f11565g.setAdapter(filterPickerAdapter);
    }

    public static ActivityCenterFilterPickerFragment Cd(com.tplink.hellotp.features.activitycenterold.list.filterpicker.a aVar) {
        ActivityCenterFilterPickerFragment activityCenterFilterPickerFragment = new ActivityCenterFilterPickerFragment();
        activityCenterFilterPickerFragment.Od(aVar);
        return activityCenterFilterPickerFragment;
    }

    public static ActivityCenterFilterPickerFragment Dd(List<z9.a> list, com.tplink.hellotp.features.activitycenterold.list.filterpicker.a aVar) {
        ActivityCenterFilterPickerFragment activityCenterFilterPickerFragmentCd = Cd(aVar);
        Bundle bundle = new Bundle();
        bundle.putString(f11563r, Utils.A0(list));
        activityCenterFilterPickerFragmentCd.setArguments(bundle);
        return activityCenterFilterPickerFragmentCd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed() {
        int iE = q1().e();
        if (iE == 1) {
            this.f11564f.a(q1().a());
        } else {
            Sd(iE);
        }
    }

    @Nullable
    private List<z9.a> Gd() {
        z9.a[] aVarArr;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String string = arguments.getString(f11563r, "");
        if (TextUtils.a(string) || (aVarArr = (z9.a[]) Utils.C(string, z9.b[].class)) == null) {
            return null;
        }
        return Arrays.asList(aVarArr);
    }

    private String Ld(int i11) {
        Resources resources = getResources();
        return (resources != null && i11 == -1001) ? resources.getString(p.activity_center_time_travel_paradox_msg) : "";
    }

    private void Sd(int i11) {
        String strLd = Ld(i11);
        if (getView() == null) {
            return;
        }
        Snackbar.make(getView(), strLd, 0).show();
    }

    private List<com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c> w0() {
        return FilterPickerHelper.d(this.f21517a.c(), Gd());
    }

    private b yd() {
        b bVar = new b(this);
        List<com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b> listA = FilterPickerHelper.a(this.f21517a.c(), Gd());
        if (!listA.isEmpty()) {
            Iterator<com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b> it = listA.iterator();
            while (it.hasNext()) {
                bVar.c(it.next());
            }
        }
        return bVar;
    }

    public void Od(com.tplink.hellotp.features.activitycenterold.list.filterpicker.a aVar) {
        this.f11564f = aVar;
    }

    @Override // j9.d
    public void Y0(int i11) {
        this.f11568o.setEnabled(i11 > 0);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_actvity_filter_picker, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f11565g = (RecyclerView) view.findViewById(i.picker_list);
        View viewFindViewById = view.findViewById(i.button_apply);
        this.f11568o = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f11569p);
        this.f11568o.setEnabled(false);
        Ad();
    }

    @Override // j9.c
    public b q1() {
        return this.f11567k;
    }
}
