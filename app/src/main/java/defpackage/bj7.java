package defpackage;

import android.database.SQLException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bj7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ gj7 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj7(gj7 gj7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = gj7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((bj7) v((rp1) obj2, (si5) obj)).x(mm7Var);
            default:
                return ((bj7) v((rp1) obj2, (mh7) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        gj7 gj7Var = this.b0;
        switch (i) {
            case 0:
                bj7 bj7Var = new bj7(gj7Var, rp1Var, 0);
                bj7Var.a0 = obj;
                return bj7Var;
            default:
                bj7 bj7Var2 = new bj7(gj7Var, rp1Var, 1);
                bj7Var2.a0 = obj;
                return bj7Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        mh7 mh7Var;
        int i = this.Y;
        gj7 gj7Var = this.b0;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                si5 si5Var = (si5) this.a0;
                this.Z = 1;
                Object objA = gj7.a(gj7Var, si5Var, this);
                return objA == hr1Var ? hr1Var : objA;
            default:
                int i3 = this.Z;
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            mh7Var = (mh7) this.a0;
                            fy9.e(obj);
                        } else {
                            if (i3 != 2) {
                                ev2.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fy9.e(obj);
                        }
                        return (Set) obj;
                    }
                    fy9.e(obj);
                    mh7Var = (mh7) this.a0;
                    this.a0 = mh7Var;
                    this.Z = 1;
                    obj = mh7Var.d(this);
                    if (obj == hr1Var) {
                        return hr1Var;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        lh7 lh7Var = lh7.V;
                        bj7 bj7Var = new bj7(gj7Var, rp1Var, 0);
                        this.a0 = null;
                        this.Z = 2;
                        obj = mh7Var.a(lh7Var, bj7Var, this);
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                        return (Set) obj;
                    }
                } catch (SQLException unused) {
                }
                return qr2.U;
        }
    }
}
