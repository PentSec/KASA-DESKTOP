package com.tplink.hellotp.features.device.detail.dimmer.smartmode.list;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListAdapter;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListFragment;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import com.tplinkra.iot.events.EventConstants;
import en.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import oc.SmartModeViewModel;
import qc.b;
import qc.c;
import qc.g;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: SmartModeListFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u0006:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\u0016\u0010\u001e\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020\u0007H\u0016J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000bH\u0016J\b\u0010&\u001a\u00020\u0007H\u0016J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u000bH\u0016J$\u0010,\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010 \u001a\u00020\u001f2\b\u0010+\u001a\u0004\u0018\u00010\u0016H\u0016J$\u0010-\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010 \u001a\u00020\u001f2\b\u0010+\u001a\u0004\u0018\u00010\u0016H\u0016J\"\u00102\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u000100H\u0016R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00104R\u0018\u00108\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lqc/c;", "Lqc/b;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter$b;", "Len/a$d;", "Len/a$e;", "Lpf0/j;", "Sd", "Wd", "Ld", "", "show", "je", "Od", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "", "Loc/d;", "smartModeViewModelList", "O6", "", "position", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "fg", "i", "deleteSuccess", "Q0", "a1", "vm", "l2", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "v", "W9", "r6", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "k", "Landroidx/recyclerview/widget/RecyclerView;", "smartModeRecyclerView", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter;", "o", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter;", "smartModeListAdapter", "Landroid/widget/ImageView;", "p", "Landroid/widget/ImageView;", "emptyBackgroundImage", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "q", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "swipeContainer", "<init>", "()V", "s", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartModeListFragment extends AbstractMvpFragment<c, b> implements c, SmartModeListAdapter.b, a.d, a.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f13653v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f13654w;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RecyclerView smartModeRecyclerView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SmartModeListAdapter smartModeListAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ImageView emptyBackgroundImage;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private SwipeRefreshLayout swipeContainer;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f13660r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartModeListFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListFragment$a;", "", "", "deviceId", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SmartModeListFragment.f13653v;
        }

        public final SmartModeListFragment b(String deviceId) {
            j.h(deviceId, "deviceId");
            SmartModeListFragment smartModeListFragment = new SmartModeListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceId);
            smartModeListFragment.setArguments(bundle);
            return smartModeListFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SmartModeListFragment.class.getSimpleName();
        j.g(simpleName, "SmartModeListFragment::class.java.simpleName");
        f13653v = simpleName;
        f13654w = simpleName + "DELETE_SMART_MODE_DIALOG_TAG";
    }

    private final void Ld() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void Sd() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("EXTRA_KEY_DEVICE_ID")) == null || TextUtils.isEmpty(string)) {
            return;
        }
        i iVarU = i.u();
        this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
    }

    private final void Wd() {
        b bVar;
        SwipeRefreshLayout swipeRefreshLayout = this.swipeContainer;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null || (bVar = (b) this.f22611g) == null) {
            return;
        }
        bVar.y7(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(ActionDialogFragment dialog, SmartModeListFragment this$0, int i11, View view) {
        SmartModeViewModel smartModeViewModelM;
        SmartMode smartMode;
        SmartModeViewModel smartModeViewModelM2;
        j.h(dialog, "$dialog");
        j.h(this$0, "this$0");
        dialog.dismiss();
        b presenter = this$0.getPresenter();
        SmartModeListAdapter smartModeListAdapter = this$0.smartModeListAdapter;
        String id2 = null;
        DeviceContext deviceContext = (smartModeListAdapter == null || (smartModeViewModelM2 = smartModeListAdapter.m(i11)) == null) ? null : smartModeViewModelM2.getDeviceContext();
        SmartModeListAdapter smartModeListAdapter2 = this$0.smartModeListAdapter;
        if (smartModeListAdapter2 != null && (smartModeViewModelM = smartModeListAdapter2.m(i11)) != null && (smartMode = smartModeViewModelM.getSmartMode()) != null) {
            id2 = smartMode.getId();
        }
        presenter.m(deviceContext, id2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(SmartModeListFragment this$0) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            ((b) this$0.f22611g).y7(deviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(SmartModeListFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ld();
    }

    private final void je(boolean z11) {
        if (!z11) {
            ((FrameLayout) _$_findCachedViewById(u7.i.empty_view_layout)).setVisibility(8);
            SwipeRefreshLayout swipeRefreshLayout = this.swipeContainer;
            if (swipeRefreshLayout == null) {
                return;
            }
            swipeRefreshLayout.setVisibility(0);
            return;
        }
        ((FrameLayout) _$_findCachedViewById(u7.i.empty_view_layout)).setVisibility(0);
        TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.tv_smart_mode_list_empty_page_msg);
        if (textViewPlus != null) {
            textViewPlus.setText(getString(p.smart_mode_list_empty_msg, oc.a.t(getContext(), this.deviceContext)));
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeContainer;
        if (swipeRefreshLayout2 == null) {
            return;
        }
        swipeRefreshLayout2.setVisibility(8);
    }

    @Override // qc.c
    public void O6(List<SmartModeViewModel> smartModeViewModelList) {
        j.h(smartModeViewModelList, "smartModeViewModelList");
        zd0.a aVarS = zd0.a.s(getContext());
        SwipeRefreshLayout swipeRefreshLayout = this.swipeContainer;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        if (smartModeViewModelList.isEmpty()) {
            je(true);
            if (aVarS.g0()) {
                return;
            }
            SmartModeGuideActivity.vh(getActivity(), this.deviceContext);
            return;
        }
        je(false);
        if (!aVarS.g0()) {
            aVarS.L0();
        }
        SmartModeListAdapter smartModeListAdapter = this.smartModeListAdapter;
        if (smartModeListAdapter != null) {
            smartModeListAdapter.q(smartModeViewModelList);
        }
        SmartModeListAdapter smartModeListAdapter2 = this.smartModeListAdapter;
        if (smartModeListAdapter2 != null) {
            smartModeListAdapter2.notifyDataSetChanged();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public b i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new g(aVarS);
    }

    @Override // qc.c
    public void Q0(boolean z11) {
        if (z11) {
            Wd();
        } else {
            i();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f13660r.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f13660r;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // qc.c
    public void a1() {
        i();
    }

    @Override // qc.c
    public void fg(int i11, boolean z11) {
        SmartModeListAdapter smartModeListAdapter = this.smartModeListAdapter;
        if (smartModeListAdapter != null) {
            smartModeListAdapter.r(i11, z11);
        }
    }

    @Override // qc.c
    public void i() {
        View view = getView();
        if (view != null) {
            Snackbar.make(view, getString(p.text_something_went_wrong), 0).show();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListAdapter.b
    public void l2(SmartModeViewModel vm2, boolean z11) {
        List<SmartModeViewModel> listN;
        j.h(vm2, "vm");
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            SmartModeListAdapter smartModeListAdapter = this.smartModeListAdapter;
            Integer numValueOf = (smartModeListAdapter == null || (listN = smartModeListAdapter.n()) == null) ? null : Integer.valueOf(listN.indexOf(vm2));
            if (numValueOf != null) {
                getPresenter().p6(deviceContext, z11, vm2, numValueOf.intValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r3, int r4, android.content.Intent r5) {
        /*
            r2 = this;
            super.onActivityResult(r3, r4, r5)
            r0 = -1
            if (r4 != r0) goto L2f
            int r4 = com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity.f13777o
            if (r3 != r4) goto L2f
            java.lang.String r3 = "KEY_SELECTED_MODE_POS"
            r4 = 0
            if (r5 == 0) goto L17
            boolean r0 = r5.hasExtra(r3)
            r1 = 1
            if (r0 != r1) goto L17
            goto L18
        L17:
            r1 = r4
        L18:
            if (r1 == 0) goto L2f
            r5.getIntExtra(r3, r4)
            java.util.List r3 = oc.a.h()
            if (r3 == 0) goto L26
            r3.size()
        L26:
            androidx.fragment.app.FragmentActivity r3 = r2.getActivity()
            if (r3 == 0) goto L2f
            r3.finish()
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.dimmer.smartmode.list.SmartModeListFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Sd();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_smart_mode_list, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Wd();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(u7.i.smart_mode_list);
        this.smartModeRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1, h.list_divider_with_margin_20));
        }
        SmartModeListAdapter smartModeListAdapter = new SmartModeListAdapter(new ArrayList(), this);
        this.smartModeListAdapter = smartModeListAdapter;
        RecyclerView recyclerView2 = this.smartModeRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(smartModeListAdapter);
        }
        RecyclerView recyclerView3 = this.smartModeRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        a.f(this.smartModeRecyclerView).g(this);
        a.f(this.smartModeRecyclerView).h(this);
        AppSVGImageView appSVGImageView = (AppSVGImageView) _$_findCachedViewById(u7.i.image_smart_mode_empty_background);
        this.emptyBackgroundImage = appSVGImageView;
        if (appSVGImageView != null) {
            appSVGImageView.setImageDrawable(getResources().getDrawable(h.ic_smart_mode_empty));
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) _$_findCachedViewById(u7.i.container_swipe);
        this.swipeContainer = swipeRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setColorSchemeResources(u7.f.spinning_phase1, u7.f.spinning_phase2, u7.f.spinning_phase3);
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeContainer;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: qc.e
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    SmartModeListFragment.de(this.f87085a);
                }
            });
        }
        ((TextViewPlus) _$_findCachedViewById(u7.i.create_mode_btn)).setOnClickListener(new View.OnClickListener() { // from class: qc.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SmartModeListFragment.fe(this.f87086a, view2);
            }
        });
    }

    @Override // en.a.e
    public boolean r6(RecyclerView recyclerView, final int position, View v11) {
        final ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.delete_mode_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.delete_mode_msg));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Jc(p.button_cancel);
        actionDialogFragment.Pc(p.button_delete);
        actionDialogFragment.Lc(new View.OnClickListener() { // from class: qc.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartModeListFragment.ce(actionDialogFragment, this, position, view);
            }
        });
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.show(getChildFragmentManager(), f13654w);
        return true;
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
    }
}
