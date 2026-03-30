package com.tplink.iot.adapter.iotplug;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.SelectLocationBean;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PlugSettingLocationAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SelectLocationBean> f24396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f24397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24398c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24399a;

        a(int i11) {
            this.f24399a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlugSettingLocationAdapter.this.f24397b != null) {
                PlugSettingLocationAdapter.this.f24397b.K7(this, this.f24399a);
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f24401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f24402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f24403c;

        public b(View view) {
            super(view);
            this.f24401a = (TextView) view.findViewById(R.id.tv_location);
            this.f24402b = (TextView) view.findViewById(R.id.tv_location_custom_name);
            this.f24403c = (ImageView) view.findViewById(R.id.cb_location);
        }
    }

    public interface c {
        void K7(View.OnClickListener onClickListener, int i11);
    }

    public PlugSettingLocationAdapter(List<SelectLocationBean> list) {
        this.f24396a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SelectLocationBean> list = this.f24396a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String n() {
        return this.f24398c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        SelectLocationBean selectLocationBean = this.f24396a.get(i11);
        bVar.f24401a.setText(EnumDeviceNicknameType.fromType(selectLocationBean.getLocation()));
        bVar.f24403c.setSelected(selectLocationBean.isSelect());
        if (i11 == getItemCount() - 1 && selectLocationBean.isSelect() && !TextUtils.isEmpty(this.f24398c)) {
            bVar.f24402b.setVisibility(0);
            bVar.f24402b.setText(this.f24398c);
        } else {
            bVar.f24402b.setVisibility(8);
            bVar.f24402b.setText("");
        }
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_setting_location, viewGroup, false));
    }

    public void q(int i11) {
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            this.f24396a.get(i12).setSelect(false);
        }
        this.f24396a.get(i11).setSelect(true);
        notifyDataSetChanged();
    }

    public void r(String str) {
        this.f24398c = str;
    }

    public void s(c cVar) {
        this.f24397b = cVar;
    }
}
