package com.tplink.hellotp.features.device.deviceavailability.category;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategoriesFragment;
import com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceAdapter;
import com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceFragment;
import com.tplink.hellotp.features.device.deviceavailability.linktapo.LinkTapoWithKasaActivity;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import ld.a;
import u7.h;
import u7.i;
import w10.c;

/* JADX INFO: compiled from: AddDeviceCategoriesFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\nH\u0016J\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategoriesFragment;", "Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddNewDeviceFragment;", "Lpf0/j;", "Ke", "Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "addDeviceCategory", "qf", "tf", "", "Le", "", "count", "Bf", "wf", "Ld", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onResume", "onDestroyView", "v", "Landroid/view/View;", "preconfiguredCountLayout", "Landroid/widget/TextView;", "w", "Landroid/widget/TextView;", "preconfiguredTextView", "<init>", "()V", "y", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddDeviceCategoriesFragment extends AbstractAddNewDeviceFragment {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f14743z;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private View preconfiguredCountLayout;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TextView preconfiguredTextView;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f14746x = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategoriesFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddDeviceCategoriesFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategoriesFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AddDeviceCategoriesFragment.f14743z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AddDeviceCategoriesFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14747a;

        static {
            int[] iArr = new int[AddDeviceCategory.values().length];
            try {
                iArr[AddDeviceCategory.SMART_ROUTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddDeviceCategory.SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14747a = iArr;
        }
    }

    static {
        String simpleName = AddDeviceCategoriesFragment.class.getSimpleName();
        j.g(simpleName, "AddDeviceCategoriesFragment::class.java.simpleName");
        f14743z = simpleName;
    }

    private final void Bf(int i11) {
        r.e(f14743z, "update discovered device count: " + i11);
        if (i11 <= 0) {
            View view = this.preconfiguredCountLayout;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        View view2 = this.preconfiguredCountLayout;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        TextView textView = this.preconfiguredTextView;
        if (textView != null) {
            textView.setText(String.valueOf(i11));
        }
        View view3 = this.preconfiguredCountLayout;
        if (view3 != null) {
            view3.setOnClickListener(new View.OnClickListener() { // from class: md.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    AddDeviceCategoriesFragment.Ff(this.f82771a, view4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ff(AddDeviceCategoriesFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.wf();
    }

    private final void Ke() {
        View view = getView();
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(i.bubble_root) : null;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        c.b1(false);
    }

    private final boolean Le() {
        Iterator<DeviceContext> it = x7.i.u().c().getSavedDevices().iterator();
        while (it.hasNext()) {
            if (j.c("IOT.ROUTER", it.next().getDeviceType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(AddDeviceCategoriesFragment this$0, Integer num) {
        j.h(this$0, "this$0");
        if (num != null) {
            this$0.Bf(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ye(AddDeviceAdapter deviceCategoryAdapter, AddDeviceCategoriesFragment this$0, RecyclerView recyclerView, int i11, View view) {
        j.h(deviceCategoryAdapter, "$deviceCategoryAdapter");
        j.h(this$0, "this$0");
        a<?> aVarN = deviceCategoryAdapter.n(i11);
        Object addDeviceCategory = aVarN != null ? aVarN.getAddDeviceCategory() : null;
        j.f(addDeviceCategory, "null cannot be cast to non-null type com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategory");
        this$0.qf((AddDeviceCategory) addDeviceCategory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(AddDeviceCategoriesFragment this$0, View view) {
        j.h(this$0, "this$0");
        WebViewerActivity.qh(this$0.getActivity(), "https://www.kasasmart.com");
        this$0.Ke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(AddDeviceCategoriesFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.startActivity(new Intent(this$0.getContext(), (Class<?>) LinkTapoWithKasaActivity.class));
        this$0.Ke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jf(AddDeviceCategoriesFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(AddDeviceCategoriesFragment this$0, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        j.h(this$0, "this$0");
        j.h(nestedScrollView, "<anonymous parameter 0>");
        this$0.Ke();
    }

    private final void qf(AddDeviceCategory addDeviceCategory) {
        int i11 = b.f14747a[addDeviceCategory.ordinal()];
        if (i11 == 1) {
            if (Le()) {
                return;
            }
            Od(AddDeviceViewType.DEVICE_SMART_ROUTER);
        } else if (i11 != 2) {
            tf(addDeviceCategory);
        } else if (td0.b.R(getContext())) {
            tf(addDeviceCategory);
        } else {
            de(DeviceType.UNKNOWN);
        }
    }

    private final void tf(AddDeviceCategory addDeviceCategory) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("AddDeviceFragment.EXTRA_KEY_ADD_DEVICE_CATEGORY", addDeviceCategory);
        AddDeviceFragment.Companion aVar = AddDeviceFragment.INSTANCE;
        AddDeviceFragment addDeviceFragmentB = aVar.b(bundle);
        on.a aVar2 = (on.a) getActivity();
        if (aVar2 != null) {
            aVar2.L2(addDeviceFragmentB, aVar.a());
        }
    }

    private final void wf() {
        Context context = getContext();
        if (context != null) {
            i10.a.a(context);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment
    public int Ld() {
        return u7.j.fragment_add_device_categories;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment
    public void _$_clearFindViewByIdCache() {
        this.f14746x.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f14746x;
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

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Ke();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        k80.a.f80702k.K().observe(getViewLifecycleOwner(), new Observer() { // from class: md.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddDeviceCategoriesFragment.Ve(this.f82770a, (Integer) obj);
            }
        });
        View view = getView();
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(i.bubble_root) : null;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(c.H() ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.preconfiguredCountLayout = (LinearLayout) view.findViewById(i.preconfigured_count_layout);
        this.preconfiguredTextView = (TextViewPlus) view.findViewById(i.tv_preconfigured_count);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i.kasa_list);
        j.g(recyclerView, "view.kasa_list");
        recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1, h.add_device_divider));
        KasaUserFormFactors kasaUserFormFactorsGd = getKasaUserFormFactors();
        Context context = getContext();
        if (kasaUserFormFactorsGd != null && context != null) {
            final AddDeviceAdapter addDeviceAdapter = new AddDeviceAdapter(od.j.INSTANCE.c(Le(), kasaUserFormFactorsGd, context));
            recyclerView.setAdapter(addDeviceAdapter);
            en.a.f(recyclerView).g(new a.d() { // from class: md.a
                @Override // en.a.d
                public final void W9(RecyclerView recyclerView2, int i11, View view2) {
                    AddDeviceCategoriesFragment.Ye(addDeviceAdapter, this, recyclerView2, i11, view2);
                }
            });
        }
        ((TextViewPlus) view.findViewById(i.tv_learn_more)).setOnClickListener(new View.OnClickListener() { // from class: md.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceCategoriesFragment.Ze(this.f82766a, view2);
            }
        });
        ((ImageView) _$_findCachedViewById(i.image_nav_action_icon)).setOnClickListener(new View.OnClickListener() { // from class: md.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceCategoriesFragment.ff(this.f82767a, view2);
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: md.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceCategoriesFragment.jf(this.f82768a, view2);
            }
        });
        ((NestedScrollView) view.findViewById(i.scroll_view)).setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: md.e
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
                AddDeviceCategoriesFragment.nf(this.f82769a, nestedScrollView, i11, i12, i13, i14);
            }
        });
    }
}
