package com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ChooseDeviceLocationFragment extends TPFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f13747k = "ChooseDeviceLocationFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b f13748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13749g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a> f13750i = new ArrayList<com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a>() { // from class: com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.ChooseDeviceLocationFragment.3
        {
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_bathroom, p.scene_name_bathroom));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_hallaway, p.device_location_hallway));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_kitchen, p.scene_name_kitchen));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_home_office, p.device_location_home_office));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_garage, p.scene_name_garage));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_basement, p.device_location_basement));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_walk_in_closet, p.device_location_walk_in_closet));
            add(new com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.a(h.ic_others, p.device_location_others));
        }
    };

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f13751a;

        a(TextView textView) {
            this.f13751a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!this.f13751a.isEnabled() || ChooseDeviceLocationFragment.this.f13748f == null) {
                return;
            }
            ChooseDeviceLocationFragment.this.f13748f.k8(ChooseDeviceLocationFragment.this.f13749g);
        }
    }

    class b implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceLocationAdapter f13753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f13754b;

        b(DeviceLocationAdapter deviceLocationAdapter, TextView textView) {
            this.f13753a = deviceLocationAdapter;
            this.f13754b = textView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            this.f13753a.a(i11);
            this.f13753a.notifyDataSetChanged();
            ChooseDeviceLocationFragment.this.f13749g = i11;
            this.f13754b.setEnabled(true);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SmartModeGuideActivity) {
            this.f13748f = (SmartModeGuideActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_choose_device_location, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(i.button_primary);
        textView.setOnClickListener(new a(textView));
        textView.setEnabled(false);
        GridView gridView = (GridView) view.findViewById(i.grid_view);
        DeviceLocationAdapter deviceLocationAdapter = new DeviceLocationAdapter(this.f13750i);
        gridView.setAdapter((ListAdapter) deviceLocationAdapter);
        gridView.setOnItemClickListener(new b(deviceLocationAdapter, textView));
    }
}
