package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mu0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ qx0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mu0(int i, qx0 qx0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = qx0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((mu0) v((rp1) obj2, bool)).x(mm7Var);
                break;
            case 1:
                ((mu0) v((rp1) obj2, (List) obj)).x(mm7Var);
                break;
            default:
                ((mu0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.Z;
        switch (i) {
            case 0:
                return new mu0(0, qx0Var, rp1Var);
            case 1:
                return new mu0(1, qx0Var, rp1Var);
            default:
                return new mu0(2, qx0Var, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                fy9.e(obj);
                qx0 qx0Var = this.Z;
                synchronized (qx0Var.d0) {
                    qx0Var.c0 = kr2.U;
                }
                this.Z.s();
                return mm7.a;
            case 1:
                fy9.e(obj);
                this.Z.b(fm0.o);
                return mm7.a;
            default:
                fy9.e(obj);
                tz6 tz6Var = this.Z.U0;
                tz6Var.getClass();
                tz6Var.l(null, "");
                return mm7.a;
        }
    }
}
