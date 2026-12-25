package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSessionManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uo4 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ MediaSessionManager W;
    public final /* synthetic */ ComponentName X;

    public /* synthetic */ uo4(u13 u13Var, gr1 gr1Var, pp4 pp4Var, MediaSessionManager mediaSessionManager, ComponentName componentName, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = mediaSessionManager;
        this.X = componentName;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        to4 to4Var;
        Object g66Var;
        lp4 lp4Var;
        Object g66Var2;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = kr2.U;
        ComponentName componentName = this.X;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        MediaSessionManager mediaSessionManager = this.W;
        switch (i) {
            case 0:
                if (rp1Var instanceof to4) {
                    to4Var = (to4) rp1Var;
                    int i2 = to4Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        to4Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        to4Var = new to4(this, rp1Var);
                    }
                } else {
                    to4Var = new to4(this, rp1Var);
                }
                Object obj3 = to4Var.X;
                int i3 = to4Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                List list = (List) obj;
                try {
                    mediaSessionManager.getClass();
                    g66Var = pp4.c(mediaSessionManager, componentName, list);
                    break;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (j66.a(g66Var) == null) {
                    obj2 = g66Var;
                }
                to4Var.Y = 1;
                return u13Var.b(obj2, to4Var) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof lp4) {
                    lp4Var = (lp4) rp1Var;
                    int i4 = lp4Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        lp4Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        lp4Var = new lp4(this, rp1Var);
                    }
                } else {
                    lp4Var = new lp4(this, rp1Var);
                }
                Object obj4 = lp4Var.X;
                int i5 = lp4Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj4);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj4);
                List list2 = (List) obj;
                try {
                    mediaSessionManager.getClass();
                    g66Var2 = pp4.c(mediaSessionManager, componentName, list2);
                    break;
                } catch (Throwable th2) {
                    g66Var2 = new g66(th2);
                }
                if (j66.a(g66Var2) == null) {
                    obj2 = g66Var2;
                }
                lp4Var.Y = 1;
                return u13Var.b(obj2, lp4Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
