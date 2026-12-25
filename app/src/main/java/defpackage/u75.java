package defpackage;

import android.util.Log;
import com.pryshedko.mtisland.service.NotificationService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u75 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ NotificationService Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u75(NotificationService notificationService, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = notificationService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        mm7 mm7Var2 = (mm7) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((u75) v(rp1Var, mm7Var2)).x(mm7Var);
                break;
            default:
                ((u75) v(rp1Var, mm7Var2)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        NotificationService notificationService = this.Z;
        switch (i) {
            case 0:
                return new u75(notificationService, rp1Var, 0);
            default:
                return new u75(notificationService, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object g66Var;
        Object g66Var2;
        int i = this.Y;
        NotificationService notificationService = this.Z;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fy9.e(obj);
                try {
                    NotificationService.a(notificationService);
                    g66Var = mm7Var;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                Throwable thA = j66.a(g66Var);
                if (thA != null) {
                    Log.e("CallCard", "emitCall failed", thA);
                }
                break;
            default:
                fy9.e(obj);
                try {
                    NotificationService.b(notificationService);
                    g66Var2 = mm7Var;
                } catch (Throwable th2) {
                    g66Var2 = new g66(th2);
                }
                Throwable thA2 = j66.a(g66Var2);
                if (thA2 != null) {
                    Log.e("TESTING CLOCK", "emitClock failed", thA2);
                }
                break;
        }
        return mm7Var;
    }
}
