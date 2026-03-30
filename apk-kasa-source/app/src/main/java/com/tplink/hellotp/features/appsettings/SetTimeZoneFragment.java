package com.tplink.hellotp.features.appsettings;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libbaseui.base.utils.w;
import com.tplinkra.iot.IOTResponse;
import ha.g;
import ha.h;
import java.util.Collections;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;
import um.c;
import vm.f;
import vm.k;

/* JADX INFO: loaded from: classes3.dex */
public class SetTimeZoneFragment extends AbstractMvpFragment<h, g> implements h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f12142s = SetTimeZoneFragment.class.getSimpleName() + "TAG_PROGRESS_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f12143v = SetTimeZoneFragment.class.toString();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12144i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12145k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ListView f12146o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    b f12147p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    f f12148q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<k> f12149r;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SetTimeZoneFragment.this.f12146o.setSelection(r0.f12144i - 5);
        }
    }

    private class b extends c<k> {

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f12152a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f12153b;

            a(int i11, List list) {
                this.f12152a = i11;
                this.f12153b = list;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SetTimeZoneFragment.this.f12144i = this.f12152a;
                k kVar = (k) this.f12153b.get(this.f12152a);
                if (kVar != null) {
                    ((g) ((AbstractMvpFragment) SetTimeZoneFragment.this).f22611g).r2(kVar.b());
                }
            }
        }

        public b(List<k> list) {
            super(list);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) SetTimeZoneFragment.this.getActivity().getSystemService("layout_inflater")).inflate(j.view_time_zone_item, viewGroup, false);
            }
            k item = getItem(i11);
            ((TextView) view.findViewById(i.offset_text_view)).setText(item.a());
            ImageView imageView = (ImageView) view.findViewById(i.select_indicator);
            imageView.setImageDrawable(SetTimeZoneFragment.this.getResources().getDrawable(u7.h.icon_radio_button_off));
            ((TextView) view.findViewById(i.time_zone_name_text)).setText(w.a(item.b()));
            List list = SetTimeZoneFragment.this.f12149r;
            if (i11 == SetTimeZoneFragment.this.f12144i) {
                imageView.setImageDrawable(SetTimeZoneFragment.this.getResources().getDrawable(u7.h.icon_radio_button_on));
            }
            view.setOnClickListener(new a(i11, list));
            return view;
        }
    }

    private void Od(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List<k> list = this.f12149r;
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                break;
            }
            if (str.equals(list.get(i11).b())) {
                this.f12144i = i11;
                break;
            }
            i11++;
        }
        if (this.f12144i > 10) {
            this.f12146o.post(new a());
        }
    }

    private void initView() {
        Log.i(f12143v, "initView");
        this.f12146o = (ListView) this.f21518b.findViewById(i.listview);
        b bVar = new b(this.f12149r);
        this.f12147p = bVar;
        this.f12146o.setAdapter((ListAdapter) bVar);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public g td() {
        return new ha.i(this.f21517a);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.location_and_time_time_zone);
    }

    @Override // ha.h
    public void d0(String str) {
        if (this.f12145k) {
            Od(str);
            this.f12145k = false;
        }
        this.f12147p.a(this.f12149r);
    }

    @Override // ha.h
    public void h(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        if (TextUtils.isEmpty(msg)) {
            msg = getString(p.error_server_connection_failed);
        }
        Toast.makeText(getContext(), msg, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_set_time_zone, viewGroup, false);
        f fVarA = this.f21517a.i().a();
        this.f12148q = fVarA;
        List<k> listM = fVarA.m();
        this.f12149r = listM;
        Collections.sort(listM, new vm.j());
        this.f12145k = true;
        initView();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((g) this.f22611g).E();
    }

    @Override // ha.h
    public void v(boolean z11) {
        if (z11) {
            qd(getString(p.toast_processing), f12142s);
        } else {
            Rc(f12142s);
        }
    }
}
