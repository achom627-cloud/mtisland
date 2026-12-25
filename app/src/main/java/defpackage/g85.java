package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g85 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ m85 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g85(m85 m85Var, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.Z = m85Var;
        this.a0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((g85) v(rp1Var, gr1Var)).x(mm7Var);
            case 1:
                ((g85) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 2:
                return ((g85) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                return ((g85) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        m85 m85Var = this.Z;
        switch (i) {
            case 0:
                return new g85(m85Var, rp1Var, 0);
            case 1:
                return new g85(m85Var, this.a0, rp1Var);
            case 2:
                return new g85(m85Var, rp1Var, 2);
            default:
                return new g85(m85Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        m85 m85Var = this.Z;
        switch (i) {
            case 0:
                int i2 = this.a0;
                if (i2 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var = m85Var.h;
                    this.a0 = 1;
                    if (dq6Var.b(kl7.a, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 1:
                fy9.e(obj);
                m85Var.f.r().b(new ff1(this.a0, 1));
                return mm7Var;
            case 2:
                int i3 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var2 = m85Var.h;
                    List list = rd2.b;
                    jl7 jl7Var = new jl7(rd2.c(-16777216));
                    this.a0 = 1;
                    if (dq6Var2.b(jl7Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i4 = this.a0;
                if (i4 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var3 = m85Var.h;
                    tl7 tl7Var = new tl7(R.string.warning_enable_feature_to_change);
                    this.a0 = 1;
                    if (dq6Var3.b(tl7Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g85(m85 m85Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = m85Var;
    }
}
