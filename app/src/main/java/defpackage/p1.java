package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qc3 V;

    public /* synthetic */ p1(qc3 qc3Var, int i) {
        this.U = i;
        this.V = qc3Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        rc3 rc3Var;
        int i = this.U;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        int i5 = 2;
        int i6 = 0;
        int i7 = 1;
        qc3 qc3Var = this.V;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                k1 k1Var = k1.U;
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        k1Var = k1.V;
                    } else if (iIntValue == 2) {
                        k1Var = k1.W;
                    }
                }
                xq7.I(qc3Var, new jn2(qc3Var, k1Var, rp1Var, 18));
                return mm7Var;
            case 1:
                rr rrVar = (rr) df1.I(((Integer) obj).intValue(), rr.Z);
                if (rrVar != null) {
                    xq7.I(qc3Var, new jn2(qc3Var, rrVar, rp1Var, 17));
                }
                return mm7Var;
            case 2:
                qc3 qc3Var2 = this.V;
                xq7.I(qc3Var2, new ec3(qc3Var2, ((Long) obj).longValue(), null, 0));
                return mm7Var;
            case 3:
                ((Boolean) obj).getClass();
                xq7.I(qc3Var, new gc3(qc3Var, null));
                return mm7Var;
            case 4:
                xq7.I(qc3Var, new gc3(qc3Var, ((Integer) obj).intValue(), rp1Var, i6));
                return mm7Var;
            case 5:
                xq7.I(qc3Var, new gc3(qc3Var, ((Integer) obj).intValue(), rp1Var, i6));
                return mm7Var;
            case 6:
                String str = (String) obj;
                str.getClass();
                xq7.I(qc3Var, new hc3(qc3Var, str, rp1Var, i5));
                return mm7Var;
            case 7:
                String str2 = (String) obj;
                str2.getClass();
                xq7.I(qc3Var, new hc3(qc3Var, str2, rp1Var, i7));
                return mm7Var;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                xq7.I(qc3Var, new hc3(qc3Var, str3, rp1Var, i4));
                return mm7Var;
            case 9:
                String str4 = (String) obj;
                str4.getClass();
                xq7.I(qc3Var, new hc3(qc3Var, str4, rp1Var, i3));
                return mm7Var;
            case 10:
                int iIntValue2 = ((Integer) obj).intValue();
                if (iIntValue2 != 0) {
                    rc3Var = rc3.U;
                    if (iIntValue2 != 1) {
                        if (iIntValue2 == 2) {
                            rc3Var = rc3.W;
                        } else if (iIntValue2 == 3) {
                            rc3Var = rc3.Y;
                        } else if (iIntValue2 == 4) {
                            rc3Var = rc3.X;
                        } else if (iIntValue2 == 5) {
                            rc3Var = rc3.Z;
                        }
                    }
                } else {
                    rc3Var = rc3.V;
                }
                xq7.I(qc3Var, new jn2(qc3Var, rc3Var, rp1Var, 19));
                return mm7Var;
            case 11:
                pv4 pv4Var = (pv4) df1.I(((Integer) obj).intValue(), pv4.d0);
                if (pv4Var != null) {
                    xq7.I(qc3Var, new jn2(qc3Var, pv4Var, rp1Var, 20));
                }
                return mm7Var;
            case 12:
                qc3 qc3Var3 = this.V;
                xq7.I(qc3Var3, new ec3(qc3Var3, ((Long) obj).longValue(), null, 1));
                return mm7Var;
            case 13:
                xq7.I(qc3Var, new fc3(((Boolean) obj).booleanValue(), qc3Var, null));
                return mm7Var;
            case 14:
                String str5 = (String) obj;
                str5.getClass();
                xq7.I(qc3Var, new hc3(qc3Var, str5, rp1Var, i6));
                return mm7Var;
            case 15:
                xq7.I(qc3Var, new gc3(qc3Var, ((Integer) obj).intValue(), rp1Var, i7));
                return mm7Var;
            case 16:
                xq7.I(qc3Var, new gc3(qc3Var, ((Integer) obj).intValue(), rp1Var, i5));
                return mm7Var;
            case 17:
                xq7.I(qc3Var, new gc3(qc3Var, ((Integer) obj).intValue(), rp1Var, i3));
                return mm7Var;
            case 18:
                z3 z3Var = (z3) obj;
                z3Var.getClass();
                if (z3Var.U == -1) {
                    Intent intent = z3Var.V;
                    rp1 rp1Var2 = null;
                    Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("WIDGET_ID", -1)) : null;
                    if (numValueOf != null && numValueOf.intValue() != -1) {
                        int iIntValue3 = numValueOf.intValue();
                        qc3 qc3Var4 = this.V;
                        ex7 ex7VarB = qc3Var4.d.b(iIntValue3);
                        if (ex7VarB != null) {
                            xq7.I(qc3Var4, new a00(qc3Var4, iIntValue3, ex7VarB, rp1Var2, 5));
                        }
                    }
                }
                return mm7Var;
            case 19:
                sr srVar = (sr) obj;
                srVar.getClass();
                int iOrdinal = srVar.ordinal();
                if (iOrdinal == 0) {
                    i5 = 0;
                } else if (iOrdinal == 1) {
                    i5 = 1;
                } else if (iOrdinal != 2 && iOrdinal != 3) {
                    ev2.m();
                    return null;
                }
                xq7.I(qc3Var, new gc3(qc3Var, i5, rp1Var, i2));
                return mm7Var;
            case 20:
                xq7.I(qc3Var, new fc3(qc3Var, ((Boolean) obj).booleanValue(), rp1Var, i6));
                return mm7Var;
            default:
                xq7.I(qc3Var, new fc3(qc3Var, ((Boolean) obj).booleanValue(), rp1Var, i7));
                return mm7Var;
        }
    }
}
