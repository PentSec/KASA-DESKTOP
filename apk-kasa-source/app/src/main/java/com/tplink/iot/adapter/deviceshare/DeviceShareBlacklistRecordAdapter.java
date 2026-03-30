package com.tplink.iot.adapter.deviceshare;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.kasa_android.R;
import com.tplink.libcloud.bean.ShareBlacklistCacheBean;
import com.tplink.libtpcontrols.TPCircleMaskView;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareBlacklistRecordAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ShareBlacklistCacheBean> f23839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f23841c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShareBlacklistItemResult f23842a;

        a(ShareBlacklistItemResult shareBlacklistItemResult) {
            this.f23842a = shareBlacklistItemResult;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareBlacklistRecordAdapter.this.f23841c != null) {
                DeviceShareBlacklistRecordAdapter.this.f23841c.a(this.f23842a);
            }
        }
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TPCircleMaskView f23844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f23846c;

        public b(View view) {
            super(view);
            this.f23844a = (TPCircleMaskView) view.findViewById(R.id.img_icon);
            this.f23845b = (TextView) view.findViewById(R.id.tv_nickname);
            this.f23846c = (TextView) view.findViewById(R.id.tv_email);
        }
    }

    public interface c {
        void a(ShareBlacklistItemResult shareBlacklistItemResult);
    }

    public DeviceShareBlacklistRecordAdapter(Activity activity, List<ShareBlacklistCacheBean> list) {
        this.f23840b = activity;
        this.f23839a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ShareBlacklistCacheBean> list = this.f23839a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        ShareBlacklistCacheBean shareBlacklistCacheBean = this.f23839a.get(i11);
        bVar.f23844a.setImageUrl(shareBlacklistCacheBean.getAvatarUrl());
        bVar.f23845b.setText(shareBlacklistCacheBean.getNickname());
        bVar.f23846c.setText(shareBlacklistCacheBean.getEmail());
        bVar.itemView.setOnClickListener(new a(shareBlacklistCacheBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device_share_blacklist_record, viewGroup, false));
    }

    public void p(c cVar) {
        this.f23841c = cVar;
    }
}
