package com.tplink.iot.adapter.iotbulb;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BrightnessPresetAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f24369b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f24370c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24371a;

        a(int i11) {
            this.f24371a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrightnessPresetAdapter.this.f24369b.remove(this.f24371a);
            BrightnessPresetAdapter.this.notifyDataSetChanged();
            if (BrightnessPresetAdapter.this.f24370c != null) {
                BrightnessPresetAdapter.this.f24370c.db(BrightnessPresetAdapter.this.f24369b.size());
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrightnessPresetAdapter.this.o(50);
        }
    }

    class d extends RecyclerView.ViewHolder {
        public d(View view) {
            super(view);
        }
    }

    class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AppCompatSeekBar f24380c;

        public e(View view) {
            super(view);
            this.f24378a = (TextView) view.findViewById(R.id.tv_progress);
            this.f24379b = (ImageView) view.findViewById(R.id.iv_delete);
            this.f24380c = (AppCompatSeekBar) view.findViewById(R.id.seek_bar);
        }
    }

    public interface f {
        void db(int i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24369b.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return i11 == getItemCount() + (-1) ? R.layout.item_layout_bulb_brightness_preset_add : R.layout.item_layout_bulb_brightness_preset;
    }

    public void o(int i11) {
        if (this.f24369b.size() >= 5) {
            return;
        }
        this.f24369b.add(Integer.valueOf(i11));
        notifyDataSetChanged();
        f fVar = this.f24370c;
        if (fVar != null) {
            fVar.db(this.f24369b.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f24368a = recyclerView.getContext();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (!(viewHolder instanceof e)) {
            if (viewHolder instanceof d) {
                viewHolder.itemView.setVisibility(this.f24369b.size() == 5 ? 8 : 0);
                viewHolder.itemView.setOnClickListener(new c());
                return;
            }
            return;
        }
        e eVar = (e) viewHolder;
        Integer num = this.f24369b.get(i11);
        eVar.f24380c.setProgress(num.intValue());
        eVar.f24379b.setOnClickListener(new a(i11));
        eVar.f24378a.setText(String.format("%d%%", num));
        eVar.f24380c.setOnSeekBarChangeListener(new b(eVar, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == R.layout.item_layout_bulb_brightness_preset ? new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_layout_bulb_brightness_preset, viewGroup, false)) : new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_layout_bulb_brightness_preset_add, viewGroup, false));
    }

    public int p() {
        return this.f24369b.size();
    }

    public List<Integer> q() {
        return this.f24369b;
    }

    public void r(List<Integer> list) {
        this.f24369b.clear();
        if (list != null && !list.isEmpty()) {
            this.f24369b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void s(f fVar) {
        this.f24370c = fVar;
    }

    class b implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f24373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24374b;

        b(e eVar, int i11) {
            this.f24373a = eVar;
            this.f24374b = i11;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (i11 < 1) {
                seekBar.setProgress(1);
                i11 = 1;
            }
            this.f24373a.f24378a.setText(String.format("%d%%", Integer.valueOf(i11)));
            BrightnessPresetAdapter.this.f24369b.set(this.f24374b, Integer.valueOf(i11));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
