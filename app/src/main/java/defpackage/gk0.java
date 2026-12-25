package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gk0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ j26 a0;
    public final /* synthetic */ String b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk0(j26 j26Var, String str, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j26Var;
        this.b0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        cc5 cc5Var = (cc5) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((gk0) v(rp1Var, cc5Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        String str = this.b0;
        j26 j26Var = this.a0;
        switch (i) {
            case 0:
                gk0 gk0Var = new gk0(j26Var, str, rp1Var, 0);
                gk0Var.Z = obj;
                return gk0Var;
            default:
                gk0 gk0Var2 = new gk0(j26Var, str, rp1Var, 1);
                gk0Var2.Z = obj;
                return gk0Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        j26 j26Var = this.a0;
        String str = this.b0;
        switch (i) {
            case 0:
                fy9.e(obj);
                cc5 cc5Var = (cc5) this.Z;
                Log.d("CXCP", "tryOpenCamera: openCamera() for " + ((Object) ii0.b(str)) + " returned");
                j26Var.U = null;
                return cc5Var;
            default:
                fy9.e(obj);
                cc5 cc5Var2 = (cc5) this.Z;
                Log.d("CXCP", "tryOpenCamera: " + ((Object) ii0.b(str)) + " opened");
                j26Var.U = null;
                return cc5Var2;
        }
    }
}
