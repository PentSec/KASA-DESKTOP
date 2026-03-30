package com.tplink.iot.viewmodel.ifttt;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class IftttViewModel extends AndroidViewModel {
    public IftttViewModel(@NonNull Application application) {
        super(application);
    }

    public int o(int i11) {
        if (i11 == 1) {
            return R.mipmap.ifttt_setup_1;
        }
        if (i11 == 2) {
            return R.mipmap.ifttt_setup_2;
        }
        if (i11 == 3) {
            return R.mipmap.ifttt_setup_3;
        }
        if (i11 != 4) {
            return 0;
        }
        return R.mipmap.ifttt_setup_4;
    }

    public String p(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : getApplication().getString(R.string.ifttt_setup_4) : getApplication().getString(R.string.ifttt_setup_3) : getApplication().getString(R.string.ifttt_setup_2) : getApplication().getString(R.string.ifttt_setup_1);
    }
}
