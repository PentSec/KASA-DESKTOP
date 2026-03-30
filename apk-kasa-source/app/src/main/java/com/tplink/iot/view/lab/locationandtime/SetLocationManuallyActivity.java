package com.tplink.iot.view.lab.locationandtime;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplinkra.iot.authentication.model.Location;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.r;

/* JADX INFO: compiled from: SetLocationManuallyActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016R\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0016\u0010!\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001aR\u001b\u0010'\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/tplink/iot/view/lab/locationandtime/SetLocationManuallyActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "lh", "nh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "a", "Landroid/view/MenuItem;", "mMenuSave", "Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "b", "Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "etLat", "c", "etLon", "", "d", "D", "originalLat", "e", "originalLon", "f", "mLat", "g", "mLon", "Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "i", "Lpf0/f;", "mh", "()Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SetLocationManuallyActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MenuItem mMenuSave;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DrawableEditText etLat;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private DrawableEditText etLon;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f55339k = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private double originalLat;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private double mLat = this.originalLat;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private double originalLon;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private double mLon = this.originalLon;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LocationAndTimeViewModel>() { // from class: com.tplink.iot.view.lab.locationandtime.SetLocationManuallyActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LocationAndTimeViewModel invoke() {
            return (LocationAndTimeViewModel) new ViewModelProvider(this.this$0).get(LocationAndTimeViewModel.class);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final void lh() {
        MenuItem menuItem = this.mMenuSave;
        if (menuItem == null) {
            kotlin.jvm.internal.j.y("mMenuSave");
            menuItem = null;
        }
        boolean z11 = true;
        if (this.mLon == this.originalLon) {
            if (this.mLat == this.originalLat) {
                z11 = false;
            }
        }
        menuItem.setEnabled(z11);
    }

    private final void nh() {
        Location locationV = mh().v();
        if (locationV != null) {
            Double latitude = locationV.getLatitude();
            kotlin.jvm.internal.j.g(latitude, "it.latitude");
            this.originalLat = latitude.doubleValue();
            Double longitude = locationV.getLongitude();
            kotlin.jvm.internal.j.g(longitude, "it.longitude");
            this.originalLon = longitude.doubleValue();
            DrawableEditText drawableEditText = this.etLat;
            DrawableEditText drawableEditText2 = null;
            if (drawableEditText == null) {
                kotlin.jvm.internal.j.y("etLat");
                drawableEditText = null;
            }
            drawableEditText.setText(String.valueOf(locationV.getLatitude()));
            DrawableEditText drawableEditText3 = this.etLon;
            if (drawableEditText3 == null) {
                kotlin.jvm.internal.j.y("etLon");
            } else {
                drawableEditText2 = drawableEditText3;
            }
            drawableEditText2.setText(String.valueOf(locationV.getLongitude()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LocationAndTimeViewModel mh() {
        return (LocationAndTimeViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_set_location_manually);
        setToolbarTitle(R.string.onBoarding_set_location_title);
        View viewFindViewById = findViewById(R.id.et_latitude);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.et_latitude)");
        this.etLat = (DrawableEditText) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.et_longitude);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.et_longitude)");
        this.etLon = (DrawableEditText) viewFindViewById2;
        DrawableEditText drawableEditText = this.etLat;
        DrawableEditText drawableEditText2 = null;
        if (drawableEditText == null) {
            kotlin.jvm.internal.j.y("etLat");
            drawableEditText = null;
        }
        drawableEditText.f(new a());
        DrawableEditText drawableEditText3 = this.etLon;
        if (drawableEditText3 == null) {
            kotlin.jvm.internal.j.y("etLon");
        } else {
            drawableEditText2 = drawableEditText3;
        }
        drawableEditText2.f(new b());
        MutableLiveData<r10.b<Boolean>> mutableLiveDataA = mh().A();
        final yf0.l<r10.b<Boolean>, pf0.j> lVar = new yf0.l<r10.b<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.lab.locationandtime.SetLocationManuallyActivity.onCreate.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(r10.b<Boolean> bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(r10.b<Boolean> bVar) {
                Boolean boolA;
                if (bVar == null || (boolA = bVar.a()) == null) {
                    return;
                }
                SetLocationManuallyActivity setLocationManuallyActivity = SetLocationManuallyActivity.this;
                if (!boolA.booleanValue()) {
                    f0.A(setLocationManuallyActivity, R.string.common_operation_failed);
                } else {
                    f0.j();
                    setLocationManuallyActivity.finish();
                }
            }
        };
        mutableLiveDataA.observe(this, new Observer() { // from class: com.tplink.iot.view.lab.locationandtime.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SetLocationManuallyActivity.oh(lVar, obj);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        kotlin.jvm.internal.j.g(menuItemFindItem, "menu.findItem(R.id.common_save)");
        this.mMenuSave = menuItemFindItem;
        nh();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            f0.w(this);
            LocationAndTimeViewModel locationAndTimeViewModelMh = mh();
            DrawableEditText drawableEditText = this.etLat;
            DrawableEditText drawableEditText2 = null;
            if (drawableEditText == null) {
                kotlin.jvm.internal.j.y("etLat");
                drawableEditText = null;
            }
            double d11 = Double.parseDouble(drawableEditText.getText().toString());
            DrawableEditText drawableEditText3 = this.etLon;
            if (drawableEditText3 == null) {
                kotlin.jvm.internal.j.y("etLon");
            } else {
                drawableEditText2 = drawableEditText3;
            }
            locationAndTimeViewModelMh.H(d11, Double.parseDouble(drawableEditText2.getText().toString()));
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: compiled from: SetLocationManuallyActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/lab/locationandtime/SetLocationManuallyActivity$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Double dI = r.i(String.valueOf(editable));
            DrawableEditText drawableEditText = null;
            if (dI == null) {
                MenuItem menuItem = SetLocationManuallyActivity.this.mMenuSave;
                if (menuItem == null) {
                    kotlin.jvm.internal.j.y("mMenuSave");
                    menuItem = null;
                }
                menuItem.setEnabled(false);
                DrawableEditText drawableEditText2 = SetLocationManuallyActivity.this.etLat;
                if (drawableEditText2 == null) {
                    kotlin.jvm.internal.j.y("etLat");
                } else {
                    drawableEditText = drawableEditText2;
                }
                drawableEditText.setErrorText("");
                return;
            }
            if (dI.doubleValue() >= -90.0d && dI.doubleValue() <= 90.0d) {
                SetLocationManuallyActivity.this.mLat = dI.doubleValue();
                DrawableEditText drawableEditText3 = SetLocationManuallyActivity.this.etLat;
                if (drawableEditText3 == null) {
                    kotlin.jvm.internal.j.y("etLat");
                } else {
                    drawableEditText = drawableEditText3;
                }
                drawableEditText.setErrorText("");
                SetLocationManuallyActivity.this.lh();
                return;
            }
            MenuItem menuItem2 = SetLocationManuallyActivity.this.mMenuSave;
            if (menuItem2 == null) {
                kotlin.jvm.internal.j.y("mMenuSave");
                menuItem2 = null;
            }
            menuItem2.setEnabled(false);
            DrawableEditText drawableEditText4 = SetLocationManuallyActivity.this.etLat;
            if (drawableEditText4 == null) {
                kotlin.jvm.internal.j.y("etLat");
            } else {
                drawableEditText = drawableEditText4;
            }
            drawableEditText.setErrorText(R.string.latitude_invalid_warning);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: SetLocationManuallyActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/lab/locationandtime/SetLocationManuallyActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Double dI = r.i(String.valueOf(editable));
            DrawableEditText drawableEditText = null;
            if (dI == null) {
                MenuItem menuItem = SetLocationManuallyActivity.this.mMenuSave;
                if (menuItem == null) {
                    kotlin.jvm.internal.j.y("mMenuSave");
                    menuItem = null;
                }
                menuItem.setEnabled(false);
                DrawableEditText drawableEditText2 = SetLocationManuallyActivity.this.etLon;
                if (drawableEditText2 == null) {
                    kotlin.jvm.internal.j.y("etLon");
                } else {
                    drawableEditText = drawableEditText2;
                }
                drawableEditText.setErrorText("");
                return;
            }
            if (dI.doubleValue() >= -180.0d && dI.doubleValue() <= 180.0d) {
                SetLocationManuallyActivity.this.mLon = dI.doubleValue();
                DrawableEditText drawableEditText3 = SetLocationManuallyActivity.this.etLon;
                if (drawableEditText3 == null) {
                    kotlin.jvm.internal.j.y("etLon");
                } else {
                    drawableEditText = drawableEditText3;
                }
                drawableEditText.setErrorText("");
                SetLocationManuallyActivity.this.lh();
                return;
            }
            MenuItem menuItem2 = SetLocationManuallyActivity.this.mMenuSave;
            if (menuItem2 == null) {
                kotlin.jvm.internal.j.y("mMenuSave");
                menuItem2 = null;
            }
            menuItem2.setEnabled(false);
            DrawableEditText drawableEditText4 = SetLocationManuallyActivity.this.etLon;
            if (drawableEditText4 == null) {
                kotlin.jvm.internal.j.y("etLon");
            } else {
                drawableEditText = drawableEditText4;
            }
            drawableEditText.setErrorText(R.string.longitude_invalid_warning);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
