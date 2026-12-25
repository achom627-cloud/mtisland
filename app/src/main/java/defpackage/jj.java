package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jj extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj(Object obj, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.Z = obj;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws InterruptedException {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                ((jj) u(rp1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((jj) u(rp1Var)).x(mm7Var);
            default:
                ((jj) u(rp1Var)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.Z;
        switch (i) {
            case 0:
                return new jj((lj) obj, rp1Var, 0);
            case 1:
                return new jj((j26) obj, rp1Var, 1);
            default:
                return new jj((m11) obj, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws InterruptedException {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                lj.a((lj) obj2);
                return mm7Var;
            case 1:
                fy9.e(obj);
                Log.d("CXCP", "tryOpenCamera: Camera open cancelled");
                ((j26) obj2).U = null;
                return new cc5(null, new ph0(13), 1);
            default:
                fy9.e(obj);
                ((m11) obj2).x.await();
                return mm7Var;
        }
    }
}
