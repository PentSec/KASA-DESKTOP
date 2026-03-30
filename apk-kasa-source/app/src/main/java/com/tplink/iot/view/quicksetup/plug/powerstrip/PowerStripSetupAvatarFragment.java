package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.adapter.quicksetup.IoTIconAdapter;
import com.tplink.iot.databinding.ActivityQsPlugIconSelectIconBinding;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import qp.d;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripSetupAvatarFragment extends com.tplink.iot.view.quicksetup.plug.powerstrip.b<ActivityQsPlugIconSelectIconBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56462g;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IoTIconAdapter f56463a;

        a(IoTIconAdapter ioTIconAdapter) {
            this.f56463a = ioTIconAdapter;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripSetupAvatarFragment.this.f56476c.v().get(PowerStripSetupAvatarFragment.this.f56462g).i(this.f56463a.p());
            PowerStripSetupAvatarFragment.this.f56478e.Od("PowerStripCustomizeFragment", null);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripSetupAvatarFragment.this.requireActivity().getSupportFragmentManager().popBackStack();
        }
    }

    private void initView() {
        this.f56462g = this.f56476c.q();
        ((ActivityQsPlugIconSelectIconBinding) this.f56477d).f28920b.setLayoutManager(new GridLayoutManager(requireActivity(), 3));
        ArrayList arrayList = new ArrayList();
        String strD = this.f56476c.v().get(this.f56462g).d();
        String strH = this.f56476c.v().get(this.f56462g).h();
        List<String> listO = ix.b.o(strH, strD, this.f56476c.v().get(this.f56462g).b());
        String strA = this.f56476c.v().get(this.f56462g).a();
        for (String str : listO) {
            new d().c(str);
            if (strA.equals(str)) {
                arrayList.add(new d(str, true));
            } else {
                arrayList.add(new d(str, false));
            }
        }
        IoTIconAdapter ioTIconAdapter = new IoTIconAdapter(arrayList, strH, strD);
        ((ActivityQsPlugIconSelectIconBinding) this.f56477d).f28920b.setAdapter(ioTIconAdapter);
        ((ActivityQsPlugIconSelectIconBinding) this.f56477d).f28919a.setOnClickListener(new a(ioTIconAdapter));
        ((ActivityQsPlugIconSelectIconBinding) this.f56477d).f28921c.setOnClickListener(new b());
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b
    int getLayoutId() {
        return R.layout.activity_qs_plug_icon_select_icon;
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b, androidx.fragment.app.Fragment
    @Nullable
    public /* bridge */ /* synthetic */ View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }
}
