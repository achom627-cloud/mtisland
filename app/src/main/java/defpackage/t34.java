package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t34 implements q34 {
    public final q34 a;

    public t34(q34 q34Var) {
        q34Var.getClass();
        this.a = q34Var;
    }

    @Override // defpackage.q34
    public final List a() {
        return this.a.a();
    }

    @Override // defpackage.q34
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.q34
    public final g34 c() {
        return this.a.c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        t34 t34Var = obj instanceof t34 ? (t34) obj : null;
        q34 q34Var = t34Var != null ? t34Var.a : null;
        q34 q34Var2 = this.a;
        if (!oz3.d(q34Var2, q34Var)) {
            return false;
        }
        g34 g34VarC = q34Var2.c();
        if (g34VarC instanceof pb1) {
            q34 q34Var3 = obj instanceof q34 ? (q34) obj : null;
            g34 g34VarC2 = q34Var3 != null ? q34Var3.c() : null;
            if (g34VarC2 != null && (g34VarC2 instanceof pb1)) {
                return a7a.b((pb1) g34VarC).equals(a7a.b((pb1) g34VarC2));
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.a;
    }
}
