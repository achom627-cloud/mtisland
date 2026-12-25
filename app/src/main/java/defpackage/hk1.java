package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk1 extends RuntimeException {
    public final yx4 U;
    public final yx4 V;
    public final kx4 W;
    public final int X;

    public hk1(yx4 yx4Var, yx4 yx4Var2, kx4 kx4Var, int i, Exception exc) {
        super(exc);
        this.U = yx4Var;
        this.V = yx4Var2;
        this.W = kx4Var;
        this.X = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listK;
        ml6 ml6VarA = ol6.a(new gk1(this, null));
        if (ml6VarA.hasNext()) {
            Object next = ml6VarA.next();
            if (ml6VarA.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (ml6VarA.hasNext()) {
                    arrayList.add(ml6VarA.next());
                }
                listK = arrayList;
            } else {
                listK = qz8.k(next);
            }
        } else {
            listK = kr2.U;
        }
        return s27.h("\n            |Failed to execute op number " + this.X + ":\n            |" + df1.O(df1.i0(50, listK), "\n", null, null, null, 62) + "\n            ");
    }
}
