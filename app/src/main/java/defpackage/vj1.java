package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vj1 implements r93 {
    @Override // defpackage.r93
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i;
        long j;
        s70 s70Var = (s70) obj;
        int iIntValue = ((Integer) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        lu4 lu4Var = (lu4) obj4;
        ra3 ra3Var = (ra3) obj5;
        int iIntValue2 = ((Integer) obj6).intValue();
        s70Var.getClass();
        lu4Var.getClass();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(s70Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & 384) == 0) {
            i |= ra3Var.g(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue2 & 3072) == 0) {
            i |= ra3Var.f(lu4Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i & 1, (i & 9363) != 9362)) {
            if (zBooleanValue) {
                ra3Var.a0(1994951356);
                j = ((hn4) ra3Var.j(jn4.a)).a.a;
            } else {
                ra3Var.a0(1994952606);
                j = ((hn4) ra3Var.j(jn4.a)).a.f;
            }
            ra3Var.p(false);
            int i2 = st6.a;
            lu4 lu4VarI = nt6.i(lu4Var, 48.0f);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new ta1(5);
                ra3Var.k0(objO);
            }
            o70.a(s70Var.a(r48.d(j89.b(lu4VarI, (z83) objO), j, ns4.a((er3) ns4.a.get(iIntValue))), ro3.Z), ra3Var, 0);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
