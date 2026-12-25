package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class po0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ n93 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ po0(n93 n93Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = n93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((po0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((po0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((po0) v((rp1) obj2, (dy4) obj)).x(mm7Var);
            case 3:
                return ((po0) v((rp1) obj2, (dy4) obj)).x(mm7Var);
            default:
                return ((po0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        n93 n93Var = this.b0;
        switch (i) {
            case 0:
                po0 po0Var = new po0(n93Var, rp1Var, 0);
                po0Var.a0 = obj;
                return po0Var;
            case 1:
                po0 po0Var2 = new po0(n93Var, rp1Var, 1);
                po0Var2.a0 = obj;
                return po0Var2;
            case 2:
                po0 po0Var3 = new po0(n93Var, rp1Var, 2);
                po0Var3.a0 = obj;
                return po0Var3;
            case 3:
                po0 po0Var4 = new po0(n93Var, rp1Var, 3);
                po0Var4.a0 = obj;
                return po0Var4;
            default:
                po0 po0Var5 = new po0(n93Var, rp1Var, 4);
                po0Var5.a0 = obj;
                return po0Var5;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.a0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.a0 = null;
                    this.Z = 1;
                    return n93Var.k(gr1Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                gr1 gr1Var2 = (gr1) this.a0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.a0 = null;
                    this.Z = 1;
                    return n93Var.k(gr1Var2, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    dy4 dy4Var = (dy4) this.a0;
                    this.Z = 1;
                    obj = n93Var.k(dy4Var, this);
                    if (obj == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                dy4 dy4Var2 = (dy4) obj;
                dy4Var2.getClass();
                ((AtomicBoolean) dy4Var2.b.V).set(true);
                return dy4Var2;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    dy4 dy4Var3 = new dy4(new LinkedHashMap(((dy4) this.a0).a()), false);
                    this.a0 = dy4Var3;
                    this.Z = 1;
                    return n93Var.k(dy4Var3, this) == hr1Var ? hr1Var : dy4Var3;
                }
                if (i5 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dy4 dy4Var4 = (dy4) this.a0;
                fy9.e(obj);
                return dy4Var4;
            default:
                gr1 gr1Var3 = (gr1) this.a0;
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    this.a0 = null;
                    this.Z = 1;
                    return n93Var.k(gr1Var3, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
