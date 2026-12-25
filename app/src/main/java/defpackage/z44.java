package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z44 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ z44(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01a2  */
    /* JADX WARN: Type inference failed for: r2v11, types: [jr1, rp1, xq1] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v25 */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        y44 y44Var;
        e91 e91Var;
        u13 u13Var;
        ?? r2;
        int i = this.U;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        int i2 = 0;
        Object obj5 = this.W;
        Object obj6 = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                if (rp1Var instanceof y44) {
                    y44Var = (y44) rp1Var;
                    int i3 = y44Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        y44Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        y44Var = new y44(this, rp1Var);
                    }
                } else {
                    y44Var = new y44(this, rp1Var);
                }
                Object obj7 = y44Var.X;
                int i4 = y44Var.Y;
                hr1 hr1Var = hr1.U;
                if (i4 == 0) {
                    fy9.e(obj7);
                    u13 u13Var2 = (u13) obj6;
                    h54 h54Var = (h54) obj;
                    gp1 gp1Var = (gp1) obj5;
                    Charset charset = (Charset) obj4;
                    pj7 pj7Var = (pj7) obj3;
                    y44Var.Z = u13Var2;
                    y44Var.a0 = 0;
                    y44Var.Y = 1;
                    h54Var.getClass();
                    if (oz3.d(charset, fa1.a) && pj7Var.a.equals(m26.a(t13.class))) {
                        e91Var = new e91(new gf(h54Var, this.Z, d2a.e(h54Var.a.b, t7a.a(pj7Var)), charset, (rp1) null, 6), jp1.b(gp1Var, charset));
                    } else {
                        e91Var = null;
                    }
                    if (e91Var != hr1Var) {
                        u13Var = u13Var2;
                        obj7 = e91Var;
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(obj7);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = y44Var.a0;
                u13Var = y44Var.Z;
                fy9.e(obj7);
                y44Var.Z = null;
                y44Var.a0 = i2;
                y44Var.Y = 2;
                if (u13Var.b(obj7, y44Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 1:
                gr1 gr1Var = (gr1) obj2;
                qy3 qy3Var = (qy3) obj;
                j26 j26Var = (j26) obj3;
                vg vgVar = (vg) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                f26 f26Var = (f26) obj6;
                if (qy3Var instanceof ws5) {
                    if (vgVar.m0) {
                        vgVar.Y0((ws5) qy3Var);
                    } else {
                        vgVar.n0.a(qy3Var);
                    }
                }
                if (qy3Var instanceof ol3) {
                    arrayList.add(qy3Var);
                } else if (qy3Var instanceof pl3) {
                    arrayList.remove(((pl3) qy3Var).a);
                } else if (qy3Var instanceof c43) {
                    arrayList.add(qy3Var);
                    f26Var.U = true;
                } else if (qy3Var instanceof d43) {
                    arrayList.remove(((d43) qy3Var).a);
                    int size = arrayList.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            f26Var.U = false;
                        } else if (!(((qy3) arrayList.get(i5)) instanceof c43)) {
                            i5++;
                        }
                    }
                } else if (qy3Var instanceof pi2) {
                    arrayList.add(qy3Var);
                } else {
                    if (!(qy3Var instanceof qi2)) {
                        if (qy3Var instanceof oi2) {
                            arrayList.remove(((oi2) qy3Var).a);
                        }
                        return mm7Var;
                    }
                    arrayList.remove(((qi2) qy3Var).a);
                }
                qy3 qy3Var2 = (qy3) df1.Q(arrayList);
                u76 u76VarX0 = vgVar.X0(false);
                if (!oz3.d(j26Var.U, qy3Var2)) {
                    rp1 rp1Var2 = null;
                    if (qy3Var2 != null) {
                        boolean z = qy3Var2 instanceof ol3;
                        float f = 0.0f;
                        if (z) {
                            if (u76VarX0.f instanceof q76) {
                                f = 0.08f;
                            }
                        } else if (qy3Var2 instanceof c43) {
                            if (u76VarX0.e instanceof o76) {
                                f = 0.1f;
                            }
                        } else if ((qy3Var2 instanceof pi2) && (u76VarX0.g instanceof m76)) {
                            f = 0.16f;
                        }
                        float f2 = f;
                        lj7 lj7Var = j76.a;
                        if (!z && ((qy3Var2 instanceof c43) || (qy3Var2 instanceof pi2))) {
                            lj7Var = new lj7(45, nm2.d, 2);
                        }
                        r2 = 0;
                        t7a.e(gr1Var, null, null, new fy0(vgVar, f2, lj7Var, rp1Var2, 4), 3);
                    } else {
                        rp1 rp1Var3 = null;
                        qy3 qy3Var3 = (qy3) j26Var.U;
                        lj7 lj7Var2 = j76.a;
                        if (!(qy3Var3 instanceof ol3) && !(qy3Var3 instanceof c43) && (qy3Var3 instanceof pi2)) {
                            lj7Var2 = new lj7(150, nm2.d, 2);
                        }
                        t7a.e(gr1Var, null, null, new xi5(vgVar, lj7Var2, rp1Var3, 6), 3);
                        r2 = rp1Var3;
                    }
                    if (qy3Var instanceof e43) {
                        t7a.e(gr1Var, r2, r2, new yk3(vgVar, r2, 17), 3);
                    }
                    j26Var.U = qy3Var2;
                }
                return mm7Var;
            default:
                int iIntValue = ((Number) obj).intValue();
                ((oy4) obj6).setValue(Boolean.TRUE);
                if (!((boolean[]) obj5)[0]) {
                    ((dt7) obj4).d();
                    ql1 ql1Var = dj6.a;
                    if (!((Boolean) ((z83) ((oy4) obj3).getValue()).n(new Integer(iIntValue))).booleanValue()) {
                        ((z83) ((oy4) obj2).getValue()).n(new Integer(iIntValue));
                    }
                }
                return mm7Var;
        }
    }
}
