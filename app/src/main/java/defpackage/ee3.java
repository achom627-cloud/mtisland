package defpackage;

import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ee3 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ GlobalActionBarService a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee3(rp1 rp1Var, GlobalActionBarService globalActionBarService, boolean z) {
        super(2, rp1Var);
        this.a0 = globalActionBarService;
        this.Z = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((ee3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((ee3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        GlobalActionBarService globalActionBarService = this.a0;
        boolean z = this.Z;
        switch (i) {
            case 0:
                return new ee3(rp1Var, globalActionBarService, z);
            default:
                return new ee3(rp1Var, z, globalActionBarService);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        int i2 = 0;
        boolean z = this.Z;
        GlobalActionBarService globalActionBarService = this.a0;
        switch (i) {
            case 0:
                fy9.e(obj);
                dz6 dz6Var = globalActionBarService.A0;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                if (!z) {
                    globalActionBarService.A0 = t7a.e(globalActionBarService.e(), null, null, new de3(i2, rp1Var, globalActionBarService), 3);
                } else {
                    globalActionBarService.m();
                }
                break;
            default:
                fy9.e(obj);
                if (!z && globalActionBarService.y0) {
                    globalActionBarService.y0 = false;
                    dz6 dz6Var2 = globalActionBarService.z0;
                    if (dz6Var2 != null) {
                        dz6Var2.m(null);
                    }
                }
                int i3 = GlobalActionBarService.C0;
                globalActionBarService.m();
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee3(rp1 rp1Var, boolean z, GlobalActionBarService globalActionBarService) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = globalActionBarService;
    }
}
