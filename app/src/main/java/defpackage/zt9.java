package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt9 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ tw0 a0;
    public final /* synthetic */ ky6 b0;
    public final /* synthetic */ AtomicBoolean c0;
    public final /* synthetic */ gh5 d0;
    public final /* synthetic */ long e0;
    public final /* synthetic */ AtomicInteger f0;
    public final /* synthetic */ AtomicInteger g0;
    public final /* synthetic */ AtomicInteger h0;
    public final /* synthetic */ AtomicReference i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt9(tw0 tw0Var, rp1 rp1Var, ky6 ky6Var, AtomicBoolean atomicBoolean, gh5 gh5Var, long j, AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicReference atomicReference) {
        super(2, rp1Var);
        this.a0 = tw0Var;
        this.b0 = ky6Var;
        this.c0 = atomicBoolean;
        this.d0 = gh5Var;
        this.e0 = j;
        this.f0 = atomicInteger;
        this.g0 = atomicInteger2;
        this.h0 = atomicInteger3;
        this.i0 = atomicReference;
    }

    @Override // defpackage.n93
    public final /* bridge */ /* synthetic */ Object k(Object obj, Object obj2) {
        return ((zt9) v((rp1) obj2, (u13) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        zt9 zt9Var = new zt9(this.a0, rp1Var, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0);
        zt9Var.Z = obj;
        return zt9Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        fy9.e(obj);
        if (i == 0) {
            ur9 ur9Var = new ur9((u13) this.Z, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0);
            this.Y = 1;
            Object objA = this.a0.a(ur9Var, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        }
        return mm7.a;
    }
}
