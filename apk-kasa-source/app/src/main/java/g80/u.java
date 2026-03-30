package g80;

import androidx.annotation.Nullable;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.IoTCloudExceptionDataResult;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import retrofit2.HttpException;

/* JADX INFO: compiled from: ThrowableUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class u {
    public static int a(@Nullable Throwable th2) {
        IoTCloudExceptionDataResult ioTCloudExceptionDataResult;
        int codeFromDevice;
        if (th2 instanceof IoTTransportException) {
            codeFromDevice = ((IoTTransportException) th2).getErrCode();
        } else if (th2 instanceof IoTException) {
            codeFromDevice = ((IoTException) th2).getErrCode();
        } else if (th2 instanceof TPGeneralNetworkException) {
            codeFromDevice = ((TPGeneralNetworkException) th2).getErrCode();
        } else if (th2 instanceof RobotException) {
            codeFromDevice = ((RobotException) th2).getErrorCode();
        } else if (th2 instanceof IoTCloudException) {
            try {
                ioTCloudExceptionDataResult = (IoTCloudExceptionDataResult) xc0.b.a(((IoTCloudException) th2).getData(), IoTCloudExceptionDataResult.class);
            } catch (Exception unused) {
                ioTCloudExceptionDataResult = null;
            }
            codeFromDevice = ioTCloudExceptionDataResult != null ? ioTCloudExceptionDataResult.getCodeFromDevice() : ((IoTCloudException) th2).getCode();
        } else {
            if (th2 instanceof CloudException) {
                return ((CloudException) th2).getErrCode();
            }
            codeFromDevice = th2 instanceof CameraException ? ((CameraException) th2).getErrorCode() : th2 instanceof HttpException ? ((HttpException) th2).code() : -1;
        }
        if (codeFromDevice == 0) {
            return -1;
        }
        return codeFromDevice;
    }

    public static Exception b() {
        return new CloudException(-2, "retry_get_data");
    }

    public static boolean c(Throwable th2) {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        CloudException cloudException = (CloudException) th2;
        return cloudException.getErrCode() == -2 && "retry_get_data".equals(cloudException.getMsg());
    }
}
