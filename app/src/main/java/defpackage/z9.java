package defpackage;

import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z9 extends hb3 {
    private static final z9 DEFAULT_INSTANCE;
    private static volatile pi5 PARSER = null;
    public static final int PROFILES_FIELD_NUMBER = 1;
    private vy3 profiles_ = yw5.Y;

    static {
        z9 z9Var = new z9();
        DEFAULT_INSTANCE = z9Var;
        hb3.p(z9.class, z9Var);
    }

    public static z9 A(byte[] bArr) {
        return (z9) hb3.o(DEFAULT_INSTANCE, bArr);
    }

    public static void s(z9 z9Var, ArrayList arrayList) {
        z9Var.w();
        n0.a(arrayList, z9Var.profiles_);
    }

    public static void t(z9 z9Var, ud6 ud6Var) {
        z9Var.getClass();
        z9Var.w();
        z9Var.profiles_.add(ud6Var);
    }

    public static void u(z9 z9Var) {
        z9Var.getClass();
        z9Var.profiles_ = yw5.Y;
    }

    public static void v(z9 z9Var, int i, ud6 ud6Var) {
        z9Var.getClass();
        z9Var.w();
        z9Var.profiles_.set(i, ud6Var);
    }

    public static y9 y() {
        return (y9) DEFAULT_INSTANCE.f();
    }

    public static z9 z(InputStream inputStream) {
        return (z9) hb3.n(DEFAULT_INSTANCE, inputStream);
    }

    @Override // defpackage.hb3
    public final Object g(int i) {
        pi5 fb3Var;
        int iD = uq1.D(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new tz5(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"profiles_", ud6.class});
        }
        if (iD == 3) {
            return new z9();
        }
        if (iD == 4) {
            return new y9(DEFAULT_INSTANCE);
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
        synchronized (z9.class) {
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

    public final void w() {
        vy3 vy3Var = this.profiles_;
        if (((u0) vy3Var).U) {
            return;
        }
        this.profiles_ = vy3Var.d(vy3Var.size() * 2);
    }

    public final vy3 x() {
        return this.profiles_;
    }
}
