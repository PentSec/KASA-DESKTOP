package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.devicefilterpicker.listpicker;

import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.devicefilterpicker.listpicker.DeviceFilterPickerFragment;
import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.hellotp.features.device.devicelist.DeviceListDisplayFilter;
import com.tplink.hellotp.features.device.picker.DevicePickerListAdapter;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplink.hellotp.ui.picker.list.NoMvpAbstractPickerFragment;
import com.tplink.hellotp.util.o;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import je.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import r9.c;
import u7.h;
import u7.i;
import u7.p;
import un.b;
import xk.b;

/* JADX INFO: compiled from: DeviceFilterPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00012B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0016\u0010\u0012\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0018\u0010 \u001a\u0012\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001f\u0012\u0002\b\u00030\u001eH\u0014J\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,¨\u00063"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/devicefilterpicker/listpicker/DeviceFilterPickerFragment;", "Lcom/tplink/hellotp/ui/picker/list/NoMvpAbstractPickerFragment;", "Lje/a;", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/d;", "Lpn/d;", "Lpf0/j;", "re", "Le", "Lt9/a;", "pe", "De", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "selectableDevices", "ne", "Lcom/tplink/hellotp/ui/adapter/SimpleSectionedRecyclerViewAdapter$c;", "me", "viewModels", "Fe", "", "select", "Ke", "Lr9/c;", "activityCenterFilterPickerDelegate", "Q2", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lun/b;", "Cd", "onBackPressed", "Ed", "v", "Lt9/a;", "selectedFilterDevices", "w", "Lr9/c;", "x", "Z", "isSelectedAll", "y", "Ljava/util/List;", "z", "sections", "<init>", "()V", "B", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceFilterPickerFragment extends NoMvpAbstractPickerFragment<a> implements d, pn.d {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private t9.a selectedFilterDevices;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private c activityCenterFilterPickerDelegate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectedAll;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private List<? extends a> viewModels;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private List<? extends SimpleSectionedRecyclerViewAdapter.c> sections;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.devicefilterpicker.listpicker.DeviceFilterPickerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceFilterPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/devicefilterpicker/listpicker/DeviceFilterPickerFragment$a;", "", "Lt9/a;", "selectedFilterDevices", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/devicefilterpicker/listpicker/DeviceFilterPickerFragment;", "a", "", "EXTRA_SELECTED_FILTER_DEVICES", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final DeviceFilterPickerFragment a(t9.a selectedFilterDevices) {
            j.h(selectedFilterDevices, "selectedFilterDevices");
            Bundle bundle = new Bundle();
            o.g(bundle, "EXTRA_SELECTED_FILTER_DEVICES", selectedFilterDevices);
            DeviceFilterPickerFragment deviceFilterPickerFragment = new DeviceFilterPickerFragment();
            deviceFilterPickerFragment.setArguments(bundle);
            return deviceFilterPickerFragment;
        }

        private Companion() {
        }
    }

    private final void De() {
        List<DeviceContext> sortedList = new DeviceListDisplayFilter().filter(this.f21517a.c().getCameraDevices());
        Collections.sort(sortedList, new com.tplink.hellotp.discovery.c());
        j.g(sortedList, "sortedList");
        this.viewModels = ne(sortedList);
        List<SimpleSectionedRecyclerViewAdapter.c> listMe = me(sortedList);
        this.sections = listMe;
        Sd(this.viewModels, listMe);
    }

    private final void Fe(List<? extends a> list) {
        if (this.selectedFilterDevices == null) {
            return;
        }
        for (a aVar : list) {
            t9.a aVar2 = this.selectedFilterDevices;
            boolean z11 = false;
            if (aVar2 != null && aVar2.d(aVar.getId())) {
                z11 = true;
            }
            if (z11) {
                aVar.b(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ke(boolean z11) {
        if (this.selectedFilterDevices == null) {
            return;
        }
        List<? extends a> list = this.viewModels;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((a) it.next()).b(z11);
            }
        }
        Sd(this.viewModels, this.sections);
    }

    private final void Le() {
        if (this.isSelectedAll) {
            ((TextViewPlus) _$_findCachedViewById(i.select_deselect_all)).setText(getString(p.text_select_all));
        } else {
            ((TextViewPlus) _$_findCachedViewById(i.select_deselect_all)).setText(getString(p.text_deselect_all));
        }
        boolean z11 = !this.isSelectedAll;
        this.isSelectedAll = z11;
        Ke(z11);
    }

    private final List<SimpleSectionedRecyclerViewAdapter.c> me(List<? extends DeviceContext> selectableDevices) {
        DeviceSections deviceSections = new DeviceSections(getResources());
        deviceSections.i(selectableDevices);
        List<SimpleSectionedRecyclerViewAdapter.c> listA = deviceSections.a();
        j.g(listA, "deviceSections.buildSections()");
        return listA;
    }

    private final List<a> ne(List<? extends DeviceContext> selectableDevices) {
        List<a> viewModels = a.h(selectableDevices);
        j.g(viewModels, "viewModels");
        Fe(viewModels);
        return viewModels;
    }

    private final t9.a pe() {
        return (t9.a) o.c(getArguments(), "EXTRA_SELECTED_FILTER_DEVICES", t9.a.class);
    }

    private final void re() {
        List<String> listB;
        List<String> listC;
        int i11 = i.select_deselect_all;
        ((TextViewPlus) _$_findCachedViewById(i11)).setVisibility(0);
        t9.a aVar = this.selectedFilterDevices;
        Integer numValueOf = null;
        Integer numValueOf2 = (aVar == null || (listC = aVar.c()) == null) ? null : Integer.valueOf(listC.size());
        t9.a aVar2 = this.selectedFilterDevices;
        if (aVar2 != null && (listB = aVar2.b()) != null) {
            numValueOf = Integer.valueOf(listB.size());
        }
        if (j.c(numValueOf2, numValueOf)) {
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.text_deselect_all));
            this.isSelectedAll = true;
        } else {
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.text_select_all));
            this.isSelectedAll = false;
        }
        ((TextViewPlus) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: u9.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceFilterPickerFragment.ve(this.f90696a, view);
            }
        });
        De();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(DeviceFilterPickerFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Le();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(DeviceFilterPickerFragment this$0, View view) {
        j.h(this$0, "this$0");
        c cVar = this$0.activityCenterFilterPickerDelegate;
        if (cVar != null) {
            cVar.t2();
        }
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected AbstractPickerListAdapter<? extends b<?>, ?> Cd() {
        return new DevicePickerListAdapter(getContext(), false, u7.j.layout_group_device_picker_item);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected void Ed() {
        List listP = this.f22658p.p();
        j.g(listP, "adapter.getSelectedItems()");
        t9.b bVar = new t9.b();
        for (Object obj : listP) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (aVar.getIsSelected()) {
                    bVar.d(aVar.getId());
                }
            }
        }
        c cVar = this.activityCenterFilterPickerDelegate;
        r9.b bVarQ1 = cVar != null ? cVar.q1() : null;
        if (bVar.e()) {
            if (bVarQ1 != null) {
                bVarQ1.c(bVar);
            }
        } else if (bVarQ1 != null) {
            bVarQ1.d(bVar);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d
    public void Q2(c cVar) {
        this.activityCenterFilterPickerDelegate = cVar;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d
    public String V9() {
        return d.a.a(this);
    }

    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.A;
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

    @Override // pn.d
    public boolean onBackPressed() {
        Ed();
        return false;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.selectedFilterDevices = pe();
        new xk.a(view).d(new b.C0802b().f0(getString(p.activity_center_filter_devices)).S(h.ic_arrow_back).R(new View.OnClickListener() { // from class: u9.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeviceFilterPickerFragment.xe(this.f90695a, view2);
            }
        }).E());
        re();
    }
}
