package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i6(Object obj, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.Z = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 3:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 4:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 5:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 6:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((i6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new i6((j6) obj2, this.Z, rp1Var, 0);
            case 1:
                return new i6((x6) obj2, this.Z, rp1Var, 1);
            case 2:
                return new i6((j7) obj2, this.Z, rp1Var, 2);
            case 3:
                return new i6((w7) obj2, this.Z, rp1Var, 3);
            case 4:
                return new i6((b8) obj2, this.Z, rp1Var, 4);
            case 5:
                return new i6((l8) obj2, this.Z, rp1Var, 5);
            case 6:
                return new i6((u10) obj2, this.Z, rp1Var, 6);
            default:
                return new i6((Context) obj2, this.Z, rp1Var, 7);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        long j = this.Z;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                fy9.e(obj);
                j6 j6Var = (j6) obj2;
                f89.g(j6Var.e.m().a, false, true, new gn0(9, this.Z, j6Var.w));
                break;
            case 1:
                fy9.e(obj);
                x6 x6Var = (x6) obj2;
                f89.g(x6Var.e.m().a, false, true, new gn0(4, this.Z, x6Var.w));
                break;
            case 2:
                fy9.e(obj);
                f89.g(((j7) obj2).e.m().a, false, true, new v5(7, j));
                break;
            case 3:
                fy9.e(obj);
                w7 w7Var = (w7) obj2;
                f89.g(w7Var.e.m().a, false, true, new gn0(5, this.Z, w7Var.w));
                break;
            case 4:
                fy9.e(obj);
                b8 b8Var = (b8) obj2;
                f89.g(b8Var.e.m().a, false, true, new gn0(9, this.Z, b8Var.w));
                break;
            case 5:
                fy9.e(obj);
                l8 l8Var = (l8) obj2;
                f89.g(l8Var.e.m().a, false, true, new gn0(9, this.Z, l8Var.w));
                break;
            case 6:
                fy9.e(obj);
                u10 u10Var = (u10) obj2;
                f89.g(u10Var.e.m().a, false, true, new gn0(6, this.Z, u10Var.w));
                break;
            default:
                fy9.e(obj);
                Context context = (Context) obj2;
                context.getClass();
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                f89.g(((MIRepository) ((yu1) ((hh5) ys9.b(applicationContext, hh5.class))).u.get()).r().a, false, true, new pr6(5, j));
                break;
        }
        return mm7Var;
    }
}
