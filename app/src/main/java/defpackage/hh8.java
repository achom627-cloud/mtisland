package defpackage;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hh8 {
    public static final Logger c = Logger.getLogger(qa8.class.getName());
    public final Object a = new Object();
    public final ic8 b;

    public hh8(ic8 ic8Var, long j, String str) {
        this.b = ic8Var;
        yb8 yb8Var = new yb8();
        yb8Var.a = str.concat(" created");
        yb8Var.b = zb8.U;
        yb8Var.c = Long.valueOf(j);
        a(yb8Var.a());
    }

    public static void b(ic8 ic8Var, Level level, String str) {
        Logger logger = c;
        if (logger.isLoggable(level)) {
            String strValueOf = String.valueOf(ic8Var);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 3 + String.valueOf(str).length());
            sb.append('[');
            sb.append(strValueOf);
            sb.append("] ");
            sb.append(str);
            LogRecord logRecord = new LogRecord(level, sb.toString());
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void a(ac8 ac8Var) {
        Level level;
        int iOrdinal = ac8Var.b.ordinal();
        if (iOrdinal != 2) {
            level = iOrdinal != 3 ? Level.FINEST : Level.FINE;
        } else {
            level = Level.FINER;
        }
        synchronized (this.a) {
        }
        b(this.b, level, ac8Var.a);
    }
}
