package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j00 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ k00 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j00(k00 k00Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = k00Var;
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
        }
        return ((j00) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        k00 k00Var = this.a0;
        switch (i) {
            case 0:
                return new j00(k00Var, rp1Var, 0);
            default:
                return new j00(k00Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        kl7 kl7Var = kl7.a;
        hr1 hr1Var = hr1.U;
        k00 k00Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var = k00Var.b;
                    this.Z = 1;
                    return dq6Var.b(kl7Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                dq6 dq6Var2 = k00Var.b;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    tl7 tl7Var = new tl7(R.string.barcode_scanner_unavailable);
                    this.Z = 1;
                    if (dq6Var2.b(tl7Var, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Z = 2;
                if (dq6Var2.b(kl7Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }
}
