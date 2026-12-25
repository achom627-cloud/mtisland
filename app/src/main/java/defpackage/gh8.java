package defpackage;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh8 extends qa8 {
    public final hh8 a;

    public gh8(hh8 hh8Var, xn8 xn8Var) {
        this.a = hh8Var;
        c89.n(xn8Var, "time");
    }

    public static Level c(int i) {
        int i2 = i - 1;
        if (i2 != 1) {
            return (i2 == 2 || i2 == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    @Override // defpackage.qa8
    public final void a(String str, int i) {
        ic8 ic8Var = this.a.b;
        Level levelC = c(i);
        if (hh8.c.isLoggable(levelC)) {
            hh8.b(ic8Var, levelC, str);
        }
        if (i != 1) {
            synchronized (this.a.a) {
            }
        }
    }

    @Override // defpackage.qa8
    public final void b(int i, String str, Object... objArr) {
        Level levelC = c(i);
        if (i != 1) {
            synchronized (this.a.a) {
            }
        }
        a(hh8.c.isLoggable(levelC) ? MessageFormat.format(str, objArr) : null, i);
    }
}
