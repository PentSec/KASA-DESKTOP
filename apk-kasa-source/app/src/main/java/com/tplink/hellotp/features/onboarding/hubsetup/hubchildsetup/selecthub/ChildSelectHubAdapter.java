package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.selecthub;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import hj.a;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ChildSelectHubAdapter extends RecyclerView.Adapter<ChildSelectHubViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f18941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceImageResolver f18942b;

    public ChildSelectHubAdapter(List<a> list, DeviceImageResolver deviceImageResolver) {
        this.f18941a = list;
        this.f18942b = deviceImageResolver;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18941a.size();
    }

    public a m(int i11) {
        return this.f18941a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ChildSelectHubViewHolder childSelectHubViewHolder, int i11) {
        a aVar = this.f18941a.get(i11);
        childSelectHubViewHolder.k(aVar, this.f18942b.a(aVar.b()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ChildSelectHubViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ChildSelectHubViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_child_select_hub, viewGroup, false));
    }
}
