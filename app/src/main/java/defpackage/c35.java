package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c35 implements bz2 {
    public final g77 a;
    public final g77 b;
    public final e26 c;
    public final g77 d;

    public c35(x83 x83Var) {
        e04 e04Var = new e04(27);
        b35 b35Var = b35.b0;
        e04 e04Var2 = new e04(28);
        this.a = new g77(x83Var);
        this.b = new g77(e04Var);
        e26 e26Var = new e26(6, false);
        e26Var.V = b35Var;
        e26Var.W = fa6.h0;
        this.c = e26Var;
        this.d = new g77(e04Var2);
    }

    @Override // defpackage.bz2
    public final cz2 a(Object obj, sd5 sd5Var, w06 w06Var) {
        ko7 ko7Var = (ko7) obj;
        if (!oz3.d(ko7Var.c, "http") && !oz3.d(ko7Var.c, "https")) {
            return null;
        }
        String str = ko7Var.a;
        g77 g77Var = this.a;
        g77 g77Var2 = new g77(new nz2(27, w06Var));
        g77 g77Var3 = this.b;
        e26 e26Var = this.c;
        Context context = sd5Var.a;
        Object obj2 = e26Var.W;
        fa6 fa6Var = fa6.h0;
        if (obj2 == fa6Var) {
            synchronized (e26Var) {
                obj2 = e26Var.W;
                if (obj2 == fa6Var) {
                    z83 z83Var = (z83) e26Var.V;
                    z83Var.getClass();
                    Object objN = z83Var.n(context);
                    e26Var.W = objN;
                    e26Var.V = null;
                    obj2 = objN;
                }
            }
        }
        return new g35(str, sd5Var, g77Var, g77Var2, g77Var3, new ov3(obj2), this.d);
    }
}
