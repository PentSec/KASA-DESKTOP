package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.common.APInfo;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SelectNewSWFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f21450f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceType f21451g;

    public interface a {
        void a(APInfo aPInfo);
    }

    private class b extends um.c<APInfo> {

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ APInfo f21453a;

            a(APInfo aPInfo) {
                this.f21453a = aPInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelectNewSWFragment.this.f21450f.a(this.f21453a);
            }
        }

        public b(List<APInfo> list) {
            super(list);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            APInfo item = getItem(i11);
            if (view == null) {
                view = ((LayoutInflater) SelectNewSWFragment.this.getActivity().getSystemService("layout_inflater")).inflate(j.view_new_sp_item, viewGroup, false);
            }
            ((TextView) view.findViewById(i.sp_name)).setText(item.getSSID());
            ((TextView) view.findViewById(i.sp_mac)).setText(item.getBSSID());
            if (SelectNewSWFragment.this.f21451g == DeviceType.SMART_SWITCH) {
                ((ImageView) view.findViewById(i.sp_icon)).setImageResource(h.icon_sw_gray);
            }
            view.findViewById(i.choose_button).setOnClickListener(new a(item));
            return view;
        }
    }

    private void yd() {
        ((TPActivity) getActivity()).getSupportActionBar().show();
        ((TPActivity) getActivity()).getSupportActionBar().setTitle(String.format(getString(p.select_new_device_title), this.f21451g.getDisplayString(getActivity())));
        ((TPActivity) getActivity()).getSupportActionBar().setHomeAsUpIndicator(h.close);
        ((TextView) this.f21518b.findViewById(i.select_new_sp_desc1)).setText(String.format(getString(p.select_new_device_message1), this.f21451g.getDisplayString(getActivity())));
        ((TextView) this.f21518b.findViewById(i.select_new_sp_desc2)).setText(String.format(getString(p.select_new_device_message2), this.f21451g.getDisplayString(getActivity())));
        ((ListView) this.f21518b.findViewById(i.listview)).setAdapter((ListAdapter) new b(this.f21517a.c().C(this.f21451g, (getArguments() == null || !getArguments().containsKey("SoftAPSetupActivity.EXTRA_DEVICE_MODEL")) ? "" : getArguments().getString("SoftAPSetupActivity.EXTRA_DEVICE_MODEL"))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        this.f21450f = (a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(k.menu_empty, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_select_new_sp, viewGroup, false);
        yd();
        return this.f21518b;
    }
}
