package com.tplink.hellotp.features.activitycenterold;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.activitycenterold.list.activitylistview.ActivityListView;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.ActivityCenterFilterPickerActivity;
import com.tplink.hellotp.features.activitycenterold.view.EditCenterActivityBottomSheetDialog;
import com.tplink.hellotp.features.device.camera.mediaplayer.MediaPlayerActivity;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.fragment.BaseActivityCenterFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.c0;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import i9.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import u7.i;
import u7.j;
import u7.k;
import u7.l;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityCenterFragment extends BaseActivityCenterFragment implements g10.a, i9.a, e {
    private static final String A = "ActivityCenterFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f11504i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ActivityListView f11505k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ButtonWithProgress f11506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MenuItem f11507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem f11508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Toolbar f11509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f11510s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private z9.d f11511v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11512w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11513x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11514y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f11515z = new b();

    class a implements EditCenterActivityBottomSheetDialog.a {
        a() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.view.EditCenterActivityBottomSheetDialog.a
        public void a() {
            if (ActivityCenterFragment.this.f11505k != null) {
                ActivityCenterFragment.this.f11505k.setFilterOnClicked();
            }
        }

        @Override // com.tplink.hellotp.features.activitycenterold.view.EditCenterActivityBottomSheetDialog.a
        public void b() {
            ActivityCenterFragment.this.f11513x = true;
            if (ActivityCenterFragment.this.f11507p != null) {
                ActivityCenterFragment.this.f11507p.setTitle(ActivityCenterFragment.this.getString(p.text_select_all));
                ActivityCenterFragment.this.f11506o.setEnabled(false);
                ActivityCenterFragment.this.f11507p.setVisible(true);
            }
            if (ActivityCenterFragment.this.f11508q != null) {
                ActivityCenterFragment.this.f11508q.setVisible(false);
            }
            ActivityCenterFragment.this.ne(true);
            ActivityCenterFragment.this.f11505k.F0();
            ActivityCenterFragment.this.f11506o.setVisibility(0);
            i10.b.f77678b.k(ActivityCenterFragment.this.getActivity(), true);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!ActivityCenterFragment.this.f11506o.isEnabled() || ActivityCenterFragment.this.f11506o.a()) {
                return;
            }
            ActivityCenterFragment.this.re();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            ActivityCenterFragment activityCenterFragment = ActivityCenterFragment.this;
            activityCenterFragment.kd(activityCenterFragment.getString(p.toast_waiting), "KEY_DELETING_NOTIFICATION_DIALOG_TAG");
            ActivityCenterFragment.this.f11506o.d(true);
            ActivityCenterFragment.this.f11505k.D0();
        }
    }

    private void De() {
        List<z9.a> listA = this.f11511v.a();
        List<DeviceContext> listA2 = this.f21237c.c().A(Arrays.asList(DeviceRegistry.IOT_CAMERA));
        if (listA == null) {
            return;
        }
        if (listA2 == null) {
            L8();
            return;
        }
        if (listA2.isEmpty()) {
            L8();
            return;
        }
        z9.a aVarLd = Ld(listA);
        if (aVarLd != null && Ed(aVarLd)) {
            Set<String> setLe = le(aVarLd);
            ((StringSetFilter) aVarLd.a().get(0)).setIn(setLe);
            if (setLe.isEmpty()) {
                listA = me(listA);
            }
            if (listA.size() <= 0) {
                L8();
            } else {
                this.f11505k.i0(listA);
                this.f11511v.b(listA);
            }
        }
    }

    private boolean Ed(z9.a aVar) {
        Iterator<String> it = ((StringSetFilter) aVar.a().get(0)).getIn().iterator();
        while (it.hasNext()) {
            if (this.f21237c.c().z(it.next()) == null) {
                return true;
            }
        }
        return false;
    }

    private void Fe(int i11) {
        TextView textView;
        if (this.f11509r == null || (textView = this.f11510s) == null) {
            return;
        }
        textView.setPadding(a0.e(i11), 0, 0, 0);
        this.f11510s.setGravity(17);
        this.f11510s.getLayoutParams().width = -1;
    }

    private void Gd() {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("activity_center_end").c("content_view_total", this.f11514y).h());
        this.f11514y = 0;
    }

    @Nullable
    private z9.a Ld(List<z9.a> list) {
        for (z9.a aVar : list) {
            if ("Device_filter".equalsIgnoreCase(aVar.b())) {
                return aVar;
            }
        }
        return null;
    }

    private void Od() {
        this.f11511v = (z9.d) this.f21237c.h().get(z9.d.class);
        this.f11505k.W(this);
        this.f11505k.setNotificationSelectListener(this);
    }

    private void Sd() {
        this.f11509r = (Toolbar) this.f21238d.findViewById(i.activity_center_toolbar);
        this.f11510s = (TextView) this.f21238d.findViewById(i.toolbar_title);
        if (getActivity() != null) {
            ((AppCompatActivity) getActivity()).setSupportActionBar(this.f11509r);
        }
        ne(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(View view) {
        Dd();
    }

    public static ActivityCenterFragment de() {
        Bundle bundle = new Bundle();
        ActivityCenterFragment activityCenterFragment = new ActivityCenterFragment();
        activityCenterFragment.setArguments(bundle);
        return activityCenterFragment;
    }

    private void fe(Intent intent) {
        if (MediaPlayerActivity.xh(intent)) {
            String stringExtra = intent.getStringExtra(MediaPlayerActivity.f12656w);
            if (!TextUtils.isEmpty(stringExtra)) {
                this.f21237c.j().b().h(stringExtra);
            }
            this.f11505k.n0();
        }
    }

    private void je(Intent intent) {
        List<z9.a> listSh = ActivityCenterFilterPickerActivity.sh(intent);
        if (listSh == null) {
            return;
        }
        this.f11505k.i0(listSh);
        this.f11511v.b(listSh);
    }

    private Set<String> le(z9.a aVar) {
        Set<String> in2 = ((StringSetFilter) aVar.a().get(0)).getIn();
        HashSet hashSet = new HashSet();
        for (String str : in2) {
            if (this.f21237c.c().z(str) != null) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    private List<z9.a> me(List<z9.a> list) {
        ArrayList arrayList = new ArrayList();
        for (z9.a aVar : list) {
            if (!"Device_filter".equalsIgnoreCase(aVar.b())) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private void pe() {
        ve();
        setHasOptionsMenu(true);
        De();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getActivity().getSupportFragmentManager().findFragmentByTag("KEY_CONFIRM_DIALOG_TAG");
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.remove_selected_video_activity_title), getString(p.remove_selected_video_activity_msg), AlertStyleDialogFragment.Tc(getContext()).setPositiveButton(p.button_remove, new d()).setNegativeButton(p.button_cancel, new c()).setCancelable(false));
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "KEY_CONFIRM_DIALOG_TAG");
    }

    private void ve() {
        this.f11504i.setVisibility(8);
        this.f11505k.setVisibility(0);
    }

    public void Dd() {
        this.f11513x = false;
        ActivityListView activityListView = this.f11505k;
        if (activityListView != null) {
            activityListView.y();
        }
        MenuItem menuItem = this.f11507p;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        MenuItem menuItem2 = this.f11508q;
        if (menuItem2 != null) {
            menuItem2.setVisible(true);
        }
        this.f11506o.d(false);
        this.f11506o.setVisibility(8);
        ne(false);
        i10.b.f77678b.k(getActivity(), false);
    }

    @Override // com.tplink.hellotp.fragment.BaseActivityCenterFragment, on.d
    public void L2(Fragment fragment, boolean z11) {
        super.L2(fragment, z11);
        if (!z11) {
            if (this.f11512w) {
                return;
            }
            Gd();
        } else if (this.f11512w) {
            this.f11512w = false;
        } else {
            xe();
        }
    }

    @Override // i9.a
    public void L8() {
        if (this.f11511v != null) {
            this.f11505k.i0(null);
            this.f11511v.b(null);
        }
    }

    @Override // i9.e
    public void P9(boolean z11, List<String> list) {
        MenuItem menuItem = this.f11507p;
        if (menuItem != null) {
            if (z11) {
                menuItem.setTitle(getString(p.text_deselect_all));
            } else {
                menuItem.setTitle(getString(p.text_select_all));
            }
        }
        if (getActivity() != null) {
            TextView textView = this.f11510s;
            int i11 = p.text_selected;
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(list != null ? list.size() : 0);
            textView.setText(getString(i11, objArr));
            this.f11506o.setEnabled((list == null || list.size() == 0) ? false : true);
        }
    }

    @Override // i9.a
    public void W(Intent intent, int i11) {
        this.f11512w = true;
        if (i11 == MediaPlayerActivity.f12657x) {
            this.f11514y++;
        }
        startActivityForResult(intent, i11);
    }

    public boolean Wd() {
        return this.f11513x;
    }

    @Override // i9.a
    public void n3(boolean z11) {
        if (z11) {
            Dd();
        }
        Yc("KEY_DELETING_NOTIFICATION_DIALOG_TAG");
        this.f11506o.d(false);
    }

    public void ne(boolean z11) {
        if (getActivity() != null) {
            ((AppCompatActivity) getActivity()).getSupportActionBar().setDisplayHomeAsUpEnabled(z11);
        }
        if (!z11) {
            this.f11510s.setText(getString(p.main_activity));
            Fe(40);
        } else {
            this.f11510s.setText(getString(p.text_selected, 0));
            this.f11509r.setNavigationIcon(l.home_close);
            this.f11509r.setNavigationOnClickListener(new View.OnClickListener() { // from class: h9.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77101a.ce(view);
                }
            });
            Fe(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            int i13 = ActivityCenterFilterPickerActivity.f11558g;
            if ((i11 == i13 || i11 == MediaPlayerActivity.f12658y || i11 == MediaPlayerActivity.f12657x) && intent != null) {
                if (i11 == i13) {
                    je(intent);
                } else if (i11 == MediaPlayerActivity.f12658y || i11 == MediaPlayerActivity.f12657x) {
                    fe(intent);
                }
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (!Wd()) {
            return super.onBackPressed();
        }
        Dd();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(k.menu_home_activity_center, menu);
        this.f11507p = menu.findItem(i.action_select);
        this.f11508q = menu.findItem(i.action_edit);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_notifications_list, viewGroup, false);
        this.f21238d = viewInflate;
        this.f11504i = viewInflate.findViewById(i.enable_notification_view);
        this.f11505k = (ActivityListView) this.f21238d.findViewById(i.notification_list_view);
        Sd();
        StatusBarUtils.e(getActivity(), this.f11509r);
        return this.f21238d;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == i.action_edit) {
            EditCenterActivityBottomSheetDialog.Jc(new a()).show(getChildFragmentManager(), "EditCenterActivityBottomSheetDialog");
            return true;
        }
        if (itemId == i.action_select) {
            this.f11505k.E0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.fragment.BaseActivityCenterFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        pe();
        String stringExtra = getActivity().getIntent().getStringExtra("EXTRA_ACTIVITY_ID");
        getActivity().getIntent().putExtra("EXTRA_ACTIVITY_ID", "");
        long longExtra = getActivity().getIntent().getLongExtra("EXTRA_ACTIVITY_TIMESTAMP", 0L);
        getActivity().getIntent().putExtra("EXTRA_ACTIVITY_TIMESTAMP", 0);
        if (TextUtils.isEmpty(stringExtra) || longExtra == 0) {
            this.f11505k.n0();
        } else {
            this.f11505k.r0(stringExtra, longExtra);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Od();
        if (getActivity().getIntent().getLongExtra("EXTRA_ACTIVITY_TIMESTAMP", 0L) == 0) {
            if (this.f11511v.a() == null) {
                this.f11505k.a0();
            } else {
                this.f11505k.i0(this.f11511v.a());
            }
        }
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(i.remove_notification);
        this.f11506o = buttonWithProgress;
        buttonWithProgress.setEnabled(false);
        this.f11506o.setOnClickListener(this.f11515z);
    }

    @Override // i9.a
    public void sb(String str) {
        if (str == null) {
            return;
        }
        startActivity(Intent.createChooser(c0.c(str), getString(p.share_sheet_title)));
    }

    @Override // g10.a
    public void u3() {
        n3(true);
    }

    @Override // i9.a
    public <T extends DialogFragment> void x(T t11, String str) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        try {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
                r.g(A, "Fragment already visible");
            } else if (!t11.isVisible() && this.f21239e) {
                t11.show(supportFragmentManager, str);
            }
        } catch (IllegalStateException e11) {
            r.g(A, Log.getStackTraceString(e11));
        }
    }

    private void xe() {
    }
}
