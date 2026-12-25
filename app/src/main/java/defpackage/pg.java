package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pg {
    public static final ql1 a = new ql1(new e4(9));
    public static final ql1 b = new ql1(new e4(10));

    /* JADX WARN: Code duplicated, block: B:102:0x0226  */
    /* JADX WARN: Code duplicated, block: B:103:0x022c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0251  */
    /* JADX WARN: Code duplicated, block: B:108:0x025b  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:82:0x019a  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:99:0x0202  */
    public static final void a(or5 or5Var, x83 x83Var, pr5 pr5Var, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        x83 x83Var2;
        pr5 pr5Var2;
        int i4;
        boolean z;
        x83 x83Var3;
        m16 m16VarT;
        x83 x83Var4;
        View view;
        dc2 dc2Var;
        String str;
        d64 d64Var;
        pa3 pa3VarE;
        oy4 oy4VarN;
        Object objO;
        Object obj;
        Object obj2;
        UUID uuid;
        boolean zBooleanValue;
        Object objO2;
        String str2;
        int i5;
        nr5 nr5Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        Object objO3;
        nr5 nr5Var2;
        int i10;
        int i11;
        boolean z3;
        Object objO4;
        int i12;
        int i13;
        Object obj3;
        boolean zH;
        Object obj4;
        boolean zH2;
        Object obj5;
        boolean zH3;
        Object obj6;
        int i14;
        int i15;
        or5 or5Var2 = or5Var;
        ra3Var.c0(-1772091631);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(or5Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i16 = i2 & 2;
        if (i16 == 0) {
            if ((i & 48) == 0) {
                x83Var2 = x83Var;
                i3 |= ra3Var.h(x83Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                pr5Var2 = pr5Var;
                if (ra3Var.f(pr5Var2)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i3 |= i15;
            } else {
                pr5Var2 = pr5Var;
            }
            if ((i & 3072) == 0) {
                if (ra3Var.h(ij1Var)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i3 |= i14;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i4 & 1, z)) {
                if (i16 != 0) {
                    x83Var4 = null;
                } else {
                    x83Var4 = x83Var2;
                }
                view = (View) ra3Var.j(id.f);
                dc2Var = (dc2) ra3Var.j(ol1.h);
                str = (String) ra3Var.j(a);
                d64Var = (d64) ra3Var.j(ol1.n);
                pa3VarE = l29.e(ra3Var);
                oy4VarN = a5a.n(ij1Var, ra3Var);
                Object[] objArr = new Object[0];
                objO = ra3Var.O();
                obj = wk1.a;
                obj2 = objO;
                if (objO == obj) {
                    Object e4Var = new e4(8);
                    ra3Var.k0(e4Var);
                    obj2 = e4Var;
                }
                uuid = (UUID) iw9.c(objArr, (x83) obj2, ra3Var, 48);
                zBooleanValue = ((Boolean) ra3Var.j(b)).booleanValue();
                objO2 = ra3Var.O();
                if (objO2 == obj) {
                    str2 = str;
                    i5 = 0;
                    nr5 nr5Var3 = new nr5(x83Var4, pr5Var2, str2, view, dc2Var, or5Var2, uuid, zBooleanValue);
                    or5Var2 = or5Var2;
                    nr5Var3.n(pa3VarE, new ij1(-297523940, true, new gg(nr5Var3, oy4VarN, i5)));
                    ra3Var.k0(nr5Var3);
                    objO2 = nr5Var3;
                } else {
                    str2 = str;
                    i5 = 0;
                }
                nr5Var = (nr5) objO2;
                boolean zH4 = ra3Var.h(nr5Var);
                i6 = i4 & 112;
                if (i6 == 32) {
                    i7 = 1;
                } else {
                    i7 = i5;
                }
                int i17 = (zH4 ? 1 : 0) | i7;
                i8 = i4 & 896;
                if (i8 == 256) {
                    i9 = 1;
                } else {
                    i9 = i5;
                }
                z2 = (((i17 | i9) | (ra3Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (ra3Var.d(d64Var.ordinal()) ? 1 : 0);
                objO3 = ra3Var.O();
                if (z2 == 0 || objO3 == obj) {
                    nr5Var2 = nr5Var;
                    Object i4Var = new i4(nr5Var2, x83Var4, pr5Var, str2, d64Var);
                    ra3Var.k0(i4Var);
                    objO3 = i4Var;
                } else {
                    nr5Var2 = nr5Var;
                }
                f79.a(nr5Var2, (z83) objO3, ra3Var);
                boolean zH5 = ra3Var.h(nr5Var2);
                if (i6 == 32) {
                    i10 = 1;
                } else {
                    i10 = i5;
                }
                int i18 = (zH5 ? 1 : 0) | i10;
                if (i8 == 256) {
                    i11 = 1;
                } else {
                    i11 = i5;
                }
                z3 = (((i18 | i11) | (ra3Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (ra3Var.d(d64Var.ordinal()) ? 1 : 0);
                objO4 = ra3Var.O();
                if (z3 == 0 || objO4 == obj) {
                    Object hgVar = new hg(nr5Var2, x83Var4, pr5Var, str2, d64Var, 0);
                    ra3Var.k0(hgVar);
                    objO4 = hgVar;
                }
                f79.g((x83) objO4, ra3Var);
                boolean zH6 = ra3Var.h(nr5Var2);
                if ((i4 & 14) == 4) {
                    i12 = 1;
                } else {
                    i12 = i5;
                }
                i13 = (zH6 ? 1 : 0) | i12;
                Object objO5 = ra3Var.O();
                obj3 = objO5;
                if (i13 == 0 || objO5 == obj) {
                    Object nVar = new n(6, nr5Var2, or5Var2);
                    ra3Var.k0(nVar);
                    obj3 = nVar;
                }
                f79.a(or5Var2, (z83) obj3, ra3Var);
                zH = ra3Var.h(nr5Var2);
                Object objO6 = ra3Var.O();
                obj4 = objO6;
                if (zH || objO6 == obj) {
                    Object oVar = new o(nr5Var2, null, 11);
                    ra3Var.k0(oVar);
                    obj4 = oVar;
                }
                f79.c((n93) obj4, ra3Var, nr5Var2);
                zH2 = ra3Var.h(nr5Var2);
                Object objO7 = ra3Var.O();
                obj5 = objO7;
                if (zH2 || objO7 == obj) {
                    Object igVar = new ig(nr5Var2, i5);
                    ra3Var.k0(igVar);
                    obj5 = igVar;
                }
                lu4 lu4VarC = ed9.c(iu4.b, (z83) obj5);
                zH3 = ra3Var.h(nr5Var2) | ra3Var.d(d64Var.ordinal());
                Object objO8 = ra3Var.O();
                obj6 = objO8;
                if (zH3 || objO8 == obj) {
                    Object kgVar = new kg(nr5Var2, d64Var);
                    ra3Var.k0(kgVar);
                    obj6 = kgVar;
                }
                sn4 sn4Var = (sn4) obj6;
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4Var);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                ra3Var.p(true);
                x83Var3 = x83Var4;
            } else {
                ra3Var.U();
                x83Var3 = x83Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new jg(or5Var2, x83Var3, pr5Var, ij1Var, i, i2, 0);
            }
        }
        i3 |= 48;
        x83Var2 = x83Var;
        if ((i & 384) == 0) {
            pr5Var2 = pr5Var;
            if (ra3Var.f(pr5Var2)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i3 |= i15;
        } else {
            pr5Var2 = pr5Var;
        }
        if ((i & 3072) == 0) {
            if (ra3Var.h(ij1Var)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i3 |= i14;
        }
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i4 & 1, z)) {
            if (i16 != 0) {
                x83Var4 = null;
            } else {
                x83Var4 = x83Var2;
            }
            view = (View) ra3Var.j(id.f);
            dc2Var = (dc2) ra3Var.j(ol1.h);
            str = (String) ra3Var.j(a);
            d64Var = (d64) ra3Var.j(ol1.n);
            pa3VarE = l29.e(ra3Var);
            oy4VarN = a5a.n(ij1Var, ra3Var);
            Object[] objArr2 = new Object[0];
            objO = ra3Var.O();
            obj = wk1.a;
            obj2 = objO;
            if (objO == obj) {
                Object e4Var2 = new e4(8);
                ra3Var.k0(e4Var2);
                obj2 = e4Var2;
            }
            uuid = (UUID) iw9.c(objArr2, (x83) obj2, ra3Var, 48);
            zBooleanValue = ((Boolean) ra3Var.j(b)).booleanValue();
            objO2 = ra3Var.O();
            if (objO2 == obj) {
                str2 = str;
                i5 = 0;
                nr5 nr5Var4 = new nr5(x83Var4, pr5Var2, str2, view, dc2Var, or5Var2, uuid, zBooleanValue);
                or5Var2 = or5Var2;
                nr5Var4.n(pa3VarE, new ij1(-297523940, true, new gg(nr5Var4, oy4VarN, i5)));
                ra3Var.k0(nr5Var4);
                objO2 = nr5Var4;
            } else {
                str2 = str;
                i5 = 0;
            }
            nr5Var = (nr5) objO2;
            boolean zH7 = ra3Var.h(nr5Var);
            i6 = i4 & 112;
            if (i6 == 32) {
                i7 = 1;
            } else {
                i7 = i5;
            }
            int i19 = (zH7 ? 1 : 0) | i7;
            i8 = i4 & 896;
            if (i8 == 256) {
                i9 = 1;
            } else {
                i9 = i5;
            }
            z2 = (((i19 | i9) | (ra3Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (ra3Var.d(d64Var.ordinal()) ? 1 : 0);
            objO3 = ra3Var.O();
            if (z2 == 0) {
                nr5Var2 = nr5Var;
                Object i4Var2 = new i4(nr5Var2, x83Var4, pr5Var, str2, d64Var);
                ra3Var.k0(i4Var2);
                objO3 = i4Var2;
            } else {
                nr5Var2 = nr5Var;
                Object i4Var3 = new i4(nr5Var2, x83Var4, pr5Var, str2, d64Var);
                ra3Var.k0(i4Var3);
                objO3 = i4Var3;
            }
            f79.a(nr5Var2, (z83) objO3, ra3Var);
            boolean zH8 = ra3Var.h(nr5Var2);
            if (i6 == 32) {
                i10 = 1;
            } else {
                i10 = i5;
            }
            int i110 = (zH8 ? 1 : 0) | i10;
            if (i8 == 256) {
                i11 = 1;
            } else {
                i11 = i5;
            }
            z3 = (((i110 | i11) | (ra3Var.f(str2) ? 1 : 0)) == true ? 1 : 0) | (ra3Var.d(d64Var.ordinal()) ? 1 : 0);
            objO4 = ra3Var.O();
            if (z3 == 0) {
                Object hgVar2 = new hg(nr5Var2, x83Var4, pr5Var, str2, d64Var, 0);
                ra3Var.k0(hgVar2);
                objO4 = hgVar2;
            } else {
                Object hgVar3 = new hg(nr5Var2, x83Var4, pr5Var, str2, d64Var, 0);
                ra3Var.k0(hgVar3);
                objO4 = hgVar3;
            }
            f79.g((x83) objO4, ra3Var);
            boolean zH9 = ra3Var.h(nr5Var2);
            if ((i4 & 14) == 4) {
                i12 = 1;
            } else {
                i12 = i5;
            }
            i13 = (zH9 ? 1 : 0) | i12;
            Object objO9 = ra3Var.O();
            obj3 = objO9;
            if (i13 == 0) {
                Object nVar2 = new n(6, nr5Var2, or5Var2);
                ra3Var.k0(nVar2);
                obj3 = nVar2;
            } else {
                Object nVar3 = new n(6, nr5Var2, or5Var2);
                ra3Var.k0(nVar3);
                obj3 = nVar3;
            }
            f79.a(or5Var2, (z83) obj3, ra3Var);
            zH = ra3Var.h(nr5Var2);
            Object objO10 = ra3Var.O();
            obj4 = objO10;
            if (zH) {
                Object oVar2 = new o(nr5Var2, null, 11);
                ra3Var.k0(oVar2);
                obj4 = oVar2;
            } else {
                Object oVar3 = new o(nr5Var2, null, 11);
                ra3Var.k0(oVar3);
                obj4 = oVar3;
            }
            f79.c((n93) obj4, ra3Var, nr5Var2);
            zH2 = ra3Var.h(nr5Var2);
            Object objO11 = ra3Var.O();
            obj5 = objO11;
            if (zH2) {
                Object igVar2 = new ig(nr5Var2, i5);
                ra3Var.k0(igVar2);
                obj5 = igVar2;
            } else {
                Object igVar3 = new ig(nr5Var2, i5);
                ra3Var.k0(igVar3);
                obj5 = igVar3;
            }
            lu4 lu4VarC2 = ed9.c(iu4.b, (z83) obj5);
            zH3 = ra3Var.h(nr5Var2) | ra3Var.d(d64Var.ordinal());
            Object objO12 = ra3Var.O();
            obj6 = objO12;
            if (zH3) {
                Object kgVar2 = new kg(nr5Var2, d64Var);
                ra3Var.k0(kgVar2);
                obj6 = kgVar2;
            } else {
                Object kgVar3 = new kg(nr5Var2, d64Var);
                ra3Var.k0(kgVar3);
                obj6 = kgVar3;
            }
            sn4 sn4Var2 = (sn4) obj6;
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4Var2);
            t58.e(m7a.Z, ra3Var, qk5VarL2);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            ra3Var.p(true);
            x83Var3 = x83Var4;
        } else {
            ra3Var.U();
            x83Var3 = x83Var2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jg(or5Var2, x83Var3, pr5Var, ij1Var, i, i2, 0);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
