package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p4 implements ab3 {
    public final vn U;
    public final vn V;
    public volatile uu1 W;
    public final Object X = new Object();

    public p4(vn vnVar) {
        this.U = vnVar;
        this.V = vnVar;
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.W == null) {
            synchronized (this.X) {
                try {
                    if (this.W == null) {
                        vn vnVar = this.U;
                        l4 l4Var = new l4(0, this.V);
                        iu7 iu7VarH = vnVar.h();
                        cs1 cs1VarC = iz8.c(vnVar);
                        cs1VarC.getClass();
                        gh5 gh5Var = new gh5(iu7VarH, l4Var, cs1VarC);
                        pb1 pb1VarA = m26.a(n4.class);
                        String strC = pb1VarA.c();
                        if (strC == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        this.W = ((n4) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC))).b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.W;
    }
}
