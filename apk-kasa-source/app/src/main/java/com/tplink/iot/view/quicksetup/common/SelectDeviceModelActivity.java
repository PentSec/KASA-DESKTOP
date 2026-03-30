package com.tplink.iot.view.quicksetup.common;

import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.w;
import com.tplink.iot.Utils.v0;
import com.tplink.iot.adapter.quicksetup.SelectDeviceModelAdapter;
import com.tplink.iot.databinding.ActivitySelectDeviceModelBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.quicksetup.search.SearchFragment;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupVerifyPwdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.android.db.AndroidDeviceDetails;
import com.tplinkra.common.utils.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectDeviceModelActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\bJ\u0010KJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0014J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0014J\u0010\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eJ\b\u0010!\u001a\u00020\u0005H\u0016R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010F¨\u0006M"}, d2 = {"Lcom/tplink/iot/view/quicksetup/common/SelectDeviceModelActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySelectDeviceModelBinding;", "", "key", "Lpf0/j;", "sh", "Landroidx/appcompat/widget/SearchView;", "searchView", "ph", "kh", "lh", "rh", "oh", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "loadData", "onStart", "onStop", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onDestroy", "Lcom/tplink/hellotp/features/onboarding/a;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "onBackPressed", "", "a", "Ljava/util/List;", "deviceModelList", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Lcom/tplink/iot/adapter/quicksetup/SelectDeviceModelAdapter;", "c", "Lcom/tplink/iot/adapter/quicksetup/SelectDeviceModelAdapter;", "mAdapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "d", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mLinearLayoutManager", "e", "Landroidx/appcompat/widget/SearchView;", "mSearchView", "Landroidx/appcompat/widget/SearchView$SearchAutoComplete;", "f", "Landroidx/appcompat/widget/SearchView$SearchAutoComplete;", "mSearchAutoComplete", "Lcom/tplink/iot/view/quicksetup/search/SearchFragment;", "g", "Lcom/tplink/iot/view/quicksetup/search/SearchFragment;", "mSearchFragment", "Lcom/tplink/iot/viewmodel/quicksetup/QuickSetupVerifyPwdViewModel;", "i", "Lcom/tplink/iot/viewmodel/quicksetup/QuickSetupVerifyPwdViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/quicksetup/QuickDiscoveryViewModel;", "k", "Lcom/tplink/iot/viewmodel/quicksetup/QuickDiscoveryViewModel;", "mQuickDiscoveryViewModel", "o", "I", AndroidDeviceDetails.DEVICE_LIST_TYPE, "p", "mCategory", "<init>", "()V", "r", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectDeviceModelActivity extends IoTMVVMBaseActivity<ActivitySelectDeviceModelBinding> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SelectDeviceModelAdapter mAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private LinearLayoutManager mLinearLayoutManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SearchView mSearchView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SearchView.SearchAutoComplete mSearchAutoComplete;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private SearchFragment mSearchFragment;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private QuickSetupVerifyPwdViewModel mViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private QuickDiscoveryViewModel mQuickDiscoveryViewModel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int deviceListType;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56287q = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> deviceModelList = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mCategory = 1;

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.common.SelectDeviceModelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectDeviceModelActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/common/SelectDeviceModelActivity$a;", "", "Landroid/content/Context;", "context", "", AndroidDeviceDetails.DEVICE_LIST_TYPE, "category", "Lpf0/j;", "a", "", "CATEGORY", "Ljava/lang/String;", "DEVICE_LIST_ALL", "I", "DEVICE_LIST_KASA", "DEVICE_LIST_TAPO", "DEVICE_LIST_TYPE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, int i11, int i12) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) SelectDeviceModelActivity.class);
            intent.putExtra("DEVICE_LIST_TYPE", i11);
            intent.putExtra("CATEGORY", i12);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh() {
        f0.j();
        ap.a.g(this, true);
    }

    private final void lh() {
        if (this.mSearchFragment == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            this.mSearchFragment = (SearchFragment) (supportFragmentManager != null ? supportFragmentManager.findFragmentByTag("SearchFragment") : null);
        }
        if (this.mSearchFragment == null) {
            SearchFragment searchFragmentYc = SearchFragment.Yc();
            this.mSearchFragment = searchFragmentYc;
            if (searchFragmentYc != null) {
                searchFragmentYc.Zc(new SearchFragment.b() { // from class: com.tplink.iot.view.quicksetup.common.n
                    @Override // com.tplink.iot.view.quicksetup.search.SearchFragment.b
                    public final void d() {
                        SelectDeviceModelActivity.mh(this.f56312a);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(SelectDeviceModelActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SearchFragment searchFragment = this$0.mSearchFragment;
        boolean z11 = false;
        if (searchFragment != null && searchFragment.isVisible()) {
            z11 = true;
        }
        if (z11) {
            this$0.oh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(SelectDeviceModelActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.view.quicksetup.base.d.r(this$0, str);
    }

    private final void oh() {
        SearchFragment searchFragment = this.mSearchFragment;
        boolean z11 = false;
        if (searchFragment != null && searchFragment.isAdded()) {
            z11 = true;
        }
        if (z11) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
            SearchFragment searchFragment2 = this.mSearchFragment;
            kotlin.jvm.internal.j.e(searchFragment2);
            fragmentTransactionBeginTransaction.remove(searchFragment2);
            fragmentTransactionBeginTransaction.commit();
        }
        invalidateOptionsMenu();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    private final void ph(SearchView searchView) {
        if (searchView == null) {
            return;
        }
        View viewFindViewById = searchView.findViewById(R.id.search_plate);
        View viewFindViewById2 = searchView.findViewById(R.id.submit_area);
        SearchView searchView2 = null;
        if (viewFindViewById != null && viewFindViewById2 != null) {
            viewFindViewById.setBackground(null);
            viewFindViewById2.setBackground(null);
        }
        SearchView searchView3 = this.mSearchView;
        if (searchView3 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
            searchView3 = null;
        }
        searchView3.setQueryHint(getResources().getString(R.string.search_hint));
        SearchView searchView4 = this.mSearchView;
        if (searchView4 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
            searchView4 = null;
        }
        View viewFindViewById3 = searchView4.findViewById(R.id.search_src_text);
        kotlin.jvm.internal.j.g(viewFindViewById3, "mSearchView.findViewById(R.id.search_src_text)");
        SearchView.SearchAutoComplete searchAutoComplete = (SearchView.SearchAutoComplete) viewFindViewById3;
        this.mSearchAutoComplete = searchAutoComplete;
        if (searchAutoComplete == null) {
            kotlin.jvm.internal.j.y("mSearchAutoComplete");
            searchAutoComplete = null;
        }
        searchAutoComplete.setHintTextColor(getResources().getColor(R.color.search_hint_text_color));
        SearchView.SearchAutoComplete searchAutoComplete2 = this.mSearchAutoComplete;
        if (searchAutoComplete2 == null) {
            kotlin.jvm.internal.j.y("mSearchAutoComplete");
            searchAutoComplete2 = null;
        }
        searchAutoComplete2.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        SearchView.SearchAutoComplete searchAutoComplete3 = this.mSearchAutoComplete;
        if (searchAutoComplete3 == null) {
            kotlin.jvm.internal.j.y("mSearchAutoComplete");
            searchAutoComplete3 = null;
        }
        searchAutoComplete3.setTextSize(16.0f);
        SearchView searchView5 = this.mSearchView;
        if (searchView5 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
            searchView5 = null;
        }
        searchView5.onActionViewExpanded();
        SearchView searchView6 = this.mSearchView;
        if (searchView6 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
            searchView6 = null;
        }
        searchView6.setIconified(true);
        SearchView searchView7 = this.mSearchView;
        if (searchView7 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
            searchView7 = null;
        }
        searchView7.setOnSearchClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.common.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectDeviceModelActivity.qh(this.f56310a, view);
            }
        });
        SearchView searchView8 = this.mSearchView;
        if (searchView8 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
        } else {
            searchView2 = searchView8;
        }
        searchView2.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.tplink.iot.view.quicksetup.common.SelectDeviceModelActivity$setupSearchView$2
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String newText) {
                kotlin.jvm.internal.j.h(newText, "newText");
                this.f56288a.sh(newText);
                return false;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String query) {
                kotlin.jvm.internal.j.h(query, "query");
                this.f56288a.sh(query);
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(SelectDeviceModelActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.rh();
    }

    private final void rh() {
        SearchFragment searchFragment = this.mSearchFragment;
        boolean z11 = false;
        if (searchFragment != null && !searchFragment.isAdded()) {
            z11 = true;
        }
        if (z11) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
            SearchFragment searchFragment2 = this.mSearchFragment;
            kotlin.jvm.internal.j.e(searchFragment2);
            fragmentTransactionBeginTransaction.add(R.id.search_fragment_container, searchFragment2, "SearchFragment");
            fragmentTransactionBeginTransaction.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh(String str) {
        if (TextUtils.a(str)) {
            SearchFragment searchFragment = this.mSearchFragment;
            if (searchFragment != null) {
                searchFragment.gd(null);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<String> cameraList = v0.d(str);
        kotlin.jvm.internal.j.g(cameraList, "cameraList");
        List<String> list = cameraList;
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        List<String> plugList = v0.h(str);
        kotlin.jvm.internal.j.g(plugList, "plugList");
        List<String> list2 = plugList;
        if (!list2.isEmpty()) {
            arrayList.addAll(list2);
        }
        List<String> bulbList = v0.c(str);
        kotlin.jvm.internal.j.g(bulbList, "bulbList");
        List<String> list3 = bulbList;
        if (!list3.isEmpty()) {
            arrayList.addAll(list3);
        }
        List<String> lightStripList = v0.g(str);
        kotlin.jvm.internal.j.g(lightStripList, "lightStripList");
        List<String> list4 = lightStripList;
        if (!list4.isEmpty()) {
            arrayList.addAll(list4);
        }
        List<String> sensorList = v0.j(str);
        kotlin.jvm.internal.j.g(sensorList, "sensorList");
        List<String> list5 = sensorList;
        if (!list5.isEmpty()) {
            arrayList.addAll(list5);
        }
        List<String> switchList = v0.k(str);
        kotlin.jvm.internal.j.g(switchList, "switchList");
        List<String> list6 = switchList;
        if (!list6.isEmpty()) {
            arrayList.addAll(list6);
        }
        SearchFragment searchFragment2 = this.mSearchFragment;
        if (searchFragment2 != null) {
            searchFragment2.gd(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f56287q.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f56287q;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_select_device_model;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.deviceListType = getIntent().getIntExtra("DEVICE_LIST_TYPE", 0);
        this.mCategory = getIntent().getIntExtra("CATEGORY", 1);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        this.mViewModel = (QuickSetupVerifyPwdViewModel) new ViewModelProvider(this).get(QuickSetupVerifyPwdViewModel.class);
        this.mQuickDiscoveryViewModel = (QuickDiscoveryViewModel) new ViewModelProvider(this).get(QuickDiscoveryViewModel.class);
        setToolbarTitle(R.string.quicksetup_add_device);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setBackgroundColor(ContextCompat.getColor(this, R.color.color_F5F7FA));
        com.tplink.iot.view.quicksetup.base.j.P(this, toolbar);
        View viewFindViewById = findViewById(R.id.recycler_view);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.recycler_view)");
        this.mRecyclerView = (RecyclerView) viewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.mLinearLayoutManager = linearLayoutManager;
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.mRecyclerView;
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = null;
        if (recyclerView == null) {
            kotlin.jvm.internal.j.y("mRecyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager2 = this.mLinearLayoutManager;
        if (linearLayoutManager2 == null) {
            kotlin.jvm.internal.j.y("mLinearLayoutManager");
            linearLayoutManager2 = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager2);
        this.mAdapter = new SelectDeviceModelAdapter(this, this.deviceModelList);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.j.y("mRecyclerView");
            recyclerView2 = null;
        }
        SelectDeviceModelAdapter selectDeviceModelAdapter = this.mAdapter;
        if (selectDeviceModelAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            selectDeviceModelAdapter = null;
        }
        recyclerView2.setAdapter(selectDeviceModelAdapter);
        SelectDeviceModelAdapter selectDeviceModelAdapter2 = this.mAdapter;
        if (selectDeviceModelAdapter2 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            selectDeviceModelAdapter2 = null;
        }
        selectDeviceModelAdapter2.n(new SelectDeviceModelAdapter.c() { // from class: com.tplink.iot.view.quicksetup.common.m
            @Override // com.tplink.iot.adapter.quicksetup.SelectDeviceModelAdapter.c
            public final void a(String str) {
                SelectDeviceModelActivity.nh(this.f56311a, str);
            }
        });
        v0.n();
        lh();
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel2 = this.mViewModel;
        if (quickSetupVerifyPwdViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            quickSetupVerifyPwdViewModel = quickSetupVerifyPwdViewModel2;
        }
        quickSetupVerifyPwdViewModel.t();
        if (com.tplink.libbaseui.base.core.m.i()) {
            return;
        }
        e70.e.t().d("tapo_pageid_add_your_device");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        List modelList;
        switch (this.mCategory) {
            case 1:
                int i11 = this.deviceListType;
                if (i11 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.b();
                } else if (i11 == 1) {
                    modelList = w.b();
                } else {
                    modelList = new ArrayList();
                    List<String> listB = com.tplink.iot.view.quicksetup.base.d.b();
                    kotlin.jvm.internal.j.g(listB, "getCameraList()");
                    modelList.addAll(listB);
                    List<String> listB2 = w.b();
                    kotlin.jvm.internal.j.g(listB2, "getCameraList()");
                    modelList.addAll(listB2);
                }
                break;
            case 2:
                int i12 = this.deviceListType;
                if (i12 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.c();
                } else if (i12 == 1) {
                    modelList = w.e();
                } else {
                    modelList = new ArrayList();
                    List<String> listC = com.tplink.iot.view.quicksetup.base.d.c();
                    kotlin.jvm.internal.j.g(listC, "getDoorbellList()");
                    modelList.addAll(listC);
                    List<String> listE = w.e();
                    kotlin.jvm.internal.j.g(listE, "getDoorbellList()");
                    modelList.addAll(listE);
                }
                break;
            case 3:
                int i13 = this.deviceListType;
                if (i13 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.g();
                } else if (i13 == 1) {
                    modelList = w.q();
                } else {
                    modelList = new ArrayList();
                    List<String> listG = com.tplink.iot.view.quicksetup.base.d.g();
                    kotlin.jvm.internal.j.g(listG, "getPlugList()");
                    modelList.addAll(listG);
                    List<String> listQ = w.q();
                    kotlin.jvm.internal.j.g(listQ, "getPlugList()");
                    modelList.addAll(listQ);
                }
                break;
            case 4:
                int i14 = this.deviceListType;
                if (i14 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.e();
                } else if (i14 == 1) {
                    modelList = w.o();
                } else {
                    modelList = new ArrayList();
                    List<String> listE2 = com.tplink.iot.view.quicksetup.base.d.e();
                    kotlin.jvm.internal.j.g(listE2, "getLightList()");
                    modelList.addAll(listE2);
                    List<String> listO = w.o();
                    kotlin.jvm.internal.j.g(listO, "getLightList()");
                    modelList.addAll(listO);
                }
                break;
            case 5:
                int i15 = this.deviceListType;
                if (i15 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.d();
                } else if (i15 == 1) {
                    modelList = w.f();
                } else {
                    modelList = new ArrayList();
                    List<String> listD = com.tplink.iot.view.quicksetup.base.d.d();
                    kotlin.jvm.internal.j.g(listD, "getHubList()");
                    modelList.addAll(listD);
                    List<String> listF = w.f();
                    kotlin.jvm.internal.j.g(listF, "getHubList()");
                    modelList.addAll(listF);
                }
                break;
            case 6:
                int i16 = this.deviceListType;
                if (i16 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.j();
                } else if (i16 == 1) {
                    modelList = w.r();
                } else {
                    modelList = new ArrayList();
                    List<String> listJ = com.tplink.iot.view.quicksetup.base.d.j();
                    kotlin.jvm.internal.j.g(listJ, "getSwitchList()");
                    modelList.addAll(listJ);
                    List<String> listR = w.r();
                    kotlin.jvm.internal.j.g(listR, "getSwitchList()");
                    modelList.addAll(listR);
                }
                break;
            case 7:
                int i17 = this.deviceListType;
                modelList = (i17 != 0 && i17 == 1) ? new ArrayList() : com.tplink.iot.view.quicksetup.base.d.i();
                break;
            case 8:
                int i18 = this.deviceListType;
                if (i18 == 0) {
                    modelList = com.tplink.iot.view.quicksetup.base.d.o();
                } else if (i18 == 1) {
                    modelList = w.s();
                } else {
                    modelList = new ArrayList();
                    List<String> listO2 = com.tplink.iot.view.quicksetup.base.d.o();
                    kotlin.jvm.internal.j.g(listO2, "getThermostatList()");
                    modelList.addAll(listO2);
                    List<String> listS = w.s();
                    kotlin.jvm.internal.j.g(listS, "getThermostatList()");
                    modelList.addAll(listS);
                }
                break;
            case 9:
                int i19 = this.deviceListType;
                modelList = (i19 != 0 && i19 == 1) ? new ArrayList() : com.tplink.iot.view.quicksetup.base.d.h();
                break;
            default:
                modelList = new ArrayList();
                break;
        }
        this.deviceModelList.clear();
        List<String> list = this.deviceModelList;
        kotlin.jvm.internal.j.g(modelList, "modelList");
        list.addAll(modelList);
        SelectDeviceModelAdapter selectDeviceModelAdapter = this.mAdapter;
        if (selectDeviceModelAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            selectDeviceModelAdapter = null;
        }
        selectDeviceModelAdapter.o(this.deviceModelList);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SearchFragment searchFragment = this.mSearchFragment;
        boolean z11 = false;
        if (searchFragment != null && searchFragment.isVisible()) {
            z11 = true;
        }
        if (z11) {
            oh();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.menu_search_view, menu);
        View actionView = menu.findItem(R.id.menu_search).getActionView();
        kotlin.jvm.internal.j.f(actionView, "null cannot be cast to non-null type androidx.appcompat.widget.SearchView");
        SearchView searchView = (SearchView) actionView;
        this.mSearchView = searchView;
        if (searchView == null) {
            kotlin.jvm.internal.j.y("mSearchView");
            searchView = null;
        }
        ph(searchView);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.mViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        }
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = this.mViewModel;
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel2 = null;
        if (quickSetupVerifyPwdViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            quickSetupVerifyPwdViewModel = null;
        }
        if (quickSetupVerifyPwdViewModel.r() != null) {
            QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel3 = this.mViewModel;
            if (quickSetupVerifyPwdViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                quickSetupVerifyPwdViewModel2 = quickSetupVerifyPwdViewModel3;
            }
            quickSetupVerifyPwdViewModel2.r().removeObservers(this);
        }
        super.onDestroy();
    }

    public final void onEventMainThread(com.tplink.hellotp.features.onboarding.a aVar) {
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == 16908332) {
            SearchFragment searchFragment = this.mSearchFragment;
            if (searchFragment == null) {
                return super.onOptionsItemSelected(item);
            }
            boolean z11 = false;
            if (searchFragment != null && searchFragment.isVisible()) {
                z11 = true;
            }
            if (z11) {
                oh();
                return true;
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        if (this.mViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        }
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = this.mViewModel;
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel2 = null;
        if (quickSetupVerifyPwdViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            quickSetupVerifyPwdViewModel = null;
        }
        if (quickSetupVerifyPwdViewModel.r() != null) {
            QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel3 = this.mViewModel;
            if (quickSetupVerifyPwdViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                quickSetupVerifyPwdViewModel2 = quickSetupVerifyPwdViewModel3;
            }
            MutableLiveData<Boolean> mutableLiveDataR = quickSetupVerifyPwdViewModel2.r();
            final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.common.SelectDeviceModelActivity.subscribeToViewModel.1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                    invoke2(bool);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean bool) {
                    if (bool == null) {
                        f0.w(SelectDeviceModelActivity.this);
                    } else {
                        SelectDeviceModelActivity.this.kh();
                    }
                }
            };
            mutableLiveDataR.observeForever(new Observer() { // from class: com.tplink.iot.view.quicksetup.common.k
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SelectDeviceModelActivity.subscribeToViewModel$lambda$1(lVar, obj);
                }
            });
        }
    }
}
