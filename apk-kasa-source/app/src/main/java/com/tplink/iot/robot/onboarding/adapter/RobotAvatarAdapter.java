package com.tplink.iot.robot.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iot.IoTSettingAvatarAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RobotAvatarAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ot.a> f47617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f47618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f47619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumDeviceType f47620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f47622f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f47623a;

        a(int i11) {
            this.f47623a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RobotAvatarAdapter.this.r(this.f47623a);
            RobotAvatarAdapter.this.f47618b = this.f47623a;
            if (RobotAvatarAdapter.this.f47619c != null) {
                RobotAvatarAdapter.this.f47619c.x(this.f47623a);
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f47625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f47626b;

        public b(View view) {
            super(view);
            this.f47625a = (ImageView) view.findViewById(R.id.iv_avatar);
            this.f47626b = (ImageView) view.findViewById(R.id.iv_selected_flag);
        }
    }

    public interface c {
        void x(int i11);
    }

    public RobotAvatarAdapter(List<ot.a> list, EnumDeviceType enumDeviceType, String str, String str2) {
        this.f47617a = list;
        this.f47620d = enumDeviceType;
        this.f47621e = str;
        this.f47622f = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i11) {
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            this.f47617a.get(i12).c(false);
        }
        this.f47617a.get(i11).c(true);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ot.a> list = this.f47617a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        ot.a aVar = this.f47617a.get(i11);
        bVar.f47625a.setImageResource(IoTSettingAvatarAdapter.p(this.f47620d, aVar.a(), this.f47621e, this.f47622f));
        if (aVar.b()) {
            bVar.f47626b.setVisibility(0);
            this.f47618b = i11;
        } else {
            bVar.f47626b.setVisibility(8);
        }
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_setting_avatar, viewGroup, false));
    }

    public void s(c cVar) {
        this.f47619c = cVar;
    }
}
