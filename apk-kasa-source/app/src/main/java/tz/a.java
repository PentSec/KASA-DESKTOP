package tz;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.DegradeService;

/* JADX INFO: compiled from: ActivityDegradeServiceImpl.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/app/degradeService")
public class a implements DegradeService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        Log.d("DegradeServiceImpl", "init: 初始化App全局降级策略");
    }

    @Override // com.alibaba.android.arouter.facade.service.DegradeService
    public void onLost(Context context, Postcard postcard) {
        Toast.makeText(context, "App function not open", 0).show();
    }
}
