package com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWireColor;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWireType;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWiringValidationState;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.WireCountListAdapter;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.util.o;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ThreeWaySwitchWireSelectionFragment extends PagerStaticPageFragment {
    private static final String H = "ThreeWaySwitchWireSelectionFragment";
    public static final String I;
    public static final String L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RecyclerView f20054o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WireCountListAdapter f20055p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<ml.c> f20056q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ml.a f20057r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f20059v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextViewPlus f20060w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextViewPlus f20061x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20058s = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ml.b f20062y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f20063z = new b();
    private View.OnClickListener A = new c();
    private View.OnClickListener B = new d();

    class a implements ml.b {
        a() {
        }

        @Override // ml.b
        public void a() {
            ThreeWaySwitchWireSelectionFragment.Od(ThreeWaySwitchWireSelectionFragment.this);
            ThreeWaySwitchWireSelectionFragment.this.tf();
        }

        @Override // ml.b
        public void b() {
            ThreeWaySwitchWireSelectionFragment.Sd(ThreeWaySwitchWireSelectionFragment.this);
            ThreeWaySwitchWireSelectionFragment.this.tf();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ThreeWaySwitchWireSelectionFragment.this.Ke();
            ThreeWaySwitchWireSelectionFragment.this.nf();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k.xb("INCOMPATIBLE_WIRING");
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k != null && ThreeWaySwitchWireSelectionFragment.this.Ye()) {
                if (ThreeWaySwitchWireSelectionFragment.this.f20057r.a(ThreeWaySwitchWireSelectionFragment.this.f20056q) > 0) {
                    if (ThreeWaySwitchWireSelectionFragment.this.f20059v) {
                        ll.a aVar = new ll.a();
                        aVar.c(true);
                        ((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k.t2(aVar);
                    } else {
                        ll.a aVar2 = (ll.a) ((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k.getData();
                        if (aVar2 == null) {
                            aVar2 = new ll.a();
                        }
                        aVar2.d(true);
                        ((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k.t2(aVar2);
                    }
                }
                ((PagerStaticPageFragment) ThreeWaySwitchWireSelectionFragment.this).f18695k.Y4(view);
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20068a;

        static {
            int[] iArr = new int[TWSWiringValidationState.values().length];
            f20068a = iArr;
            try {
                iArr[TWSWiringValidationState.UNUSUAL_WIRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20068a[TWSWiringValidationState.INCOMPATIBLE_VOLTAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20068a[TWSWiringValidationState.NOT_A_THREE_WAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20068a[TWSWiringValidationState.TOO_MANY_WIRES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20068a[TWSWiringValidationState.VALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        String simpleName = ThreeWaySwitchWireSelectionFragment.class.getSimpleName();
        I = simpleName + ".EXTRA_IS_FIRST_SWITCH";
        L = simpleName + ".EXTRA_WIRE_VIEW_MODELS";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke() {
        this.f20055p.p();
    }

    private List<ml.c> Le() {
        ArrayList arrayList = new ArrayList();
        TWSWireColor tWSWireColor = TWSWireColor.BLACK;
        TWSWireType tWSWireType = TWSWireType.VALID;
        arrayList.add(new ml.c(0, tWSWireColor, tWSWireType));
        arrayList.add(new ml.c(0, TWSWireColor.RED, tWSWireType));
        arrayList.add(new ml.c(0, TWSWireColor.WHITE, tWSWireType));
        arrayList.add(new ml.c(0, TWSWireColor.COPPER, TWSWireType.GROUND));
        return arrayList;
    }

    static /* synthetic */ int Od(ThreeWaySwitchWireSelectionFragment threeWaySwitchWireSelectionFragment) {
        int i11 = threeWaySwitchWireSelectionFragment.f20058s;
        threeWaySwitchWireSelectionFragment.f20058s = i11 + 1;
        return i11;
    }

    static /* synthetic */ int Sd(ThreeWaySwitchWireSelectionFragment threeWaySwitchWireSelectionFragment) {
        int i11 = threeWaySwitchWireSelectionFragment.f20058s;
        threeWaySwitchWireSelectionFragment.f20058s = i11 - 1;
        return i11;
    }

    private void Ve() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = I;
            if (arguments.containsKey(str)) {
                this.f20059v = getArguments().getBoolean(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ye() {
        if (this.f18695k == null) {
            return false;
        }
        int i11 = e.f20068a[this.f20057r.c(this.f20056q).ordinal()];
        if (i11 == 1) {
            this.f18695k.xb("UNUSUAL_WIRING");
            return false;
        }
        if (i11 == 2) {
            this.f18695k.xb("INCOMPATIBLE_VOLTAGE");
            return false;
        }
        if (i11 == 3) {
            this.f18695k.xb("NOT_A_THREE_WAY");
            return false;
        }
        if (i11 != 4) {
            return i11 == 5;
        }
        this.f18695k.xb("TOO_MANY_WIRES");
        return false;
    }

    public static ThreeWaySwitchWireSelectionFragment Ze(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(I, z11);
        ThreeWaySwitchWireSelectionFragment threeWaySwitchWireSelectionFragment = new ThreeWaySwitchWireSelectionFragment();
        threeWaySwitchWireSelectionFragment.setArguments(bundle);
        return threeWaySwitchWireSelectionFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ff(android.os.Bundle r5) {
        /*
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f20054o
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r2 = r4.getContext()
            r1.<init>(r2)
            r0.setLayoutManager(r1)
            com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration r0 = new com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration
            android.content.Context r1 = r4.getContext()
            r2 = 1
            int r3 = u7.h.tws_wiring_list_divider
            r0.<init>(r1, r2, r3)
            androidx.recyclerview.widget.RecyclerView r1 = r4.f20054o
            r1.addItemDecoration(r0)
            if (r5 == 0) goto L3c
            java.lang.String r0 = com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchWireSelectionFragment.L
            boolean r1 = r5.containsKey(r0)
            if (r1 == 0) goto L3c
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            java.lang.Class<ml.c> r2 = ml.c.class
            java.lang.Object r5 = com.tplink.hellotp.util.o.d(r5, r0, r1, r2)
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L39
            java.util.List r5 = r4.Le()
        L39:
            r4.f20056q = r5
            goto L42
        L3c:
            java.util.List r5 = r4.Le()
            r4.f20056q = r5
        L42:
            com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.WireCountListAdapter r5 = new com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.WireCountListAdapter
            java.util.List<ml.c> r0 = r4.f20056q
            ml.b r1 = r4.f20062y
            r5.<init>(r0, r1)
            r4.f20055p = r5
            androidx.recyclerview.widget.RecyclerView r0 = r4.f20054o
            r0.setAdapter(r5)
            androidx.recyclerview.widget.RecyclerView r5 = r4.f20054o
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1)
            r5.setLayoutManager(r0)
            ml.a r5 = new ml.a
            r5.<init>()
            r4.f20057r = r5
            com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.WireCountListAdapter r0 = r4.f20055p
            java.util.List r0 = r0.m()
            int r5 = r5.b(r0)
            r4.f20058s = r5
            r4.jf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchWireSelectionFragment.ff(android.os.Bundle):void");
    }

    private void jf() {
        tf();
        qf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nf() {
        this.f20061x.setText(p.three_way_switch_first_switch_wiring_sub_button);
        this.f20061x.setOnClickListener(this.A);
    }

    private void qf() {
        if (this.f20056q.size() > 6) {
            nf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tf() {
        TextViewPlus textViewPlus = this.f20060w;
        int i11 = this.f20058s;
        textViewPlus.setEnabled(i11 >= 2 && i11 <= 99);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Ve();
        this.f18693g = new c.b().i(new b.C0802b().f0(this.f20059v ? getString(p.three_way_switch_first_switch_wiring_title) : getString(p.three_way_switch_second_switch_wiring_title)).c0(this.f20059v ? getString(p.three_way_switch_first_switch_wiring_detail) : getString(p.three_way_switch_second_switch_wiring_detail)).I(j.view_tws_wire_selection).V(getString(p.button_next)).L(getString(p.button_more_colors)).J(this.f20063z).T(this.B).S(h.ic_arrow_back).O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        r.a(H, "onSaveInstanceState called");
        o.g(bundle, L, this.f20056q);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f20054o = (RecyclerView) view.findViewById(i.listview);
        this.f20060w = (TextViewPlus) view.findViewById(i.button_primary);
        this.f20061x = (TextViewPlus) view.findViewById(i.button_link_text);
        ff(bundle);
    }
}
