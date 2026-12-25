package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fw0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ j21 a0;
    public final /* synthetic */ qx0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw0(j21 j21Var, qx0 qx0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        x31 x31Var = x31.W;
        this.a0 = j21Var;
        this.b0 = qx0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((fw0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.b0;
        j21 j21Var = this.a0;
        switch (i) {
            case 0:
                x31 x31Var = x31.W;
                return new fw0(j21Var, qx0Var, rp1Var);
            case 1:
                return new fw0(j21Var, qx0Var, rp1Var, 1);
            default:
                return new fw0(j21Var, qx0Var, rp1Var, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[LOOP:0: B:44:0x00a9->B:49:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1 A[SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        g06 g06Var;
        List list;
        Iterator it;
        int i;
        Integer numValueOf;
        int i2 = this.Y;
        qx0 qx0Var = this.b0;
        j21 j21Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i2) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    y31 y31Var = new y31((k21) null, 3);
                    x31 x31Var = x31.j0;
                    k21 k21Var = y31Var.a;
                    k21Var.getClass();
                    k21Var.c = x31Var;
                    xz0 xz0Var = new xz0(new w11(j21Var, 0, qz8.k(y31Var), null), 6);
                    tz6 tz6Var = qx0Var.H;
                    this.Z = 1;
                    tz6Var.b(xz0Var, this);
                    if (mm7Var == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 1:
                tz6 tz6Var2 = qx0Var.H;
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    int iOrdinal = j21Var.ordinal();
                    if (iOrdinal == 0) {
                        g06Var = qx0Var.N0;
                    } else if (iOrdinal == 1) {
                        g06Var = qx0Var.P0;
                    } else if (iOrdinal == 2) {
                        g06Var = qx0Var.O0;
                    } else if (iOrdinal != 4) {
                        g06Var = iOrdinal != 5 ? null : qx0Var.R0;
                    } else {
                        g06Var = qx0Var.Q0;
                    }
                    if (g06Var != null) {
                        xv0 xv0Var = new xv0(g06Var, 18);
                        this.Z = 1;
                        obj = pz9.k(xv0Var, this);
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = kr2.U;
                    }
                    if (list.isEmpty()) {
                        y31 y31Var2 = new y31((k21) null, 3);
                        x31 x31Var2 = x31.d0;
                        k21 k21Var2 = y31Var2.a;
                        k21Var2.getClass();
                        k21Var2.c = x31Var2;
                        xz0 xz0Var2 = new xz0(new w11(j21Var, 0, qz8.k(y31Var2), null), 6);
                        tz6Var2.getClass();
                        tz6Var2.l(null, xz0Var2);
                    } else {
                        it = list.iterator();
                        i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i = -1;
                            } else if (((y31) it.next()).a.R0) {
                                i++;
                            }
                        }
                        numValueOf = Integer.valueOf(i);
                        if (i == -1) {
                            numValueOf = null;
                        }
                        xz0 xz0Var3 = new xz0(new w11(j21Var, numValueOf != null ? numValueOf.intValue() : 0, list, null), 6);
                        tz6Var2.getClass();
                        tz6Var2.l(null, xz0Var3);
                    }
                    return mm7Var;
                }
                if (i4 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                list = (List) obj;
                if (list == null) {
                    list = kr2.U;
                }
                if (list.isEmpty()) {
                    it = list.iterator();
                    i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i = -1;
                        } else if (((y31) it.next()).a.R0) {
                            i++;
                        }
                    }
                    numValueOf = Integer.valueOf(i);
                    if (i == -1) {
                        numValueOf = null;
                    }
                    xz0 xz0Var4 = new xz0(new w11(j21Var, numValueOf != null ? numValueOf.intValue() : 0, list, null), 6);
                    tz6Var2.getClass();
                    tz6Var2.l(null, xz0Var4);
                } else {
                    y31 y31Var3 = new y31((k21) null, 3);
                    x31 x31Var3 = x31.d0;
                    k21 k21Var3 = y31Var3.a;
                    k21Var3.getClass();
                    k21Var3.c = x31Var3;
                    xz0 xz0Var5 = new xz0(new w11(j21Var, 0, qz8.k(y31Var3), null), 6);
                    tz6Var2.getClass();
                    tz6Var2.l(null, xz0Var5);
                }
                return mm7Var;
            default:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    y31 y31Var4 = new y31((k21) null, 3);
                    x31 x31Var4 = x31.i0;
                    k21 k21Var4 = y31Var4.a;
                    k21Var4.getClass();
                    k21Var4.c = x31Var4;
                    xz0 xz0Var6 = new xz0(new w11(j21Var, 0, qz8.k(y31Var4), null), 6);
                    tz6 tz6Var3 = qx0Var.H;
                    this.Z = 1;
                    tz6Var3.b(xz0Var6, this);
                    if (mm7Var == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw0(j21 j21Var, qx0 qx0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j21Var;
        this.b0 = qx0Var;
    }
}
