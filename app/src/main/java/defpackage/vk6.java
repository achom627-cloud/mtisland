package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vk6 {
    public final u64 a;
    public final or2 b;
    public final jx3 c;
    public final yx4 d = new yx4(2);

    public vk6(u64 u64Var, or2 or2Var, lx4 lx4Var) {
        this.a = u64Var;
        this.b = or2Var;
        this.c = lx4Var;
    }

    public final sk6 a() {
        return new sk6(this.b, false, this.a, new nk6());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    public final void b(u64 u64Var, nk6 nk6Var) {
        nd ndVar;
        nd ndVar2;
        String str;
        String str2;
        bg7 bg7Var;
        bg7 bg7Var2;
        ne neVar;
        ne neVar2;
        yx4 yx4Var = this.d;
        Object[] objArr = yx4Var.a;
        int i = yx4Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            qb qbVar = (qb) objArr[i2];
            qbVar.getClass();
            nk6 nk6VarW = u64Var.w();
            int i3 = u64Var.V;
            ds1 ds1Var = qbVar.U;
            uc ucVar = qbVar.W;
            if (nk6Var != null) {
                Object objG = nk6Var.U.g(wk6.s);
                if (objG == null) {
                    objG = null;
                }
                ndVar = (nd) objG;
            } else {
                ndVar = null;
            }
            if (nk6VarW != null) {
                Object objG2 = nk6VarW.U.g(wk6.s);
                if (objG2 == null) {
                    objG2 = null;
                }
                ndVar2 = (nd) objG2;
            } else {
                ndVar2 = null;
            }
            nd ndVar3 = ro3.k0;
            if (!oz3.d(ndVar2, ndVar3)) {
                if (oz3.d(ndVar, ndVar3) && !oz3.d(ndVar2, ndVar3)) {
                    ds1Var.Q(ucVar, i3, true);
                }
                if (nk6Var != null) {
                    Object objG3 = nk6Var.U.g(wk6.F);
                    if (objG3 == null) {
                        objG3 = null;
                    }
                    nm nmVar = (nm) objG3;
                    if (nmVar != null) {
                        str = nmVar.V;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (nk6VarW != null) {
                    Object objG4 = nk6VarW.U.g(wk6.F);
                    if (objG4 == null) {
                        objG4 = null;
                    }
                    nm nmVar2 = (nm) objG4;
                    if (nmVar2 != null) {
                        str2 = nmVar2.V;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                if (str != str2) {
                    if (str == null) {
                        ds1Var.Q(ucVar, i3, true);
                    } else if (str2 == null) {
                        ds1Var.Q(ucVar, i3, false);
                    } else if (oz3.d(ndVar2, ro3.l0)) {
                        ds1Var.O().notifyValueChanged(ucVar, i3, AutofillValue.forText(v4a.b(str2)));
                    }
                }
                if (nk6Var != null) {
                    Object objG5 = nk6Var.U.g(wk6.L);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    bg7Var = (bg7) objG5;
                } else {
                    bg7Var = null;
                }
                if (nk6VarW != null) {
                    Object objG6 = nk6VarW.U.g(wk6.L);
                    if (objG6 == null) {
                        objG6 = null;
                    }
                    bg7Var2 = (bg7) objG6;
                } else {
                    bg7Var2 = null;
                }
                if (bg7Var != bg7Var2) {
                    if (bg7Var == null) {
                        ds1Var.Q(ucVar, i3, true);
                    } else if (bg7Var2 == null) {
                        ds1Var.Q(ucVar, i3, false);
                    } else if (oz3.d(ndVar2, ro3.m0)) {
                        int iOrdinal = bg7Var2.ordinal();
                        Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                        if (bool != null) {
                            ds1Var.O().notifyValueChanged(ucVar, i3, AutofillValue.forToggle(bool.booleanValue()));
                        }
                    }
                }
                if (nk6Var != null) {
                    Object objG7 = nk6Var.U.g(wk6.t);
                    if (objG7 == null) {
                        objG7 = null;
                    }
                    neVar = (ne) objG7;
                } else {
                    neVar = null;
                }
                if (nk6VarW != null) {
                    Object objG8 = nk6VarW.U.g(wk6.t);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    neVar2 = (ne) objG8;
                } else {
                    neVar2 = null;
                }
                if (!oz3.d(neVar, neVar2)) {
                    if (neVar == null) {
                        ds1Var.Q(ucVar, i3, true);
                    } else if (neVar2 == null) {
                        ds1Var.Q(ucVar, i3, false);
                    } else {
                        ds1Var.O().notifyValueChanged(ucVar, i3, neVar2.a);
                    }
                }
            } else if (!oz3.d(ndVar, ndVar3)) {
                ds1Var.Q(ucVar, i3, false);
            }
            boolean z = nk6Var != null && nk6Var.U.b(wk6.r);
            boolean z2 = nk6VarW != null && nk6VarW.U.b(wk6.r);
            if (z != z2) {
                mx4 mx4Var = qbVar.b0;
                if (z2) {
                    mx4Var.a(i3);
                } else {
                    mx4Var.g(i3);
                }
            }
        }
    }
}
