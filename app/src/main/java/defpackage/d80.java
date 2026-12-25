package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d80 {
    public final ty4 a;

    public d80(int i) {
        switch (i) {
            case 1:
                this.a = new ty4(new t74[16]);
                break;
            default:
                this.a = new ty4(new go1[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        ty4 ty4Var = this.a;
        int i = ty4Var.W;
        ul0[] ul0VarArr = new ul0[i];
        for (int i2 = 0; i2 < i; i2++) {
            ul0VarArr[i2] = ((go1) ty4Var.U[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            ul0VarArr[i3].a(cancellationException);
        }
        if (ty4Var.W == 0) {
            return;
        }
        yv3.c("uncancelled requests present");
    }

    public void b() {
        ty4 ty4Var = this.a;
        ox3 ox3VarI = xu9.i(0, ty4Var.W);
        int i = ox3VarI.U;
        int i2 = ox3VarI.V;
        if (i <= i2) {
            while (true) {
                ((go1) ty4Var.U[i]).b.j(mm7.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        ty4Var.j();
    }
}
