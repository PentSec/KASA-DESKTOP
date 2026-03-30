package com.tplink.hellotp.features.device.deviceavailability.device;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategory;
import com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceFragment;
import com.tplink.hellotp.features.device.psecertification.PSECertificationJPActivity;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.features.legalconsent.returninguser.TermsOfUseUpdatedFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import en.a;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import od.AddDeviceViewModel;
import od.j;
import pn.a;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: AddDeviceFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\"\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/device/AddDeviceFragment;", "Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddNewDeviceFragment;", "Landroid/widget/TextView;", "tvTitle", "Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "addDeviceCategory", "Lpf0/j;", "Ve", "Landroid/view/View;", "view", "Ye", "", "Ld", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddDeviceFragment extends AbstractAddNewDeviceFragment {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f14757x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f14758y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f14759v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddDeviceFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/device/AddDeviceFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/deviceavailability/device/AddDeviceFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_KEY_ADD_DEVICE_CATEGORY", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AddDeviceFragment.f14757x;
        }

        public final AddDeviceFragment b(Bundle args) {
            j.h(args, "args");
            AddDeviceFragment addDeviceFragment = new AddDeviceFragment();
            addDeviceFragment.setArguments(args);
            return addDeviceFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AddDeviceFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14760a;

        static {
            int[] iArr = new int[AddDeviceCategory.values().length];
            try {
                iArr[AddDeviceCategory.DOOR_BELL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddDeviceCategory.IP_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AddDeviceCategory.SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AddDeviceCategory.SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AddDeviceCategory.SMART_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AddDeviceCategory.SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AddDeviceCategory.SMART_HUB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AddDeviceCategory.SMART_THERMOSTAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AddDeviceCategory.RANGE_EXTENDER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AddDeviceCategory.WORKS_WITH_KASA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AddDeviceCategory.WORKS_WITH_KASA_INTRODUCTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f14760a = iArr;
        }
    }

    static {
        String simpleName = AddDeviceFragment.class.getSimpleName();
        j.g(simpleName, "AddDeviceFragment::class.java.simpleName");
        f14757x = simpleName;
        f14758y = a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(AddDeviceFragment this$0, AddDeviceViewType addDeviceViewType) {
        j.h(this$0, "this$0");
        j.h(addDeviceViewType, "$addDeviceViewType");
        this$0.getPresenter().X6(this$0.getContext(), addDeviceViewType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(AddDeviceFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(BaseDeviceSectionedAdapter sectionedAdapter, AddDeviceAdapter addDeviceAdapter, AddDeviceFragment this$0, RecyclerView recyclerView, int i11, View view) {
        j.h(sectionedAdapter, "$sectionedAdapter");
        j.h(addDeviceAdapter, "$addDeviceAdapter");
        j.h(this$0, "this$0");
        int iQ = sectionedAdapter.q(i11);
        if (iQ == -1) {
            return;
        }
        ld.a<?> aVarN = addDeviceAdapter.n(iQ);
        Object addDeviceCategory = aVarN != null ? aVarN.getAddDeviceCategory() : null;
        j.f(addDeviceCategory, "null cannot be cast to non-null type com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType");
        this$0.Od((AddDeviceViewType) addDeviceCategory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(AddDeviceAdapter addDeviceAdapter, AddDeviceFragment this$0, RecyclerView recyclerView, int i11, View view) {
        j.h(addDeviceAdapter, "$addDeviceAdapter");
        j.h(this$0, "this$0");
        ld.a<?> aVarN = addDeviceAdapter.n(i11);
        Object addDeviceCategory = aVarN != null ? aVarN.getAddDeviceCategory() : null;
        j.f(addDeviceCategory, "null cannot be cast to non-null type com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType");
        this$0.Od((AddDeviceViewType) addDeviceCategory);
    }

    private final void Ve(TextView textView, AddDeviceCategory addDeviceCategory) {
        String string;
        switch (b.f14760a[addDeviceCategory.ordinal()]) {
            case 1:
                string = getString(p.add_device_add_a_something, getString(p.smart_doorbell));
                break;
            case 2:
                string = getString(p.add_device_camera);
                break;
            case 3:
                string = getString(p.add_device_add_a_something, getString(p.smart_plug));
                break;
            case 4:
                string = getString(p.add_device_light);
                break;
            case 5:
                string = getString(p.add_device_switch);
                break;
            case 6:
                string = getString(p.add_device_sensor);
                break;
            case 7:
                string = getString(p.hub_add_a_hub);
                break;
            case 8:
                string = getString(p.add_device_add_a_something, getString(p.smart_thermostat));
                break;
            case 9:
                string = getString(p.add_device_range_extender);
                break;
            case 10:
                string = getString(p.device_settings_works_with_kasa);
                break;
            case 11:
                string = getString(p.device_settings_works_with_kasa);
                break;
            default:
                string = "";
                break;
        }
        textView.setText(string);
    }

    private final void Ye(View view, AddDeviceCategory addDeviceCategory) {
        int i11 = b.f14760a[addDeviceCategory.ordinal()] == 11 ? 0 : 8;
        ((TextView) view.findViewById(i.tv_introduce_content)).setVisibility(i11);
        int i12 = i.tv_introduce_skip;
        ((TextView) view.findViewById(i12)).setVisibility(i11);
        ((TextView) view.findViewById(i12)).setOnClickListener(new View.OnClickListener() { // from class: od.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceFragment.Ze(this.f84053a, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(AddDeviceFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.je(true);
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment
    public int Ld() {
        return u7.j.fragment_add_device;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment
    public void _$_clearFindViewByIdCache() {
        this.f14759v.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        Bundle extras;
        AddDeviceViewType addDeviceViewTypeFromValue;
        super.onActivityResult(i11, i12, intent);
        if (i11 != PSECertificationJPActivity.f15403p || i12 != -1) {
            if (i11 != f14758y || i12 != -1 || intent == null || (extras = intent.getExtras()) == null || (addDeviceViewTypeFromValue = AddDeviceViewType.fromValue(extras.getString(TermsOfUseUpdatedFragment.A))) == null) {
                return;
            }
            h5(addDeviceViewTypeFromValue);
            return;
        }
        if ((intent != null ? intent.getExtras() : null) != null) {
            Bundle extras2 = intent.getExtras();
            Serializable serializable = extras2 != null ? extras2.getSerializable("EXTRA_ADD_DEVICE_VIEW_TYPE") : null;
            j.f(serializable, "null cannot be cast to non-null type com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType");
            final AddDeviceViewType addDeviceViewType = (AddDeviceViewType) serializable;
            View view = getView();
            if (view != null) {
                view.post(new Runnable() { // from class: od.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        AddDeviceFragment.De(this.f84045a, addDeviceViewType);
                    }
                });
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ((ImageView) view.findViewById(i.image_nav_back)).setOnClickListener(new View.OnClickListener() { // from class: od.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddDeviceFragment.Fe(this.f84047a, view2);
            }
        });
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("EXTRA_KEY_ADD_DEVICE_TYPE") : null;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("AddDeviceFragment.EXTRA_KEY_ADD_DEVICE_CATEGORY") : null;
        if (serializable != null) {
            Od((AddDeviceViewType) serializable);
            return;
        }
        if (serializable2 != null) {
            AddDeviceCategory addDeviceCategory = (AddDeviceCategory) serializable2;
            TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(i.text_title);
            j.g(textViewPlus, "view.text_title");
            Ve(textViewPlus, addDeviceCategory);
            Ye(view, addDeviceCategory);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(i.add_device_list);
            KasaUserFormFactors kasaUserFormFactorsGd = getKasaUserFormFactors();
            Context context = getContext();
            if (kasaUserFormFactorsGd == null || context == null) {
                return;
            }
            j.Companion companion = od.j.INSTANCE;
            List<AddDeviceViewModel> listA = companion.a(addDeviceCategory, kasaUserFormFactorsGd, context);
            recyclerView.addItemDecoration(new DividerItemDecoration(context, 1, h.add_device_divider));
            final AddDeviceAdapter addDeviceAdapter = new AddDeviceAdapter(listA);
            if (!addDeviceCategory.isSupportDividerSection()) {
                recyclerView.setAdapter(addDeviceAdapter);
                en.a.f(recyclerView).g(new a.d() { // from class: od.f
                    @Override // en.a.d
                    public final void W9(RecyclerView recyclerView2, int i11, View view2) {
                        AddDeviceFragment.Le(addDeviceAdapter, this, recyclerView2, i11, view2);
                    }
                });
                return;
            }
            final BaseDeviceSectionedAdapter baseDeviceSectionedAdapter = new BaseDeviceSectionedAdapter(getActivity(), u7.j.view_add_device_header, addDeviceAdapter);
            Resources resources = getResources();
            kotlin.jvm.internal.j.g(resources, "resources");
            baseDeviceSectionedAdapter.r(companion.b(addDeviceCategory, listA, resources));
            recyclerView.setAdapter(baseDeviceSectionedAdapter);
            en.a.f(recyclerView).g(new a.d() { // from class: od.e
                @Override // en.a.d
                public final void W9(RecyclerView recyclerView2, int i11, View view2) {
                    AddDeviceFragment.Ke(baseDeviceSectionedAdapter, addDeviceAdapter, this, recyclerView2, i11, view2);
                }
            });
        }
    }
}
