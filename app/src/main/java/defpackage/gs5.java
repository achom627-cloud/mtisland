package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gs5 extends ib3 {
    private static final gs5 DEFAULT_INSTANCE;
    private static volatile qi5 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private rl4 preferences_ = rl4.V;

    static {
        gs5 gs5Var = new gs5();
        DEFAULT_INSTANCE = gs5Var;
        ib3.j(gs5.class, gs5Var);
    }

    public static rl4 l(gs5 gs5Var) {
        rl4 rl4Var = gs5Var.preferences_;
        if (!rl4Var.U) {
            gs5Var.preferences_ = rl4Var.b();
        }
        return gs5Var.preferences_;
    }

    public static es5 n() {
        return (es5) ((eb3) DEFAULT_INSTANCE.c(5));
    }

    public static gs5 o(InputStream inputStream) {
        oe1 ne1Var;
        gs5 gs5Var = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = yy3.b;
            int length = bArr.length;
            ne1Var = new ke1(bArr, 0, length, false);
            try {
                ne1Var.h(length);
            } catch (zz3 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            ne1Var = new ne1(inputStream);
        }
        ox2 ox2VarA = ox2.a();
        ib3 ib3VarI = gs5Var.i();
        try {
            xw5 xw5Var = xw5.c;
            xw5Var.getClass();
            xb6 xb6VarA = xw5Var.a(ib3VarI.getClass());
            vz vzVar = (vz) ne1Var.b;
            if (vzVar == null) {
                vzVar = new vz(ne1Var, (byte) 0);
            }
            xb6VarA.g(ib3VarI, vzVar, ox2VarA);
            xb6VarA.b(ib3VarI);
            if (ib3.f(ib3VarI, true)) {
                return (gs5) ib3VarI;
            }
            throw new zz3(new im7().getMessage());
        } catch (im7 e2) {
            throw new zz3(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof zz3) {
                throw ((zz3) e3.getCause());
            }
            throw e3;
        } catch (zz3 e4) {
            if (e4.U) {
                throw new zz3(e4.getMessage(), e4);
            }
            throw e4;
        } catch (IOException e5) {
            if (e5.getCause() instanceof zz3) {
                throw ((zz3) e5.getCause());
            }
            throw new zz3(e5.getMessage(), e5);
        }
    }

    @Override // defpackage.ib3
    public final Object c(int i) {
        qi5 gb3Var;
        switch (uq1.D(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new uz5(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", fs5.a});
            case 3:
                return new gs5();
            case 4:
                return new es5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qi5 qi5Var = PARSER;
                if (qi5Var != null) {
                    return qi5Var;
                }
                synchronized (gs5.class) {
                    try {
                        gb3Var = PARSER;
                        if (gb3Var == null) {
                            gb3Var = new gb3();
                            PARSER = gb3Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return gb3Var;
            default:
                b66.b();
                return null;
        }
    }

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
