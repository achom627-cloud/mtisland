package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z68 {
    public final f78 a;

    static {
        u68 u68Var = u68.b;
        int i = j68.a;
    }

    public z68(f78 f78Var) {
        this.a = f78Var;
    }

    public final f78 a(s68 s68Var, u68 u68Var) {
        f78 f78Var = (f78) this.a.h(4, null);
        try {
            z78 z78VarA = w78.b.a(f78Var.getClass());
            vz vzVar = s68Var.c;
            if (vzVar == null) {
                vzVar = new vz(s68Var);
            }
            z78VarA.e(f78Var, vzVar, u68Var);
            z78VarA.f(f78Var);
            if (f78.i(f78Var, true)) {
                return f78Var;
            }
            b66.p(new e88().getMessage());
            return null;
        } catch (e88 e) {
            b66.p(e.getMessage());
            return null;
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof l78) {
                throw ((l78) e2.getCause());
            }
            throw e2;
        } catch (l78 e3) {
            if (e3.U) {
                throw new l78(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof l78) {
                throw ((l78) e4.getCause());
            }
            throw new l78(e4.getMessage(), e4);
        }
    }
}
