package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ai extends e67 implements n93 {
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ai(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((ai) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                ((ai) v((rp1) obj2, (t13) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((ai) v((rp1) obj2, (xe6) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                ((ai) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 4:
                ((ai) v((rp1) obj2, (xe6) obj)).x(mm7Var);
                return mm7Var;
            default:
                ((ai) v((rp1) obj2, (u13) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new ai(2, 0, rp1Var);
            case 1:
                return new ai(2, 1, rp1Var);
            case 2:
                return new ai(2, 2, rp1Var);
            case 3:
                return new ai(2, 3, rp1Var);
            case 4:
                return new ai(2, 4, rp1Var);
            default:
                return new ai(2, 5, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fy9.e(obj);
                return Choreographer.getInstance();
            case 1:
                fy9.e(obj);
                return mm7Var;
            case 2:
                fy9.e(obj);
                return mm7Var;
            case 3:
                fy9.e(obj);
                return mm7Var;
            case 4:
                fy9.e(obj);
                return mm7Var;
            default:
                fy9.e(obj);
                return mm7Var;
        }
    }
}
