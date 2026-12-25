package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d7a implements f6a {
    public final n74 a;
    public final n74 b;
    public final c6a c;

    public d7a(Context context, c6a c6aVar) {
        this.c = c6aVar;
        kc0 kc0Var = kc0.e;
        mi7.b(context);
        uu4 uu4VarC = mi7.a().c(kc0Var);
        if (kc0.d.contains(new as2("json"))) {
            this.a = new n74(new vl9(2, uu4VarC));
        }
        this.b = new n74(new vl9(3, uu4VarC));
    }

    @Override // defpackage.f6a
    public final void a(cf cfVar) {
        int i = this.c.b;
        mu5 mu5Var = mu5.V;
        mu5 mu5Var2 = mu5.U;
        if (i != 0) {
            ((li7) this.b.get()).a(cfVar.V != 0 ? new nw(cfVar.z(i), mu5Var2) : new nw(cfVar.z(i), mu5Var));
            return;
        }
        n74 n74Var = this.a;
        if (n74Var != null) {
            ((li7) n74Var.get()).a(cfVar.V != 0 ? new nw(cfVar.z(i), mu5Var2) : new nw(cfVar.z(i), mu5Var));
        }
    }
}
