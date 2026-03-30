package com.tplink.libwidgetui.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import java.util.List;
import zc0.d;
import zc0.e;
import zc0.f;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceWidgetRecyclerviewAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f71456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<BaseALIoTDevice> f71457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f71458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f71459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71460e = -1;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f71461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ImageView f71462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f71463c;

        public ViewHolder(View view) {
            super(view);
            this.f71461a = (TextView) view.findViewById(d.tapo_device_widget_choose_name);
            this.f71462b = (ImageView) view.findViewById(d.tapo_device_widget_choose_icon);
            this.f71463c = (ImageView) view.findViewById(d.tapo_device_widget_choose_checkbox);
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewHolder f71464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f71465b;

        a(ViewHolder viewHolder, View view) {
            this.f71464a = viewHolder;
            this.f71465b = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z11;
            if (this.f71464a.getAdapterPosition() == DeviceWidgetRecyclerviewAdapter.this.f71460e) {
                DeviceWidgetRecyclerviewAdapter.this.f71460e = -1;
                z11 = false;
            } else {
                DeviceWidgetRecyclerviewAdapter.this.f71460e = this.f71464a.getAdapterPosition();
                z11 = true;
            }
            qb0.a.d("choose device list", "mPosition=" + DeviceWidgetRecyclerviewAdapter.this.f71460e);
            DeviceWidgetRecyclerviewAdapter.this.notifyDataSetChanged();
            if (DeviceWidgetRecyclerviewAdapter.this.f71458c != null) {
                b bVar = DeviceWidgetRecyclerviewAdapter.this.f71458c;
                View view2 = this.f71465b;
                bVar.a(view2, ((Integer) view2.getTag()).intValue(), z11);
            }
        }
    }

    public interface b {
        void a(View view, int i11, boolean z11);
    }

    public DeviceWidgetRecyclerviewAdapter(Context context, List<BaseALIoTDevice> list, b bVar) {
        this.f71456a = LayoutInflater.from(context);
        this.f71457b = list;
        this.f71458c = bVar;
        this.f71459d = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f71457b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i11) {
        if (i11 >= this.f71457b.size()) {
            return;
        }
        viewHolder.f71461a.setText(this.f71457b.get(i11).getDeviceName());
        qb0.a.d("choose device list", "devices.get(position).getDeviceName()=" + this.f71457b.get(i11).getDeviceName());
        qb0.a.d("choose device list", "position=" + i11);
        qb0.a.d("choose device list", "devices.get(position).icon=" + this.f71457b.get(i11).getDeviceType());
        if (this.f71457b.get(i11).isBulb()) {
            viewHolder.f71462b.setImageDrawable(new BitmapDrawable(this.f71459d.getResources(), ad0.b.a(this.f71457b.get(i11).getDeviceIdMD5(), this.f71459d)));
        } else if (this.f71457b.get(i11).isPlug() && (!(this.f71457b.get(i11) instanceof ALKasaDevice) || !((ALKasaDevice) this.f71457b.get(i11)).isKasaSwitchDimmer())) {
            viewHolder.f71462b.setImageDrawable(new BitmapDrawable(this.f71459d.getResources(), hd0.b.b(this.f71457b.get(i11).getDeviceIdMD5(), this.f71459d)));
        } else if (((this.f71457b.get(i11) instanceof ALKasaDevice) && ((ALKasaDevice) this.f71457b.get(i11)).isKasaSwitchDimmer()) || ((this.f71457b.get(i11) instanceof ALIoTDevice) && ((ALIoTDevice) this.f71457b.get(i11)).isTapoProtocolSwitch())) {
            viewHolder.f71462b.setImageDrawable(new BitmapDrawable(this.f71459d.getResources(), hd0.b.a(this.f71457b.get(i11).getDeviceIdMD5(), this.f71459d)));
        } else if (this.f71457b.get(i11).isCamera()) {
            viewHolder.f71462b.setImageDrawable(new BitmapDrawable(this.f71459d.getResources(), dd0.b.d(this.f71457b.get(i11).getDeviceIdMD5(), this.f71459d)));
        } else if (this.f71457b.get(i11).isTapoProtocolEnergy()) {
            viewHolder.f71462b.setImageDrawable(new BitmapDrawable(this.f71459d.getResources(), hd0.b.b(this.f71457b.get(i11).getDeviceIdMD5(), this.f71459d)));
        }
        if (viewHolder.getAdapterPosition() == this.f71460e) {
            qb0.a.d("choose device list", "position == mPosition" + i11);
            viewHolder.f71463c.setBackground(this.f71459d.getResources().getDrawable(f.radio_button_on));
        } else {
            qb0.a.d("choose device list", "position != mPosition" + i11);
            viewHolder.f71463c.setBackground(this.f71459d.getResources().getDrawable(f.radio_button_off));
        }
        viewHolder.itemView.setTag(Integer.valueOf(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = this.f71456a.inflate(e.tapo_device_widget_choose_item, (ViewGroup) null, false);
        ViewHolder viewHolder = new ViewHolder(viewInflate);
        viewInflate.setOnClickListener(new a(viewHolder, viewInflate));
        return viewHolder;
    }
}
