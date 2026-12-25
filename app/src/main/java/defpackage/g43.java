package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g43 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ nx4 a0;
    public final /* synthetic */ oy4 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g43(nx4 nx4Var, oy4 oy4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = nx4Var;
        this.b0 = oy4Var;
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
        return ((g43) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new g43(this.a0, this.b0, rp1Var, 0);
            default:
                return new g43(this.a0, this.b0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        int i = this.Y;
        oy4 oy4Var = this.b0;
        nx4 nx4Var = this.a0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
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
                ArrayList arrayList = new ArrayList();
                dq6 dq6Var = nx4Var.a;
                f43 f43Var = new f43(arrayList, oy4Var, 0);
                this.Z = 1;
                dq6Var.a(f43Var, this);
                return hr1Var;
            default:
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
                ArrayList arrayList2 = new ArrayList();
                dq6 dq6Var2 = nx4Var.a;
                f43 f43Var2 = new f43(arrayList2, oy4Var, 1);
                this.Z = 1;
                dq6Var2.a(f43Var2, this);
                return hr1Var;
        }
    }
}
