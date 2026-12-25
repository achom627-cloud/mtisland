package defpackage;

import com.pryshedko.mtisland.AppActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gn implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ d70 V;
    public final /* synthetic */ q05 W;

    public /* synthetic */ gn(d70 d70Var, q05 q05Var, int i) {
        this.U = i;
        this.V = d70Var;
        this.W = q05Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.W;
        int i2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = AppActivity.z0;
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    rk3.b(nt6.c, i29.c(1648634047, new gn(this.V, q05Var, i2), ra3Var), ra3Var, 54);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i4 = AppActivity.z0;
                if (!ra3Var2.R(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    a7a.a(this.V, null, false, null, 0.0f, ef1.i, 0L, 0L, i29.c(1242184421, new hn(q05Var, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0), ra3Var2), ra3Var2, 100884488);
                }
                break;
        }
        return mm7Var;
    }
}
