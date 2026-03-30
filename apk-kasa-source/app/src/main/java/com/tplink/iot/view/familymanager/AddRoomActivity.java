package com.tplink.iot.view.familymanager;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.tplink.iot.viewmodel.familymanager.RoomViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.LineBreakLayout;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import java.util.ArrayList;
import java.util.List;
import uo.n;

/* JADX INFO: loaded from: classes5.dex */
public class AddRoomActivity extends BaseActivity implements TextWatcher, LineBreakLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f49948a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f49949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f49950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RoomViewModel f49951d;

    @BindView
    TPRefreshableButton2 mAddRoomBtn;

    @BindView
    DrawableEditText mAddRoomEditText;

    @BindView
    LineBreakLayout mLineBreakLayout;

    class a implements Observer<RoomBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(RoomBean roomBean) {
            AddRoomActivity.this.hh(roomBean);
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            AddRoomActivity.this.mAddRoomBtn.h();
            f0.j();
            if (num.intValue() == 15009) {
                AddRoomActivity.this.ih();
            }
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddRoomActivity.this.finish();
        }
    }

    private void gh() {
        this.f49948a.add(getString(R.string.location_living_room));
        this.f49948a.add(getString(R.string.location_bedroom));
        this.f49948a.add(getString(R.string.location_hallway));
        this.f49948a.add(getString(R.string.location_kitchen));
        this.f49948a.add(getString(R.string.location_master_bedroom));
        this.f49948a.add(getString(R.string.location_office));
        this.f49948a.add(getString(R.string.location_study));
        this.mLineBreakLayout.setSingleSelectionLables(this.f49948a);
        this.mLineBreakLayout.setListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh(RoomBean roomBean) {
        this.mAddRoomBtn.h();
        f0.j();
        if (roomBean == null) {
            f0.A(this, R.string.operation_failed_try_again);
            return;
        }
        gotoActivity(AddDeviceActivity.class);
        n.i();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, new c()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void subscribeToViewModel() {
        this.f49951d.F().observe(this, new a());
        this.f49951d.D().observe(this, new b());
    }

    @OnClick
    void addRoom() {
        wb0.a.g(this);
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        if (familyDataManager.isRoomNameAlreadyExist(this.f49950c.toString())) {
            this.mAddRoomBtn.h();
            f0.C(this, getString(R.string.same_name_home_exist));
        } else if (familyDataManager.getCurFamily() != null) {
            f0.w(this);
            this.f49951d.M(familyDataManager.getCurFamily().getFamilyId(), null, this.f49950c.toString(), true);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = this.f49950c.toString().getBytes().length;
        if (length == 0) {
            this.mAddRoomBtn.setEnabled(false);
        } else {
            this.mAddRoomBtn.setEnabled(true);
            if (length > 64) {
                editable.delete(this.f49950c.length() - 1, this.f49950c.length());
                this.mAddRoomEditText.setText(editable);
                this.mAddRoomEditText.setSelection(editable.length());
            }
        }
        if (this.f49948a.contains(this.f49950c.toString())) {
            return;
        }
        this.mLineBreakLayout.d();
    }

    @Override // com.tplink.libbaseui.base.widget.LineBreakLayout.b
    public void e5() {
        List<String> selectedLables = this.mLineBreakLayout.getSelectedLables();
        this.f49949b = selectedLables;
        if (selectedLables == null || selectedLables.size() <= 0) {
            return;
        }
        this.mAddRoomEditText.setText(this.f49949b.get(0));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.add_room_activity);
        ButterKnife.a(this);
        setToolbarTitle(R.string.add_rooms);
        this.mAddRoomEditText.m();
        this.mAddRoomEditText.f(this);
        this.mAddRoomBtn.setEnabled(false);
        gh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f49951d = (RoomViewModel) ViewModelProviders.of(this).get(RoomViewModel.class);
        subscribeToViewModel();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f49950c = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
