package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.shadow.ShadowLayout;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.DeviceContext;
import fh.c;
import java.util.Collections;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugPowerStripSwapAdapter extends RecyclerView.Adapter<b> implements fh.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f17580d = "SmartPlugPowerStripSwapAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<DeviceContext> f17581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f17582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f17583c;

    class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f17584a;

        a(b bVar) {
            this.f17584a = bVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (MotionEventCompat.getActionMasked(motionEvent) != 0) {
                return false;
            }
            SmartPlugPowerStripSwapAdapter.this.f17583c.H5(this.f17584a);
            return false;
        }
    }

    class b extends RecyclerView.ViewHolder implements fh.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f17586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f17587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f17588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ShadowLayout f17589d;

        public b(View view) {
            super(view);
            this.f17589d = (ShadowLayout) view;
            this.f17586a = (TextView) view.findViewById(i.text_control_name);
            this.f17587b = (TextView) view.findViewById(i.text_control_subtext);
            this.f17588c = (ImageView) view.findViewById(i.row_icon);
        }

        @Override // fh.b
        public void a() {
            this.f17589d.d(true);
        }

        @Override // fh.b
        public void d() {
            this.f17589d.d(false);
        }
    }

    public SmartPlugPowerStripSwapAdapter(Resources resources, List<DeviceContext> list, c cVar) {
        this.f17582b = resources;
        this.f17581a = list;
        this.f17583c = cVar;
    }

    @Override // fh.a
    public void f(int i11, int i12) {
        try {
            Collections.swap(this.f17581a, i11, i12);
            notifyItemMoved(i11, i12);
            notifyItemChanged(i11);
            notifyItemChanged(i12);
        } catch (IndexOutOfBoundsException e11) {
            r.b(f17580d, "onItemMove" + e11.getStackTrace());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17581a.size();
    }

    public List<DeviceContext> n() {
        return this.f17581a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i11) {
        DeviceContext deviceContext = this.f17581a.get(i11);
        if (bVar.f17586a != null) {
            bVar.f17586a.setText(deviceContext.getDeviceAlias());
        }
        if (bVar.f17587b != null) {
            bVar.f17587b.setText(this.f17582b.getString(p.text_plug) + SSLClient.WHITE_SPACE + String.valueOf(i11 + 1));
        }
        bVar.f17588c.setOnTouchListener(new a(bVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(j.layout_multi_outlet_swap_row, viewGroup, false));
    }

    public void q(List<DeviceContext> list) {
        this.f17581a = list;
    }
}
