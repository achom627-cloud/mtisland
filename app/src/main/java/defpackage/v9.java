package defpackage;

import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v9 extends hb3 {
    private static final v9 DEFAULT_INSTANCE;
    public static final int GESTURES_FIELD_NUMBER = 1;
    private static volatile pi5 PARSER;
    private vy3 gestures_ = yw5.Y;

    static {
        v9 v9Var = new v9();
        DEFAULT_INSTANCE = v9Var;
        hb3.p(v9.class, v9Var);
    }

    public static void s(v9 v9Var, List list) {
        v9Var.v();
        n0.a(list, v9Var.gestures_);
    }

    public static void t(v9 v9Var, vc3 vc3Var) {
        v9Var.getClass();
        v9Var.v();
        v9Var.gestures_.add(vc3Var);
    }

    public static void u(v9 v9Var, int i, vc3 vc3Var) {
        v9Var.getClass();
        v9Var.v();
        v9Var.gestures_.set(i, vc3Var);
    }

    public static u9 x() {
        return (u9) DEFAULT_INSTANCE.f();
    }

    public static v9 y(InputStream inputStream) {
        return (v9) hb3.n(DEFAULT_INSTANCE, inputStream);
    }

    public static v9 z(byte[] bArr) {
        return (v9) hb3.o(DEFAULT_INSTANCE, bArr);
    }

    @Override // defpackage.hb3
    public final Object g(int i) {
        pi5 fb3Var;
        int iD = uq1.D(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new tz5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"gestures_", vc3.class});
        }
        if (iD == 3) {
            return new v9();
        }
        if (iD == 4) {
            return new u9(DEFAULT_INSTANCE);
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
        synchronized (v9.class) {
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

    public final void v() {
        vy3 vy3Var = this.gestures_;
        if (((u0) vy3Var).U) {
            return;
        }
        this.gestures_ = vy3Var.d(vy3Var.size() * 2);
    }

    public final vy3 w() {
        return this.gestures_;
    }
}
