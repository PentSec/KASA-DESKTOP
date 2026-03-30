package com.tplink.iot.adapter.patrol;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import bf0.a;
import com.bumptech.glide.c;
import com.tplink.iot.databinding.ItemPatrolMarkPointBinding;
import com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionEditActivity;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import df0.g;
import g80.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import r10.d;

/* JADX INFO: loaded from: classes4.dex */
public class MarkPositionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f24475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<MarkPointInfo> f24476c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PatrolModeViewModel f24477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ColorDrawable f24478e;

    /* JADX INFO: Access modifiers changed from: protected */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static ObservableBoolean f24479f = new ObservableBoolean(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ItemPatrolMarkPointBinding f24480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ObservableBoolean f24481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ObservableField<String> f24482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ObservableField<String> f24483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ObservableField<String> f24484e;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.f24481b = new ObservableBoolean(false);
            this.f24482c = new ObservableField<>();
            this.f24483d = new ObservableField<>();
            this.f24484e = new ObservableField<>();
            ItemPatrolMarkPointBinding itemPatrolMarkPointBinding = (ItemPatrolMarkPointBinding) DataBindingUtil.bind(view);
            this.f24480a = itemPatrolMarkPointBinding;
            if (itemPatrolMarkPointBinding != null) {
                itemPatrolMarkPointBinding.d(this.f24481b);
                this.f24480a.i(f24479f);
                this.f24480a.e(this.f24483d);
                this.f24480a.h(this.f24482c);
            }
        }
    }

    public MarkPositionAdapter(String str, Context context, PatrolModeViewModel patrolModeViewModel) {
        this.f24474a = str;
        this.f24475b = context;
        this.f24477d = patrolModeViewModel;
        ViewHolder.f24479f.set(false);
        this.f24478e = new ColorDrawable(context.getResources().getColor(R.color.black));
    }

    private void s(RecyclerView.ViewHolder viewHolder, int i11) {
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        final MarkPointInfo markPointInfo = this.f24476c.get(i11);
        if (markPointInfo == null || markPointInfo.getIndex() == null || markPointInfo.getId() == null) {
            return;
        }
        int i12 = Integer.parseInt(markPointInfo.getIndex());
        viewHolder2.f24480a.f36472e.setText(String.valueOf(i11 + 1));
        viewHolder2.f24484e.set(markPointInfo.getId());
        if (markPointInfo.getEnabled() == null || !OptionSwitch.isOn(markPointInfo.getEnabled())) {
            viewHolder2.f24481b.set(false);
            viewHolder2.f24482c.set(this.f24475b.getResources().getString(R.string.default_viewpoint_name, Integer.valueOf(i12)));
            c.u(this.f24475b).r(this.f24478e).I0(viewHolder2.f24480a.f36468a);
            viewHolder2.f24480a.f36469b.setVisibility(0);
        } else {
            viewHolder2.f24482c.set(markPointInfo.getName());
            viewHolder2.f24481b.set(true);
            String waitTime = markPointInfo.getWaitTime();
            Objects.requireNonNull(waitTime);
            viewHolder2.f24483d.set(this.f24475b.getResources().getString(R.string.viewpoint_wait_time, String.valueOf(Integer.parseInt(waitTime) / 60000)));
            if (markPointInfo.getId() != null && !TextUtils.isEmpty(markPointInfo.getId())) {
                String strP0 = d.H0().p0(this.f24474a, Integer.parseInt(markPointInfo.getId()));
                if (TextUtils.isEmpty(strP0)) {
                    c.u(this.f24475b).r(this.f24478e).I0(viewHolder2.f24480a.f36468a);
                    viewHolder2.f24480a.f36469b.setVisibility(0);
                } else {
                    vo.d.c(this.f24475b, strP0).o0(a.a()).G(new g() { // from class: op.a
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f84263a.t(viewHolder2, (Bitmap) obj);
                        }
                    }).L0();
                }
            }
        }
        viewHolder2.f24480a.f(new View.OnClickListener() { // from class: op.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84265a.u(markPointInfo, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(ViewHolder viewHolder, Bitmap bitmap) throws Exception {
        if (bitmap == null || !viewHolder.f24481b.get()) {
            return;
        }
        c.u(this.f24475b).q(bitmap).I0(viewHolder.f24480a.f36468a);
        viewHolder.f24480a.f36469b.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(MarkPointInfo markPointInfo, View view) {
        if (i.j(this.f24477d.f61349g)) {
            this.f24477d.f61350i.postValue(this.f24475b.getString(R.string.can_not_add_viewpoint_note));
        } else {
            MarkPositionEditActivity.ih(this.f24475b, this.f24474a, Integer.parseInt(markPointInfo.getIndex()), false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24476c.size();
    }

    public void o() {
        ViewHolder.f24479f.set(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        s(viewHolder, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_patrol_mark_point, viewGroup, false));
    }

    public void p(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder == null || viewHolder2 == null) {
            return;
        }
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        int bindingAdapterPosition2 = viewHolder2.getBindingAdapterPosition();
        int i11 = bindingAdapterPosition + 1;
        int i12 = bindingAdapterPosition2 + 1;
        MarkPointInfo markPointInfo = this.f24476c.get(bindingAdapterPosition);
        MarkPointInfo markPointInfo2 = this.f24476c.get(bindingAdapterPosition2);
        if (markPointInfo != null) {
            String str = i12 + "";
            markPointInfo.setIndex(str);
            ((ViewHolder) viewHolder).f24480a.f36472e.setText(str);
        }
        if (markPointInfo2 != null) {
            String str2 = i11 + "";
            markPointInfo2.setIndex(str2);
            ((ViewHolder) viewHolder2).f24480a.f36472e.setText(str2);
        }
        this.f24476c.set(bindingAdapterPosition, markPointInfo2);
        this.f24476c.set(bindingAdapterPosition2, markPointInfo);
        notifyItemMoved(bindingAdapterPosition, bindingAdapterPosition2);
    }

    public void q() {
        ViewHolder.f24479f.set(false);
    }

    public List<String> r() {
        ArrayList arrayList = new ArrayList();
        for (MarkPointInfo markPointInfo : this.f24476c) {
            if (OptionSwitch.ON.getRaw().equals(markPointInfo.getEnabled())) {
                arrayList.add(markPointInfo.getId());
            }
        }
        while (arrayList.size() < 8) {
            arrayList.add("0");
        }
        return arrayList;
    }

    public void v() {
        this.f24476c.clear();
        List<MarkPointInfo> listC = this.f24477d.C();
        if (listC == null || listC.isEmpty()) {
            return;
        }
        this.f24476c.clear();
        for (MarkPointInfo markPointInfo : listC) {
            if (markPointInfo.getEnabled() != null && OptionSwitch.isOn(markPointInfo.getEnabled())) {
                this.f24476c.add(new MarkPointInfo(markPointInfo));
            }
        }
        notifyDataSetChanged();
    }
}
