package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gf2 extends ku4 implements kj2 {
    public g84 i0;

    @Override // defpackage.ku4
    public final void P0() {
        this.i0.k = this;
    }

    @Override // defpackage.ku4
    public final void Q0() {
        g84 g84Var = this.i0;
        g84Var.e();
        g84Var.d = null;
        g84Var.b = -1;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        cm0 cm0Var = w64Var.U;
        ArrayList arrayList = (ArrayList) this.i0.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c84 c84Var = (c84) arrayList.get(i);
            tg3 tg3Var = c84Var.o;
            if (tg3Var != null) {
                long j = c84Var.m;
                long j2 = tg3Var.t;
                float f = ((int) (j >> 32)) - ((int) (j2 >> 32));
                float f2 = ((int) (j & 4294967295L)) - ((int) (4294967295L & j2));
                ((i36) cm0Var.V.V).U(f, f2);
                try {
                    g2a.b(w64Var, tg3Var);
                    ((i36) cm0Var.V.V).U(-f, -f2);
                } catch (Throwable th) {
                    ((i36) cm0Var.V.V).U(-f, -f2);
                    throw th;
                }
            }
        }
        w64Var.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gf2) && oz3.d(this.i0, ((gf2) obj).i0);
    }

    public final int hashCode() {
        return this.i0.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.i0 + ")";
    }
}
