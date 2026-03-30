package com.tplink.iot.adapter.deviceshare;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.TPCircleMaskView;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareBlacklistAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ShareBlacklistItemResult> f23830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f23832c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShareBlacklistItemResult f23833a;

        a(ShareBlacklistItemResult shareBlacklistItemResult) {
            this.f23833a = shareBlacklistItemResult;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareBlacklistAdapter.this.f23832c != null) {
                DeviceShareBlacklistAdapter.this.f23832c.C8(this.f23833a);
            }
        }
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TPCircleMaskView f23835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f23837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f23838d;

        public b(View view) {
            super(view);
            this.f23835a = (TPCircleMaskView) view.findViewById(R.id.img_icon);
            this.f23836b = (TextView) view.findViewById(R.id.tv_nickname);
            this.f23837c = (TextView) view.findViewById(R.id.tv_email);
            this.f23838d = (ImageView) view.findViewById(R.id.iv_delete);
        }
    }

    public interface c {
        void C8(ShareBlacklistItemResult shareBlacklistItemResult);
    }

    public DeviceShareBlacklistAdapter(Activity activity, List<ShareBlacklistItemResult> list) {
        this.f23831b = activity;
        this.f23830a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ShareBlacklistItemResult> list = this.f23830a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        ShareBlacklistItemResult shareBlacklistItemResult = this.f23830a.get(i11);
        bVar.f23835a.setImageUrl(shareBlacklistItemResult.getAvatarUrl());
        bVar.f23836b.setText(shareBlacklistItemResult.getNickname());
        bVar.f23837c.setText(shareBlacklistItemResult.getEmail());
        bVar.f23838d.setOnClickListener(new a(shareBlacklistItemResult));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device_share_blacklist, viewGroup, false));
    }

    public void p(List<ShareBlacklistItemResult> list) {
        this.f23830a = list;
        notifyDataSetChanged();
    }

    public void q(c cVar) {
        this.f23832c = cVar;
    }
}
