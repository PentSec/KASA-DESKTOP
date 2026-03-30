package wk0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MessageFormatter;
import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: MessageValueSupplier.java */
/* JADX INFO: loaded from: classes8.dex */
public class o implements n {
    @Override // wk0.n
    public void a(LogRecord logRecord, StringBuilder sb2) {
        FormattingTuple formattingTupleArrayFormat = MessageFormatter.arrayFormat(logRecord.getMessage(), logRecord.getParameters());
        String message = formattingTupleArrayFormat.getMessage();
        Throwable throwable = formattingTupleArrayFormat.getThrowable();
        if (throwable != null) {
            StringWriter stringWriter = new StringWriter(100);
            PrintWriter printWriter = new PrintWriter(stringWriter);
            throwable.printStackTrace(printWriter);
            printWriter.flush();
            printWriter.close();
            stringWriter.flush();
            message = message + SSLClient.WHITE_SPACE + stringWriter.toString();
        }
        sb2.append(message);
    }
}
