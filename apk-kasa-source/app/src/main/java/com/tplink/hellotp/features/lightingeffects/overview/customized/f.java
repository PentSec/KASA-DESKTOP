package com.tplink.hellotp.features.lightingeffects.overview.customized;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectsSectionAdapter;
import com.tplink.hellotp.features.lightingeffects.overview.common.MyGridLayoutManager;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.features.lightingeffects.overview.customized.d;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.hellotp.ui.expandablelayout.AppExpandableLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import en.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: CustomizedEffectsSectionMvpView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001UB\u000f\u0012\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J\u0016\u0010\u001e\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001f\u001a\u00020\bH\u0002J\b\u0010 \u001a\u00020\bH\u0002J\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020\u0016H\u0002J\u0010\u0010)\u001a\u00020\b2\u0006\u0010\r\u001a\u00020(H\u0016J\u0018\u0010-\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0012H\u0016J\b\u0010/\u001a\u00020.H\u0014J\u0012\u00102\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000100H\u0016J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J$\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0013\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u000100H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0012H\u0016R\"\u0010?\u001a\u0002008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u0004\u0018\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010:R\u0016\u0010H\u001a\u0004\u0018\u0001048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u0004\u0018\u00010I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006V"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/customized/f;", "Lrn/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "Len/a$d;", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout$a;", "Lun/c;", "Lpf0/j;", "J0", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectsSectionAdapter;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/d$e;", "viewState", "s0", "e0", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/d$d;", "r0", "", "position", ExifInterface.LATITUDE_SOUTH, "F0", "", "editMode", "n0", "expand", "D0", "", "Lyh/a;", "viewModels", "i0", "G0", "I0", "expandableState", "E0", "(Ljava/lang/Integer;)V", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", NotificationCompat.CATEGORY_EVENT, "a0", "Z", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/d;", "rf", "", "expansionFraction", DefaultStatesBean.KEY_STATE, "c", "", "Y", "Landroid/view/View;", "v", "onClick", "w0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "W9", "itemsSelected", "y", "e", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "f", "Lcom/tplink/hellotp/ui/expandablelayout/AppExpandableLayout;", "expandLayoutView", "g", "headerView", "i", "Landroidx/recyclerview/widget/RecyclerView;", "effectsListView", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "headerTextView", "o", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectsSectionAdapter;", "adapter", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class f extends rn.a<b.a> implements View.OnClickListener, com.tplink.hellotp.features.lightingeffects.overview.customized.b, a.d, AppExpandableLayout.a, un.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18267q;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final AppExpandableLayout expandLayoutView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View headerView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView effectsListView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final TextView headerTextView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private LightingEffectsSectionAdapter adapter;

    /* JADX INFO: compiled from: CustomizedEffectsSectionMvpView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/lightingeffects/overview/customized/f$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18275b;

        b(int i11) {
            this.f18275b = i11;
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
            lightingEffectsSectionAdapter.s(this.f18275b, false);
        }
    }

    static {
        String simpleName = f.class.getSimpleName();
        j.g(simpleName, "CustomizedEffectsSection…ew::class.java.simpleName");
        f18267q = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup container) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(container, "container");
        View viewInflate = LayoutInflater.from(container.getContext()).inflate(u7.j.view_common_lighting_effects_section, container, false);
        j.g(viewInflate, "from(container.context).…ection, container, false)");
        this.rootView = viewInflate;
        this.expandLayoutView = (AppExpandableLayout) G(i.layout_expandable);
        this.headerView = G(i.view_header);
        this.effectsListView = (RecyclerView) G(i.list_view_effects);
        this.headerTextView = (TextView) G(i.text_header);
        container.addView(getRootView());
        J0();
        G0();
        I0();
    }

    private final void D0(boolean z11) {
        if (z11) {
            E0(3);
            AppExpandableLayout appExpandableLayout = this.expandLayoutView;
            if (appExpandableLayout != null) {
                appExpandableLayout.f();
                return;
            }
            return;
        }
        E0(0);
        AppExpandableLayout appExpandableLayout2 = this.expandLayoutView;
        if (appExpandableLayout2 != null) {
            appExpandableLayout2.d();
        }
    }

    private final void E0(Integer expandableState) {
        View view = this.headerView;
        if (view == null) {
            return;
        }
        view.setActivated((expandableState != null && expandableState.intValue() == 3) || (expandableState != null && expandableState.intValue() == 2));
    }

    private final void F0() {
        D0(true);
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

    private final void G0() {
        AppExpandableLayout appExpandableLayout = this.expandLayoutView;
        if (appExpandableLayout == null) {
            return;
        }
        appExpandableLayout.setListener(this);
    }

    private final void I0() {
        TextView textView = this.headerTextView;
        if (textView != null) {
            textView.setText(Y());
        }
        View view = this.headerView;
        if (view != null) {
            view.setOnClickListener(this);
        }
        AppExpandableLayout appExpandableLayout = this.expandLayoutView;
        E0(appExpandableLayout != null ? Integer.valueOf(appExpandableLayout.getState()) : null);
    }

    private final void J0() {
        RecyclerView recyclerView = this.effectsListView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new PaddingItemDecoration(m1.a.a(22.0f, K().getResources()), m1.a.a(10.0f, K().getResources())));
            recyclerView.setLayoutManager(new MyGridLayoutManager(K(), 3));
            en.a.f(recyclerView).g(this);
            LightingEffectsSectionAdapter lightingEffectsSectionAdapterW = W();
            this.adapter = lightingEffectsSectionAdapterW;
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter = null;
            if (lightingEffectsSectionAdapterW == null) {
                j.y("adapter");
                lightingEffectsSectionAdapterW = null;
            }
            lightingEffectsSectionAdapterW.u(this);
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
        getRootView().postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.lightingeffects.overview.customized.e
            @Override // java.lang.Runnable
            public final void run() {
                f.V(this.f18264a, i11);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void V(com.tplink.hellotp.features.lightingeffects.overview.customized.f r3, int r4) {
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
            com.tplink.hellotp.features.lightingeffects.overview.customized.f$b r2 = new com.tplink.hellotp.features.lightingeffects.overview.customized.f$b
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.overview.customized.f.V(com.tplink.hellotp.features.lightingeffects.overview.customized.f, int):void");
    }

    private final LightingEffectsSectionAdapter W() {
        return new LightingEffectsSectionAdapter(K(), false, null, 6, null);
    }

    private final boolean Z() {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        return lightingEffectsSectionAdapter.getItemCount() - 1 >= 50;
    }

    private final void a0(c cVar) {
        Iterator<b.a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(cVar);
        }
    }

    private final void e0() {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.m();
    }

    private final void i0(List<LightingEffectItemViewModel> list) {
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

    private final void n0(boolean z11) {
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = null;
        if (z11) {
            D0(true);
        } else {
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter2 = this.adapter;
            if (lightingEffectsSectionAdapter2 == null) {
                j.y("adapter");
                lightingEffectsSectionAdapter2 = null;
            }
            lightingEffectsSectionAdapter2.m();
        }
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter3 = this.adapter;
        if (lightingEffectsSectionAdapter3 == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter3 = null;
        }
        lightingEffectsSectionAdapter3.z(z11);
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter4 = this.adapter;
        if (lightingEffectsSectionAdapter4 == null) {
            j.y("adapter");
        } else {
            lightingEffectsSectionAdapter = lightingEffectsSectionAdapter4;
        }
        lightingEffectsSectionAdapter.notifyDataSetChanged();
    }

    private final void r0(d.EffectAppliedState effectAppliedState) {
        int position = effectAppliedState.getPosition();
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.s(position, true);
        S(position);
    }

    private final void s0(d.EffectSelectedState effectSelectedState) {
        int position = effectSelectedState.getPosition();
        LightingEffectsSectionAdapter lightingEffectsSectionAdapter = this.adapter;
        if (lightingEffectsSectionAdapter == null) {
            j.y("adapter");
            lightingEffectsSectionAdapter = null;
        }
        lightingEffectsSectionAdapter.s(position, true);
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
            if (item.k()) {
                if (Z()) {
                    a0(c.d.f18252a);
                    return;
                } else {
                    a0(c.a.f18247a);
                    return;
                }
            }
            LightingEffectsSectionAdapter lightingEffectsSectionAdapter3 = this.adapter;
            if (lightingEffectsSectionAdapter3 == null) {
                j.y("adapter");
            } else {
                lightingEffectsSectionAdapter2 = lightingEffectsSectionAdapter3;
            }
            if (lightingEffectsSectionAdapter2.x()) {
                a0(new c.EffectSelected(item, i11));
            } else {
                a0(new c.EffectApplied(item, i11));
            }
        }
    }

    protected String Y() {
        String strM = M(p.text_customized_effects_uppercase);
        return strM == null ? "" : strM;
    }

    @Override // net.cachapa.expandablelayout.ExpandableLayout.c
    public void c(float f11, int i11) {
        E0(Integer.valueOf(i11));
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

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b
    public void rf(d viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof d.DataState) {
            i0(((d.DataState) viewState).a());
            return;
        }
        if (viewState instanceof d.ErrorState) {
            L6(false);
            N(false);
            return;
        }
        if (viewState instanceof d.i) {
            L6(false);
            N(true);
            return;
        }
        if (viewState instanceof d.EditModeState) {
            n0(((d.EditModeState) viewState).getEditMode());
            return;
        }
        if (viewState instanceof d.h) {
            F0();
            return;
        }
        if (viewState instanceof d.EffectSelectedState) {
            s0((d.EffectSelectedState) viewState);
            return;
        }
        if (viewState instanceof d.a) {
            e0();
        } else if (viewState instanceof d.EffectAppliedState) {
            r0((d.EffectAppliedState) viewState);
            L6(true);
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b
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
    }
}
