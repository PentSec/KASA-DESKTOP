package com.tplink.iot.adapter.smart;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.request.g;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.kasasmart.model.KasaSmartActionTemplateBean;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import com.tplink.iot.model.smart.SmartTemplateEntityBean;
import com.tplink.iot.model.smart.SmartTemplateTitleBean;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTemplateAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SmartTemplateBaseBean> f24757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f24758b;

    private abstract class a extends RecyclerView.ViewHolder {
        a(View view) {
            super(view);
        }

        public abstract void k(SmartTemplateBaseBean smartTemplateBaseBean, int i11);
    }

    public interface b {
        void i0(int i11);
    }

    private class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f24760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f24761c;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f24763a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ SmartTemplate f24764b;

            a(int i11, SmartTemplate smartTemplate) {
                this.f24763a = i11;
                this.f24764b = smartTemplate;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SmartTemplateAdapter.this.f24758b != null) {
                    SmartTemplateAdapter.this.f24758b.i0(this.f24763a - (this.f24764b.getTriggerSetting().isManual() ? 1 : 2));
                }
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f24766a;

            b(int i11) {
                this.f24766a = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SmartTemplateAdapter.this.f24758b != null) {
                    SmartTemplateAdapter.this.f24758b.i0(this.f24766a - 2);
                }
            }
        }

        c(View view) {
            super(view);
            this.f24761c = (TextView) view.findViewById(R.id.tv_smart_template_name);
            this.f24760b = (ImageView) view.findViewById(R.id.iv_featured_action_item);
        }

        private void l(@NonNull KasaSmartActionTemplateBean kasaSmartActionTemplateBean, int i11) {
            this.f24760b.setImageResource(kasaSmartActionTemplateBean.getIconId());
            this.f24761c.setText(kasaSmartActionTemplateBean.getTitleId());
            this.f24760b.setOnClickListener(new b(i11));
        }

        private void m(@NonNull SmartTemplateEntityBean smartTemplateEntityBean, int i11) {
            SmartTemplate entity = smartTemplateEntityBean.getEntity();
            this.f24761c.setText(entity.getName());
            com.bumptech.glide.c.u(this.f24760b.getContext()).v(entity.getTitleImgUrl()).d(new g().g0(R.mipmap.smart_bg_shadow).n(R.mipmap.smart_bg_shadow).j(h.f2867d)).I0(this.f24760b);
            this.f24760b.setOnClickListener(new a(i11, entity));
        }

        @Override // com.tplink.iot.adapter.smart.SmartTemplateAdapter.a
        public void k(SmartTemplateBaseBean smartTemplateBaseBean, int i11) {
            if (smartTemplateBaseBean instanceof SmartTemplateEntityBean) {
                m((SmartTemplateEntityBean) smartTemplateBaseBean, i11);
            } else if (smartTemplateBaseBean instanceof KasaSmartActionTemplateBean) {
                l((KasaSmartActionTemplateBean) smartTemplateBaseBean, i11);
            }
        }
    }

    private class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f24768b;

        d(View view) {
            super(view);
            this.f24768b = (TextView) view.findViewById(R.id.tv_smart_template_type_name);
        }

        @Override // com.tplink.iot.adapter.smart.SmartTemplateAdapter.a
        public void k(SmartTemplateBaseBean smartTemplateBaseBean, int i11) {
            this.f24768b.setText(((SmartTemplateTitleBean) smartTemplateBaseBean).getTitle());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SmartTemplateBaseBean> list = this.f24757a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24757a.get(i11).getType();
    }

    public void n(b bVar) {
        this.f24758b = bVar;
    }

    public void o(List<SmartTemplateBaseBean> list) {
        this.f24757a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((a) viewHolder).k(this.f24757a.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_template_title, viewGroup, false)) : new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_template_card, viewGroup, false));
    }
}
