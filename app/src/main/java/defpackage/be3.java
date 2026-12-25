package defpackage;

import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class be3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ GlobalActionBarService Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be3(int i, rp1 rp1Var, GlobalActionBarService globalActionBarService) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = globalActionBarService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((be3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((be3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((be3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((be3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        GlobalActionBarService globalActionBarService = this.Z;
        switch (i) {
            case 0:
                return new be3(0, rp1Var, globalActionBarService);
            case 1:
                return new be3(1, rp1Var, globalActionBarService);
            case 2:
                return new be3(2, rp1Var, globalActionBarService);
            default:
                return new be3(3, rp1Var, globalActionBarService);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        GlobalActionBarService globalActionBarService = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                globalActionBarService.q();
                break;
            case 1:
                fy9.e(obj);
                int i2 = GlobalActionBarService.C0;
                globalActionBarService.m();
                break;
            case 2:
                fy9.e(obj);
                zz0 zz0Var = (zz0) globalActionBarService.f().I.U.getValue();
                if (oz3.d(zz0Var, wz0.a)) {
                    globalActionBarService.m();
                }
                globalActionBarService.o(zz0Var);
                globalActionBarService.q();
                break;
            default:
                fy9.e(obj);
                globalActionBarService.y0 = false;
                globalActionBarService.m();
                break;
        }
        return mm7Var;
    }
}
