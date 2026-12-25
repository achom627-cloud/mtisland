package defpackage;

import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class de3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ GlobalActionBarService a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de3(int i, rp1 rp1Var, GlobalActionBarService globalActionBarService) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = globalActionBarService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((de3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        GlobalActionBarService globalActionBarService = this.a0;
        switch (i) {
            case 0:
                return new de3(0, rp1Var, globalActionBarService);
            default:
                return new de3(1, rp1Var, globalActionBarService);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        GlobalActionBarService globalActionBarService = this.a0;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    long j = globalActionBarService.c().j();
                    this.Z = 1;
                    if (u99.b(j, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                da2 da2Var = af2.a;
                ei3 ei3Var = yj4.a.Z;
                be3 be3Var = new be3(i2, rp1Var, globalActionBarService);
                this.Z = 2;
                if (t7a.g(ei3Var, be3Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(1500L, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                da2 da2Var2 = af2.a;
                ei3 ei3Var2 = yj4.a.Z;
                be3 be3Var2 = new be3(3, rp1Var, globalActionBarService);
                this.Z = 2;
                if (t7a.g(ei3Var2, be3Var2, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }
}
