package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xe7 implements sn4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public xe7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        vn4Var.getClass();
        list.getClass();
        nn4 nn4Var = (nn4) list.get(0);
        int i = this.a;
        boolean z = i >= 0;
        int i2 = this.b;
        if (!(z & (i2 >= 0))) {
            xv3.a("width and height must be >= 0");
        }
        tl5 tl5VarE = nn4Var.e(jn1.h(i, i, i2, i2));
        tl5 tl5VarE2 = ((nn4) list.get(1)).e(jn1.b(0, 0, 0, 0, 15));
        int i3 = tl5VarE.U;
        int i4 = tl5VarE.V;
        return vn4Var.p0(i3, i4, lr2.U, new yn5(tl5VarE, i3, tl5VarE2, i4, 1));
    }
}
