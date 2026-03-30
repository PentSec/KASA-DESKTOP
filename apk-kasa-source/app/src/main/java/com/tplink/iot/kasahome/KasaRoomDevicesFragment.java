package com.tplink.iot.kasahome;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.dialogfragment.RemoveDeviceDialog;
import com.tplink.iot.Utils.iot.w;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.j;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.kasahome.viewmodel.KasaDevicesClassifyViewModel;
import com.tplink.iot.kasahome.viewmodel.KasaHomeInteractViewModel;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.home.base.HomeBaseFragment;
import com.tplink.iot.viewmodel.home.HomeRoomDeviceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager.FamilyRoomSortBean;
import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ws.g;

/* JADX INFO: loaded from: classes4.dex */
public class KasaRoomDevicesFragment extends HomeBaseFragment implements xs.a, i00.a {
    private static final String H = KasaRoomDevicesFragment.class.getSimpleName() + ".TAG_REMOVE_DEVICE_DIALOG";
    LinearSmoothScroller B;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView f45653k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RecyclerView.RecycledViewPool f45654o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f45655p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LoseControlDialogController f45656q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HomeRoomDeviceViewModel f45657r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private xs.b f45658s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private KasaHomeInteractViewModel f45659v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private KasaDevicesClassifyViewModel f45660w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g f45661x;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45648d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45649e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45650f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45651g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f45652i = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f45662y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f45663z = false;
    private final Rect A = new Rect();

    class a extends LinearSmoothScroller {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 40.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getVerticalSnapPreference() {
            return -1;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected void onStop() {
            KasaRoomDevicesFragment.this.f45659v.T(1);
            super.onStop();
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            KasaRoomDevicesFragment kasaRoomDevicesFragment = KasaRoomDevicesFragment.this;
            kasaRoomDevicesFragment.f45662y = kasaRoomDevicesFragment.vh(kasaRoomDevicesFragment.f45653k, -1);
            if (KasaRoomDevicesFragment.this.f45663z) {
                KasaRoomDevicesFragment.this.f45659v.M(KasaRoomDevicesFragment.this.f45662y);
            }
        }
    }

    class c implements Observer<List<nt.g>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.g> list) {
            if (KasaRoomDevicesFragment.this.f45648d) {
                ys.a.a("cache", list);
            }
            KasaRoomDevicesFragment.this.f45661x.Q(KasaRoomDevicesFragment.this.Oh(list));
        }
    }

    class d implements Observer<List<nt.g>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.g> list) {
            if (KasaRoomDevicesFragment.this.f45661x.G()) {
                return;
            }
            if (KasaRoomDevicesFragment.this.f45648d) {
                ys.a.a("remote", list);
            }
            List<nt.g> listOh = KasaRoomDevicesFragment.this.Oh(list);
            KasaRoomDevicesFragment.this.f45661x.Q(listOh);
            if (listOh == null || listOh.isEmpty()) {
                KasaRoomDevicesFragment.this.f45655p.setVisibility(0);
            } else {
                KasaRoomDevicesFragment.this.f45655p.setVisibility(8);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            KasaRoomDevicesFragment.this.f45661x.K();
        }
    }

    private void Bh() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("TroubleShootingDialog");
        if (fragmentFindFragmentByTag instanceof CameraOffLineTroubleshootTapoStyleDialog) {
            ((CameraOffLineTroubleshootTapoStyleDialog) fragmentFindFragmentByTag).dismiss();
        }
    }

    private void Dh() {
        if (getArguments() != null) {
            this.f45648d = getArguments().getBoolean("tag_all_devices");
            this.f45650f = getArguments().getBoolean("tag_share_device");
            this.f45649e = getArguments().getBoolean("tag_favorite_devices");
            this.f45652i = getArguments().getString("tag_room_id");
        }
    }

    private void Eh(View view) {
        this.f45655p = view.findViewById(R.id.layout_empty);
        this.f45653k = (RecyclerView) view.findViewById(R.id.recycler_view);
        View viewFindViewById = view.findViewById(R.id.tv_add_device);
        viewFindViewById.setVisibility(this.f45649e ? 8 : 0);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: vs.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f91749a.Fh(view2);
            }
        });
        ((ImageView) view.findViewById(R.id.iv_empty)).setImageResource(this.f45649e ? 2131234829 : 2131234833);
        ((TextView) view.findViewById(R.id.tv_tip)).setText(this.f45649e ? R.string.kasa_home_favorite_tip : R.string.kasa_home_no_device);
        this.f45653k.setItemViewCacheSize(-1);
        RecyclerView.RecycledViewPool recycledViewPool = this.f45654o;
        if (recycledViewPool != null) {
            this.f45653k.setRecycledViewPool(recycledViewPool);
        }
        this.f45653k.setLayoutManager(new GridLayoutManager(getContext(), 1));
        if (!this.f45648d) {
            this.f45653k.setPadding(0, j.a(getContext(), 12.0f), 0, j.a(getContext(), 150.0f));
        }
        g gVar = new g(getActivity(), getChildFragmentManager());
        this.f45661x = gVar;
        gVar.D(this.f45653k, this.f45649e, this.f45648d);
        this.f45661x.S(this);
        this.f45653k.addOnScrollListener(new b());
        this.f45653k.setItemAnimator(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(View view) {
        if (this.f45648d || this.f45657r.W()) {
            w.t(getActivity(), "");
            return;
        }
        xs.b bVar = this.f45658s;
        if (bVar != null) {
            bVar.ib(this.f45652i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(List list) {
        g gVar = this.f45661x;
        if (gVar != null) {
            gVar.Z(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(RemoveDeviceDialog removeDeviceDialog, BaseALIoTDevice baseALIoTDevice, LocalDeviceBean localDeviceBean, View view) {
        removeDeviceDialog.dismiss();
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            eh(localDeviceBean);
            return;
        }
        DeviceContextImpl deviceContext = ((ALKasaDevice) baseALIoTDevice).getDeviceContext();
        if (!td0.b.g0(deviceContext) && mb.a.q(deviceContext)) {
            ys.c.c().f(deviceContext.getDeviceId(), getParentFragmentManager());
        } else {
            Lf(localDeviceBean.d(), false);
            fa();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(p20.a aVar) {
        BaseALIoTDevice baseALIoTDevice;
        if (aVar == null || (baseALIoTDevice = (BaseALIoTDevice) aVar.a()) == null) {
            return;
        }
        this.f45656q.g(getActivity(), baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(Integer num) {
        if (num.intValue() == 0 && this.f45663z && vh(this.f45653k, -1)) {
            this.B.setTargetPosition(0);
            if (this.f45653k.getLayoutManager() != null) {
                this.f45653k.getLayoutManager().startSmoothScroll(this.B);
            }
        }
    }

    public static KasaRoomDevicesFragment Kh(RecyclerView.RecycledViewPool recycledViewPool) {
        return Mh(true, false, false, null, recycledViewPool);
    }

    public static KasaRoomDevicesFragment Lh(RecyclerView.RecycledViewPool recycledViewPool) {
        return Mh(false, false, true, null, recycledViewPool);
    }

    private static KasaRoomDevicesFragment Mh(boolean z11, boolean z12, boolean z13, String str, RecyclerView.RecycledViewPool recycledViewPool) {
        KasaRoomDevicesFragment kasaRoomDevicesFragment = new KasaRoomDevicesFragment();
        kasaRoomDevicesFragment.Qh(recycledViewPool);
        Bundle bundle = new Bundle();
        bundle.putBoolean("tag_all_devices", z11);
        bundle.putBoolean("tag_share_device", z12);
        bundle.putBoolean("tag_favorite_devices", z13);
        bundle.putString("tag_room_id", str);
        kasaRoomDevicesFragment.setArguments(bundle);
        return kasaRoomDevicesFragment;
    }

    public static KasaRoomDevicesFragment Nh(String str, RecyclerView.RecycledViewPool recycledViewPool) {
        return Mh(false, false, false, str, recycledViewPool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<nt.g> Oh(List<nt.g> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<nt.g> arrayList = new ArrayList();
        if (this.f45648d) {
            arrayList.addAll(list);
        } else if (this.f45649e) {
            for (nt.g gVar : list) {
                if (gVar instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                    if (this.f45657r.X(localDeviceBean)) {
                        arrayList.add(localDeviceBean);
                    }
                } else if (gVar instanceof HomeGroupBean) {
                    HomeGroupBean homeGroupBean = (HomeGroupBean) gVar;
                    if (this.f45657r.Y(homeGroupBean)) {
                        arrayList.add(homeGroupBean);
                    }
                }
            }
            this.f45657r.f0(arrayList);
        } else if (this.f45650f) {
            for (nt.g gVar2 : list) {
                if (gVar2 instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean2 = (LocalDeviceBean) gVar2;
                    if (localDeviceBean2.g() != null && localDeviceBean2.g().isUserRoleTypeDevice()) {
                        arrayList.add(localDeviceBean2);
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.f45652i)) {
            for (nt.g gVar3 : list) {
                if (gVar3 instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean3 = (LocalDeviceBean) gVar3;
                    if (localDeviceBean3.g() != null && !localDeviceBean3.g().isUserRoleTypeDevice() && TextUtils.equals(localDeviceBean3.g().getRoomId(), this.f45652i)) {
                        arrayList.add(localDeviceBean3);
                    }
                } else if (gVar3 instanceof HomeGroupBean) {
                    HomeGroupBean homeGroupBean2 = (HomeGroupBean) gVar3;
                    if (homeGroupBean2.h() != null && TextUtils.equals(homeGroupBean2.h().getRoomId(), this.f45652i)) {
                        arrayList.add(homeGroupBean2);
                    }
                }
            }
            this.f45657r.g0(arrayList, this.f45652i);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (nt.g gVar4 : arrayList) {
            if (gVar4 instanceof LocalDeviceBean) {
                LocalDeviceBean localDeviceBean4 = (LocalDeviceBean) gVar4;
                if (localDeviceBean4.g() != null && es.g.e(localDeviceBean4.g()) && (localDeviceBean4.g().getLocalIoTDevice() instanceof IoTSubDevice) && uh((IoTSubDevice) localDeviceBean4.g().getLocalIoTDevice())) {
                    arrayList2.remove(gVar4);
                }
            }
        }
        return arrayList2;
    }

    private void Sh(final LocalDeviceBean localDeviceBean) {
        final BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
        final RemoveDeviceDialog removeDeviceDialog = new RemoveDeviceDialog();
        Bundle bundle = new Bundle();
        bundle.putString("RemoveDeviceDialog.ARGS_TITLE", localDeviceBean.f());
        bundle.putString("RemoveDeviceDialog.ARGS_MESSAGE", getString(R.string.device_delete_device_dialog_message));
        removeDeviceDialog.setArguments(bundle);
        removeDeviceDialog.setCancelable(true);
        removeDeviceDialog.Jc(new View.OnClickListener() { // from class: vs.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f91762a.Hh(removeDeviceDialog, baseALIoTDeviceG, localDeviceBean, view);
            }
        });
        removeDeviceDialog.show(getChildFragmentManager(), H);
    }

    private void Th(LocalDeviceBean localDeviceBean) {
        BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
        if (!(baseALIoTDeviceG instanceof ALKasaDevice)) {
            eh(localDeviceBean);
            return;
        }
        DeviceContextImpl deviceContext = ((ALKasaDevice) baseALIoTDeviceG).getDeviceContext();
        if (!td0.b.g0(deviceContext) && mb.a.q(deviceContext)) {
            ys.c.c().f(deviceContext.getDeviceId(), getParentFragmentManager());
        } else {
            Lf(localDeviceBean.d(), false);
            fa();
        }
    }

    private void Uh(String str) {
        ys.c.c().g(str, getParentFragmentManager());
    }

    private void Vh() {
        if (this.f45651g) {
            return;
        }
        this.f45651g = true;
        if (this.f45648d) {
            i00.b.a().d(this);
        }
        this.f45657r.R().observe(getViewLifecycleOwner(), new c());
        this.f45657r.S().observe(getViewLifecycleOwner(), new d());
        this.f45657r.P().observe(getViewLifecycleOwner(), new e());
        this.f45657r.Q().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91755a.Ih((p20.a) obj);
            }
        });
        this.f45659v.B().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91759a.Jh((Integer) obj);
            }
        });
    }

    private void Wh() {
        this.f45659v.U(getResources().getString(R.string.home_toolbar_selected_with_number, Integer.valueOf(this.f45661x.B().size())));
    }

    private boolean uh(IoTSubDevice ioTSubDevice) {
        return ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ac0.a.h(ioTSubDevice.getDeviceId()), TRVRepository.class)).L6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean vh(RecyclerView recyclerView, int i11) {
        View childAt;
        if (i11 < 1 && recyclerView.getChildCount() > 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.getChildLayoutPosition(childAt) == 0) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && layoutParams != null) {
                layoutManager.calculateItemDecorationsForChild(childAt, this.A);
                return (childAt.getTop() - this.A.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin < 0;
            }
        }
        return recyclerView.canScrollVertically(i11);
    }

    void Ah() {
        List<nt.g> listA = this.f45661x.A();
        this.f45657r.e0(listA);
        this.f45657r.l0(listA, this.f45649e ? FamilyRoomSortBean.ROOM_ID_FAVORITE : this.f45652i);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Bf() {
        this.f64105a.post(new f());
    }

    void Ch() {
        g gVar = this.f45661x;
        if (gVar != null) {
            gVar.U(false);
        }
    }

    @Override // i00.a
    public void D4(String str) {
        ys.c.c().b();
        if (!TextUtils.isEmpty(str) && this.f45648d) {
            Lf(str, true);
            fa();
        }
    }

    @Override // xs.a
    public void E0(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            Sh((LocalDeviceBean) gVar);
        } else {
            Uh(gVar.d());
        }
    }

    @Override // i00.a
    public void F0(String str) {
        ys.c.c().a();
        Bh();
        if (!TextUtils.isEmpty(str) && this.f45648d) {
            Lf(str, false);
            fa();
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void If(List<nt.g> list) {
        this.f45659v.S(true);
        this.f45657r.y(list);
        fa();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Lf(String str, boolean z11) {
        List<String> listB;
        this.f45659v.S(true);
        if (z11 || (!(z.m(str) || qs.a.f87274a.h(str)) || TPIoTClientManager.W0(ac0.a.h(str)).isUserRoleTypeDevice())) {
            this.f45657r.B(z11, str);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (z.m(str)) {
            listB = z.b(str);
        } else {
            qs.a aVar = qs.a.f87274a;
            listB = aVar.h(str) ? aVar.b(str) : null;
        }
        if (listB != null) {
            Iterator<String> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(this.f45657r.q(false, it.next()));
            }
            this.f45657r.A(arrayList);
        }
    }

    @Override // xs.a
    public void N(nt.g gVar) {
        xs.b bVar = this.f45658s;
        if (bVar != null) {
            bVar.Oa();
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Pf(List<nt.g> list) {
        this.f45659v.S(true);
        this.f45657r.A(list);
    }

    public void Ph(xs.b bVar) {
        this.f45658s = bVar;
    }

    public void Qh(RecyclerView.RecycledViewPool recycledViewPool) {
        this.f45654o = recycledViewPool;
    }

    void Rh() {
        List<nt.g> listB = this.f45661x.B();
        if (listB.isEmpty()) {
            return;
        }
        ag(listB);
        uo.a.h(listB);
    }

    @Override // xs.a
    public void S(int i11, int i12) {
        this.f45657r.U(i12, this.f45661x.A());
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Sf(List<String> list) {
        this.f45661x.R(list);
        Wh();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Vf(boolean z11, String str) {
        this.f45657r.C(false, str);
    }

    @Override // xs.a
    public void W6(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            Gd((LocalDeviceBean) gVar, false);
        } else if (gVar instanceof HomeGroupBean) {
            Ld((HomeGroupBean) gVar);
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Wf(String str, boolean z11) {
        this.f45657r.E(str, z11);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Xf(BaseALIoTDevice baseALIoTDevice) {
        this.f45657r.G(baseALIoTDevice);
    }

    @Override // xs.a
    public void aa(nt.g gVar) {
        this.f45657r.C(false, gVar.e());
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void fa() {
        xs.b bVar = this.f45658s;
        if (bVar != null) {
            bVar.fa();
        }
    }

    @Override // xs.a
    public void k(int i11) {
        xs.b bVar = this.f45658s;
        if (bVar != null) {
            bVar.D8(i11, this.f45661x.C(), this.f45661x.B());
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void nf(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isTapoBulb()) {
            uo.a.a(deviceIdMD5, z11);
        } else if (baseALIoTDevice.isTapoProtocolPlug()) {
            uo.a.e(deviceIdMD5, z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f45659v = (KasaHomeInteractViewModel) ViewModelProviders.of(getActivity()).get(KasaHomeInteractViewModel.class);
        KasaDevicesClassifyViewModel kasaDevicesClassifyViewModel = (KasaDevicesClassifyViewModel) ViewModelProviders.of(getActivity()).get(KasaDevicesClassifyViewModel.class);
        this.f45660w = kasaDevicesClassifyViewModel;
        kasaDevicesClassifyViewModel.r().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91752a.Gh((List) obj);
            }
        });
        g gVar = this.f45661x;
        if (gVar != null) {
            gVar.T(this.f45659v);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (ys.c.c().d()) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.kasa_fragment_room_classified, viewGroup, false);
        this.f45657r = (HomeRoomDeviceViewModel) ViewModelProviders.of(this).get(HomeRoomDeviceViewModel.class);
        Dh();
        this.f45656q = new LoseControlDialogController();
        Eh(viewInflate);
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f45648d) {
            i00.b.a().e();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        g gVar = this.f45661x;
        if (gVar != null) {
            gVar.L();
        }
        ys.c.c().b();
        ys.c.c().a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f45663z = false;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Vh();
        this.f45663z = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f45663z = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.B = new a(requireContext());
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void pd(List<nt.g> list) {
        this.f45659v.S(true);
        this.f45657r.o(list);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void td(List<String> list) {
        this.f45661x.z(list);
        Wh();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public FamilyInfo ud() {
        return this.f45657r.p();
    }

    public boolean wh() {
        RecyclerView recyclerView = this.f45653k;
        if (recyclerView != null) {
            return vh(recyclerView, -1);
        }
        return false;
    }

    @Override // xs.a
    public void x8(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            Th((LocalDeviceBean) gVar);
        }
    }

    void xh() {
        List<nt.g> listB = this.f45661x.B();
        if (listB.isEmpty()) {
            return;
        }
        qd(listB);
        uo.a.b(listB);
    }

    void yh() {
        List<nt.g> listB = this.f45661x.B();
        if (listB.isEmpty()) {
            return;
        }
        rd(listB);
        uo.a.f(listB);
    }

    void zh() {
        List<nt.g> listB = this.f45661x.B();
        if (listB.isEmpty()) {
            return;
        }
        sd(listB);
        uo.a.i(listB);
    }

    class e implements Observer<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void jf(String str) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Ff() {
    }

    @Override // xs.a
    public void ia() {
    }
}
