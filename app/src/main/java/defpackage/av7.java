package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class av7 extends u63 {
    public final String V;
    public int W;

    public av7(mi0 mi0Var) {
        super(mi0Var);
        this.V = "virtual-" + mi0Var.i() + "-" + UUID.randomUUID().toString();
    }

    @Override // defpackage.u63, defpackage.mi0
    public final int d() {
        return k(0);
    }

    @Override // defpackage.u63, defpackage.mi0
    public final String i() {
        return this.V;
    }

    @Override // defpackage.u63, defpackage.mi0
    public final int k(int i) {
        return uh7.i(this.U.k(i) - this.W);
    }
}
