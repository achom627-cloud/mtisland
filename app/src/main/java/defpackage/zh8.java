package defpackage;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zh8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ mk8 V;

    public zh8(mk8 mk8Var, int i) {
        this.U = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(mk8Var);
                this.V = mk8Var;
                break;
            default:
                this.V = mk8Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        mk8 mk8Var = this.V;
        switch (i) {
            case 0:
                mk8Var.h.d();
                break;
            default:
                rk8 rk8Var = mk8Var.r.d;
                LinkedHashSet linkedHashSet = rk8Var.A;
                if (linkedHashSet != null) {
                    linkedHashSet.remove(mk8Var);
                    if (rk8Var.A.isEmpty()) {
                        rk8Var.W.a(rk8Var.B, false);
                        rk8Var.A = null;
                        if (rk8Var.E.get()) {
                            rk8Var.D.J(rk8.c0);
                        }
                    }
                }
                break;
        }
    }
}
