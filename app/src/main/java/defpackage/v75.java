package defpackage;

import com.pryshedko.mtisland.service.NotificationService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v75 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ NotificationService a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v75(NotificationService notificationService, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = notificationService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((v75) v((rp1) obj2, (Set) obj)).x(mm7Var);
                break;
            case 1:
                ((v75) v((rp1) obj2, (List) obj)).x(mm7Var);
                break;
            case 2:
                ((v75) v((rp1) obj2, (k21) obj)).x(mm7Var);
                break;
            default:
                ((v75) v((rp1) obj2, (k21) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        NotificationService notificationService = this.a0;
        switch (i) {
            case 0:
                v75 v75Var = new v75(notificationService, rp1Var, 0);
                v75Var.Z = obj;
                return v75Var;
            case 1:
                v75 v75Var2 = new v75(notificationService, rp1Var, 1);
                v75Var2.Z = obj;
                return v75Var2;
            case 2:
                v75 v75Var3 = new v75(notificationService, rp1Var, 2);
                v75Var3.Z = obj;
                return v75Var3;
            default:
                v75 v75Var4 = new v75(notificationService, rp1Var, 3);
                v75Var4.Z = obj;
                return v75Var4;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                Set set = (Set) this.Z;
                fy9.e(obj);
                this.a0.q0 = set;
                return mm7.a;
            case 1:
                List list = (List) this.Z;
                fy9.e(obj);
                NotificationService notificationService = this.a0;
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((x65) it.next()).b);
                }
                notificationService.r0 = df1.r0(arrayList);
                return mm7.a;
            case 2:
                k21 k21Var = (k21) this.Z;
                fy9.e(obj);
                this.a0.o0 = k21Var != null && k21Var.K;
                if (!this.a0.o0) {
                    NotificationService notificationService2 = this.a0;
                    synchronized (notificationService2.t0) {
                        notificationService2.t0.clear();
                    }
                }
                return mm7.a;
            default:
                k21 k21Var2 = (k21) this.Z;
                fy9.e(obj);
                this.a0.p0 = k21Var2 != null && k21Var2.K;
                boolean z = this.a0.p0;
                NotificationService notificationService3 = this.a0;
                if (z) {
                    notificationService3.n();
                } else {
                    synchronized (notificationService3.u0) {
                        notificationService3.u0.clear();
                    }
                    this.a0.k0.r(mm7.a);
                }
                return mm7.a;
        }
    }
}
