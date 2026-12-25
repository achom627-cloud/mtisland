package defpackage;

import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wv9 extends e67 implements o93 {
    public int Y;
    public /* synthetic */ u13 Z;
    public /* synthetic */ Throwable a0;
    public final /* synthetic */ gh5 b0;
    public final /* synthetic */ kf1 c0;
    public final /* synthetic */ AtomicReference d0;
    public final /* synthetic */ ky6 e0;
    public final /* synthetic */ long f0;
    public final /* synthetic */ AtomicInteger g0;
    public final /* synthetic */ AtomicInteger h0;
    public final /* synthetic */ AtomicInteger i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv9(gh5 gh5Var, kf1 kf1Var, AtomicReference atomicReference, ky6 ky6Var, long j, AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, rp1 rp1Var) {
        super(3, rp1Var);
        this.b0 = gh5Var;
        this.c0 = kf1Var;
        this.d0 = atomicReference;
        this.e0 = ky6Var;
        this.f0 = j;
        this.g0 = atomicInteger;
        this.h0 = atomicInteger2;
        this.i0 = atomicInteger3;
    }

    @Override // defpackage.o93
    public final /* bridge */ /* synthetic */ Object h(Object obj, Object obj2, Object obj3) {
        AtomicInteger atomicInteger = this.h0;
        AtomicInteger atomicInteger2 = this.i0;
        wv9 wv9Var = new wv9(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, atomicInteger, atomicInteger2, (rp1) obj3);
        wv9Var.Z = (u13) obj;
        wv9Var.a0 = (Throwable) obj2;
        return wv9Var.x(mm7.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        j4a j4aVar;
        int i = this.Y;
        fy9.e(obj);
        if (i == 0) {
            u13 u13Var = this.Z;
            Throwable th = this.a0;
            Object[] objArr = {CancellationException.class};
            boolean z = false;
            AtomicReference atomicReference = this.d0;
            if (th == null) {
                j4aVar = (j4a) atomicReference.get();
                if (j4aVar == null) {
                    j4aVar = j4a.V;
                }
            } else {
                int i2 = 0;
                while (i2 <= 0) {
                    Object obj2 = objArr[i2];
                    if (obj2 instanceof Class) {
                        if (((Class) obj2).isInstance(th)) {
                            break;
                        }
                        i2++;
                    } else {
                        if (obj2.equals(th)) {
                            break;
                        }
                        i2++;
                    }
                }
                if (i2 == -1) {
                    j4aVar = (j4a) atomicReference.get();
                    if (j4aVar == null) {
                        j4aVar = j4a.V;
                    }
                } else if (i2 != 0) {
                    j4aVar = j4a.e0;
                } else {
                    j4aVar = (j4a) atomicReference.get();
                    if (j4aVar == null) {
                        j4aVar = j4a.Y;
                    }
                }
            }
            int i3 = this.g0.get();
            int i4 = this.h0.get();
            int i5 = this.i0.get();
            Long lValueOf = Long.valueOf((SystemClock.elapsedRealtime() - this.f0) & Long.MAX_VALUE);
            gh5 gh5Var = this.b0;
            gh5Var.X = lValueOf;
            gh5Var.W = Integer.valueOf(i3);
            gh5Var.V = j4aVar;
            kf1 kf1Var = new kf1(21, z);
            maa maaVar = new maa(gh5Var);
            kf1 kf1Var2 = this.c0;
            kf1Var2.W = maaVar;
            kf1Var2.X = Integer.valueOf(i4);
            kf1Var2.Y = Integer.valueOf(i5);
            kf1Var.Y = new n48(kf1Var2);
            this.e0.V.a(new cf(kf1Var, 0), l4a.c6);
            if (th == null) {
                this.Z = null;
                this.Y = 1;
                Object objB = u13Var.b(my6.a, this);
                hr1 hr1Var = hr1.U;
                if (objB == hr1Var) {
                    return hr1Var;
                }
            }
        }
        return mm7.a;
    }
}
