package com.tplink.hellotp.features.onboarding.roomsetting.location;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import pk.b;
import pk.c;
import pk.d;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RoomSettingFragment extends AbstractMvpFragment<c, b> implements c, View.OnClickListener, nk.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private nk.a f19363i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FamilyManagerRepository f19364k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<RoomInfo> f19365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f19366p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RoomLocationAdapter f19367q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f19368r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19369s;

    class a implements pk.a {
        a() {
        }

        @Override // pk.a
        public void c(View view, int i11) {
            if (RoomSettingFragment.this.f19365o == null || RoomSettingFragment.this.f19365o.isEmpty() || i11 >= RoomSettingFragment.this.f19365o.size()) {
                RoomSettingFragment.this.f19363i.i();
            } else {
                RoomSettingFragment.this.f19366p = i11;
            }
        }
    }

    private boolean Ld() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_KEY_IS_ONBOARDING")) {
            return arguments.getBoolean("EXTRA_KEY_IS_ONBOARDING", false);
        }
        return false;
    }

    private DeviceContext Od() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_KEY_DEVICE_CONTEXT")) {
            return (DeviceContextImpl) arguments.getSerializable("EXTRA_KEY_DEVICE_CONTEXT");
        }
        return null;
    }

    private boolean Sd() {
        nk.a aVar = this.f19363i;
        if (aVar == null) {
            return false;
        }
        aVar.c0();
        return true;
    }

    private void Wd() {
        this.f19364k = (FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class);
        this.f19365o = new ArrayList();
        if (this.f19364k.d0() != null) {
            this.f19365o = this.f19364k.d0().getRooms();
        }
    }

    private void ce(View view) {
        view.findViewById(i.image_nav_back).setOnClickListener(this);
        view.findViewById(i.button_with_progress).setOnClickListener(this);
        List<RoomInfo> list = this.f19365o;
        if (list == null || list.isEmpty()) {
            nk.a aVar = this.f19363i;
            if (aVar != null) {
                aVar.i();
                return;
            }
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(getActivity(), this.f19365o, 0);
        this.f19367q = roomLocationAdapter;
        recyclerView.setAdapter(roomLocationAdapter);
        this.f19367q.q(new a());
    }

    public static RoomSettingFragment de(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        bundle.putBoolean("EXTRA_KEY_IS_ONBOARDING", z11);
        RoomSettingFragment roomSettingFragment = new RoomSettingFragment();
        roomSettingFragment.setArguments(bundle);
        return roomSettingFragment;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public b i1() {
        return new d((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class));
    }

    @Override // pk.c
    public void O1() {
        if (getActivity() == null) {
            return;
        }
        f0.A(getActivity(), p.operation_failed_try_again);
        p0();
    }

    @Override // nk.b
    public void a2(nk.a aVar) {
        this.f19363i = aVar;
    }

    @Override // nk.b
    public String f() {
        return "RoomSettingFragment";
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return Sd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.image_nav_back) {
            Sd();
            return;
        }
        if (view.getId() == i.button_with_progress) {
            f0.w(getActivity());
            try {
                List<RoomInfo> list = this.f19365o;
                String name = list != null ? list.get(this.f19366p).getName() : null;
                List<RoomInfo> list2 = this.f19365o;
                getPresenter().N(this.f19368r.getDeviceId(), list2 != null ? list2.get(this.f19366p).getId() : null, name);
            } catch (Exception unused) {
                qb0.a.d("RoomSettingFragment", "failed set device family and room");
                O1();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_room_setting, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19368r = Od();
        this.f19369s = Ld();
        Wd();
        ce(view);
    }

    @Override // pk.c
    public void p0() {
        f0.j();
        nk.a aVar = this.f19363i;
        if (aVar == null || !this.f21519c) {
            return;
        }
        aVar.b0();
    }
}
