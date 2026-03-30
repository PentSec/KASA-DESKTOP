package com.tplink.iot.view.quicksetup.common;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.Utils.iot.w;
import com.tplink.iot.Utils.r0;
import com.tplink.iot.Utils.v0;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.iot.devicecommon.feature.LocationInfoRequestFeature;
import com.tplink.iot.devicefeature.autodiscovery.adapter.AutoDiscoveryDeviceAdapter;
import com.tplink.iot.devicefeature.autodiscovery.widget.SimpleScanningLayout;
import com.tplink.iot.devicefeature.tss.view.TSSController;
import com.tplink.iot.view.about.CommonWebActivity;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import com.tplink.iot.view.quicksetup.search.SearchFragment;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppSelectActivity;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupVerifyPwdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.TextUtils;
import g80.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class SelectCategoryNewActivity extends BaseActivity implements View.OnClickListener, TitleSelectorView.a, rp.a<kq.a>, TSSController.b {
    private RadioButton A;
    private RadioButton B;
    private RadioButton H;
    private RadioButton I;
    private RadioButton L;
    private RadioButton M;
    private TitleSelectorView P;
    private SearchFragment Q;
    private QuickSetupVerifyPwdViewModel W;
    private QuickDiscoveryViewModel X;
    private TSSController Y;
    private LocationInfoRequestFeature Z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f56234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f56235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f56236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SearchView f56237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SearchView.SearchAutoComplete f56238g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GridLayoutManager f56239i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CardView f56241k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f56242o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AppBarLayout f56243p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private SelectCategoryNewAdapter f56244p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CollapsingToolbarLayout f56246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SimpleScanningLayout f56247r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f56248s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AutoDiscoveryDeviceAdapter f56249v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RadioGroup f56250w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RadioButton f56251x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RadioButton f56252y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RadioButton f56253z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<DeviceCategoryBean> f56231a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, Integer> f56232b = new HashMap();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f56233b1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f56240i1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final AppBarLayout.OnOffsetChangedListener f56245p1 = new AppBarLayout.OnOffsetChangedListener() { // from class: com.tplink.iot.view.quicksetup.common.c
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i11) {
            this.f56301a.Dh(appBarLayout, i11);
        }
    };

    class a implements SelectCategoryNewAdapter.c {
        a() {
        }

        @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter.c
        public void a(DeviceCategoryBean deviceCategoryBean) {
            if (deviceCategoryBean.isCategory()) {
                return;
            }
            com.tplink.iot.view.quicksetup.base.d.r(SelectCategoryNewActivity.this, deviceCategoryBean.getDevice());
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            if (i11 == 1) {
                SelectCategoryNewActivity.this.f56233b1 = true;
            } else if (i11 == 0) {
                SelectCategoryNewActivity.this.f56233b1 = false;
            }
            SelectCategoryNewActivity.this.wh();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            if (SelectCategoryNewActivity.this.f56233b1) {
                SelectCategoryNewActivity.this.Oh();
            }
        }
    }

    class c implements SearchView.OnQueryTextListener {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            SelectCategoryNewActivity.this.Qh(str);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            SelectCategoryNewActivity.this.Qh(str);
            return false;
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null) {
                SelectCategoryNewActivity.this.Mh();
            } else {
                SelectCategoryNewActivity.this.uh();
            }
        }
    }

    private void Ah() {
        TitleSelectorView titleSelectorView = (TitleSelectorView) findViewById(R.id.category_selector_view);
        this.P = titleSelectorView;
        titleSelectorView.setBackgroundResource(R.drawable.bg_title_select);
        this.P.setOnSelectedTitleListener(this);
        this.P.a("Tapo", "Kasa", a30.d.a(BR.onBoardingViewModel, this));
        this.P.setSelectedTitleIndex(0);
        this.P.setVisibility(0);
    }

    private void Bh() {
        this.f56234c = findViewById(R.id.category_list);
        xh();
        Ah();
        initData();
        findViewById(R.id.tv_amazon_alexa).setOnClickListener(this);
        findViewById(R.id.tv_google_assistant).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tv_alice);
        this.f56236e = textView;
        textView.setOnClickListener(this);
        this.f56235d = (RecyclerView) findViewById(R.id.recycler_view);
        CardView cardView = (CardView) findViewById(R.id.cv_devices_discovery);
        this.f56241k = cardView;
        cardView.setOnClickListener(this);
        this.f56242o = (TextView) findViewById(R.id.tv_devices_discovery);
        this.f56243p = (AppBarLayout) findViewById(R.id.app_bar_layout);
        this.f56246q = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar_layout);
        this.f56247r = (SimpleScanningLayout) findViewById(R.id.simple_scanning_layout);
        this.f56248s = (RecyclerView) findViewById(R.id.rv_auto_discovery_devices);
        AutoDiscoveryDeviceAdapter autoDiscoveryDeviceAdapter = new AutoDiscoveryDeviceAdapter();
        this.f56249v = autoDiscoveryDeviceAdapter;
        autoDiscoveryDeviceAdapter.q(this);
        this.f56248s.setAdapter(this.f56249v);
        Uh(false);
        this.f56243p.addOnOffsetChangedListener(this.f56245p1);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        this.f56239i = gridLayoutManager;
        gridLayoutManager.setOrientation(1);
        this.f56235d.setLayoutManager(this.f56239i);
        SelectCategoryNewAdapter selectCategoryNewAdapter = new SelectCategoryNewAdapter(this, this.f56231a);
        this.f56244p0 = selectCategoryNewAdapter;
        this.f56235d.setAdapter(selectCategoryNewAdapter);
        this.f56244p0.q(new a());
        this.f56235d.addOnScrollListener(new b());
        v0.n();
        yh();
        this.Z = LocationInfoRequestFeature.i(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(RadioGroup radioGroup, int i11) {
        if (this.f56233b1) {
            return;
        }
        r0.b(this.f56235d, th(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(AppBarLayout appBarLayout, int i11) {
        qb0.a.q("AutoDiscovery", "AppBarLayout vertical offset: " + i11 + " Total: " + this.f56243p.getTotalScrollRange());
        if (this.f56243p.getTotalScrollRange() == 0) {
            return;
        }
        float fAbs = Math.abs(i11) / this.f56243p.getTotalScrollRange();
        qb0.a.q("AutoDiscovery", "AppBarLayout percent: " + fAbs);
        if (this.f56240i1 == 1) {
            Lh(fAbs == 1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(View view) {
        Nh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh() {
        qb0.a.q("AutoDiscovery", "mScanningLayout.post");
        Ph(this.f56247r.getMeasuredHeight());
    }

    private void Gh() {
        ArrayList arrayList = new ArrayList();
        for (TPDiscoverDevice tPDiscoverDevice : this.X.r()) {
            if (tPDiscoverDevice.getTdpIoTDevice() != null) {
                arrayList.add(new kq.c(tPDiscoverDevice.getTdpIoTDevice()));
            }
        }
        Iterator<DeviceProvisioneeInfoResult> it = this.Y.y().iterator();
        while (it.hasNext()) {
            arrayList.add(new kq.d(it.next()));
        }
        this.f56249v.r(arrayList);
        if (arrayList.size() > 0) {
            Sh();
        } else {
            Th();
        }
    }

    private void Ih() {
        if (this.Q.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.Q);
            fragmentTransactionBeginTransaction.commit();
        }
        invalidateOptionsMenu();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    private void Jh() {
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = this.W;
        if (quickSetupVerifyPwdViewModel != null && quickSetupVerifyPwdViewModel.r() != null) {
            this.W.r().observeForever(new d());
        }
        this.X.q().observe(this, new Observer() { // from class: com.tplink.iot.view.quicksetup.common.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56300a.vh((List) obj);
            }
        });
    }

    private void Kh(SearchView searchView) {
        if (searchView == null) {
            return;
        }
        View viewFindViewById = searchView.findViewById(R.id.search_plate);
        View viewFindViewById2 = searchView.findViewById(R.id.submit_area);
        if (viewFindViewById != null && viewFindViewById2 != null) {
            viewFindViewById.setBackground(null);
            viewFindViewById2.setBackground(null);
        }
        this.f56237f.setQueryHint(getResources().getString(R.string.search_hint));
        SearchView.SearchAutoComplete searchAutoComplete = (SearchView.SearchAutoComplete) this.f56237f.findViewById(R.id.search_src_text);
        this.f56238g = searchAutoComplete;
        searchAutoComplete.setHintTextColor(getResources().getColor(R.color.search_hint_text_color));
        this.f56238g.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f56238g.setTextSize(16.0f);
        this.f56237f.onActionViewExpanded();
        this.f56237f.setIconified(true);
        this.f56237f.setOnSearchClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.common.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f56299a.Eh(view);
            }
        });
        this.f56237f.setOnQueryTextListener(new c());
    }

    private void Lh(boolean z11) {
        int itemCount = this.f56249v.getItemCount();
        if (!z11 || itemCount <= 0) {
            this.f56247r.a();
        } else {
            this.f56247r.b(itemCount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh() {
        f0.w(this);
    }

    private void Nh() {
        if (this.Q.isAdded()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.search_fragment_container, this.Q, "SearchFragment");
        fragmentTransactionBeginTransaction.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition;
        int iFindFirstVisibleItemPosition = this.f56239i.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || (viewHolderFindViewHolderForLayoutPosition = this.f56235d.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition)) == null || viewHolderFindViewHolderForLayoutPosition.getItemViewType() != 0) {
            return;
        }
        rh(iFindFirstVisibleItemPosition, this.f56250w);
    }

    private void Ph(int i11) {
        this.f56246q.setMinimumHeight(i11);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f56248s.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i11, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        this.f56248s.setLayoutParams(marginLayoutParams);
        this.f56248s.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qh(String str) {
        if (TextUtils.a(str)) {
            this.Q.gd(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<String> listD = v0.d(str);
        if (!listD.isEmpty()) {
            arrayList.addAll(listD);
        }
        List<String> listH = v0.h(str);
        if (!listH.isEmpty()) {
            arrayList.addAll(listH);
        }
        List<String> listC = v0.c(str);
        if (!listC.isEmpty()) {
            arrayList.addAll(listC);
        }
        List<String> listG = v0.g(str);
        if (!listG.isEmpty()) {
            arrayList.addAll(listG);
        }
        List<String> listF = v0.f(str);
        if (!listF.isEmpty()) {
            arrayList.addAll(listF);
        }
        List<String> listJ = v0.j(str);
        if (!listJ.isEmpty()) {
            arrayList.addAll(listJ);
        }
        List<String> listK = v0.k(str);
        if (!listK.isEmpty()) {
            arrayList.addAll(listK);
        }
        this.Q.gd(arrayList);
    }

    private void Rh(int i11) {
        boolean z11 = i11 == 0;
        this.f56231a.clear();
        this.f56232b.clear();
        String string = getString(R.string.iot_cameras);
        List<String>[] listArr = new List[1];
        listArr[0] = z11 ? com.tplink.iot.view.quicksetup.base.d.b() : w.b();
        qh(R.id.item_camera, string, listArr);
        qh(R.id.item_doorbell, getString(R.string.iot_doorbells), com.tplink.iot.view.quicksetup.base.d.c());
        String string2 = getString(R.string.iot_plugs);
        List<String>[] listArr2 = new List[1];
        listArr2[0] = z11 ? com.tplink.iot.view.quicksetup.base.d.g() : w.q();
        qh(R.id.item_plug, string2, listArr2);
        String string3 = getString(R.string.iot_bulbs);
        List<String>[] listArr3 = new List[1];
        listArr3[0] = z11 ? com.tplink.iot.view.quicksetup.base.d.a() : w.a();
        qh(R.id.item_bulb, string3, listArr3);
        String string4 = getString(R.string.iot_light_strips);
        List<String>[] listArr4 = new List[1];
        listArr4[0] = z11 ? com.tplink.iot.view.quicksetup.base.d.f() : w.p();
        qh(R.id.item_light_strip, string4, listArr4);
        if (z11) {
            qh(R.id.item_hub, getString(R.string.iot_hubs), com.tplink.iot.view.quicksetup.base.d.d());
            qh(R.id.item_sensor, getString(R.string.iot_sensors), com.tplink.iot.view.quicksetup.base.d.i());
        } else {
            this.B.setVisibility(8);
            this.H.setVisibility(8);
        }
        if (z11) {
            qh(R.id.item_switch, getString(R.string.iot_switches), com.tplink.iot.view.quicksetup.base.d.j());
        } else {
            qh(R.id.item_switch, getString(R.string.iot_switches), w.r());
        }
        this.L.setVisibility(8);
        if (z11) {
            qh(R.id.item_robot, getString(R.string.iot_robot_vacuums), com.tplink.iot.view.quicksetup.base.d.h());
        } else {
            this.M.setVisibility(8);
        }
        SelectCategoryNewAdapter selectCategoryNewAdapter = this.f56244p0;
        if (selectCategoryNewAdapter != null) {
            selectCategoryNewAdapter.r(this.f56231a);
        }
    }

    private void Sh() {
        this.f56240i1 = 1;
        this.f56248s.setVisibility(0);
    }

    private void Th() {
        this.f56240i1 = 0;
        this.f56248s.setVisibility(8);
        Lh(false);
    }

    private void Uh(boolean z11) {
        if (z11) {
            this.f56247r.setVisibility(0);
            this.f56247r.post(new Runnable() { // from class: com.tplink.iot.view.quicksetup.common.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56302a.Fh();
                }
            });
        } else {
            this.f56247r.setVisibility(8);
            Ph(0);
        }
    }

    private void initData() {
        this.f56234c.setVisibility(0);
        this.f56251x.setVisibility(0);
        this.f56252y.setVisibility(0);
        this.f56253z.setVisibility(0);
        this.A.setVisibility(0);
        this.B.setVisibility(0);
        this.H.setVisibility(0);
        this.I.setVisibility(0);
        this.L.setVisibility(0);
        this.M.setVisibility(0);
        TitleSelectorView titleSelectorView = this.P;
        if (titleSelectorView != null) {
            Rh(titleSelectorView.getCurrentSelectedTitleIndex());
        }
    }

    @SafeVarargs
    private final void qh(int i11, String str, List<String>... listArr) {
        this.f56232b.put(Integer.valueOf(i11), Integer.valueOf(this.f56231a.size()));
        this.f56231a.add(new DeviceCategoryBean(true, str));
        for (List<String> list : listArr) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f56231a.add(new DeviceCategoryBean(it.next()));
            }
        }
    }

    private void rh(int i11, RadioGroup radioGroup) {
        int iIntValue;
        Iterator<Map.Entry<Integer, Integer>> it = this.f56232b.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                iIntValue = -1;
                break;
            }
            Map.Entry<Integer, Integer> next = it.next();
            if (next.getValue().intValue() == i11) {
                iIntValue = next.getKey().intValue();
                break;
            }
        }
        if (iIntValue == -1 || radioGroup == null) {
            return;
        }
        radioGroup.check(iIntValue);
    }

    private void sh() {
        for (int i11 = 0; i11 < this.f56250w.getChildCount(); i11++) {
            View childAt = this.f56250w.getChildAt(i11);
            if (childAt instanceof RadioButton) {
                RadioButton radioButton = (RadioButton) childAt;
                if (!radioButton.getText().toString().contains(SSLClient.WHITE_SPACE)) {
                    radioButton.setMaxLines(1);
                }
            }
        }
    }

    private int th(int i11) {
        Integer num = this.f56232b.get(Integer.valueOf(i11));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        f0.j();
        ap.a.g(this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh(List<TPDiscoverDevice> list) {
        if (list == null || list.isEmpty()) {
            this.f56242o.setText("");
            this.f56241k.setVisibility(8);
        } else {
            this.f56242o.setText(getString(R.string.discovery_have_preconfigured_devices_hint, Integer.valueOf(list.size())));
            this.f56241k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh() {
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    private void xh() {
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg_category);
        this.f56250w = radioGroup;
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.view.quicksetup.common.e
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i11) {
                this.f56303a.Ch(radioGroup2, i11);
            }
        });
        sh();
        this.f56251x = (RadioButton) findViewById(R.id.item_camera);
        this.f56252y = (RadioButton) findViewById(R.id.item_plug);
        this.f56253z = (RadioButton) findViewById(R.id.item_bulb);
        this.A = (RadioButton) findViewById(R.id.item_light_strip);
        this.B = (RadioButton) findViewById(R.id.item_hub);
        this.H = (RadioButton) findViewById(R.id.item_sensor);
        this.I = (RadioButton) findViewById(R.id.item_switch);
        this.L = (RadioButton) findViewById(R.id.item_thermostat);
        this.M = (RadioButton) findViewById(R.id.item_robot);
    }

    private void yh() {
        if (this.Q == null) {
            this.Q = (SearchFragment) getSupportFragmentManager().findFragmentByTag("SearchFragment");
        }
        if (this.Q == null) {
            this.Q = SearchFragment.Yc();
        }
    }

    private void zh() {
        TSSController tSSController = new TSSController(this);
        this.Y = tSSController;
        tSSController.K(true);
        this.Y.L(this);
    }

    @Override // rp.a
    /* JADX INFO: renamed from: Hh, reason: merged with bridge method [inline-methods] */
    public void T4(@Nullable kq.a aVar) {
        if (aVar == null) {
            return;
        }
        if (aVar instanceof kq.d) {
            this.Y.M(((kq.d) aVar).getProvisioneeInfo().getDeviceId());
        } else if (aVar instanceof kq.c) {
            DiscoveryDeviceListActivity.gh(this, new TPDiscoverDevice(((kq.c) aVar).getTdpIoTDevice()), this.Z.getLongitude(), this.Z.getLatitude());
        }
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void Z4(@NonNull List<? extends DeviceProvisioneeInfoResult> list) {
        Gh();
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void d3() {
        this.f56247r.c();
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView.a
    public void i2(int i11) {
        initData();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.Q.isVisible()) {
            Ih();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.cv_devices_discovery /* 2131363373 */:
                gotoActivity(DiscoveryDeviceListActivity.class);
                break;
            case R.id.tv_alice /* 2131368935 */:
                CommonWebActivity.sh(this, getResources().getString(R.string.yandex_alice), "https://www.tapo.com/app/#/guidance/alice?locale=" + kt.d.g());
                break;
            case R.id.tv_amazon_alexa /* 2131368940 */:
                ThirdPartLinkAppSelectActivity.INSTANCE.a(this, ThirdPartLinkNetworkType.AMAZON);
                break;
            case R.id.tv_google_assistant /* 2131369339 */:
                ThirdPartLinkAppSelectActivity.INSTANCE.a(this, ThirdPartLinkNetworkType.GOOGLE);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_select_category_new);
        this.W = (QuickSetupVerifyPwdViewModel) ViewModelProviders.of(this).get(QuickSetupVerifyPwdViewModel.class);
        this.X = (QuickDiscoveryViewModel) new ViewModelProvider(this).get(QuickDiscoveryViewModel.class);
        setToolbarTitle(R.string.quicksetup_add_device);
        Bh();
        Jh();
        zh();
        this.W.t();
        if (!com.tplink.libbaseui.base.core.m.i()) {
            e70.e.t().d("tapo_pageid_add_your_device");
            e70.e.t().i("tapo_pageid_add_your_device");
        }
        this.X.t();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_search_view, menu);
        SearchView searchView = (SearchView) menu.findItem(R.id.menu_search).getActionView();
        this.f56237f = searchView;
        Kh(searchView);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = this.W;
        if (quickSetupVerifyPwdViewModel != null && quickSetupVerifyPwdViewModel.r() != null) {
            this.W.r().removeObservers(this);
        }
        super.onDestroy();
    }

    public void onEventMainThread(com.tplink.hellotp.features.onboarding.a aVar) {
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            SearchFragment searchFragment = this.Q;
            if (searchFragment == null) {
                return super.onOptionsItemSelected(menuItem);
            }
            if (searchFragment.isVisible()) {
                Ih();
                return true;
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f56236e.setVisibility(t.a() ? 0 : 8);
        ve0.c.b().n(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void u4(boolean z11) {
        if (z11) {
            this.f56247r.c();
            Uh(true);
        } else {
            this.f56247r.d();
            Uh(false);
        }
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void Ua(int i11) {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void g6(boolean z11) {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void nb(@NonNull List<? extends DeviceProvisioneeInfoResult> list) {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void ue() {
    }
}
