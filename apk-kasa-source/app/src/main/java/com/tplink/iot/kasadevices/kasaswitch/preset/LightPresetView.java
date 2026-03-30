package com.tplink.iot.kasadevices.kasaswitch.preset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import yn.c;

/* JADX INFO: compiled from: LightPresetView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00017B\u0011\b\u0016\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101B\u001b\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b0\u00104B#\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\u0006\u00105\u001a\u00020\t¢\u0006\u0004\b0\u00106J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\u001a\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u0012H\u0016J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0017\u001a\u00020\u0006H\u0014J$\u0010\u001c\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u001e\u0010\u001e\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u001d\u001a\u00020\u0004J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\u0006\u0010 \u001a\u00020\u0006J\u0012\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u000e\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010&\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fR\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00068"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView;", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/AbstractLightPresetView;", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetViewHolder;", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "", "show", "Lpf0/j;", "G0", "", "", "brightnessList", "u6", "position", "o0", "F0", "Lcom/tplinkra/iot/devices/common/LightState;", "newLightState", "ha", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$a;", "l", "setListener", "Z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", "fromOut", "D0", "G", "s0", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "lightState", "r0", "wb", "Lyn/c;", "g", "Lyn/c;", "snackbarPrompt", "i", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetView extends AbstractLightPresetView<LightPresetViewHolder, LightPresetSelectionItemViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private yn.c snackbarPrompt;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f42871k;

    /* JADX INFO: compiled from: LightPresetView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$a;", "", "Lcom/tplinkra/iot/devices/common/LightState;", "newLightState", "Lpf0/j;", "P3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void P3(LightState lightState);
    }

    /* JADX INFO: compiled from: LightPresetView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42873b;

        b(int i11) {
            this.f42873b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            LightPresetView.this.a0(this.f42873b);
            LightPresetView.this.Y(this.f42873b);
            LightPresetView.this.G0(true);
        }
    }

    /* JADX INFO: compiled from: LightPresetView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {
        c() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            LightPresetView.this.F0();
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: LightPresetView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {
        d() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            LightPresetView.this.G();
            snackbarDialogStyle.f();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetView(Context context) {
        super(context);
        j.h(context, "context");
        this.f42871k = new LinkedHashMap();
    }

    public static /* synthetic */ void E0(LightPresetView lightPresetView, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        lightPresetView.D0(list, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0() {
        List<LightPresetSelectionItemViewModel> listP;
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel;
        String id2;
        List<LightPresetSelectionItemViewModel> listP2;
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> adapter = getAdapter();
        boolean z11 = false;
        if (adapter != null && (listP2 = adapter.p()) != null && listP2.isEmpty()) {
            z11 = true;
        }
        if (z11) {
            s0();
            return;
        }
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> adapter2 = getAdapter();
        Integer numValueOf = (adapter2 == null || (listP = adapter2.p()) == null || (lightPresetSelectionItemViewModel = (LightPresetSelectionItemViewModel) CollectionsKt___CollectionsKt.L(listP)) == null || (id2 = lightPresetSelectionItemViewModel.getId()) == null) ? null : Integer.valueOf(Integer.parseInt(id2));
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> adapter3 = getAdapter();
            LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelN = adapter3 != null ? adapter3.getItem(iIntValue) : null;
            if (lightPresetSelectionItemViewModelN != null) {
                LightState lightState = lightPresetSelectionItemViewModelN.getEditLightState() == null ? lightPresetSelectionItemViewModelN.getLightState() : lightPresetSelectionItemViewModelN.getEditLightState();
                o0(true, iIntValue);
                a aVar = this.listener;
                if (aVar != null) {
                    aVar.P3(lightState);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G0(boolean z11) {
        if (!z11) {
            yn.c cVar = this.snackbarPrompt;
            if (cVar != null) {
                cVar.f();
                return;
            }
            return;
        }
        String string = getResources().getString(R.string.presets_edit_text);
        j.g(string, "resources.getString(com.…string.presets_edit_text)");
        String string2 = getResources().getString(R.string.button_save_uppercase);
        j.g(string2, "resources.getString(com.…ng.button_save_uppercase)");
        yn.c cVarC = new yn.c(string, string2, getResources().getString(R.string.button_exit_uppercase), 0, 8, null).i(new c()).j(new d()).c(this);
        this.snackbarPrompt = cVarC;
        if (cVarC != null) {
            cVarC.g();
        }
    }

    private final void ha(int i11, LightState lightState) {
        pf0.j jVar;
        if (lightState != null) {
            setItem(i11, ds.a.e(i11, lightState));
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            setItem(i11, ds.a.e(i11, ds.a.c(50, i11)));
        }
        setItemSelected(i11, false);
        G();
    }

    private final void o0(boolean z11, int i11) {
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> adapter = getAdapter();
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelN = adapter != null ? adapter.getItem(i11) : null;
        if (lightPresetSelectionItemViewModelN != null) {
            lightPresetSelectionItemViewModelN.s(z11);
        }
        Y(i11);
    }

    private final void u6(List<Integer> list) {
        W(ds.a.g(ds.a.d(list), false, 2, null));
    }

    public final void D0(List<Integer> brightnessList, boolean z11) {
        j.h(brightnessList, "brightnessList");
        u6(brightnessList);
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.preset.AbstractLightPresetView
    public AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> E() {
        Context context = getContext();
        j.g(context, "context");
        LightPresetAdapter lightPresetAdapter = new LightPresetAdapter(context);
        lightPresetAdapter.setHasStableIds(true);
        return lightPresetAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // com.tplink.iot.kasadevices.kasaswitch.preset.AbstractLightPresetView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G() {
        /*
            r3 = this;
            com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter r0 = r3.getAdapter()
            r1 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.q()
            r2 = 1
            if (r0 != r2) goto Lf
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 == 0) goto L18
            super.G()
            r3.G0(r1)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView.G():void");
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.preset.AbstractLightPresetView, en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        if (M(i11) != null) {
            if (P() || O()) {
                return;
            } else {
                G0(false);
            }
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_preset_state_indicator) {
            AbstractLightPresetView.y(this, i11, false, 0L, new b(i11), 4, null);
        } else {
            super.W9(recyclerView, i11, view);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.preset.AbstractLightPresetView
    protected void Z() {
        super.Z();
        AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> adapter = getAdapter();
        LightPresetAdapter lightPresetAdapter = adapter instanceof LightPresetAdapter ? (LightPresetAdapter) adapter : null;
        if (lightPresetAdapter == null) {
            return;
        }
        lightPresetAdapter.z(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        boolean z11 = false;
        if (ev2 != null && ev2.getAction() == 4) {
            z11 = true;
        }
        if (z11) {
            G();
        }
        return super.dispatchTouchEvent(ev2);
    }

    public final void r0(LightState lightState) {
        LightState lightState2;
        String id2;
        j.h(lightState, "lightState");
        if (O()) {
            AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> adapter = getAdapter();
            List<LightPresetSelectionItemViewModel> listP = adapter != null ? adapter.p() : null;
            LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = listP != null ? (LightPresetSelectionItemViewModel) CollectionsKt___CollectionsKt.N(listP) : null;
            int i11 = (lightPresetSelectionItemViewModel == null || (id2 = lightPresetSelectionItemViewModel.getId()) == null) ? 0 : Integer.parseInt(id2);
            if (lightPresetSelectionItemViewModel != null ? lightPresetSelectionItemViewModel.getIsLoading() : false) {
                return;
            }
            LightState editLightState = lightPresetSelectionItemViewModel != null ? lightPresetSelectionItemViewModel.getEditLightState() : null;
            if (editLightState == null) {
                editLightState = new LightState();
                editLightState.setMode(LightMode.NORMAL);
                if (lightPresetSelectionItemViewModel != null && (lightState2 = lightPresetSelectionItemViewModel.getLightState()) != null) {
                    editLightState.merge(lightState2);
                }
            }
            editLightState.merge(lightState);
            editLightState.setIndex(Integer.valueOf(i11));
            if (lightPresetSelectionItemViewModel != null) {
                lightPresetSelectionItemViewModel.p(editLightState);
            }
            int iP = ds.a.p(editLightState);
            if (lightPresetSelectionItemViewModel != null) {
                lightPresetSelectionItemViewModel.o(Integer.valueOf(iP));
            }
            Y(i11);
        }
    }

    public final void s0() {
        Snackbar.make(this, getResources().getString(R.string.text_something_went_wrong), 0).show();
        G();
    }

    public final void setListener(a l11) {
        j.h(l11, "l");
        this.listener = l11;
    }

    public final void wb(LightState newLightState) {
        j.h(newLightState, "newLightState");
        Integer index = newLightState.getIndex();
        j.g(index, "newLightState.index");
        o0(false, index.intValue());
        Integer index2 = newLightState.getIndex();
        j.g(index2, "newLightState.index");
        ha(index2.intValue(), newLightState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f42871k = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f42871k = new LinkedHashMap();
    }
}
