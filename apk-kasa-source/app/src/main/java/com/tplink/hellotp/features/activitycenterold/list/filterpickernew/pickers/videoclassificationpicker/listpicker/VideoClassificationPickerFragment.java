package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker.listpicker;

import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.d;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker.listpicker.VideoClassificationPickerFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplink.hellotp.ui.picker.list.NoMvpAbstractPickerFragment;
import com.tplink.hellotp.util.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import r9.c;
import u7.h;
import u7.i;
import u7.p;
import un.b;
import x9.a;
import xk.b;

/* JADX INFO: compiled from: VideoClassificationPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001;B\u0007¢\u0006\u0004\b8\u00109J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\r\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u001a\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\u0018\u0010\u001e\u001a\u0012\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0002\b\u00030\u001cH\u0014J\b\u0010\u001f\u001a\u00020\u0005H\u0014R\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00104\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/videoclassificationpicker/listpicker/VideoClassificationPickerFragment;", "Lcom/tplink/hellotp/ui/picker/list/NoMvpAbstractPickerFragment;", "Lx9/a;", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/d;", "Lpn/d;", "Lpf0/j;", "xe", "Le", "", "select", "Ve", "", "viewModels", "ne", "re", "w0", "", "Lcom/tplink/hellotp/ui/adapter/SimpleSectionedRecyclerViewAdapter$c;", "pe", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lr9/c;", "activityCenterFilterPickerDelegate", "Q2", "onBackPressed", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lun/b;", "Cd", "Ed", "Lxk/a;", "v", "Lxk/a;", "ve", "()Lxk/a;", "Ke", "(Lxk/a;)V", "viewDelegate", "w", "Lr9/c;", "Lw9/a;", "x", "Lw9/a;", "getVideoClassificationPickerViewModel", "()Lw9/a;", "setVideoClassificationPickerViewModel", "(Lw9/a;)V", "videoClassificationPickerViewModel", "y", "Z", "isSelectedAll", "z", "Ljava/util/List;", "pickerViewModels", "<init>", "()V", "B", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VideoClassificationPickerFragment extends NoMvpAbstractPickerFragment<a> implements d, pn.d {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String H;
    private static final String I;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public xk.a viewDelegate;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private c activityCenterFilterPickerDelegate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private w9.a videoClassificationPickerViewModel;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectedAll;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private List<a> pickerViewModels;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker.listpicker.VideoClassificationPickerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VideoClassificationPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/videoclassificationpicker/listpicker/VideoClassificationPickerFragment$a;", "", "Lw9/a;", "viewModel", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/videoclassificationpicker/listpicker/VideoClassificationPickerFragment;", "b", "", "EXTRA_VIDEO_CLASSIFICATION_VIEW_MODEL", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "kotlin.jvm.PlatformType", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return VideoClassificationPickerFragment.I;
        }

        public final VideoClassificationPickerFragment b(w9.a viewModel) {
            j.h(viewModel, "viewModel");
            Bundle bundle = new Bundle();
            o.g(bundle, a(), viewModel);
            VideoClassificationPickerFragment videoClassificationPickerFragment = new VideoClassificationPickerFragment();
            videoClassificationPickerFragment.setArguments(bundle);
            return videoClassificationPickerFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = VideoClassificationPickerFragment.class.getSimpleName();
        H = simpleName;
        I = simpleName + ".EXTRA_VIDEO_CLASSIFICATION_VIEW_MODEL";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(VideoClassificationPickerFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Le();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(VideoClassificationPickerFragment this$0, View view) {
        j.h(this$0, "this$0");
        c cVar = this$0.activityCenterFilterPickerDelegate;
        if (cVar != null) {
            cVar.t2();
        }
    }

    private final void Le() {
        if (this.isSelectedAll) {
            ((TextViewPlus) _$_findCachedViewById(i.select_deselect_all)).setText(getString(p.text_select_all));
        } else {
            ((TextViewPlus) _$_findCachedViewById(i.select_deselect_all)).setText(getString(p.text_deselect_all));
        }
        boolean z11 = !this.isSelectedAll;
        this.isSelectedAll = z11;
        Ve(z11);
    }

    private final void Ve(boolean z11) {
        List<a> list = this.pickerViewModels;
        if (list != null) {
            for (a aVar : list) {
                if (aVar.j()) {
                    aVar.b(z11);
                }
            }
        }
        Sd(this.pickerViewModels, pe());
    }

    private final boolean ne(List<a> viewModels) {
        if (viewModels == null) {
            return false;
        }
        for (a aVar : viewModels) {
            if (aVar.j() && !aVar.k()) {
                return false;
            }
        }
        return true;
    }

    private final List<SimpleSectionedRecyclerViewAdapter.c> pe() {
        return new ArrayList();
    }

    private final void re() {
        this.videoClassificationPickerViewModel = (w9.a) o.c(getArguments(), I, w9.a.class);
    }

    private final List<a> w0() {
        Set<String> setG;
        Set<String> setC;
        w9.a aVar = this.videoClassificationPickerViewModel;
        List<a> listF = aVar != null ? aVar.f() : null;
        if (listF != null) {
            for (a aVar2 : listF) {
                w9.a aVar3 = this.videoClassificationPickerViewModel;
                boolean z11 = false;
                if ((aVar3 == null || (setC = aVar3.c()) == null || !setC.contains(aVar2.i().getEventName())) ? false : true) {
                    aVar2.m(true);
                } else {
                    w9.a aVar4 = this.videoClassificationPickerViewModel;
                    if (aVar4 != null && (setG = aVar4.g()) != null && setG.contains(aVar2.i().getEventName())) {
                        z11 = true;
                    }
                    if (z11) {
                        aVar2.m(true);
                    }
                }
                aVar2.l(aVar2.i().getIsAvailableToUser());
            }
        }
        return listF;
    }

    private final void xe() {
        this.pickerViewModels = w0();
        int i11 = i.select_deselect_all;
        ((TextViewPlus) _$_findCachedViewById(i11)).setVisibility(0);
        if (ne(this.pickerViewModels)) {
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.text_deselect_all));
            this.isSelectedAll = true;
        } else {
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(getString(p.text_select_all));
            this.isSelectedAll = false;
        }
        ((TextViewPlus) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: x9.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoClassificationPickerFragment.De(this.f92604a, view);
            }
        });
        Sd(this.pickerViewModels, pe());
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected AbstractPickerListAdapter<? extends b<?>, ?> Cd() {
        return new VideoClassificationPickerListAdapter(getContext(), false);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected void Ed() {
        List listP = this.f22658p.p();
        j.g(listP, "adapter.getSelectedItems()");
        w9.b bVar = new w9.b();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (Object obj : listP) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (aVar.getModel().getIsVideoClassification()) {
                    hashSet2.add(aVar.getModel().getEventName());
                } else {
                    hashSet.add(aVar.getModel().getEventName());
                }
            }
        }
        c cVar = this.activityCenterFilterPickerDelegate;
        r9.b bVarQ1 = cVar != null ? cVar.q1() : null;
        bVar.f(hashSet);
        bVar.e(hashSet2);
        if (bVar.d()) {
            if (bVarQ1 != null) {
                bVarQ1.c(bVar);
            }
        } else if (bVarQ1 != null) {
            bVarQ1.d(bVar);
        }
    }

    public final void Ke(xk.a aVar) {
        j.h(aVar, "<set-?>");
        this.viewDelegate = aVar;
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
        re();
        Ke(new xk.a(view));
        ve().d(new b.C0802b().f0(getString(p.notification_motion_states)).S(h.ic_arrow_back).R(new View.OnClickListener() { // from class: x9.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoClassificationPickerFragment.Fe(this.f92603a, view2);
            }
        }).E());
        xe();
    }

    public final xk.a ve() {
        xk.a aVar = this.viewDelegate;
        if (aVar != null) {
            return aVar;
        }
        j.y("viewDelegate");
        return null;
    }
}
