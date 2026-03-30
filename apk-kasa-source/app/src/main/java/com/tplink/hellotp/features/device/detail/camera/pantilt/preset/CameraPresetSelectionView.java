package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import u7.h;
import u7.p;
import x7.i;
import yn.c;

/* JADX INFO: compiled from: CameraPresetSelectionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 A2 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012\u00020\u0004:\u0001BB\u0011\b\u0016\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;B\u001b\b\u0016\u0012\u0006\u00109\u001a\u000208\u0012\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b:\u0010>B#\b\u0016\u0012\u0006\u00109\u001a\u000208\u0012\b\u0010=\u001a\u0004\u0018\u00010<\u0012\u0006\u0010?\u001a\u00020\b¢\u0006\u0004\b:\u0010@J\u001a\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\nH\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005H\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0014J\u0018\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017J$\u0010\u001e\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010 \u001a\u00020\nH\u0016J\u000e\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010$\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\"H\u0016J\u0010\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016J\"\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010,\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010-\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0006J\u000e\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\bR\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u0006C"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionView;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionView;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionViewHolder;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/b;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/a;", "", "show", "", "position", "Lpf0/j;", "g1", "vm", "e1", "F0", "J0", "onFinishInflate", "I0", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "K", "n0", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/a;", "cameraPresetItemClickListener", "L0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", "Y", "M", "G0", "", "viewModels", "Qg", "", "errorMessage", "C", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "presetAttribute", "refreshSignature", "J3", "i6", "o0", "isEnabled", "Y0", "presetIndex", "U0", "Lyn/c;", "p", "Lyn/c;", "snackbarPrompt", "q", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPresetSelectionView extends AbstractPresetSelectionView<CameraPresetSelectionViewHolder, CameraPresetSelectionItemViewModel, com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b, a<com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b>> implements com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f13271v = CameraPresetSelectionView.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private yn.c snackbarPrompt;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.device.detail.camera.pantilt.a cameraPresetItemClickListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f13274r;

    /* JADX INFO: compiled from: CameraPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionView$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13276b;

        b(int i11) {
            this.f13276b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            CameraPresetSelectionView.this.r0(this.f13276b);
            CameraPresetSelectionView.this.i0(this.f13276b);
            CameraPresetSelectionView.this.g1(true, this.f13276b);
        }
    }

    /* JADX INFO: compiled from: CameraPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionView$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13278b;

        c(int i11) {
            this.f13278b = i11;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            CameraPresetSelectionView.this.J0(this.f13278b);
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: CameraPresetSelectionView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionView$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {
        d() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            CameraPresetSelectionView.this.M();
            snackbarDialogStyle.f();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPresetSelectionView(Context context) {
        super(context);
        j.h(context, "context");
        this.f13274r = new LinkedHashMap();
    }

    private final void F0(int i11) {
        o0(true, i11);
        String string = getResources().getString(p.patrol_viewpoint_default_name, Integer.valueOf(i11 + 1));
        j.g(string, "resources.getString(R.st…default_name, position+1)");
        ((a) this.f22605a).j0(getDeviceContext(), i11, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(int i11) {
        o0(true, i11);
        ((a) this.f22605a).y(getDeviceContext(), i11);
    }

    private final boolean e1(CameraPresetSelectionItemViewModel vm2) {
        return vm2.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g1(boolean z11, int i11) {
        if (!z11) {
            yn.c cVar = this.snackbarPrompt;
            if (cVar != null) {
                cVar.f();
                return;
            }
            return;
        }
        String string = getResources().getString(p.presets_viewpoint_delete_text);
        j.g(string, "resources.getString(R.st…ts_viewpoint_delete_text)");
        String string2 = getResources().getString(p.button_delete);
        j.g(string2, "resources.getString(R.string.button_delete)");
        yn.c cVarC = new yn.c(string, string2, getResources().getString(p.button_cancel), u7.j.layout_snackbar_dialog_negative_style).i(new c(i11)).j(new d()).c(this);
        this.snackbarPrompt = cVarC;
        if (cVarC != null) {
            cVarC.g();
        }
    }

    static /* synthetic */ void h1(CameraPresetSelectionView cameraPresetSelectionView, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        cameraPresetSelectionView.g1(z11, i11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b
    public void C(String errorMessage) {
        j.h(errorMessage, "errorMessage");
        Snackbar.make(this, errorMessage, -1).show();
    }

    public final void G0(int i11) {
        ((a) this.f22605a).h(getDeviceContext(), i11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public a<com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b> i1() {
        i iVarU = i.u();
        com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor = (com.tplink.hellotp.domain.device.camera.preset.a) iVarU.h().get(com.tplink.hellotp.domain.device.camera.preset.a.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        AppManager appManagerC = iVarU.c();
        j.g(appManagerC, "tpApplication.appManager");
        j.g(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        return new CameraPresetSelectionPresenter(aVarS, appManagerC, getCameraPresetsInteractor);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b
    public void J3(int i11, PresetAttribute presetAttribute, String str) {
        j.h(presetAttribute, "presetAttribute");
        AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> adapter = getAdapter();
        CameraPresetSelectionItemViewModel item = adapter != null ? adapter.getItem(i11) : null;
        if (item != null) {
            item.r(presetAttribute);
        }
        if (item != null) {
            item.n(true);
        }
        if (item != null) {
            item.p(h.shape_preset_delete);
        }
        if (item != null) {
            item.s(str);
        }
        i0(i11);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> K() {
        return new CameraPresetSelectionAdapter(getContext());
    }

    public final void L0(DeviceContext deviceContext, com.tplink.hellotp.features.device.detail.camera.pantilt.a cameraPresetItemClickListener) {
        j.h(cameraPresetItemClickListener, "cameraPresetItemClickListener");
        if (deviceContext == null) {
            return;
        }
        setDeviceContext(deviceContext);
        a0(CameraPresetSelectionItemViewModel.Companion.e(CameraPresetSelectionItemViewModel.INSTANCE, 0, 1, null));
        a aVar = (a) this.f22605a;
        if (aVar != null) {
            aVar.v4(deviceContext);
        }
        this.cameraPresetItemClickListener = cameraPresetItemClickListener;
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public void M() {
        super.M();
        h1(this, false, 0, 2, null);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b
    public void Qg(List<CameraPresetSelectionItemViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        a0(viewModels);
    }

    public final boolean U0(int presetIndex) {
        CameraPresetSelectionItemViewModel item;
        AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> adapter = getAdapter();
        if (adapter == null || (item = adapter.getItem(presetIndex - 1)) == null) {
            return false;
        }
        return !item.getIsLoading();
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView, en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        if (view != null) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.a aVar = this.cameraPresetItemClickListener;
            if (aVar == null) {
                j.y("cameraPresetItemClickListener");
                aVar = null;
            }
            if (aVar.a(i11)) {
                return;
            }
        }
        super.W9(recyclerView, i11, view);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public void Y(int i11, View view) {
        CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModelO = O(i11);
        if (cameraPresetSelectionItemViewModelO != null) {
            if (cameraPresetSelectionItemViewModelO.getIsLoading()) {
                return;
            }
            if (e1(cameraPresetSelectionItemViewModelO)) {
                F0(i11);
                M();
                return;
            } else if (cameraPresetSelectionItemViewModelO.getIsEditMode()) {
                return;
            } else {
                h1(this, false, 0, 2, null);
            }
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i12 = u7.i.image_preset_state_indicator;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            AbstractPresetSelectionView.B(this, i11, false, 0L, new b(i11), 4, null);
        } else {
            super.Y(i11, view);
        }
    }

    public final void Y0(boolean z11) {
        List<CameraPresetSelectionItemViewModel> listO;
        AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> adapter = getAdapter();
        if (adapter == null || (listO = adapter.o()) == null) {
            return;
        }
        int i11 = 0;
        for (Object obj : listO) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            ((CameraPresetSelectionItemViewModel) obj).o(z11);
            i0(i11);
            i11 = i12;
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b
    public void i6(int i11) {
        AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> adapter = getAdapter();
        CameraPresetSelectionItemViewModel item = adapter != null ? adapter.getItem(i11) : null;
        if (item != null) {
            item.r(null);
        }
        if (item != null) {
            item.f(false);
        }
        if (item != null) {
            item.n(false);
        }
        if (item != null) {
            item.p(0);
        }
        if (item != null) {
            item.m(h.ic_preset_add);
        }
        setItemSelected(i11, false);
        M();
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    protected void n0() {
        super.n0();
        CameraPresetSelectionAdapter cameraPresetSelectionAdapter = (CameraPresetSelectionAdapter) getAdapter();
        if (cameraPresetSelectionAdapter == null) {
            return;
        }
        cameraPresetSelectionAdapter.y(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.preset.b
    public void o0(boolean z11, int i11) {
        AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> adapter = getAdapter();
        CameraPresetSelectionItemViewModel item = adapter != null ? adapter.getItem(i11) : null;
        if (item != null) {
            item.q(z11);
        }
        i0(i11);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getPresenter() == 0) {
            setPresenter(i1());
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public View y(int i11) {
        Map<Integer, View> map = this.f13274r;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPresetSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f13274r = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPresetSelectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f13274r = new LinkedHashMap();
    }
}
