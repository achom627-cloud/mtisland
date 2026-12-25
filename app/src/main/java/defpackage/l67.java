package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l67 extends ku4 implements pq5, dc2, oq5 {
    public Object i0;
    public Object j0;
    public Object[] k0;
    public PointerInputEventHandler l0;
    public dz6 m0;
    public dq5 n0 = h67.a;
    public final ty4 o0;
    public final ty4 p0;
    public final ty4 q0;
    public dq5 r0;
    public long s0;

    public l67(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.i0 = obj;
        this.j0 = obj2;
        this.k0 = objArr;
        this.l0 = pointerInputEventHandler;
        ty4 ty4Var = new ty4(new k67[16]);
        this.o0 = ty4Var;
        this.p0 = ty4Var;
        this.q0 = new ty4(new k67[16]);
        this.s0 = 0L;
    }

    @Override // defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        this.s0 = j;
        if (eq5Var == eq5.U) {
            this.n0 = dq5Var;
        }
        rp1 rp1Var = null;
        if (this.m0 == null) {
            this.m0 = t7a.e(L0(), null, jr1.X, new yk3(this, rp1Var, 22), 1);
        }
        Y0(dq5Var, eq5Var);
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!ag9.e((lq5) list.get(i))) {
                this.r0 = dq5Var;
            }
        }
        dq5Var = null;
        this.r0 = dq5Var;
    }

    @Override // defpackage.ku4
    public final void Q0() {
        Z0();
    }

    public final Object X0(n93 n93Var, rp1 rp1Var) {
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        k67 k67Var = new k67(this, wl0Var);
        synchronized (this.p0) {
            this.o0.c(k67Var);
            new x96(o6a.c(o6a.a(k67Var, k67Var, n93Var))).j(mm7.a);
        }
        wl0Var.z(new ng(4, k67Var));
        return wl0Var.v();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x000d, B:13:0x001b, B:14:0x0020, B:17:0x0023, B:20:0x002f, B:22:0x0037, B:24:0x003b, B:25:0x0040, B:26:0x0043, B:28:0x004c, B:30:0x0054, B:32:0x0058), top: B:41:0x000d }] */
    public final void Y0(dq5 dq5Var, eq5 eq5Var) {
        Object[] objArr;
        int i;
        int i2;
        k67 k67Var;
        wl0 wl0Var;
        wl0 wl0Var2;
        synchronized (this.p0) {
            ty4 ty4Var = this.q0;
            ty4Var.e(ty4Var.W, this.o0);
        }
        try {
            int iOrdinal = eq5Var.ordinal();
            if (iOrdinal == 0) {
                ty4 ty4Var2 = this.q0;
                objArr = ty4Var2.U;
                i = ty4Var2.W;
                for (i2 = 0; i2 < i; i2++) {
                    k67Var = (k67) objArr[i2];
                    if (eq5Var != k67Var.X && (wl0Var = k67Var.W) != null) {
                        k67Var.W = null;
                        wl0Var.j(dq5Var);
                    }
                }
            } else if (iOrdinal == 1) {
                ty4 ty4Var3 = this.q0;
                int i3 = ty4Var3.W - 1;
                Object[] objArr2 = ty4Var3.U;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        k67 k67Var2 = (k67) objArr2[i3];
                        if (eq5Var == k67Var2.X && (wl0Var2 = k67Var2.W) != null) {
                            k67Var2.W = null;
                            wl0Var2.j(dq5Var);
                        }
                        i3--;
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw new ii1();
                }
                ty4 ty4Var4 = this.q0;
                objArr = ty4Var4.U;
                i = ty4Var4.W;
                while (i2 < i) {
                    k67Var = (k67) objArr[i2];
                    if (eq5Var != k67Var.X) {
                    }
                }
            }
            this.q0.j();
        } catch (Throwable th) {
            this.q0.j();
            throw th;
        }
    }

    public final void Z0() {
        dz6 dz6Var = this.m0;
        if (dz6Var != null) {
            dz6Var.w(new pu4("Pointer input was reset", 2));
            this.m0 = null;
        }
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        Z0();
    }

    @Override // defpackage.dc2
    public final float b() {
        return x99.h(this).s0.b();
    }

    @Override // defpackage.oq5
    public final void i0() {
        Z0();
    }

    @Override // defpackage.oq5
    public final void n0() {
        dq5 dq5Var = this.r0;
        if (dq5Var == null) {
            return;
        }
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((lq5) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    lq5 lq5Var = (lq5) list.get(i2);
                    long j = lq5Var.a;
                    long j2 = lq5Var.c;
                    long j3 = lq5Var.b;
                    float f = lq5Var.e;
                    boolean z = lq5Var.d;
                    arrayList.add(new lq5(j, j3, j2, false, f, j3, j2, z, z, lq5Var.i, 0L, 1.0f, 0L));
                }
                dq5 dq5Var2 = new dq5(arrayList, null);
                this.n0 = dq5Var2;
                Y0(dq5Var2, eq5.U);
                Y0(dq5Var2, eq5.V);
                Y0(dq5Var2, eq5.W);
                this.r0 = null;
                return;
            }
        }
    }

    @Override // defpackage.dc2
    public final float o() {
        return x99.h(this).s0.o();
    }
}
