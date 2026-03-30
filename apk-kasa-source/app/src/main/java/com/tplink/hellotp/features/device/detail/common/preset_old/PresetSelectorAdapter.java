package com.tplink.hellotp.features.device.detail.common.preset_old;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.adapter.SimpleSwappingHolder;
import com.tplink.hellotp.util.r;
import java.util.List;
import u7.i;
import wn.c;

/* JADX INFO: loaded from: classes3.dex */
public class PresetSelectorAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f13497f = "PresetSelectorAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f13499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<PresetSelectorItemViewModel> f13500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private wn.a f13501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f13502e;

    public class ViewHolder extends SimpleSwappingHolder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private wn.a f13503f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private View f13504g;

        public ViewHolder(View view, wn.a aVar) {
            super(view, aVar);
            this.f13503f = aVar;
            this.f13504g = view.findViewById(i.edit_selector);
        }

        @Override // com.tplink.hellotp.ui.adapter.SimpleSwappingHolder, wn.b
        public void j(boolean z11) {
            ((PresetSelectorItemView) this.itemView).setItemSelected(z11);
        }

        public void o(View view) {
            int adapterPosition = getAdapterPosition();
            try {
                this.f13503f.c();
                PresetSelectorAdapter.this.x();
                ((PresetSelectorItemViewModel) PresetSelectorAdapter.this.f13500c.get(adapterPosition)).j(Boolean.TRUE);
                this.f13503f.j(this, true);
                ((PresetSelectorItemView) view).setItemSelected(true);
                PresetSelectorAdapter.this.notifyDataSetChanged();
            } catch (Exception e11) {
                r.b(PresetSelectorAdapter.f13497f, r.d(e11));
            }
        }

        public void p(View.OnClickListener onClickListener) {
            View view = this.f13504g;
            if (view != null) {
                view.setOnClickListener(onClickListener);
            }
        }
    }

    public PresetSelectorAdapter(Context context, List<PresetSelectorItemViewModel> list, int i11) {
        this.f13499b = context;
        this.f13500c = list;
        this.f13498a = i11;
        c cVar = new c();
        this.f13501d = cVar;
        cVar.h(true);
    }

    private boolean r(ViewGroup viewGroup, View view) {
        int height = viewGroup.getHeight();
        view.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight() * getItemCount() < height;
    }

    private void v(View view, View view2) {
        int height = view.getHeight();
        if (getItemCount() > 0) {
            view2.getLayoutParams().height = (height / getItemCount()) - 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        List<Integer> listD = this.f13501d.d();
        for (int i11 = 0; i11 < this.f13500c.size(); i11++) {
            PresetSelectorItemViewModel presetSelectorItemViewModel = this.f13500c.get(i11);
            if (listD.contains(Integer.valueOf(i11))) {
                presetSelectorItemViewModel.j(Boolean.TRUE);
            } else {
                presetSelectorItemViewModel.j(Boolean.FALSE);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<PresetSelectorItemViewModel> list = this.f13500c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<PresetSelectorItemViewModel> p() {
        return this.f13500c;
    }

    @Nullable
    public PresetSelectorItemViewModel q() {
        List<Integer> listD = this.f13501d.d();
        if (listD.isEmpty()) {
            return null;
        }
        try {
            return this.f13500c.get(listD.get(0).intValue());
        } catch (IndexOutOfBoundsException e11) {
            r.b(f13497f, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i11) {
        try {
            PresetSelectorItemView presetSelectorItemView = (PresetSelectorItemView) viewHolder.itemView;
            PresetSelectorItemViewModel presetSelectorItemViewModel = this.f13500c.get(i11);
            presetSelectorItemView.a(presetSelectorItemViewModel);
            viewHolder.f13503f.i(i11, 0L, presetSelectorItemViewModel.h().booleanValue());
            viewHolder.p(this.f13502e);
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.b(f13497f, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(this.f13499b).inflate(this.f13498a, viewGroup, false);
        if (r(viewGroup, viewInflate)) {
            v(viewGroup, viewInflate);
        }
        return new ViewHolder(viewInflate, this.f13501d);
    }

    public void u(View.OnClickListener onClickListener) {
        this.f13502e = onClickListener;
    }

    public void w(List<PresetSelectorItemViewModel> list) {
        this.f13500c = list;
    }
}
