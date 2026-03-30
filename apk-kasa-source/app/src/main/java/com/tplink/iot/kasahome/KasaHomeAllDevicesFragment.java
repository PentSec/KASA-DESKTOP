package com.tplink.iot.kasahome;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.kasahome.adapter.KasaRoomPagerAdapter;
import com.tplink.iot.kasahome.viewmodel.KasaHomeInteractViewModel;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.familymanager.AddDeviceActivity;
import com.tplink.iot.view.familymanager.FamilyDetailActivity;
import com.tplink.iot.view.ipcamera.play.EasyViewPager;
import com.tplink.iot.viewmodel.familymanager.FamilyViewModel;
import com.tplink.iot.viewmodel.home.HomeAllDeviceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import java.util.ArrayList;
import java.util.List;
import nt.g;
import uo.n;

/* JADX INFO: loaded from: classes4.dex */
public class KasaHomeAllDevicesFragment extends BaseFragment implements View.OnClickListener, xs.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EasyViewPager f45543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f45544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TabLayout f45545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f45546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f45547g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<g> f45551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HomeAllDeviceViewModel f45552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private KasaHomeInteractViewModel f45553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private FamilyViewModel f45554s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FamilyInfo f45555v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FamilyInfo f45556w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private KasaRoomPagerAdapter f45557x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<String> f45548i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f45549k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f45550o = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RecyclerView.RecycledViewPool f45558y = new RecyclerView.RecycledViewPool();

    class b implements Observer<FamilyInfo> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyInfo familyInfo) {
            qb0.a.d("DeviceLoadTime", "handle family start:" + System.currentTimeMillis());
            if (KasaHomeAllDevicesFragment.this.f45555v != null) {
                KasaHomeAllDevicesFragment kasaHomeAllDevicesFragment = KasaHomeAllDevicesFragment.this;
                if (kasaHomeAllDevicesFragment.pe(familyInfo, kasaHomeAllDevicesFragment.f45556w)) {
                    return;
                }
            }
            KasaHomeAllDevicesFragment.this.f45555v = familyInfo;
            KasaHomeAllDevicesFragment.this.le(familyInfo);
            qb0.a.d("DeviceLoadTime", "handle family end:" + System.currentTimeMillis());
            KasaHomeAllDevicesFragment.this.ce(familyInfo);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f45562a;

        d(int i11) {
            this.f45562a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            KasaHomeAllDevicesFragment.this.Dd();
            KasaHomeAllDevicesFragment.this.f45553r.U(KasaHomeAllDevicesFragment.this.getResources().getString(R.string.home_toolbar_selected_with_number, Integer.valueOf(this.f45562a)));
            KasaHomeAllDevicesFragment kasaHomeAllDevicesFragment = KasaHomeAllDevicesFragment.this;
            kasaHomeAllDevicesFragment.Gd(kasaHomeAllDevicesFragment.f45551p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd() {
        this.f45553r.Q(this.f45550o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void De(Boolean bool) {
        if (bool.booleanValue()) {
            Od();
        }
    }

    private void Ed() {
        KasaRoomDevicesFragment kasaRoomDevicesFragment;
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter == null || (kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b()) == null) {
            return;
        }
        kasaRoomDevicesFragment.xh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fe(Boolean bool) {
        if (bool.booleanValue()) {
            if (this.f45550o) {
                Ed();
            } else {
                Sd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd(List<g> list) {
        DeviceType deviceTypeFrom;
        if (list.isEmpty()) {
            this.f45553r.L(0.8f);
            Ve(false);
            return;
        }
        this.f45553r.L(1.0f);
        Ve(true);
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (g gVar : list) {
            if (gVar instanceof HomeGroupBean) {
                z13 = true;
            } else if (gVar instanceof LocalDeviceBean) {
                LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                if (localDeviceBean.u()) {
                    z11 = true;
                }
                BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
                if ((baseALIoTDeviceG instanceof ALKasaDevice) && ((deviceTypeFrom = DeviceType.getDeviceTypeFrom(((ALKasaDevice) baseALIoTDeviceG).getDeviceContext())) == DeviceType.RANGE_EXTENDER || deviceTypeFrom == DeviceType.EXTENDER_SMART_PLUG || deviceTypeFrom == DeviceType.SMART_ROUTER)) {
                    z12 = true;
                }
            }
        }
        if (z11 || z12) {
            this.f45553r.R(false);
        }
        if (z11 || z13) {
            this.f45553r.V(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(Boolean bool) {
        if (bool.booleanValue()) {
            Wd();
        }
    }

    private void Ld() {
        KasaRoomDevicesFragment kasaRoomDevicesFragment;
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter == null || (kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b()) == null) {
            return;
        }
        this.f45553r.M(kasaRoomDevicesFragment.wh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Le(int i11) {
        n.F(i11);
    }

    private void Od() {
        KasaRoomDevicesFragment kasaRoomDevicesFragment;
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter == null || (kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b()) == null) {
            return;
        }
        kasaRoomDevicesFragment.yh();
    }

    private void Sd() {
        KasaRoomDevicesFragment kasaRoomDevicesFragment;
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter == null || (kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b()) == null) {
            return;
        }
        kasaRoomDevicesFragment.zh();
    }

    private void Ve(boolean z11) {
        this.f45553r.P(z11);
        this.f45553r.R(z11);
        this.f45553r.V(z11);
    }

    private void Wd() {
        KasaRoomDevicesFragment kasaRoomDevicesFragment;
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter == null || (kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b()) == null) {
            return;
        }
        kasaRoomDevicesFragment.Ah();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ye(TabLayout.Tab tab, int i11, String str, TextView textView) {
        if (tab == null || textView == null) {
            return;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        textView.setTextColor(getResources().getColor(i11));
        textView.setTypeface(typefaceCreate);
        textView.setText(tab.getText());
        textView.setGravity(17);
        textView.setTextSize(2, TypedValue.applyDimension(0, 16.0f, getResources().getDisplayMetrics()));
    }

    private void Ze(boolean z11) {
        View view = this.f45547g;
        if (view != null) {
            view.setImportantForAccessibility(z11 ? 4 : 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce(FamilyInfo familyInfo) {
        if (familyInfo == null) {
            this.f45556w = null;
            return;
        }
        if (this.f45556w == null) {
            FamilyInfo familyInfo2 = new FamilyInfo();
            this.f45556w = familyInfo2;
            familyInfo2.setRooms(new ArrayList());
        }
        this.f45556w.setDefault(familyInfo.isDefault());
        this.f45556w.setId(familyInfo.getId());
        List<RoomInfo> rooms = this.f45556w.getRooms();
        rooms.clear();
        List<RoomInfo> rooms2 = familyInfo.getRooms();
        if (rooms2 != null) {
            for (RoomInfo roomInfo : rooms2) {
                if (roomInfo != null) {
                    RoomInfo roomInfo2 = new RoomInfo();
                    roomInfo2.setAvatarUrl(roomInfo.getAvatarUrl());
                    roomInfo2.setId(roomInfo.getId());
                    roomInfo2.setName(roomInfo.getName());
                    rooms.add(roomInfo2);
                }
            }
        }
    }

    private void de() {
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter != null) {
            KasaRoomDevicesFragment kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b();
            if (kasaRoomDevicesFragment != null) {
                kasaRoomDevicesFragment.Ch();
            }
            SparseArray<Fragment> sparseArrayA = this.f45557x.a();
            for (int i11 = 0; i11 < sparseArrayA.size(); i11++) {
                Fragment fragment = sparseArrayA.get(i11);
                if (fragment instanceof KasaRoomDevicesFragment) {
                    ((KasaRoomDevicesFragment) fragment).Ch();
                }
            }
        }
    }

    private void fe() {
        if (this.f45555v != null) {
            this.f45554s.u();
            FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
            FamilyBean familyBeanById = familyDataManager.getFamilyBeanById(this.f45555v.getId());
            if (familyBeanById == null) {
                return;
            }
            familyDataManager.updateCurFamilybean(familyBeanById);
            Intent intent = new Intent(getActivity(), (Class<?>) FamilyDetailActivity.class);
            intent.putExtra("args_key_need_sort", true);
            startActivity(intent);
        }
    }

    private void ff() {
        if (this.f45552q.p().getValue() == null) {
            qb0.a.d("DeviceLoadTime", "getCurrentFamilyLiveData null");
            le(null);
        }
        this.f45552q.p().observe(getViewLifecycleOwner(), new b());
    }

    private void je() {
        KasaRoomDevicesFragment kasaRoomDevicesFragment;
        KasaRoomPagerAdapter kasaRoomPagerAdapter = this.f45557x;
        if (kasaRoomPagerAdapter == null || (kasaRoomDevicesFragment = (KasaRoomDevicesFragment) kasaRoomPagerAdapter.b()) == null) {
            return;
        }
        kasaRoomDevicesFragment.Rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(FamilyInfo familyInfo) {
        this.f45544d.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(getString(R.string.all_devices));
        arrayList.add(getString(R.string.common_favorite));
        arrayList2.add("room_all");
        arrayList2.add("room_favorite");
        List<RoomInfo> rooms = familyInfo != null ? familyInfo.getRooms() : null;
        if (rooms != null && !rooms.isEmpty()) {
            for (RoomInfo roomInfo : rooms) {
                if (!TextUtils.isEmpty(roomInfo.getName())) {
                    String name = roomInfo.getName();
                    if (name != null && name.length() > 16) {
                        name = name.substring(0, 15) + "...";
                    }
                    arrayList.add(name);
                    arrayList2.add(roomInfo.getId());
                }
            }
        }
        this.f45548i.clear();
        this.f45548i.addAll(arrayList);
        KasaRoomPagerAdapter kasaRoomPagerAdapter = new KasaRoomPagerAdapter(getChildFragmentManager(), arrayList2, this.f45548i);
        this.f45557x = kasaRoomPagerAdapter;
        kasaRoomPagerAdapter.e(this);
        this.f45557x.f(this.f45558y);
        this.f45543c.setAdapter(this.f45557x);
        this.f45543c.setOffscreenPageLimit(1);
        this.f45543c.addOnPageChangeListener(new c());
        int i11 = this.f45549k;
        if (i11 <= 0 || i11 >= this.f45548i.size()) {
            return;
        }
        this.f45543c.setCurrentItem(this.f45549k);
    }

    private void me() {
        this.f45553r.v().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91753a.ve((Boolean) obj);
            }
        });
        this.f45553r.D().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91756a.xe((Boolean) obj);
            }
        });
        this.f45553r.z().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91760a.De((Boolean) obj);
            }
        });
        this.f45553r.t().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91766a.Fe((Boolean) obj);
            }
        });
        this.f45553r.A().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91768a.Ke((Boolean) obj);
            }
        });
    }

    private void ne(View view, Bundle bundle) {
        if (bundle != null) {
            for (Fragment fragment : getChildFragmentManager().getFragments()) {
                if (fragment instanceof KasaRoomDevicesFragment) {
                    KasaRoomDevicesFragment kasaRoomDevicesFragment = (KasaRoomDevicesFragment) fragment;
                    kasaRoomDevicesFragment.Ph(this);
                    kasaRoomDevicesFragment.Qh(this.f45558y);
                }
            }
        }
        this.f45545e = (TabLayout) view.findViewById(R.id.tab_layout);
        this.f45546f = view.findViewById(R.id.v_cover);
        this.f45543c = (EasyViewPager) view.findViewById(R.id.content_view_pager);
        this.f45544d = (ImageView) view.findViewById(R.id.room_all_navigation);
        this.f45545e.setupWithViewPager(this.f45543c, false);
        this.f45545e.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new a());
        this.f45544d.setOnClickListener(this);
        this.f45547g = view.findViewById(R.id.smart_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean pe(FamilyInfo familyInfo, FamilyInfo familyInfo2) {
        if (familyInfo == null || familyInfo2 == null || familyInfo2.getId() == null || !familyInfo2.getId().equalsIgnoreCase(familyInfo.getId())) {
            return false;
        }
        List<RoomInfo> rooms = familyInfo2.getRooms();
        List<RoomInfo> rooms2 = familyInfo.getRooms();
        if (!((rooms2 == null || rooms == null || rooms.size() != rooms2.size()) ? false : true)) {
            return false;
        }
        for (int i11 = 0; i11 < rooms.size(); i11++) {
            if (!re(rooms.get(i11), rooms2.get(i11))) {
                return false;
            }
        }
        return true;
    }

    private boolean re(RoomInfo roomInfo, RoomInfo roomInfo2) {
        if (roomInfo == null && roomInfo2 == null) {
            return true;
        }
        return (roomInfo == null || roomInfo2 == null || roomInfo.getId() == null || !roomInfo.getId().equalsIgnoreCase(roomInfo2.getId()) || roomInfo.getName() == null || !roomInfo.getName().equals(roomInfo2.getName())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ve(Boolean bool) {
        qb0.a.c("EDIT", bool);
        if (!bool.booleanValue()) {
            de();
        }
        View view = this.f45546f;
        if (view != null) {
            view.setVisibility(bool.booleanValue() ? 0 : 8);
        }
        EasyViewPager easyViewPager = this.f45543c;
        if (easyViewPager != null) {
            easyViewPager.setScroll(!bool.booleanValue());
        }
        Ze(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xe(Boolean bool) {
        if (bool.booleanValue()) {
            je();
        }
    }

    @Override // xs.b
    public void D8(int i11, boolean z11, List<g> list) {
        this.f45550o = z11;
        this.f45551p = list;
        this.f64105a.post(new d(i11));
    }

    @Override // xs.b
    public void Oa() {
        this.f45553r.O(true);
        this.f45553r.L(0.8f);
    }

    @Override // xs.b
    public void Z1() {
        Ld();
    }

    @Override // xs.b
    public void fa() {
        this.f45553r.O(false);
    }

    @Override // xs.b
    public void ib(String str) {
        if (this.f45555v != null) {
            this.f45554s.u();
            FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
            FamilyBean familyBeanById = familyDataManager.getFamilyBeanById(this.f45555v.getId());
            RoomBean roomBeanById = familyDataManager.getRoomBeanById(this.f45555v.getId(), str);
            if (familyBeanById == null || roomBeanById == null) {
                return;
            }
            familyDataManager.updateCurFamilybean(familyBeanById);
            familyDataManager.updateCurRoomBean(roomBeanById);
            Intent intent = new Intent(getActivity(), (Class<?>) AddDeviceActivity.class);
            intent.putExtra("arg_finish_activity", true);
            startActivity(intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f45553r = (KasaHomeInteractViewModel) new ViewModelProvider(getActivity()).get(KasaHomeInteractViewModel.class);
        this.f45554s = (FamilyViewModel) new ViewModelProvider(getActivity()).get(FamilyViewModel.class);
        me();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.room_all_navigation) {
            return;
        }
        fe();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45552q = (HomeAllDeviceViewModel) ViewModelProviders.of(this).get(HomeAllDeviceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.kasa_activity_all_devices_classified_by_room, viewGroup, false);
        ne(viewInflate, bundle);
        ff();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332 && this.f45553r.E()) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    class a implements TabLayout.OnTabSelectedListener {
        a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            TextView textView = (TextView) tab.getCustomView();
            if (textView == null) {
                textView = new TextView(KasaHomeAllDevicesFragment.this.getActivity());
                tab.setCustomView(textView);
            }
            KasaHomeAllDevicesFragment.this.Ye(tab, R.color.color_252525, "sans-serif-medium", textView);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            TextView textView = (TextView) tab.getCustomView();
            if (textView == null) {
                textView = new TextView(KasaHomeAllDevicesFragment.this.getActivity());
                tab.setCustomView(textView);
            }
            KasaHomeAllDevicesFragment.this.Ye(tab, R.color.kasa_home_tab_normal_color, "sans-serif", textView);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }
    }

    class c implements ViewPager.OnPageChangeListener {
        c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            KasaHomeAllDevicesFragment.this.f45549k = i11;
            KasaHomeAllDevicesFragment.this.fa();
            KasaHomeAllDevicesFragment.this.Le(i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
