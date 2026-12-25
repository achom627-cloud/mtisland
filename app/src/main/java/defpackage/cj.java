package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ float Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(float f, fi5 fi5Var, fi5 fi5Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.Z = f;
        this.a0 = fi5Var;
        this.b0 = fi5Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((cj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 1:
                ((cj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            case 2:
                ((cj) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                break;
            case 3:
                ((cj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            default:
                ((cj) v((rp1) obj2, (xe6) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        float f = this.Z;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new cj(f, (fi5) this.a0, (fi5) obj2, rp1Var);
            case 1:
                return new cj((List) this.a0, f, (gi5) obj2, rp1Var);
            case 2:
                cj cjVar = new cj((sy1) obj2, f, rp1Var, 2);
                cjVar.a0 = obj;
                return cjVar;
            case 3:
                return new cj((oy4) obj2, f, (fi5) this.a0, rp1Var);
            default:
                cj cjVar2 = new cj((g26) obj2, f, rp1Var, 4);
                cjVar2.a0 = obj;
                return cjVar2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        float f = this.Z;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                fy9.e(obj);
                fi5 fi5Var = (fi5) this.a0;
                if (f != fi5Var.i()) {
                    fi5Var.k(f);
                    ((fi5) obj2).k(xu9.b(f, 0.3f, 1.3f));
                }
                break;
            case 1:
                fy9.e(obj);
                List list = (List) this.a0;
                int size = (int) (f / (1.0f / list.size()));
                ((gi5) obj2).i(((Number) ((size < 0 || size >= list.size()) ? new Integer(((Number) df1.P(list)).intValue()) : list.get(size))).intValue());
                break;
            case 2:
                dy4 dy4Var = (dy4) this.a0;
                fy9.e(obj);
                dy4Var.e(((sy1) obj2).b.l, new Float(f));
                break;
            case 3:
                fy9.e(obj);
                oy4 oy4Var = (oy4) obj2;
                fi5 fi5Var2 = (fi5) this.a0;
                oy4Var.setValue(f > fi5Var2.i() ? d.U : f < fi5Var2.i() ? d.V : (d) oy4Var.getValue());
                fi5Var2.k(f);
                break;
            default:
                fy9.e(obj);
                ((g26) obj2).U = ((xe6) this.a0).a(f);
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(oy4 oy4Var, float f, fi5 fi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.b0 = oy4Var;
        this.Z = f;
        this.a0 = fi5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj(Object obj, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.Z = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(List list, float f, gi5 gi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.a0 = list;
        this.Z = f;
        this.b0 = gi5Var;
    }
}
