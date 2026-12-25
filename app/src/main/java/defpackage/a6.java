package defpackage;

import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a6 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;

    public /* synthetic */ a6(er0 er0Var, boolean z, int i) {
        this.U = i;
        this.W = er0Var;
        this.V = z;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        float fH;
        int i = this.U;
        int i2 = 2;
        int i3 = 4;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                q05 q05Var = (q05) obj4;
                s70 s70Var = (s70) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(s70Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else {
                    boolean z2 = !z;
                    lu4 lu4VarA = s70Var.a(iu4.b, ro3.c0);
                    if (((Configuration) ra3Var.j(id.a)).orientation == 1) {
                        ra3Var.a0(243378502);
                        fH = x79.h(ra3Var);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(243379349);
                        ra3Var.p(false);
                        fH = 0.0f;
                    }
                    do4.d(z2, ze9.i(lu4VarA, 20.0f + fH), mn1.s, mn1.t, null, i29.c(507305371, new d71(i2, s70Var, q05Var), ra3Var), ra3Var, 196608, 16);
                }
                break;
            case 1:
                gr0 gr0Var = (gr0) obj4;
                ht0 ht0Var = (ht0) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ht0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var2.f(ht0Var) : ra3Var2.h(ht0Var) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    cs4.a(gr0Var, z, ht0Var, ra3Var2, ((iIntValue2 << 6) & 896) | 8);
                }
                break;
            case 2:
                av2 av2Var = (av2) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    boolean zH = ra3Var3.h(av2Var);
                    Object objO = ra3Var3.O();
                    if (zH || objO == wk1.a) {
                        objO = new eu2(av2Var, i3);
                        ra3Var3.k0(objO);
                    }
                    u89.a(z, (x83) objO, ra3Var3, 0);
                }
                break;
            case 3:
                hr0 hr0Var = (hr0) obj4;
                ht0 ht0Var2 = (ht0) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ht0Var2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ra3Var4.f(ht0Var2) : ra3Var4.h(ht0Var2) ? 4 : 2;
                }
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    ra3Var4.U();
                } else {
                    cs4.a(hr0Var, z, ht0Var2, ra3Var4, ((iIntValue4 << 6) & 896) | 8);
                }
                break;
            case 4:
                fr0 fr0Var = (fr0) obj4;
                ht0 ht0Var3 = (ht0) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ht0Var3.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? ra3Var5.f(ht0Var3) : ra3Var5.h(ht0Var3) ? 4 : 2;
                }
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    ra3Var5.U();
                } else {
                    cs4.a(fr0Var, z, ht0Var3, ra3Var5, ((iIntValue5 << 6) & 896) | fr0.h);
                }
                break;
            case 5:
                u5 u5Var = (u5) obj4;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ra3Var6.U();
                } else {
                    do4.d(this.V, null, ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, i29.c(791265914, new g8(20, u5Var), ra3Var6), ra3Var6, 200064, 18);
                }
                break;
            default:
                hu6.a.c((bv6) obj, null, this.V, (xt6) obj4, null, null, 0.0f, 0.0f, (ra3) obj2, (((Integer) obj3).intValue() & 14) | 100663296);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a6(boolean z, Object obj, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
    }
}
