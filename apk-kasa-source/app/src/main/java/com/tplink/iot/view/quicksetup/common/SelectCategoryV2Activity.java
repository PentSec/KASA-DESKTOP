package com.tplink.iot.view.quicksetup.common;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.v0;
import com.tplink.iot.adapter.quicksetup.SelectCategoryV2Adapter;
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
import com.tplinkra.common.utils.TextUtils;
import g80.t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import qp.DeviceCategoryV2Bean;

/* JADX INFO: compiled from: SelectCategoryV2Activity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u00012B\u0007¢\u0006\u0004\be\u0010fJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\u0018\u0010\u0019\u001a\u00020\u00042\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002J\u0012\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001d\u001a\u00020\u0004H\u0014J\b\u0010\u001e\u001a\u00020\u0004H\u0014J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0016J\b\u0010)\u001a\u00020\u0004H\u0014J\u0010\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010*J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\bH\u0016J\b\u0010/\u001a\u00020\u0004H\u0016R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010CR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006h"}, d2 = {"Lcom/tplink/iot/view/quicksetup/common/SelectCategoryV2Activity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libbaseui/base/widget/colorbulb/TitleSelectorView$a;", "Lpf0/j;", "rh", "qh", "initData", "", FirebaseAnalytics.Param.INDEX, "Bh", "", "key", "Ah", "Landroidx/appcompat/widget/SearchView;", "searchView", "xh", "uh", "mh", "oh", "zh", "th", "", "Lcom/tplink/libbasenetwork/bean/TPDiscoverDevice;", "discoveryDeviceList", "nh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "onStop", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "onDestroy", "Lcom/tplink/hellotp/features/onboarding/a;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "titleIndex", "i2", "onBackPressed", "", "Lqp/b;", "a", "Ljava/util/List;", "deviceCategoryList", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Lcom/tplink/iot/adapter/quicksetup/SelectCategoryV2Adapter;", "c", "Lcom/tplink/iot/adapter/quicksetup/SelectCategoryV2Adapter;", "mAdapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "d", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mLinearLayoutManager", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "mTvAlice", "f", "Landroidx/appcompat/widget/SearchView;", "mSearchView", "Landroidx/appcompat/widget/SearchView$SearchAutoComplete;", "g", "Landroidx/appcompat/widget/SearchView$SearchAutoComplete;", "mSearchAutoComplete", "Lcom/tplink/libbaseui/base/widget/colorbulb/TitleSelectorView;", "i", "Lcom/tplink/libbaseui/base/widget/colorbulb/TitleSelectorView;", "mTitleSelectorView", "Lcom/tplink/iot/view/quicksetup/search/SearchFragment;", "k", "Lcom/tplink/iot/view/quicksetup/search/SearchFragment;", "mSearchFragment", "Landroidx/cardview/widget/CardView;", "o", "Landroidx/cardview/widget/CardView;", "mDiscoveryDevicesCardView", "p", "mTvDiscoveryDevices", "Lcom/tplink/iot/viewmodel/quicksetup/QuickSetupVerifyPwdViewModel;", "q", "Lcom/tplink/iot/viewmodel/quicksetup/QuickSetupVerifyPwdViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/quicksetup/QuickDiscoveryViewModel;", "r", "Lcom/tplink/iot/viewmodel/quicksetup/QuickDiscoveryViewModel;", "mQuickDiscoveryViewModel", "s", "Z", "isTapoTabSelected", "<init>", "()V", "w", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectCategoryV2Activity extends BaseActivity implements View.OnClickListener, TitleSelectorView.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SelectCategoryV2Adapter mAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private LinearLayoutManager mLinearLayoutManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView mTvAlice;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SearchView mSearchView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private SearchView.SearchAutoComplete mSearchAutoComplete;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TitleSelectorView mTitleSelectorView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SearchFragment mSearchFragment;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private CardView mDiscoveryDevicesCardView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView mTvDiscoveryDevices;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private QuickSetupVerifyPwdViewModel mViewModel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private QuickDiscoveryViewModel mQuickDiscoveryViewModel;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f56273v = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<DeviceCategoryV2Bean> deviceCategoryList = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isTapoTabSelected = true;

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah(String str) {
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
        List<String> doorbellList = v0.e(str);
        kotlin.jvm.internal.j.g(doorbellList, "doorbellList");
        List<String> list2 = doorbellList;
        if (!list2.isEmpty()) {
            arrayList.addAll(list2);
        }
        List<String> plugList = v0.h(str);
        kotlin.jvm.internal.j.g(plugList, "plugList");
        List<String> list3 = plugList;
        if (!list3.isEmpty()) {
            arrayList.addAll(list3);
        }
        List<String> bulbList = v0.c(str);
        kotlin.jvm.internal.j.g(bulbList, "bulbList");
        List<String> list4 = bulbList;
        if (!list4.isEmpty()) {
            arrayList.addAll(list4);
        }
        List<String> lightStripList = v0.g(str);
        kotlin.jvm.internal.j.g(lightStripList, "lightStripList");
        List<String> list5 = lightStripList;
        if (!list5.isEmpty()) {
            arrayList.addAll(list5);
        }
        List<String> hubList = v0.f(str);
        kotlin.jvm.internal.j.g(hubList, "hubList");
        List<String> list6 = hubList;
        if (!list6.isEmpty()) {
            arrayList.addAll(list6);
        }
        List<String> switchList = v0.k(str);
        kotlin.jvm.internal.j.g(switchList, "switchList");
        List<String> list7 = switchList;
        if (!list7.isEmpty()) {
            arrayList.addAll(list7);
        }
        List<String> sensorList = v0.j(str);
        kotlin.jvm.internal.j.g(sensorList, "sensorList");
        List<String> list8 = sensorList;
        if (!list8.isEmpty()) {
            arrayList.addAll(list8);
        }
        List<String> trvList = v0.l(str);
        kotlin.jvm.internal.j.g(trvList, "trvList");
        List<String> list9 = trvList;
        if (!list9.isEmpty()) {
            arrayList.addAll(list9);
        }
        List<String> robotList = v0.i(str);
        kotlin.jvm.internal.j.g(robotList, "robotList");
        List<String> list10 = robotList;
        if (!list10.isEmpty()) {
            arrayList.addAll(list10);
        }
        SearchFragment searchFragment2 = this.mSearchFragment;
        if (searchFragment2 != null) {
            searchFragment2.gd(arrayList);
        }
    }

    private final void Bh(int i11) {
        this.isTapoTabSelected = i11 == 0;
        this.deviceCategoryList.clear();
        List<DeviceCategoryV2Bean> list = this.deviceCategoryList;
        String string = getString(R.string.iot_cameras);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_cameras)");
        list.add(new DeviceCategoryV2Bean(R.mipmap.icon_outlook_c200, 1, string));
        List<DeviceCategoryV2Bean> list2 = this.deviceCategoryList;
        String string2 = getString(R.string.iot_doorbells);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.iot_doorbells)");
        list2.add(new DeviceCategoryV2Bean(R.mipmap.iot_doorbell_36, 2, string2));
        List<DeviceCategoryV2Bean> list3 = this.deviceCategoryList;
        String string3 = getString(R.string.iot_plugs);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.iot_plugs)");
        list3.add(new DeviceCategoryV2Bean(R.mipmap.iot_plug_36, 3, string3));
        List<DeviceCategoryV2Bean> list4 = this.deviceCategoryList;
        String string4 = getString(R.string.iot_lights);
        kotlin.jvm.internal.j.g(string4, "getString(R.string.iot_lights)");
        list4.add(new DeviceCategoryV2Bean(R.mipmap.iot_bulb_36, 4, string4));
        if (this.isTapoTabSelected) {
            List<DeviceCategoryV2Bean> list5 = this.deviceCategoryList;
            String string5 = getString(R.string.iot_hubs);
            kotlin.jvm.internal.j.g(string5, "getString(R.string.iot_hubs)");
            list5.add(new DeviceCategoryV2Bean(R.mipmap.iot_hub_36, 5, string5));
        }
        if (this.isTapoTabSelected) {
            this.deviceCategoryList.add(new DeviceCategoryV2Bean(R.mipmap.iot_switch_36, 6, getString(R.string.iot_switches) + '/' + getString(R.string.iot_buttons)));
        } else {
            List<DeviceCategoryV2Bean> list6 = this.deviceCategoryList;
            String string6 = getString(R.string.iot_switches);
            kotlin.jvm.internal.j.g(string6, "getString(R.string.iot_switches)");
            list6.add(new DeviceCategoryV2Bean(R.mipmap.iot_switch_36, 6, string6));
        }
        if (this.isTapoTabSelected) {
            List<DeviceCategoryV2Bean> list7 = this.deviceCategoryList;
            String string7 = getString(R.string.iot_sensors);
            kotlin.jvm.internal.j.g(string7, "getString(R.string.iot_sensors)");
            list7.add(new DeviceCategoryV2Bean(R.mipmap.iot_sensor_36, 7, string7));
        }
        if (this.isTapoTabSelected) {
            List<DeviceCategoryV2Bean> list8 = this.deviceCategoryList;
            String string8 = getString(R.string.iot_robot_vacuums);
            kotlin.jvm.internal.j.g(string8, "getString(R.string.iot_robot_vacuums)");
            list8.add(new DeviceCategoryV2Bean(R.mipmap.iot_vac_36, 9, string8));
        }
        SelectCategoryV2Adapter selectCategoryV2Adapter = this.mAdapter;
        if (selectCategoryV2Adapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            selectCategoryV2Adapter = null;
        }
        selectCategoryV2Adapter.o(this.deviceCategoryList);
    }

    private final void initData() {
        if (this.mTitleSelectorView == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
        }
        TitleSelectorView titleSelectorView = this.mTitleSelectorView;
        if (titleSelectorView == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
            titleSelectorView = null;
        }
        Bh(titleSelectorView.getCurrentSelectedTitleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mh() {
        f0.j();
        ap.a.g(this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nh(List<? extends TPDiscoverDevice> list) {
        List<? extends TPDiscoverDevice> list2 = list;
        CardView cardView = null;
        if (list2 == null || list2.isEmpty()) {
            TextView textView = this.mTvDiscoveryDevices;
            if (textView == null) {
                kotlin.jvm.internal.j.y("mTvDiscoveryDevices");
                textView = null;
            }
            textView.setText("");
            CardView cardView2 = this.mDiscoveryDevicesCardView;
            if (cardView2 == null) {
                kotlin.jvm.internal.j.y("mDiscoveryDevicesCardView");
            } else {
                cardView = cardView2;
            }
            cardView.setVisibility(8);
            return;
        }
        TextView textView2 = this.mTvDiscoveryDevices;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("mTvDiscoveryDevices");
            textView2 = null;
        }
        textView2.setText(getString(R.string.discovery_have_preconfigured_devices_hint, Integer.valueOf(list.size())));
        CardView cardView3 = this.mDiscoveryDevicesCardView;
        if (cardView3 == null) {
            kotlin.jvm.internal.j.y("mDiscoveryDevicesCardView");
        } else {
            cardView = cardView3;
        }
        cardView.setVisibility(0);
    }

    private final void oh() {
        if (this.mSearchFragment == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            this.mSearchFragment = (SearchFragment) (supportFragmentManager != null ? supportFragmentManager.findFragmentByTag("SearchFragment") : null);
        }
        if (this.mSearchFragment == null) {
            SearchFragment searchFragmentYc = SearchFragment.Yc();
            this.mSearchFragment = searchFragmentYc;
            if (searchFragmentYc != null) {
                searchFragmentYc.Zc(new SearchFragment.b() { // from class: com.tplink.iot.view.quicksetup.common.j
                    @Override // com.tplink.iot.view.quicksetup.search.SearchFragment.b
                    public final void d() {
                        SelectCategoryV2Activity.ph(this.f56308a);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(SelectCategoryV2Activity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SearchFragment searchFragment = this$0.mSearchFragment;
        boolean z11 = false;
        if (searchFragment != null && searchFragment.isVisible()) {
            z11 = true;
        }
        if (z11) {
            this$0.th();
        }
    }

    private final void qh() {
        View viewFindViewById = findViewById(R.id.category_selector_view);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.category_selector_view)");
        TitleSelectorView titleSelectorView = (TitleSelectorView) viewFindViewById;
        this.mTitleSelectorView = titleSelectorView;
        TitleSelectorView titleSelectorView2 = null;
        if (titleSelectorView == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
            titleSelectorView = null;
        }
        titleSelectorView.setBackgroundResource(R.drawable.bg_title_select);
        TitleSelectorView titleSelectorView3 = this.mTitleSelectorView;
        if (titleSelectorView3 == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
            titleSelectorView3 = null;
        }
        titleSelectorView3.setOnSelectedTitleListener(this);
        TitleSelectorView titleSelectorView4 = this.mTitleSelectorView;
        if (titleSelectorView4 == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
            titleSelectorView4 = null;
        }
        titleSelectorView4.a("Tapo", "Kasa", a30.d.a(BR.onBoardingViewModel, this));
        TitleSelectorView titleSelectorView5 = this.mTitleSelectorView;
        if (titleSelectorView5 == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
            titleSelectorView5 = null;
        }
        titleSelectorView5.setSelectedTitleIndex(0);
        TitleSelectorView titleSelectorView6 = this.mTitleSelectorView;
        if (titleSelectorView6 == null) {
            kotlin.jvm.internal.j.y("mTitleSelectorView");
        } else {
            titleSelectorView2 = titleSelectorView6;
        }
        titleSelectorView2.setVisibility(0);
    }

    private final void rh() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setBackgroundColor(ContextCompat.getColor(this, R.color.color_F5F7FA));
        com.tplink.iot.view.quicksetup.base.j.P(this, toolbar);
        findViewById(R.id.tv_amazon_alexa).setOnClickListener(this);
        findViewById(R.id.tv_google_assistant).setOnClickListener(this);
        View viewFindViewById = findViewById(R.id.tv_alice);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.tv_alice)");
        TextView textView = (TextView) viewFindViewById;
        this.mTvAlice = textView;
        CardView cardView = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mTvAlice");
            textView = null;
        }
        textView.setOnClickListener(this);
        View viewFindViewById2 = findViewById(R.id.recycler_view);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.recycler_view)");
        this.mRecyclerView = (RecyclerView) viewFindViewById2;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.mLinearLayoutManager = linearLayoutManager;
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.mRecyclerView;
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
        this.mAdapter = new SelectCategoryV2Adapter(this, this.deviceCategoryList);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.j.y("mRecyclerView");
            recyclerView2 = null;
        }
        SelectCategoryV2Adapter selectCategoryV2Adapter = this.mAdapter;
        if (selectCategoryV2Adapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            selectCategoryV2Adapter = null;
        }
        recyclerView2.setAdapter(selectCategoryV2Adapter);
        SelectCategoryV2Adapter selectCategoryV2Adapter2 = this.mAdapter;
        if (selectCategoryV2Adapter2 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            selectCategoryV2Adapter2 = null;
        }
        selectCategoryV2Adapter2.n(new SelectCategoryV2Adapter.c() { // from class: com.tplink.iot.view.quicksetup.common.h
            @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryV2Adapter.c
            public final void a(DeviceCategoryV2Bean deviceCategoryV2Bean) {
                SelectCategoryV2Activity.sh(this.f56306a, deviceCategoryV2Bean);
            }
        });
        View viewFindViewById3 = findViewById(R.id.cv_devices_discovery);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.cv_devices_discovery)");
        CardView cardView2 = (CardView) viewFindViewById3;
        this.mDiscoveryDevicesCardView = cardView2;
        if (cardView2 == null) {
            kotlin.jvm.internal.j.y("mDiscoveryDevicesCardView");
        } else {
            cardView = cardView2;
        }
        cardView.setOnClickListener(this);
        View viewFindViewById4 = findViewById(R.id.tv_devices_discovery);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.tv_devices_discovery)");
        this.mTvDiscoveryDevices = (TextView) viewFindViewById4;
        qh();
        initData();
        oh();
        v0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(SelectCategoryV2Activity this$0, DeviceCategoryV2Bean deviceCategoryV2Bean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SelectDeviceModelActivity.INSTANCE.a(this$0, !this$0.isTapoTabSelected ? 1 : 0, deviceCategoryV2Bean.getCategory());
    }

    private final void th() {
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

    private final void uh() {
        if (this.mViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        }
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = this.mViewModel;
        QuickDiscoveryViewModel quickDiscoveryViewModel = null;
        if (quickSetupVerifyPwdViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            quickSetupVerifyPwdViewModel = null;
        }
        if (quickSetupVerifyPwdViewModel.r() != null) {
            QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel2 = this.mViewModel;
            if (quickSetupVerifyPwdViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                quickSetupVerifyPwdViewModel2 = null;
            }
            MutableLiveData<Boolean> mutableLiveDataR = quickSetupVerifyPwdViewModel2.r();
            final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.common.SelectCategoryV2Activity$setViewModel$1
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
                        f0.w(this.this$0);
                    } else {
                        this.this$0.mh();
                    }
                }
            };
            mutableLiveDataR.observeForever(new Observer() { // from class: com.tplink.iot.view.quicksetup.common.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SelectCategoryV2Activity.vh(lVar, obj);
                }
            });
        }
        QuickDiscoveryViewModel quickDiscoveryViewModel2 = this.mQuickDiscoveryViewModel;
        if (quickDiscoveryViewModel2 == null) {
            kotlin.jvm.internal.j.y("mQuickDiscoveryViewModel");
        } else {
            quickDiscoveryViewModel = quickDiscoveryViewModel2;
        }
        LiveData<List<TPDiscoverDevice>> liveDataQ = quickDiscoveryViewModel.q();
        final SelectCategoryV2Activity$setViewModel$2 selectCategoryV2Activity$setViewModel$2 = new SelectCategoryV2Activity$setViewModel$2(this);
        liveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.view.quicksetup.common.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectCategoryV2Activity.wh(selectCategoryV2Activity$setViewModel$2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void xh(SearchView searchView) {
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
        searchView7.setOnSearchClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.common.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectCategoryV2Activity.yh(this.f56307a, view);
            }
        });
        SearchView searchView8 = this.mSearchView;
        if (searchView8 == null) {
            kotlin.jvm.internal.j.y("mSearchView");
        } else {
            searchView2 = searchView8;
        }
        searchView2.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.tplink.iot.view.quicksetup.common.SelectCategoryV2Activity$setupSearchView$2
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String newText) {
                kotlin.jvm.internal.j.h(newText, "newText");
                this.f56274a.Ah(newText);
                return false;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String query) {
                kotlin.jvm.internal.j.h(query, "query");
                this.f56274a.Ah(query);
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(SelectCategoryV2Activity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.zh();
    }

    private final void zh() {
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

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TitleSelectorView.a
    public void i2(int i11) {
        initData();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SearchFragment searchFragment = this.mSearchFragment;
        boolean z11 = false;
        if (searchFragment != null && searchFragment.isVisible()) {
            z11 = true;
        }
        if (z11) {
            th();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        switch (v11.getId()) {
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
        setContentView(R.layout.activity_select_category_v2);
        this.mViewModel = (QuickSetupVerifyPwdViewModel) new ViewModelProvider(this).get(QuickSetupVerifyPwdViewModel.class);
        this.mQuickDiscoveryViewModel = (QuickDiscoveryViewModel) new ViewModelProvider(this).get(QuickDiscoveryViewModel.class);
        setToolbarTitle(R.string.quicksetup_add_device);
        rh();
        uh();
        QuickSetupVerifyPwdViewModel quickSetupVerifyPwdViewModel = this.mViewModel;
        if (quickSetupVerifyPwdViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            quickSetupVerifyPwdViewModel = null;
        }
        quickSetupVerifyPwdViewModel.t();
        if (com.tplink.libbaseui.base.core.m.i()) {
            return;
        }
        e70.e.t().d("tapo_pageid_add_your_device");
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
        xh(searchView);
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
                th();
                return true;
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        TextView textView = this.mTvAlice;
        if (textView == null) {
            kotlin.jvm.internal.j.y("mTvAlice");
            textView = null;
        }
        textView.setVisibility(t.a() ? 0 : 8);
        ve0.c.b().n(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }
}
