package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r81 extends s81 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Z = AtomicIntegerFieldUpdater.newUpdater(r81.class, "consumed$volatile");
    public final q81 X;
    public final boolean Y;
    private volatile /* synthetic */ int consumed$volatile;

    public /* synthetic */ r81(q81 q81Var, boolean z) {
        this(q81Var, z, gr2.U, -3, f90.U);
    }

    @Override // defpackage.s81, defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        int i = this.V;
        hr1 hr1Var = hr1.U;
        if (i == -3) {
            boolean z = this.Y;
            if (z && Z.getAndSet(this, 1) == 1) {
                ev2.r("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objA = rz9.a(u13Var, this.X, z, rp1Var);
            if (objA == hr1Var) {
                return objA;
            }
        } else {
            Object objA2 = super.a(u13Var, rp1Var);
            if (objA2 == hr1Var) {
                return objA2;
            }
        }
        return mm7.a;
    }

    @Override // defpackage.s81
    public final String e() {
        return "channel=" + this.X;
    }

    @Override // defpackage.s81
    public final Object f(cv5 cv5Var, rp1 rp1Var) {
        Object objA = rz9.a(new kl6(cv5Var), this.X, this.Y, rp1Var);
        return objA == hr1.U ? objA : mm7.a;
    }

    @Override // defpackage.s81
    public final s81 g(xq1 xq1Var, int i, f90 f90Var) {
        return new r81(this.X, this.Y, xq1Var, i, f90Var);
    }

    @Override // defpackage.s81
    public final t13 h() {
        return new r81(this.X, this.Y);
    }

    @Override // defpackage.s81
    public final q81 i(gr1 gr1Var) {
        if (!this.Y || Z.getAndSet(this, 1) != 1) {
            return this.V == -3 ? this.X : super.i(gr1Var);
        }
        ev2.r("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public r81(q81 q81Var, boolean z, xq1 xq1Var, int i, f90 f90Var) {
        super(xq1Var, i, f90Var);
        this.X = q81Var;
        this.Y = z;
    }
}
