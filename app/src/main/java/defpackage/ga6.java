package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ga6 implements c36 {
    public db6 U;
    public ka6 V;
    public String W;
    public Object X;
    public Object[] Y;
    public ja6 Z;
    public final fa5 a0 = new fa5(10, this);

    public ga6(db6 db6Var, ka6 ka6Var, String str, Object obj, Object[] objArr) {
        this.U = db6Var;
        this.V = ka6Var;
        this.W = str;
        this.X = obj;
        this.Y = objArr;
    }

    @Override // defpackage.c36
    public final void a() throws IOException {
        d();
    }

    @Override // defpackage.c36
    public final void b() {
        ja6 ja6Var = this.Z;
        if (ja6Var != null) {
            ((uu4) ja6Var).X();
        }
    }

    @Override // defpackage.c36
    public final void c() {
        ja6 ja6Var = this.Z;
        if (ja6Var != null) {
            ((uu4) ja6Var).X();
        }
    }

    public final void d() throws IOException {
        String strB;
        ka6 ka6Var = this.V;
        ja6 ja6Var = this.Z;
        if (ja6Var != null) {
            b66.m("entry(", ja6Var, ") is not null");
            return;
        }
        if (ka6Var != null) {
            fa5 fa5Var = this.a0;
            Object objC = fa5Var.c();
            if (objC == null || ka6Var.d(objC)) {
                this.Z = ka6Var.a(this.W, fa5Var);
                return;
            }
            if (objC instanceof nw6) {
                nw6 nw6Var = (nw6) objC;
                if (nw6Var.f() == lo8.Z || nw6Var.f() == z09.b0 || nw6Var.f() == hu4.a0) {
                    strB = "MutableState containing " + nw6Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strB = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strB = iw9.b(objC);
            }
            throw new IllegalArgumentException(strB);
        }
    }
}
