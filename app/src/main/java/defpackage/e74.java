package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e74 extends r64 {
    public final /* synthetic */ i74 b;
    public final /* synthetic */ n93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e74(i74 i74Var, n93 n93Var, String str) {
        super(str);
        this.b = i74Var;
        this.c = n93Var;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        i74 i74Var = this.b;
        c74 c74Var = i74Var.b0;
        c74Var.U = vn4Var.getLayoutDirection();
        c74Var.V = vn4Var.b();
        c74Var.W = vn4Var.o();
        boolean zV = vn4Var.v();
        n93 n93Var = this.c;
        if (zV || i74Var.U.b0 == null) {
            i74Var.X = 0;
            un4 un4Var = (un4) n93Var.k(c74Var, new in1(j));
            return new d74(un4Var, i74Var, i74Var.X, un4Var, 1);
        }
        i74Var.Y = 0;
        un4 un4Var2 = (un4) n93Var.k(i74Var.c0, new in1(j));
        return new d74(un4Var2, i74Var, i74Var.Y, un4Var2, 0);
    }
}
