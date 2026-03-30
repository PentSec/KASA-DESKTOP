package com.tplink.hellotp.features.cameralist;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.cameralist.troubleshootpage.CameraOffLineTroubleshootDialog;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraListFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraListAdapter f12252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView f12253g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f12254i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12255k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ia.a f12256o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f12257p = new b();

    class a implements ia.a {
        a() {
        }

        @Override // ia.a
        public void a(DeviceContext deviceContext) {
            if (((CameraOffLineTroubleshootDialog) CameraListFragment.this.getChildFragmentManager().findFragmentByTag("TroubleShootingDialog")) == null) {
                CameraOffLineTroubleshootDialog cameraOffLineTroubleshootDialogB = CameraOffLineTroubleshootDialog.INSTANCE.b(deviceContext, CameraListFragment.this.getResources());
                if (CameraListFragment.this.getChildFragmentManager() != null) {
                    cameraOffLineTroubleshootDialogB.show(CameraListFragment.this.getChildFragmentManager(), "TroubleShootingDialog");
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewerActivity.qh(CameraListFragment.this.getActivity(), "https://www.tp-link.com/us/products/details/cat-5515_KC120.html");
        }
    }

    private void Ad() {
        this.f12253g.setVisibility(0);
        this.f12254i.setVisibility(8);
    }

    private void Cd() {
        this.f12254i.setVisibility(0);
        this.f12253g.setVisibility(8);
    }

    private void td() {
        if (this.f12252f == null) {
            this.f12252f = new CameraListAdapter(new ArrayList(), this.f12256o);
        }
        this.f12253g.setAdapter(this.f12252f);
        this.f12253g.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    private boolean ud() {
        CameraListAdapter cameraListAdapter = this.f12252f;
        return cameraListAdapter != null && cameraListAdapter.getItemCount() <= 0;
    }

    private void yd() {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceContext> it = this.f21517a.c().getCameraDevices().iterator();
        while (it.hasNext()) {
            arrayList.add(new com.tplink.hellotp.features.cameralist.a(it.next()));
        }
        setData(arrayList);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_camera_list, viewGroup, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f12255k) {
            this.f12252f.q(new ArrayList());
            this.f12252f.notifyDataSetChanged();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f12255k) {
            yd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f12253g = (RecyclerView) view.findViewById(i.listview);
        this.f12254i = view.findViewById(R.id.empty);
        view.findViewById(i.learn_more_button).setOnClickListener(this.f12257p);
        td();
        if (ud()) {
            Cd();
        } else {
            Ad();
        }
    }

    public void setData(List<com.tplink.hellotp.features.cameralist.a> list) {
        this.f12252f.q(list);
        this.f12252f.notifyDataSetChanged();
        if (ud()) {
            Cd();
        } else {
            Ad();
        }
    }
}
