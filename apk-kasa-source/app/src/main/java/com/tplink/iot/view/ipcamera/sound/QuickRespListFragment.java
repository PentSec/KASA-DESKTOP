package com.tplink.iot.view.ipcamera.sound;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.QuickRespListAdapter;
import com.tplink.iot.databinding.FragmentCustomSoundListBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.List;
import x40.c;

/* JADX INFO: loaded from: classes5.dex */
public class QuickRespListFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentCustomSoundListBinding f54878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f54879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickRespViewModel f54880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QuickRespListAdapter f54881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemTouchHelper f54882g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ItemTouchHelper.Callback f54883i = new a();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(p20.a aVar) {
        if (c.a((Boolean) aVar.a())) {
            this.f54878c.f32541a.b();
        } else {
            this.f54878c.f32541a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(p20.a aVar) {
        if (c.a((Boolean) aVar.a())) {
            TSnackbar.C(this, getString(R.string.general_failed), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(p20.a aVar) {
        if (aVar == null || !c.a((Boolean) aVar.a())) {
            return;
        }
        this.f54878c.f32544d.setMessage(getResources().getString(R.string.quick_response_up_to_limit_tip, this.f54880e.f0().getUsrDefAudioMaxNum()));
        this.f54878c.f32544d.f(3000);
    }

    private void initView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.f54881f = new QuickRespListAdapter(requireActivity(), this.f54880e);
        this.f54878c.f32543c.setLayoutManager(linearLayoutManager);
        this.f54878c.f32543c.setAdapter(this.f54881f);
        this.f54878c.f32545e.setOnClickListener(this);
        this.f54878c.f32546f.setOnClickListener(this);
        this.f54878c.f32547g.setOnClickListener(this);
        this.f54878c.f32548i.setOnClickListener(this);
        this.f54882g = new ItemTouchHelper(this.f54883i);
    }

    private void qd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f54879d = arguments.getString("device_id_md5");
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        String str = this.f54879d;
        if (str == null) {
            str = "";
        }
        QuickRespViewModel quickRespViewModel = (QuickRespViewModel) ViewModelProviders.of(fragmentActivityRequireActivity, new CameraViewModelFactory(fragmentActivityRequireActivity2, str)).get(QuickRespViewModel.class);
        this.f54880e = quickRespViewModel;
        quickRespViewModel.h0();
    }

    private void rd() {
        this.f54880e.f59362r.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83682a.sd((Boolean) obj);
            }
        });
        this.f54880e.f59352f.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83683a.td((p20.a) obj);
            }
        });
        this.f54880e.f59350d.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83684a.ud((List) obj);
            }
        });
        this.f54880e.f59357o.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83685a.yd((Boolean) obj);
            }
        });
        this.f54880e.f59356k.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83686a.Ad((p20.a) obj);
            }
        });
        this.f54880e.f59351e.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83687a.Cd((p20.a) obj);
            }
        });
        this.f54880e.f59365w.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83688a.Dd((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(Boolean bool) {
        if (!c.a(bool)) {
            this.f54878c.f32547g.setVisibility(0);
            this.f54878c.f32548i.setVisibility(8);
            this.f54878c.f32545e.setVisibility(0);
            this.f54878c.f32546f.setVisibility(8);
            this.f54878c.f32549k.setText(R.string.common_edit);
            this.f54882g.attachToRecyclerView(null);
            this.f54881f.x();
            return;
        }
        this.f54878c.f32547g.setVisibility(8);
        this.f54878c.f32548i.setVisibility(0);
        this.f54878c.f32548i.setAlpha(0.5f);
        this.f54878c.f32548i.setClickable(false);
        this.f54878c.f32545e.setVisibility(8);
        this.f54878c.f32546f.setVisibility(0);
        this.f54878c.f32549k.setText(R.string.patrol_position_recorder);
        this.f54882g.attachToRecyclerView(this.f54878c.f32543c);
        this.f54881f.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(p20.a aVar) {
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(getContext(), str, 0).show();
        this.f54880e.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(List list) {
        this.f54881f.F(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(Boolean bool) {
        this.f54881f.G(bool.booleanValue());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_back /* 2131368973 */:
                CustomSoundActivity customSoundActivity = (CustomSoundActivity) getActivity();
                if (customSoundActivity != null) {
                    customSoundActivity.onBackPressed();
                }
                break;
            case R.id.tv_cancel /* 2131369025 */:
                this.f54880e.b0();
                this.f54881f.F(this.f54880e.f59350d.getValue());
                break;
            case R.id.tv_edit /* 2131369241 */:
                this.f54880e.a0();
                break;
            case R.id.tv_save /* 2131369910 */:
                this.f54880e.S0(this.f54881f.y());
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        qd();
        this.f54878c = (FragmentCustomSoundListBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_custom_sound_list, viewGroup, false);
        initView();
        rd();
        return this.f54878c.getRoot();
    }

    class a extends ItemTouchHelper.Callback {
        a() {
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            viewHolder.itemView.setScaleX(1.0f);
            viewHolder.itemView.setScaleY(1.0f);
            viewHolder.itemView.setTranslationZ(0.0f);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getMoveThreshold(@NonNull RecyclerView.ViewHolder viewHolder) {
            return 0.8f;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            QuickRespListFragment.this.f54881f.w(viewHolder.getBindingAdapterPosition(), viewHolder2.getBindingAdapterPosition());
            if (QuickRespListFragment.this.f54880e.W(QuickRespListFragment.this.f54881f.y())) {
                QuickRespListFragment.this.f54878c.f32548i.setAlpha(1.0f);
                QuickRespListFragment.this.f54878c.f32548i.setClickable(true);
            } else {
                QuickRespListFragment.this.f54878c.f32548i.setAlpha(0.5f);
                QuickRespListFragment.this.f54878c.f32548i.setClickable(false);
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i11) {
            super.onSelectedChanged(viewHolder, i11);
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.1f);
                viewHolder.itemView.setScaleY(1.1f);
                viewHolder.itemView.setTranslationZ(10.0f);
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        }
    }
}
