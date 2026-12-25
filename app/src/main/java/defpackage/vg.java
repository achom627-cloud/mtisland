package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg extends ku4 implements kl1, l95, kj2, a64 {
    public final nx4 i0;
    public final x83 j0;
    public float k0;
    public boolean m0;
    public lo8 q0;
    public u76 r0;
    public h76 s0;
    public i76 t0;
    public long l0 = 0;
    public final yx4 n0 = new yx4();
    public final lj o0 = pk4.a(0.0f);
    public final lj p0 = pk4.a(0.0f);

    public vg(nx4 nx4Var, tb2 tb2Var) {
        this.i0 = nx4Var;
        this.j0 = tb2Var;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        X0(false);
        t7a.e(L0(), null, null, new xi5(this, (rp1) null, 7), 3);
    }

    @Override // defpackage.l95
    public final void Q() {
        X0(true);
    }

    @Override // defpackage.ku4
    public final void Q0() throws Throwable {
        h76 h76Var = this.s0;
        if (h76Var != null) {
            this.t0 = null;
            df9.h(this);
            e26 e26Var = h76Var.a0;
            i76 i76Var = (i76) ((LinkedHashMap) e26Var.V).get(this);
            if (i76Var != null) {
                i76Var.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) e26Var.V;
                i76 i76Var2 = (i76) linkedHashMap.get(this);
                if (i76Var2 != null) {
                }
                linkedHashMap.remove(this);
                h76Var.W.add(i76Var);
            }
        }
        this.q0 = null;
        this.r0 = null;
        this.m0 = false;
        this.l0 = 0L;
        this.k0 = 0.0f;
        this.n0.d();
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) throws Throwable {
        long j;
        w64Var.a();
        cm0 cm0Var = w64Var.U;
        am0 am0VarQ = cm0Var.V.q();
        i76 i76Var = this.t0;
        if (i76Var != null) {
            u76 u76VarX0 = X0(false);
            float f = u76VarX0.d instanceof s76 ? 0.1f : 0.0f;
            i76Var.e(f, ln4.i(this.k0), this.l0, u76VarX0.c.a());
            i76Var.draw(zb.a(am0VarQ));
        }
        float fFloatValue = ((Number) this.o0.e()).floatValue();
        if (fFloatValue > 0.0f) {
            u76 u76VarX1 = X0(false);
            long jB = ef1.b(fFloatValue, u76VarX1.c.a());
            if (u76VarX1.a) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
                ic1 ic1Var = cm0Var.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).F(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                    j = jY;
                    try {
                        lj2.x(w64Var, jB, this.k0, 0L, null, 0, 124);
                        uq1.r(ic1Var, j);
                    } catch (Throwable th) {
                        th = th;
                        uq1.r(ic1Var, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jY;
                }
            } else {
                lj2.x(w64Var, jB, this.k0, 0L, null, 0, 124);
            }
        }
        if (((Number) this.p0.e()).floatValue() > 0.0f) {
            lo8 lo8Var = this.q0;
            if (lo8Var == null) {
                lo8Var = new lo8(this);
            }
            this.q0 = lo8Var;
            X0(false);
        }
    }

    public final u76 X0(boolean z) {
        boolean z2;
        u76 u76Var = this.r0;
        j26 j26Var = new j26();
        if (z || u76Var == null) {
            b79.a(this, new ga5(8, j26Var, this));
            Object obj = j26Var.U;
            if (obj == null) {
                oz3.i("resolvedConfiguration");
                throw null;
            }
            z2 = !((u76) obj).equals(u76Var);
        } else {
            j26Var.U = u76Var;
            z2 = false;
        }
        Object obj2 = j26Var.U;
        if (obj2 == null) {
            oz3.i("resolvedConfiguration");
            throw null;
        }
        u76 u76Var2 = (u76) obj2;
        this.r0 = u76Var2;
        if (z2) {
            Z0(u76Var2);
            df9.h(this);
        }
        Object obj3 = j26Var.U;
        if (obj3 != null) {
            return (u76) obj3;
        }
        oz3.i("resolvedConfiguration");
        throw null;
    }

    public final void Y0(ws5 ws5Var) {
        i76 i76Var;
        if (!(ws5Var instanceof us5)) {
            if (ws5Var instanceof vs5) {
                i76 i76Var2 = this.t0;
                if (i76Var2 != null) {
                    i76Var2.d();
                    return;
                }
                return;
            }
            if (!(ws5Var instanceof ts5) || (i76Var = this.t0) == null) {
                return;
            }
            i76Var.d();
            return;
        }
        us5 us5Var = (us5) ws5Var;
        long j = this.l0;
        float f = this.k0;
        h76 h76Var = this.s0;
        if (h76Var == null) {
            Object obj = (View) d39.b(this, id.f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    b66.m("Couldn't find a valid parent for ", obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    h76 h76Var2 = new h76(viewGroup.getContext());
                    viewGroup.addView(h76Var2);
                    h76Var = h76Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof h76) {
                        h76Var = (h76) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.s0 = h76Var;
        }
        ArrayList arrayList = h76Var.V;
        e26 e26Var = h76Var.a0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) e26Var.V;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) e26Var.V;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) e26Var.W;
        i76 i76Var3 = (i76) linkedHashMap.get(this);
        if (i76Var3 == null) {
            ArrayList arrayList2 = h76Var.W;
            arrayList2.getClass();
            i76Var3 = (i76) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (i76Var3 == null) {
                if (h76Var.b0 > qz8.i(arrayList)) {
                    i76Var3 = new i76(h76Var.getContext());
                    h76Var.addView(i76Var3);
                    arrayList.add(i76Var3);
                } else {
                    i76Var3 = (i76) arrayList.get(h76Var.b0);
                    vg vgVar = (vg) linkedHashMap3.get(i76Var3);
                    if (vgVar != null) {
                        vgVar.t0 = null;
                        df9.h(vgVar);
                        i76 i76Var4 = (i76) linkedHashMap2.get(vgVar);
                        if (i76Var4 != null) {
                        }
                        linkedHashMap2.remove(vgVar);
                        i76Var3.c();
                    }
                }
                int i2 = h76Var.b0;
                if (i2 < h76Var.U - 1) {
                    h76Var.b0 = i2 + 1;
                } else {
                    h76Var.b0 = 0;
                }
            }
            linkedHashMap2.put(this, i76Var3);
            linkedHashMap3.put(i76Var3, this);
        }
        u76 u76VarX0 = X0(false);
        i76 i76Var5 = i76Var3;
        i76Var5.b(us5Var, u76VarX0.a, j, ln4.i(f), u76VarX0.c.a(), u76VarX0.d instanceof s76 ? 0.1f : 0.0f, new o8(2, this));
        this.t0 = i76Var5;
        df9.h(this);
    }

    public final boolean Z0(u76 u76Var) {
        float fC;
        if (!this.m0) {
            return false;
        }
        dc2 dc2Var = x99.h(this).s0;
        if (Float.isNaN(u76Var.b)) {
            boolean z = u76Var.a;
            long j = this.l0;
            fC = p95.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)))) << 32)) / 2.0f;
            if (z) {
                fC += dc2Var.C(10.0f);
            }
        } else {
            fC = dc2Var.C(u76Var.b);
        }
        boolean z2 = this.k0 == fC;
        boolean z3 = !z2;
        if (!z2) {
            this.k0 = fC;
        }
        return z3;
    }

    @Override // defpackage.a64, defpackage.zn4
    public final void c(long j) {
        this.m0 = true;
        this.l0 = m6a.f(j);
        if (Z0(X0(false))) {
            df9.h(this);
        }
        yx4 yx4Var = this.n0;
        Object[] objArr = yx4Var.a;
        int i = yx4Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            Y0((ws5) objArr[i2]);
        }
        yx4Var.d();
    }
}
