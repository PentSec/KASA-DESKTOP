package com.tplink.hellotp.features.lightingeffects.overview.predefined;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.data.lightingeffects.versionconfig.LightingEffectsVersionUpdateEnum;
import com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectsSectionAdapter;
import com.tplink.hellotp.features.lightingeffects.overview.common.MyGridLayoutManager;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.b;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.c;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.d;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.hellotp.ui.expandablelayout.AppExpandableLayout;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import en.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: PredefinedEffectsSectionMvpView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001SB\u000f\u0012\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0016\u0010(\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J\u0018\u0010,\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001eH\u0016J\u0012\u0010/\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001eH\u0016J$\u00105\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010\u001f\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u00010-H\u0016J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\u0012\u001a\u000207H\u0016R\"\u0010?\u001a\u00020-8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010A\u001a\u0004\u0018\u00010-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010:R\u0016\u0010E\u001a\u0004\u0018\u00010B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u0004\u0018\u00010-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010:R\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006T"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/f;", "Lrn/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;", "Len/a$d;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "Lun/c;", "Lpf0/j;", "G0", "I0", "J0", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectsSectionAdapter;", "Y", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/c;", NotificationCompat.CATEGORY_EVENT, "Z", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/d$g;", "viewState", "D0", "", "editMode", "i0", "e0", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/d$e;", "r0", "E0", "a0", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/d$d;", "n0", "", "position", ExifInterface.LATITUDE_SOUTH, ExifInterface.LONGITUDE_WEST, "expandableState", "s0", "(Ljava/lang/Integer;)V", "", "Lyh/a;", "viewModels", "F0", "", "expansionFraction", DefaultStatesBean.KEY_STATE, "c", "Landroid/view/View;", "view", "onClick", "itemsSelected", "y", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "v", "W9", "w0", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/d;", "eb", "e", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "f", "headerView", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "g", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "expandLayoutView", "i", "Landroidx/recyclerview/widget/RecyclerView;", "effectsListView", "k", "disableOverlay", "o", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectsSectionAdapter;", "adapter", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f extends rn.a<b.a> implements com.tplink.hellotp.features.lightingeffects.overview.predefined.b, a.d, View.OnClickListener, AppExpandableLayout.a, un.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18310q;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final View headerView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AppExpandableLayout expandLayoutView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView effectsListView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final View disableOverlay;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LightingEffectsSectionAdapter adapter;

    /* JADX INFO: compiled from: PredefinedEffectsSectionMvpView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18317a;

        static {
            int[] iArr = new int[LightingEffectsVersionUpdateEnum.values().length];
            try {
                iArr[LightingEffectsVersionUpdateEnum.UPDATE_APP_AND_FIRMWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightingEffectsVersionUpdateEnum.UPDATE_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightingEffectsVersionUpdateEnum.UPDATE_FIRMWARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LightingEffectsVersionUpdateEnum.UP_TO_DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f18317a = iArr;
        }
    }

    /* JADX INFO: compiled from: PredefinedEffectsSectionMvpView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/lightingeffects/overview/predefined/f$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18319b;

        c(int i11) {
            this.f18319b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter = f.this.adapter;
            if (lightingEffectsSectionAdapter == null) {
                j.y("adapter");
                lightingEffectsSectionAdapter = null;
            }
            lightingEffectsSectionAdapter.s(this.f18319b, false);
        }
    }

    static {
        String simpleName = f.class.getSimpleName();
        j.g(simpleName, "PredefinedEffectsSection…ew::class.java.simpleName");
        f18310q = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup container) {
        super(null, 1, null);
        j.h(container, "container");
        View viewInflate = LayoutInflater.from(container.getContext()).inflate(u7.j.view_common_lighting_effects_section, container, false);
        j.g(viewInflate, "from(container.context).…ection, container, false)");
        this.rootView = viewInflate;
        this.headerView = G(i.view_header);
        this.expandLayoutView = (AppExpandableLayout) G(i.layout_expandable);
        this.effectsListView = (RecyclerView) G(i.list_view_effects);
        this.disableOverlay = G(i.disable_overlay);
        container.addView(getRootView());
        J0();
        G0();
        I0();
    }

    private final void D0(d.LightingEffectsVersioningErrorState lightingEffectsVersioningErrorState) {
        String strM;
        int i11 = b.f18317a[lightingEffectsVersioningErrorState.getUpdateType().ordinal()];
        if (i11 == 1) {
            strM = M(p.lighting_effects_error_app_and_firmware_update_needed);
        } else if (i11 == 2) {
            strM = M(p.lighting_effects_error_app_update_needed);
        } else if (i11 == 3) {
            strM = M(p.lighting_effects_error_firmware_update_needed);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            strM = null;
        }
        if (strM != null) {
            Snackbar.make(getRootView(), strM, 0).show();
        }
    }

    private final void E0() {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter2 = null;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.z(true);
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter3 = this.adapter;
        if (lightingEffectsSectionAdapter3 == null) {
            j.y("adapter");
        } else {
            lightingEffectsSectionAdapter2 = lightingEffectsSectionAdapter3;
        }
        lightingEffectsSectionAdapter2.notifyDataSetChanged();
    }

    private final void F0(List<LightingEffectItemViewModel> list) {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter2 = null;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.submitList(list);
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter3 = this.adapter;
        if (lightingEffectsSectionAdapter3 == null) {
            j.y("adapter");
        } else {
            lightingEffectsSectionAdapter2 = lightingEffectsSectionAdapter3;
        }
        lightingEffectsSectionAdapter2.t(list);
    }

    private final void G0() {
        AppExpandableLayout appExpandableLayout = this.expandLayoutView;
        if (appExpandableLayout == null) {
            return;
        }
        appExpandableLayout.setListener(this);
    }

    private final void I0() {
        View view = this.headerView;
        if (view != null) {
            view.setOnClickListener(this);
        }
        AppExpandableLayout appExpandableLayout = this.expandLayoutView;
        s0(appExpandableLayout != null ? Integer.valueOf(appExpandableLayout.getState()) : null);
    }

    private final void J0() {
        RecyclerView recyclerView = this.effectsListView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new PaddingItemDecoration((int) a0.a(22.0f, K()), (int) a0.a(10.0f, K())));
            recyclerView.setLayoutManager(new MyGridLayoutManager(K(), 3));
            en.a.f(recyclerView).g(this);
            LightingEffectsSectionAdapter lightingEffectsSectionAdapterY = Y();
            this.adapter = lightingEffectsSectionAdapterY;
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter = null;
            if (lightingEffectsSectionAdapterY == null) {
                j.y("adapter");
                lightingEffectsSectionAdapterY = null;
            }
            lightingEffectsSectionAdapterY.u(this);
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter2 = this.adapter;
            if (lightingEffectsSectionAdapter2 == null) {
                j.y("adapter");
            } else {
                lightingEffectsSectionAdapter = lightingEffectsSectionAdapter2;
            }
            recyclerView.setAdapter(lightingEffectsSectionAdapter);
        }
    }

    private final void S(final int i11) {
        getRootView().postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.lightingeffects.overview.predefined.e
            @Override // java.lang.Runnable
            public final void run() {
                f.V(this.f18307a, i11);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void V(com.tplink.hellotp.features.lightingeffects.overview.predefined.f r3, int r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.j.h(r3, r0)
            androidx.recyclerview.widget.RecyclerView r0 = r3.effectsListView
            r1 = 0
            if (r0 == 0) goto L10
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r0.findViewHolderForAdapterPosition(r4)
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r2 = r0 instanceof com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectSectionViewHolder
            if (r2 == 0) goto L18
            com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectSectionViewHolder r0 = (com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectSectionViewHolder) r0
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 == 0) goto L31
            android.animation.Animator r0 = r0.p()
            if (r0 == 0) goto L29
            com.tplink.hellotp.features.lightingeffects.overview.predefined.f$c r2 = new com.tplink.hellotp.features.lightingeffects.overview.predefined.f$c
            r2.<init>(r4)
            r0.addListener(r2)
        L29:
            if (r0 == 0) goto L31
            r0.start()
            pf0.j r0 = pf0.j.f86523a
            goto L32
        L31:
            r0 = r1
        L32:
            if (r0 != 0) goto L43
            com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectsSectionAdapter r3 = r3.adapter
            if (r3 != 0) goto L3e
            java.lang.String r3 = "adapter"
            kotlin.jvm.internal.j.y(r3)
            goto L3f
        L3e:
            r1 = r3
        L3f:
            r3 = 0
            r1.s(r4, r3)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.overview.predefined.f.V(com.tplink.hellotp.features.lightingeffects.overview.predefined.f, int):void");
    }

    private final boolean W(int position) {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        LightingEffectItemViewModel lightingEffectItemViewModel = lightingEffectsSectionAdapter.o().get(position);
        if (lightingEffectItemViewModel != null) {
            return true ^ lightingEffectItemViewModel.getIsSelected();
        }
        return true;
    }

    private final LightingEffectsSectionAdapter Y() {
        return new LightingEffectsSectionAdapter(K(), false, null, 6, null);
    }

    private final void Z(com.tplink.hellotp.features.lightingeffects.overview.predefined.c cVar) {
        Iterator<b.a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(cVar);
        }
    }

    private final void a0() {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.m();
    }

    private final void e0(boolean z11) {
        View view = this.disableOverlay;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    private final void i0(boolean z11) {
        e0(z11);
    }

    private final void n0(d.EffectAppliedState effectAppliedState) {
        effectAppliedState.getPosition();
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.s(effectAppliedState.getPosition(), true);
        S(effectAppliedState.getPosition());
    }

    private final void r0(d.EffectSelectedState effectSelectedState) {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.s(effectSelectedState.getPosition(), effectSelectedState.getSelected());
    }

    private final void s0(Integer expandableState) {
        View view = this.headerView;
        if (view == null) {
            return;
        }
        view.setActivated((expandableState != null && expandableState.intValue() == 3) || (expandableState != null && expandableState.intValue() == 2));
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter2 = null;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        LightingEffectItemViewModel item = lightingEffectsSectionAdapter.getItem(i11);
        if (item != null) {
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter3 = this.adapter;
            if (lightingEffectsSectionAdapter3 == null) {
                j.y("adapter");
            } else {
                lightingEffectsSectionAdapter2 = lightingEffectsSectionAdapter3;
            }
            if (lightingEffectsSectionAdapter2.x()) {
                Z(new c.EffectSelected(item, i11, W(i11)));
            } else {
                Z(new c.EffectApplied(item, i11));
            }
        }
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout.c
    public void c(float f11, int i11) {
        r.f(f18310q, "onExpansionUpdate(): state = " + i11);
        s0(Integer.valueOf(i11));
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.b
    public void eb(d viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof d.DataState) {
            F0(((d.DataState) viewState).a());
            return;
        }
        if (viewState instanceof d.EditModeState) {
            i0(((d.EditModeState) viewState).getEditMode());
            return;
        }
        if (viewState instanceof d.EffectSelectedState) {
            r0((d.EffectSelectedState) viewState);
            return;
        }
        if (viewState instanceof d.h) {
            E0();
            return;
        }
        if (viewState instanceof d.a) {
            a0();
            return;
        }
        if (viewState instanceof d.EffectAppliedState) {
            n0((d.EffectAppliedState) viewState);
            L6(true);
            return;
        }
        if (viewState instanceof d.ErrorState) {
            L6(false);
            N(false);
        } else if (viewState instanceof d.i) {
            L6(false);
            N(true);
        } else if (viewState instanceof d.LightingEffectsVersioningErrorState) {
            D0((d.LightingEffectsVersioningErrorState) viewState);
        }
    }

    @Override // rn.c
    public View getRootView() {
        return this.rootView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AppExpandableLayout appExpandableLayout;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.view_header;
        if (numValueOf == null || numValueOf.intValue() != i11 || (appExpandableLayout = this.expandLayoutView) == null) {
            return;
        }
        appExpandableLayout.i();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.b
    public List<LightingEffectItemViewModel> w0() {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        List<LightingEffectItemViewModel> listO = lightingEffectsSectionAdapter.o();
        j.g(listO, "adapter.items");
        return listO;
    }

    @Override // un.c
    public void y(int i11) {
        if (i11 <= 0) {
            Z(c.C0313c.f18294a);
        }
    }
}
