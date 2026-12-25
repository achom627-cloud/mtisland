package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tk3 extends qb2 implements kl1, qk6 {
    public List k0;
    public mo6 l0;

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        zk6Var.getClass();
        Context context = (Context) d39.b(this, id.b);
        List<lk3> list = this.k0;
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        for (lk3 lk3Var : list) {
            String string = context.getString(lk3Var.b);
            string.getClass();
            arrayList.add(new us1(string, new nz2(6, lk3Var)));
        }
        o34[] o34VarArr = xk6.a;
        yk6 yk6Var = mk6.x;
        o34 o34Var = xk6.a[31];
        yk6Var.getClass();
        zk6Var.b(yk6Var, arrayList);
    }
}
