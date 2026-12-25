package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vm3 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public Throwable Z;
    public int a0;
    public /* synthetic */ mo3 b0;
    public /* synthetic */ Throwable c0;
    public final /* synthetic */ List d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm3(List list, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.d0 = list;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        List list = this.d0;
        mo3 mo3Var = (mo3) obj;
        Throwable th = (Throwable) obj2;
        rp1 rp1Var = (rp1) obj3;
        switch (i) {
            case 0:
                vm3 vm3Var = new vm3(list, rp1Var, 0);
                vm3Var.b0 = mo3Var;
                vm3Var.c0 = th;
                return vm3Var.x(mm7Var);
            default:
                vm3 vm3Var2 = new vm3(list, rp1Var, 1);
                vm3Var2.b0 = mo3Var;
                vm3Var2.c0 = th;
                return vm3Var2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        List list = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                mo3 mo3Var = this.b0;
                Throwable th = this.c0;
                int i2 = this.a0;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th2 = this.Z;
                    fy9.e(obj);
                    return th2;
                }
                fy9.e(obj);
                Throwable thJ = xu9.j(th);
                this.b0 = null;
                this.c0 = null;
                this.Z = thJ;
                this.a0 = 1;
                zm3.a(list, thJ, mo3Var, this);
                return mm7Var == hr1Var ? hr1Var : thJ;
            default:
                mo3 mo3Var2 = this.b0;
                Throwable th3 = this.c0;
                int i3 = this.a0;
                if (i3 != 0) {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th4 = this.Z;
                    fy9.e(obj);
                    return th4;
                }
                fy9.e(obj);
                Throwable thJ2 = xu9.j(th3);
                this.b0 = null;
                this.c0 = null;
                this.Z = thJ2;
                this.a0 = 1;
                zm3.a(list, thJ2, mo3Var2, this);
                return mm7Var == hr1Var ? hr1Var : thJ2;
        }
    }
}
