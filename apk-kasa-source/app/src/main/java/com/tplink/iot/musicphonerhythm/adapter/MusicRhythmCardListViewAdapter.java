package com.tplink.iot.musicphonerhythm.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.e;
import com.airbnb.lottie.k;
import com.airbnb.lottie.l;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import o.e;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmCardListViewAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f46712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f46713b;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LottieAnimationView f46714a;

        class a implements k {

            /* JADX INFO: renamed from: com.tplink.iot.musicphonerhythm.adapter.MusicRhythmCardListViewAdapter$ViewHolder$a$a, reason: collision with other inner class name */
            class C0382a implements e<Integer[]> {
                C0382a() {
                }

                @Override // o.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Integer[] a(o.b<Integer[]> bVar) {
                    return new Integer[]{Integer.valueOf(Color.argb(BR.onLongClickListener, BR.viewHolder, 27, 255)), Integer.valueOf(Color.argb(255, 237, BR.markPointName, 255))};
                }
            }

            class b implements e<Integer[]> {
                b() {
                }

                @Override // o.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Integer[] a(o.b<Integer[]> bVar) {
                    return new Integer[]{Integer.valueOf(Color.argb(BR.liveTagVisible, 245, BR.onClickListener, BR.presenter)), Integer.valueOf(Color.argb(BR.viewHolder, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, BR.supportMap, BR.timeChangedListener))};
                }
            }

            class c implements e<Integer[]> {
                c() {
                }

                @Override // o.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Integer[] a(o.b<Integer[]> bVar) {
                    return new Integer[]{Integer.valueOf(Color.argb(BR.resolutionVisible, 62, BR.turnOnMFAClickListener, 242)), Integer.valueOf(Color.argb(255, 70, BR.visible, 255))};
                }
            }

            class d implements e<Integer[]> {
                d() {
                }

                @Override // o.e
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Integer[] a(o.b<Integer[]> bVar) {
                    return new Integer[]{Integer.valueOf(Color.argb(BR.resolutionVisible, 62, BR.turnOnMFAClickListener, 242)), Integer.valueOf(Color.argb(255, 70, BR.visible, 255))};
                }
            }

            a() {
            }

            @Override // com.airbnb.lottie.k
            @SuppressLint({"RestrictedApi"})
            public void a(com.airbnb.lottie.e eVar) {
                for (i.d dVar : ViewHolder.this.f46714a.t(new i.d("**"))) {
                    if (dVar.h("矩形备份 2", 1) || dVar.h("矩形备份 5", 1) || dVar.h("矩形备份 8", 1) || dVar.h("矩形备份 11", 1) || dVar.h("矩形备份 14", 1) || dVar.h("矩形备份 17", 1) || dVar.h("矩形备份 20", 1)) {
                        ViewHolder.this.f46714a.g(dVar, l.D, new C0382a());
                    } else if (dVar.h("矩形备份 3", 1) || dVar.h("矩形备份 6", 1) || dVar.h("矩形备份 9", 1) || dVar.h("矩形备份 12", 1) || dVar.h("矩形备份 15", 1) || dVar.h("矩形备份 18", 1) || dVar.h("矩形备份 21", 1)) {
                        ViewHolder.this.f46714a.g(dVar, l.D, new b());
                    } else if (dVar.h("矩形备份 4", 1) || dVar.h("矩形备份 7", 1) || dVar.h("矩形备份 10", 1) || dVar.h("矩形备份 13", 1) || dVar.h("矩形备份 16", 1) || dVar.h("矩形备份 19", 1)) {
                        ViewHolder.this.f46714a.g(dVar, l.D, new c());
                    } else {
                        ViewHolder.this.f46714a.g(dVar, l.D, new d());
                    }
                }
            }
        }

        public ViewHolder(View view) {
            super(view);
            this.f46714a = (LottieAnimationView) view.findViewById(R.id.lottie_animation_view);
        }

        private String k(String str) {
            str.hashCode();
            switch (str) {
                case "single_lamp":
                    return "music_rhythm_single_lamp_mode.json";
                case "light_flow":
                    return "music_rhythm_flowing_beam_mode.json";
                case "power_mode":
                    return "music_rhythm_power_mode.json";
                default:
                    return null;
            }
        }

        public void l(String str) {
            try {
                this.f46714a.setImageAssetsFolder("images/");
                com.airbnb.lottie.e eVarB = e.b.b(this.f46714a.getContext(), k(str));
                this.f46714a.h();
                this.f46714a.setProgress(0.0f);
                if (eVarB != null) {
                    this.f46714a.setComposition(eVarB);
                }
                this.f46714a.q();
                this.f46714a.setVisibility(0);
                this.f46714a.e(new a());
            } catch (Exception unused) {
                Log.e("lottie", "load local lottie anim error");
            }
        }
    }

    public MusicRhythmCardListViewAdapter(Context context, ArrayList<String> arrayList) {
        this.f46712a = LayoutInflater.from(context);
        this.f46713b = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f46713b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i11) {
        viewHolder.l(this.f46713b.get(i11));
        viewHolder.f46714a.p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        LayoutInflater.from(viewGroup.getContext());
        return new ViewHolder(this.f46712a.inflate(R.layout.item_music_rhythm_mode_card, viewGroup, false));
    }

    public void o(ArrayList<String> arrayList) {
        this.f46713b.clear();
        this.f46713b.addAll(arrayList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
    }
}
