package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qr implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qc3 V;

    public /* synthetic */ qr(qc3 qc3Var, int i) {
        this.U = i;
        this.V = qc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        int i2 = 1;
        int i3 = 2;
        int i4 = 6;
        int i5 = 4;
        int i6 = 3;
        int size = 0;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        qc3 qc3Var = this.V;
        switch (i) {
            case 0:
                xq7.I(qc3Var, new jn2(qc3Var, rr.W, rp1Var, 17));
                break;
            case 1:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, i5));
                break;
            case 2:
                Boolean bool = (Boolean) qc3Var.o.U.getValue();
                if (!(bool != null ? bool.booleanValue() : true)) {
                    List list = (List) qc3Var.p.U.getValue();
                    size = list != null ? list.size() : 0;
                    float f = gn1.a;
                    if (size < 2) {
                        tz6 tz6Var = qc3Var.m;
                        ((dc3) tz6Var.getValue()).getClass();
                        tz6Var.l(null, new dc3(true));
                    } else {
                        xq7.I(qc3Var, new kc3(qc3Var, rp1Var, i4));
                    }
                } else {
                    tz6 tz6Var2 = qc3Var.m;
                    ((dc3) tz6Var2.getValue()).getClass();
                    tz6Var2.l(null, new dc3(true));
                }
                break;
            case 3:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, size));
                break;
            case 4:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, 5));
                break;
            case 5:
                xq7.I(qc3Var, new gc3(qc3Var, null));
                break;
            case 6:
                tz6 tz6Var3 = qc3Var.m;
                ((dc3) tz6Var3.getValue()).getClass();
                tz6Var3.l(null, new dc3(false));
                break;
            case 7:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, i2));
                break;
            case 8:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, i3));
                break;
            case 9:
                xq7.I(qc3Var, new jn2(qc3Var, a55.WRITE, rp1Var, 21));
                break;
            case 10:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, i4));
                break;
            case 11:
                xq7.I(qc3Var, new gc3(qc3Var, size, rp1Var, i5));
                break;
            case 12:
                xq7.I(qc3Var, new kc3(qc3Var, rp1Var, i6));
                break;
            default:
                t7a.e(lv9.b(qc3Var), null, null, new kc3(qc3Var, rp1Var, 7), 3);
                break;
        }
        return mm7Var;
    }
}
