package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.d;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDevicePickerAdapter extends RecyclerView.Adapter<DevicePickerListViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List<wd.a> f15232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Activity f15233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f15234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected View.OnClickListener f15235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f15236e;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wd.a f15237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15238b;

        a(wd.a aVar, int i11) {
            this.f15237a = aVar;
            this.f15238b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f15237a.f() == null || AbstractDevicePickerAdapter.this.p(this.f15237a.f())) {
                AbstractDevicePickerAdapter.this.f15232a.get(this.f15238b).v(true);
                AbstractDevicePickerAdapter abstractDevicePickerAdapter = AbstractDevicePickerAdapter.this;
                int i11 = abstractDevicePickerAdapter.f15234c;
                if (i11 >= 0 && i11 != this.f15238b) {
                    abstractDevicePickerAdapter.f15232a.get(i11).v(false);
                }
                AbstractDevicePickerAdapter.this.notifyDataSetChanged();
                AbstractDevicePickerAdapter abstractDevicePickerAdapter2 = AbstractDevicePickerAdapter.this;
                abstractDevicePickerAdapter2.f15234c = this.f15238b;
                View.OnClickListener onClickListener = abstractDevicePickerAdapter2.f15235d;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }
    }

    public AbstractDevicePickerAdapter(Activity activity, List<wd.a> list, String str) {
        this.f15234c = -1;
        this.f15233b = activity;
        this.f15232a = list;
        this.f15236e = str;
        this.f15234c = m();
    }

    private int m() {
        for (int i11 = 0; i11 < this.f15232a.size(); i11++) {
            wd.a aVar = this.f15232a.get(i11);
            if ((!TextUtils.isEmpty(this.f15236e) && aVar.f() != null && aVar.f().getDeviceId() != null && aVar.f().getDeviceId().equals(this.f15236e)) || ((aVar.k() != null && String.valueOf(aVar.k()).equals(this.f15236e)) || (aVar.i() != null && aVar.i().equals(this.f15236e)))) {
                aVar.v(true);
                this.f15236e = null;
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f15232a.size();
    }

    public int n() {
        return this.f15234c;
    }

    protected wd.a o() {
        int i11 = this.f15234c;
        if (i11 < 0 || this.f15232a.get(i11).f() == null) {
            return null;
        }
        return this.f15232a.get(this.f15234c);
    }

    protected boolean p(DeviceContext deviceContext) {
        return new d(deviceContext).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(DevicePickerListViewHolder devicePickerListViewHolder, int i11) {
        wd.a aVar = this.f15232a.get(i11);
        devicePickerListViewHolder.q().setText(aVar.e());
        t(devicePickerListViewHolder, aVar);
        devicePickerListViewHolder.n().setOnClickListener(new a(aVar, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public DevicePickerListViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new DevicePickerListViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_device_picker_item, viewGroup, false));
    }

    public void s(View.OnClickListener onClickListener) {
        this.f15235d = onClickListener;
    }

    abstract void t(DevicePickerListViewHolder devicePickerListViewHolder, wd.a aVar);
}
