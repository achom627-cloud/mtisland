package defpackage;

import android.os.Binder;
import android.os.Parcel;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hg8 extends Binder {
    public static final Logger e = Logger.getLogger(hg8.class.getName());
    public gg8 d;

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        gg8 gg8Var = this.d;
        if (gg8Var != null) {
            try {
                if ((i2 & 1) != 0) {
                    return gg8Var.j(parcel, i);
                }
                Logger logger = e;
                Level level = Level.WARNING;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 39);
                sb.append("ignoring non-oneway transaction. flags=");
                sb.append(i2);
                logger.logp(level, "io.grpc.binder.internal.LeakSafeOneWayBinder", "onTransact", sb.toString());
                return false;
            } catch (RuntimeException e2) {
                e.logp(Level.WARNING, "io.grpc.binder.internal.LeakSafeOneWayBinder", "onTransact", kq5.l(i, "failure sending transaction ", new StringBuilder(String.valueOf(i).length() + 28)), (Throwable) e2);
            }
        }
        return false;
    }

    @Override // android.os.Binder, android.os.IBinder
    public final boolean pingBinder() {
        return this.d != null;
    }
}
