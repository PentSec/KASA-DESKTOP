package com.tplink.hellotp.features.device.schedule.builder.light.faderate;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import en.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.d;
import u7.h;
import u7.i;

/* JADX INFO: compiled from: FadeRateFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 52\u00020\u00012\u00020\u00022\u00020\u0003:\u000267B\u0007¢\u0006\u0004\b3\u00104J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\u001c\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016R\u0018\u0010!\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,¨\u00068"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Len/a$d;", "Lpn/d;", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment$b;", "updateListener", "Lpf0/j;", "Dd", "", "Lpe/a;", "Cd", "Ad", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "position", "v", "W9", "", "onBackPressed", "f", "Ljava/lang/Integer;", "fadeRate", "g", "I", "selectedPosition", "i", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateAdapter;", "k", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateAdapter;", "adapter", "o", "Ljava/util/List;", "viewModels", "p", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment$b;", "fadeRateUpdateListener", "q", "fadeRateData", "<init>", "()V", "s", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FadeRateFragment extends TPFragment implements a.d, d {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f15537v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f15538w;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private FadeRateAdapter adapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private b fadeRateUpdateListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f15546r = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Integer fadeRate = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private List<pe.a> viewModels = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> fadeRateData = r.n(0, 5, 15, 30, 60, 300, 600, Integer.valueOf(TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS), 1800, 2700, 3600);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.light.faderate.FadeRateFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FadeRateFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment$a;", "", "", "fadeRateInSecond", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment$b;", "updateListener", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_KEY_FADE_RATE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return FadeRateFragment.f15537v;
        }

        public final FadeRateFragment b(int fadeRateInSecond, b updateListener) {
            j.h(updateListener, "updateListener");
            FadeRateFragment fadeRateFragment = new FadeRateFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(FadeRateFragment.f15538w, fadeRateInSecond);
            fadeRateFragment.setArguments(bundle);
            fadeRateFragment.Dd(updateListener);
            return fadeRateFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FadeRateFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment$b;", "", "", "fadeRateInSecond", "", "displayString", "Lpf0/j;", "s9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void s9(int i11, String str);
    }

    static {
        String simpleName = FadeRateFragment.class.getSimpleName();
        j.g(simpleName, "FadeRateFragment::class.java.simpleName");
        f15537v = simpleName;
        f15538w = simpleName + ".EXTRA_KEY_FADE_RATE";
    }

    private final void Ad() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f15538w;
            if (arguments.containsKey(str)) {
                Bundle arguments2 = getArguments();
                this.fadeRate = arguments2 != null ? Integer.valueOf(arguments2.getInt(str)) : null;
            }
        }
    }

    private final List<pe.a> Cd() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.fadeRateData.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
            Resources resources = getResources();
            j.g(resources, "resources");
            pe.a aVar = new pe.a(iIntValue, companion.a(iIntValue, resources));
            Integer num = this.fadeRate;
            if (num != null && num.intValue() == iIntValue) {
                aVar.b(true);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(b bVar) {
        this.fadeRateUpdateListener = bVar;
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        FadeRateAdapter fadeRateAdapter = this.adapter;
        if (fadeRateAdapter != null) {
            fadeRateAdapter.s(i11, true);
        }
        this.selectedPosition = i11;
    }

    public void _$_clearFindViewByIdCache() {
        this.f15546r.clear();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        b bVar = this.fadeRateUpdateListener;
        if (bVar == null) {
            return false;
        }
        bVar.s9(this.viewModels.get(this.selectedPosition).h().intValue(), this.viewModels.get(this.selectedPosition).getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Ad();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_fade_rate, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i.fade_rate_recycler_view);
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(dividerItemDecoration);
        }
        FadeRateAdapter fadeRateAdapter = new FadeRateAdapter(getContext(), true);
        this.adapter = fadeRateAdapter;
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(fadeRateAdapter);
        }
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        en.a.f(this.recyclerView).g(this);
        List<pe.a> listCd = Cd();
        this.viewModels = listCd;
        FadeRateAdapter fadeRateAdapter2 = this.adapter;
        if (fadeRateAdapter2 != null) {
            fadeRateAdapter2.t(listCd);
        }
        FadeRateAdapter fadeRateAdapter3 = this.adapter;
        if (fadeRateAdapter3 != null) {
            fadeRateAdapter3.notifyDataSetChanged();
        }
        View viewFindViewById = view.findViewById(i.power_setting_help_text);
        if (viewFindViewById != null) {
            viewFindViewById.requestFocus();
        }
    }
}
