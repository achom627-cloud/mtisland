package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class li7 {
    public final nx a;
    public final String b;
    public final as2 c;
    public final wh7 d;
    public final mi7 e;

    public li7(nx nxVar, String str, as2 as2Var, wh7 wh7Var, mi7 mi7Var) {
        this.a = nxVar;
        this.b = str;
        this.c = as2Var;
        this.d = wh7Var;
        this.e = mi7Var;
    }

    public final void a(nw nwVar) {
        b66 b66Var = new b66(22);
        mi7 mi7Var = this.e;
        ea2 ea2Var = mi7Var.c;
        mu5 mu5Var = nwVar.b;
        ic1 ic1VarA = nx.a();
        nx nxVar = this.a;
        ic1VarA.D(nxVar.a);
        ic1VarA.X = mu5Var;
        ic1VarA.W = nxVar.b;
        nx nxVarJ = ic1VarA.j();
        xo xoVar = new xo();
        xoVar.f = new HashMap();
        xoVar.d = Long.valueOf(mi7Var.a.b());
        xoVar.e = Long.valueOf(mi7Var.b.b());
        xoVar.a = this.b;
        xoVar.c = new sr2(this.c, (byte[]) this.d.apply(nwVar.a));
        xoVar.b = null;
        ea2Var.b.execute(new k(ea2Var, nxVarJ, b66Var, xoVar.d()));
    }
}
