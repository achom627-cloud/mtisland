package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ai7 {
    public final oj7 a;
    public final ji5 b = a5a.k(null);
    public final /* synthetic */ fi7 c;

    public ai7(fi7 fi7Var, oj7 oj7Var, String str) {
        this.c = fi7Var;
        this.a = oj7Var;
    }

    public final zh7 a(z83 z83Var, Object obj, hm hmVar, z83 z83Var2) {
        ji5 ji5Var = this.b;
        zh7 zh7Var = (zh7) ji5Var.getValue();
        fi7 fi7Var = this.c;
        if (zh7Var == null) {
            Object objN = z83Var2.n(fi7Var.a.u());
            Object objN2 = z83Var2.n(fi7Var.a.u());
            oj7 oj7Var = this.a;
            hm hmVar2 = (hm) oj7Var.a.n(objN2);
            hmVar2.d();
            di7 di7Var = new di7(fi7Var, objN, hmVar2, oj7Var);
            zh7Var = new zh7(this, di7Var, z83Var, z83Var2);
            ji5Var.setValue(zh7Var);
            fi7Var.j.add(di7Var);
        }
        zh7Var.W = z83Var2;
        zh7Var.V = z83Var;
        zh7Var.b(fi7Var.f(), obj, hmVar);
        return zh7Var;
    }
}
