package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p52 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ rv2 W;

    public /* synthetic */ p52(u13 u13Var, rv2 rv2Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = rv2Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        o52 o52Var;
        a85 a85Var;
        nv2 nv2Var;
        s52 s52Var;
        Boolean boolValueOf;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        rv2 rv2Var = this.W;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        Object obj2 = null;
        switch (i) {
            case 0:
                if (rp1Var instanceof o52) {
                    o52Var = (o52) rp1Var;
                    int i2 = o52Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        o52Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        o52Var = new o52(this, rp1Var);
                    }
                } else {
                    o52Var = new o52(this, rp1Var);
                }
                Object obj3 = o52Var.X;
                int i3 = o52Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                vy3 vy3VarU = ((x9) obj).u();
                vy3VarU.getClass();
                for (Object obj4 : vy3VarU) {
                    if (((a85) obj4).z0() == e58.t(rv2Var)) {
                        obj2 = obj4;
                        a85Var = (a85) obj2;
                        if (a85Var != null) {
                            nv2Var = e58.f(a85Var);
                        } else {
                            nv2Var = new nv2(rv2Var);
                        }
                        o52Var.Y = 1;
                        if (u13Var.b(nv2Var, o52Var) == hr1Var) {
                            return hr1Var;
                        }
                        return mm7Var;
                    }
                }
                a85Var = (a85) obj2;
                if (a85Var != null) {
                    nv2Var = e58.f(a85Var);
                } else {
                    nv2Var = new nv2(rv2Var);
                }
                o52Var.Y = 1;
                if (u13Var.b(nv2Var, o52Var) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            default:
                if (rp1Var instanceof s52) {
                    s52Var = (s52) rp1Var;
                    int i4 = s52Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        s52Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        s52Var = new s52(this, rp1Var);
                    }
                } else {
                    s52Var = new s52(this, rp1Var);
                }
                Object obj5 = s52Var.X;
                int i5 = s52Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj5);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj5);
                vy3<a85> vy3VarU2 = ((x9) obj).u();
                vy3VarU2.getClass();
                ArrayList arrayList = new ArrayList(ye1.r(vy3VarU2, 10));
                for (a85 a85Var2 : vy3VarU2) {
                    a85Var2.getClass();
                    arrayList.add(e58.f(a85Var2));
                }
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj6 = arrayList.get(i6);
                    i6++;
                    if (((nv2) obj6).b == rv2Var) {
                        obj2 = obj6;
                        nv2 nv2Var2 = (nv2) obj2;
                        boolValueOf = Boolean.valueOf(nv2Var2 != null ? nv2Var2.a : false);
                        s52Var.Y = 1;
                        if (u13Var.b(boolValueOf, s52Var) == hr1Var) {
                            return hr1Var;
                        }
                        return mm7Var;
                    }
                }
                nv2 nv2Var3 = (nv2) obj2;
                boolValueOf = Boolean.valueOf(nv2Var3 != null ? nv2Var3.a : false);
                s52Var.Y = 1;
                if (u13Var.b(boolValueOf, s52Var) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
        }
    }
}
