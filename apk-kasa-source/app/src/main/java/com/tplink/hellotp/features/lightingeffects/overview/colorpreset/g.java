package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.c;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.d;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.hellotp.ui.expandablelayout.AppExpandableLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: ColorPresetSectionMvpView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001NB\u0019\u0012\u0006\u0010J\u001a\u00020I\u0012\b\u00103\u001a\u0004\u0018\u00010.¢\u0006\u0004\bK\u0010LJ\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0017\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000bH\u0016J\u0012\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020(H\u0016J$\u0010-\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010%H\u0016R\u0019\u00103\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u0010:\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010<\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010@\u001a\u0004\u0018\u00010=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u0004\u0018\u00010*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00105R\u0016\u0010H\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006O"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/g;", "Lrn/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "Len/a$d;", "Lpf0/j;", "D0", "r0", "s0", "", "expandableState", "n0", "(Ljava/lang/Integer;)V", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionAdapter;", ExifInterface.LONGITUDE_WEST, "", "editMode", "i0", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "viewModels", "a0", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$a;", "viewState", "Z", "position", ExifInterface.LATITUDE_SOUTH, "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/d;", NotificationCompat.CATEGORY_EVENT, "Y", "e0", "", "expansionFraction", DefaultStatesBean.KEY_STATE, "c", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "I6", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "v", "W9", "Lcom/tplinkra/iot/devices/DeviceContext;", "e", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "f", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "g", "headerView", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "i", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "expandLayoutView", "k", "Landroidx/recyclerview/widget/RecyclerView;", "colorListView", "o", "disableOverlay", "p", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionAdapter;", "adapter", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;Lcom/tplinkra/iot/devices/DeviceContext;)V", "q", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g extends rn.a<c.a> implements c, View.OnClickListener, AppExpandableLayout.a, a.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f18214r;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View headerView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final AppExpandableLayout expandLayoutView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView colorListView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final View disableOverlay;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ColorPresetSectionAdapter adapter;

    /* JADX INFO: compiled from: ColorPresetSectionMvpView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/lightingeffects/overview/colorpreset/g$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18223b;

        b(int i11) {
            this.f18223b = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            ColorPresetSectionAdapter colorPresetSectionAdapter = g.this.adapter;
            if (colorPresetSectionAdapter == null) {
                j.y("adapter");
                colorPresetSectionAdapter = null;
            }
            colorPresetSectionAdapter.s(this.f18223b, false);
        }
    }

    static {
        String simpleName = g.class.getSimpleName();
        j.g(simpleName, "ColorPresetSectionMvpView::class.java.simpleName");
        f18214r = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ViewGroup container, DeviceContext deviceContext) {
        super(null, 1, null);
        j.h(container, "container");
        this.deviceContext = deviceContext;
        View viewInflate = LayoutInflater.from(container.getContext()).inflate(u7.j.view_color_preset_section, container, false);
        j.g(viewInflate, "from(container.context)\n…ection, container, false)");
        this.rootView = viewInflate;
        this.headerView = G(i.view_header);
        this.expandLayoutView = (AppExpandableLayout) G(i.layout_expandable);
        this.colorListView = (RecyclerView) G(i.list_view_colors);
        this.disableOverlay = G(i.disable_overlay);
        container.addView(getRootView());
        r0();
        D0();
        s0();
    }

    private final void D0() {
        RecyclerView recyclerView = this.colorListView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new PaddingItemDecoration(m1.a.a(7.0f, K().getResources()), m1.a.a(12.0f, K().getResources())));
            recyclerView.setLayoutManager(new GridLayoutManager(K(), 5));
            en.a.f(recyclerView).g(this);
            ColorPresetSectionAdapter colorPresetSectionAdapterW = W();
            this.adapter = colorPresetSectionAdapterW;
            if (colorPresetSectionAdapterW == null) {
                j.y("adapter");
                colorPresetSectionAdapterW = null;
            }
            recyclerView.setAdapter(colorPresetSectionAdapterW);
        }
    }

    private final void S(final int i11) {
        getRootView().postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.f
            @Override // java.lang.Runnable
            public final void run() {
                g.V(this.f18211a, i11);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void V(com.tplink.hellotp.features.lightingeffects.overview.colorpreset.g r3, int r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.j.h(r3, r0)
            androidx.recyclerview.widget.RecyclerView r0 = r3.colorListView
            r1 = 0
            if (r0 == 0) goto L10
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r0.findViewHolderForAdapterPosition(r4)
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r2 = r0 instanceof com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionViewHolder
            if (r2 == 0) goto L18
            com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionViewHolder r0 = (com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionViewHolder) r0
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 == 0) goto L31
            android.animation.Animator r0 = r0.o()
            if (r0 == 0) goto L29
            com.tplink.hellotp.features.lightingeffects.overview.colorpreset.g$b r2 = new com.tplink.hellotp.features.lightingeffects.overview.colorpreset.g$b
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
            com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionAdapter r3 = r3.adapter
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.g.V(com.tplink.hellotp.features.lightingeffects.overview.colorpreset.g, int):void");
    }

    private final ColorPresetSectionAdapter W() {
        return new ColorPresetSectionAdapter(K(), false, 2, null);
    }

    private final void Y(d dVar) {
        Iterator<c.a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(dVar);
        }
    }

    private final void Z(e.ColorPresetAppliedState colorPresetAppliedState) {
        int position = colorPresetAppliedState.getPosition();
        ColorPresetSectionAdapter colorPresetSectionAdapter = this.adapter;
        if (colorPresetSectionAdapter == null) {
            j.y("adapter");
            colorPresetSectionAdapter = null;
        }
        colorPresetSectionAdapter.s(colorPresetAppliedState.getPosition(), true);
        S(position);
    }

    private final void a0(List<ColorPresetItemViewModel> list) {
        ColorPresetSectionAdapter colorPresetSectionAdapter = this.adapter;
        ColorPresetSectionAdapter colorPresetSectionAdapter2 = null;
        if (colorPresetSectionAdapter == null) {
            j.y("adapter");
            colorPresetSectionAdapter = null;
        }
        colorPresetSectionAdapter.t(list);
        ColorPresetSectionAdapter colorPresetSectionAdapter3 = this.adapter;
        if (colorPresetSectionAdapter3 == null) {
            j.y("adapter");
        } else {
            colorPresetSectionAdapter2 = colorPresetSectionAdapter3;
        }
        colorPresetSectionAdapter2.notifyDataSetChanged();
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

    private final void n0(Integer expandableState) {
        View view = this.headerView;
        if (view == null) {
            return;
        }
        view.setActivated((expandableState != null && expandableState.intValue() == 3) || (expandableState != null && expandableState.intValue() == 2));
    }

    private final void r0() {
        AppExpandableLayout appExpandableLayout = this.expandLayoutView;
        if (appExpandableLayout == null) {
            return;
        }
        appExpandableLayout.setListener(this);
    }

    private final void s0() {
        View view = this.headerView;
        if (view != null) {
            view.setOnClickListener(this);
        }
        AppExpandableLayout appExpandableLayout = this.expandLayoutView;
        n0(appExpandableLayout != null ? Integer.valueOf(appExpandableLayout.getState()) : null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.colorpreset.c
    public void I6(e viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof e.DataState) {
            a0(((e.DataState) viewState).a());
            return;
        }
        if (viewState instanceof e.ColorPresetAppliedState) {
            Z((e.ColorPresetAppliedState) viewState);
            L6(true);
            return;
        }
        if (viewState instanceof e.EditModeState) {
            i0(((e.EditModeState) viewState).getEditMode());
            return;
        }
        if (viewState instanceof e.C0308e) {
            L6(false);
            N(true);
        } else if (viewState instanceof e.ErrorState) {
            L6(false);
            N(false);
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        ColorPresetSectionAdapter colorPresetSectionAdapter = this.adapter;
        if (colorPresetSectionAdapter == null) {
            j.y("adapter");
            colorPresetSectionAdapter = null;
        }
        ColorPresetItemViewModel item = colorPresetSectionAdapter.getItem(i11);
        if (item != null) {
            Y(new d.ColorPresetApplied(item, i11));
        }
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout.c
    public void c(float f11, int i11) {
        n0(Integer.valueOf(i11));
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
}
