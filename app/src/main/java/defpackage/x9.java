package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x9 extends hb3 {
    private static final x9 DEFAULT_INSTANCE;
    public static final int NOTIFICATIONS_FIELD_NUMBER = 1;
    private static volatile pi5 PARSER;
    private vy3 notifications_ = yw5.Y;

    static {
        x9 x9Var = new x9();
        DEFAULT_INSTANCE = x9Var;
        hb3.p(x9.class, x9Var);
    }

    public static void s(x9 x9Var, a85 a85Var) {
        x9Var.getClass();
        vy3 vy3Var = x9Var.notifications_;
        if (!((u0) vy3Var).U) {
            x9Var.notifications_ = vy3Var.d(vy3Var.size() * 2);
        }
        x9Var.notifications_.add(a85Var);
    }

    public static void t(x9 x9Var, int i, a85 a85Var) {
        x9Var.getClass();
        vy3 vy3Var = x9Var.notifications_;
        if (!((u0) vy3Var).U) {
            x9Var.notifications_ = vy3Var.d(vy3Var.size() * 2);
        }
        x9Var.notifications_.set(i, a85Var);
    }

    public static w9 v() {
        return (w9) DEFAULT_INSTANCE.f();
    }

    public static x9 w(InputStream inputStream) {
        return (x9) hb3.n(DEFAULT_INSTANCE, inputStream);
    }

    public static x9 x(byte[] bArr) {
        return (x9) hb3.o(DEFAULT_INSTANCE, bArr);
    }

    @Override // defpackage.hb3
    public final Object g(int i) {
        pi5 fb3Var;
        int iD = uq1.D(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new tz5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"notifications_", a85.class});
        }
        if (iD == 3) {
            return new x9();
        }
        if (iD == 4) {
            return new w9(DEFAULT_INSTANCE);
        }
        if (iD == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iD != 6) {
            throw null;
        }
        pi5 pi5Var = PARSER;
        if (pi5Var != null) {
            return pi5Var;
        }
        synchronized (x9.class) {
            try {
                fb3Var = PARSER;
                if (fb3Var == null) {
                    fb3Var = new fb3(DEFAULT_INSTANCE);
                    PARSER = fb3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fb3Var;
    }

    public final vy3 u() {
        return this.notifications_;
    }
}
