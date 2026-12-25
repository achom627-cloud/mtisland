package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSessionManager;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vo4 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ vo4(t13 t13Var, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
        this.Z = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        so4 so4Var;
        kp4 kp4Var;
        int i = this.U;
        Object obj = this.Z;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        Object obj4 = this.W;
        t13 t13Var = this.V;
        switch (i) {
            case 0:
                if (rp1Var instanceof so4) {
                    so4Var = (so4) rp1Var;
                    int i2 = so4Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        so4Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        so4Var = new so4(this, rp1Var);
                    }
                } else {
                    so4Var = new so4(this, rp1Var);
                }
                so4 so4Var2 = so4Var;
                Object obj5 = so4Var2.X;
                int i3 = so4Var2.Y;
                if (i3 == 0) {
                    fy9.e(obj5);
                    uo4 uo4Var = new uo4(u13Var, (gr1) obj4, (pp4) obj3, (MediaSessionManager) obj2, (ComponentName) obj, 0);
                    so4Var2.Y = 1;
                    if (t13Var.a(uo4Var, so4Var2) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj5);
                }
                return mm7Var;
            case 1:
                if (rp1Var instanceof kp4) {
                    kp4Var = (kp4) rp1Var;
                    int i4 = kp4Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        kp4Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        kp4Var = new kp4(this, rp1Var);
                    }
                } else {
                    kp4Var = new kp4(this, rp1Var);
                }
                kp4 kp4Var2 = kp4Var;
                Object obj6 = kp4Var2.X;
                int i5 = kp4Var2.Y;
                if (i5 == 0) {
                    fy9.e(obj6);
                    uo4 uo4Var2 = new uo4(u13Var, (gr1) obj4, (pp4) obj3, (MediaSessionManager) obj2, (ComponentName) obj, 1);
                    kp4Var2.Y = 1;
                    if (t13Var.a(uo4Var2, kp4Var2) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj6);
                }
                return mm7Var;
            default:
                Object objA = ((tw0) t13Var).a(new z44(u13Var, (gp1) obj4, (Charset) obj3, (pj7) obj2, this.Z, 0), rp1Var);
                return objA == hr1Var ? objA : mm7Var;
        }
    }
}
