package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gk5 implements c36 {
    public final Set U;
    public final ty4 V = new ty4(new va3[16]);

    public gk5(Set set) {
        this.U = set;
    }

    @Override // defpackage.c36
    public final void a() {
        ty4 ty4Var = this.V;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            c36 c36Var = ((va3) objArr[i2]).a;
            this.U.remove(c36Var);
            c36Var.a();
        }
    }

    @Override // defpackage.c36
    public final void b() {
    }

    @Override // defpackage.c36
    public final void c() {
    }
}
