package defpackage;

import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fe3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ boolean a0;
    public final /* synthetic */ GlobalActionBarService b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fe3(int i, rp1 rp1Var, GlobalActionBarService globalActionBarService) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = globalActionBarService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((fe3) v(rp1Var, bool)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        GlobalActionBarService globalActionBarService = this.b0;
        switch (i) {
            case 0:
                fe3 fe3Var = new fe3(0, rp1Var, globalActionBarService);
                fe3Var.a0 = ((Boolean) obj).booleanValue();
                return fe3Var;
            default:
                fe3 fe3Var2 = new fe3(1, rp1Var, globalActionBarService);
                fe3Var2.a0 = ((Boolean) obj).booleanValue();
                return fe3Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        GlobalActionBarService globalActionBarService = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                boolean z = this.a0;
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                da2 da2Var = af2.a;
                ei3 ei3Var = yj4.a.Z;
                ee3 ee3Var = new ee3((rp1) null, globalActionBarService, z);
                this.a0 = z;
                this.Z = 1;
                return t7a.g(ei3Var, ee3Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                boolean z2 = this.a0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                da2 da2Var2 = af2.a;
                ei3 ei3Var2 = yj4.a.Z;
                ee3 ee3Var2 = new ee3((rp1) null, z2, globalActionBarService);
                this.a0 = z2;
                this.Z = 1;
                return t7a.g(ei3Var2, ee3Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
