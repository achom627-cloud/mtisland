package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x73 {
    public final ds1 a;
    public final gh5 b;
    public final e73 c;
    public boolean d = false;
    public int e = -1;

    public x73(ds1 ds1Var, gh5 gh5Var, ClassLoader classLoader, m73 m73Var, w73 w73Var) {
        this.a = ds1Var;
        this.b = gh5Var;
        e73 e73VarA = m73Var.a(w73Var.U);
        Bundle bundle = w73Var.d0;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        r73 r73Var = e73VarA.l0;
        if (r73Var != null && (r73Var.E || r73Var.F)) {
            ev2.r("Fragment already added and state has been saved");
            throw null;
        }
        e73VarA.Z = bundle;
        e73VarA.Y = w73Var.V;
        e73VarA.g0 = w73Var.W;
        e73VarA.i0 = true;
        e73VarA.p0 = w73Var.X;
        e73VarA.q0 = w73Var.Y;
        e73VarA.r0 = w73Var.Z;
        e73VarA.u0 = w73Var.a0;
        e73VarA.f0 = w73Var.b0;
        e73VarA.t0 = w73Var.c0;
        e73VarA.s0 = w73Var.e0;
        e73VarA.E0 = sb4.values()[w73Var.f0];
        Bundle bundle2 = w73Var.g0;
        if (bundle2 != null) {
            e73VarA.V = bundle2;
        } else {
            e73VarA.V = new Bundle();
        }
        this.c = e73VarA;
        if (r73.F(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + e73VarA);
        }
    }

    public final void a() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + e73Var);
        }
        Bundle bundle = e73Var.V;
        e73Var.n0.L();
        e73Var.U = 3;
        e73Var.w0 = false;
        e73Var.p();
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (r73.F(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + e73Var);
        }
        e73Var.V = null;
        r73 r73Var = e73Var.n0;
        r73Var.E = false;
        r73Var.F = false;
        r73Var.L.g = false;
        r73Var.t(4);
        this.a.y(false);
    }

    public final void b() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto ATTACHED: " + e73Var);
        }
        e73 e73Var2 = e73Var.a0;
        x73 x73Var = null;
        gh5 gh5Var = this.b;
        if (e73Var2 != null) {
            x73 x73Var2 = (x73) ((HashMap) gh5Var.W).get(e73Var2.Y);
            if (x73Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(e73Var);
                e73 e73Var3 = e73Var.a0;
                sb.append(" declared target fragment ");
                sb.append(e73Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            e73Var.b0 = e73Var.a0.Y;
            e73Var.a0 = null;
            x73Var = x73Var2;
        } else {
            String str = e73Var.b0;
            if (str != null && (x73Var = (x73) ((HashMap) gh5Var.W).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(e73Var);
                sb2.append(" declared target fragment ");
                ev2.r(kq5.q(sb2, e73Var.b0, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (x73Var != null) {
            x73Var.j();
        }
        r73 r73Var = e73Var.l0;
        e73Var.m0 = r73Var.t;
        e73Var.o0 = r73Var.v;
        ds1 ds1Var = this.a;
        ds1Var.E(false);
        ArrayList arrayList = e73Var.J0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e73 e73Var4 = ((c73) obj).a;
            e73Var4.I0.n();
            oj9.d(e73Var4);
        }
        arrayList.clear();
        e73Var.n0.b(e73Var.m0, e73Var.a(), e73Var);
        e73Var.U = 0;
        e73Var.w0 = false;
        e73Var.r(e73Var.m0.W);
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = e73Var.l0.m.iterator();
        while (it.hasNext()) {
            ((u73) it.next()).a();
        }
        r73 r73Var2 = e73Var.n0;
        r73Var2.E = false;
        r73Var2.F = false;
        r73Var2.L.g = false;
        r73Var2.t(0);
        ds1Var.z(false);
    }

    public final int c() {
        e73 e73Var = this.c;
        if (e73Var.l0 == null) {
            return e73Var.U;
        }
        int iMin = this.e;
        int iOrdinal = e73Var.E0.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (e73Var.g0) {
            boolean z = e73Var.h0;
            int i = this.e;
            if (z) {
                iMin = Math.max(i, 2);
            } else {
                iMin = i < 4 ? Math.min(iMin, e73Var.U) : Math.min(iMin, 1);
            }
        }
        if (!e73Var.e0) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = e73Var.x0;
        if (viewGroup != null) {
            ma2 ma2VarD = ma2.d(viewGroup, e73Var.k().D());
            ArrayList arrayList = ma2VarD.b;
            if (arrayList.size() > 0) {
                ((jy6) arrayList.get(0)).getClass();
                throw null;
            }
            ArrayList arrayList2 = ma2VarD.c;
            if (arrayList2.size() > 0) {
                ((jy6) arrayList2.get(0)).getClass();
                throw null;
            }
        }
        if (e73Var.f0) {
            iMin = e73Var.o() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (e73Var.y0 && e73Var.U < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (r73.F(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + e73Var);
        }
        return iMin;
    }

    public final void d() {
        Parcelable parcelable;
        int i = 3;
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto CREATED: " + e73Var);
        }
        boolean z = e73Var.C0;
        Bundle bundle = e73Var.V;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                e73Var.n0.Q(parcelable);
                r73 r73Var = e73Var.n0;
                r73Var.E = false;
                r73Var.F = false;
                r73Var.L.g = false;
                r73Var.t(1);
            }
            e73Var.U = 1;
            return;
        }
        ds1 ds1Var = this.a;
        ds1Var.F(false);
        Bundle bundle2 = e73Var.V;
        e73Var.n0.L();
        e73Var.U = 1;
        e73Var.w0 = false;
        e73Var.F0.a(new w16(i, e73Var));
        e73Var.I0.o(bundle2);
        e73Var.s(bundle2);
        e73Var.C0 = true;
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onCreate()");
        } else {
            e73Var.F0.d(rb4.ON_CREATE);
            ds1Var.A(false);
        }
    }

    public final void e() {
        String resourceName;
        e73 e73Var = this.c;
        if (e73Var.g0) {
            return;
        }
        if (r73.F(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + e73Var);
        }
        LayoutInflater layoutInflaterV = e73Var.v(e73Var.V);
        ViewGroup viewGroup = e73Var.x0;
        if (viewGroup == null) {
            int i = e73Var.q0;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + e73Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) e73Var.l0.u.e(i);
                if (viewGroup == null) {
                    if (!e73Var.i0) {
                        try {
                            resourceName = e73Var.A().getResources().getResourceName(e73Var.q0);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(e73Var.q0) + " (" + resourceName + ") for fragment " + e73Var);
                    }
                } else if (!(viewGroup instanceof h73)) {
                    y73 y73Var = z73.a;
                    z73.b(new v73(e73Var, "Attempting to add fragment " + e73Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    z73.a(e73Var).getClass();
                }
            }
        }
        e73Var.x0 = viewGroup;
        e73Var.z(layoutInflaterV, viewGroup, e73Var.V);
        e73Var.U = 2;
    }

    public final void f() throws Exception {
        boolean z;
        e73 e73VarT;
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom CREATED: " + e73Var);
        }
        int i = 0;
        boolean z2 = e73Var.f0 && !e73Var.o();
        gh5 gh5Var = this.b;
        if (z2) {
        }
        if (!z2) {
            t73 t73Var = (t73) gh5Var.Y;
            if (!((t73Var.b.containsKey(e73Var.Y) && t73Var.e) ? t73Var.f : true)) {
                String str = e73Var.b0;
                if (str != null && (e73VarT = gh5Var.t(str)) != null && e73VarT.u0) {
                    e73Var.a0 = e73VarT;
                }
                e73Var.U = 0;
                return;
            }
        }
        g73 g73Var = e73Var.m0;
        if (g73Var != null) {
            z = ((t73) gh5Var.Y).f;
        } else {
            vn vnVar = g73Var.W;
            z = vnVar != null ? !vnVar.isChangingConfigurations() : true;
        }
        if (z2 || z) {
            ((t73) gh5Var.Y).e(e73Var);
        }
        e73Var.n0.k();
        e73Var.F0.d(rb4.ON_DESTROY);
        e73Var.U = 0;
        e73Var.w0 = false;
        e73Var.C0 = false;
        e73Var.w0 = true;
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.B(false);
        ArrayList arrayListX = gh5Var.x();
        int size = arrayListX.size();
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            x73 x73Var = (x73) obj;
            if (x73Var != null) {
                e73 e73Var2 = x73Var.c;
                if (e73Var.Y.equals(e73Var2.b0)) {
                    e73Var2.a0 = e73Var;
                    e73Var2.b0 = null;
                }
            }
        }
        String str2 = e73Var.b0;
        if (str2 != null) {
            e73Var.a0 = gh5Var.t(str2);
        }
        gh5Var.D(this);
    }

    public final void g() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + e73Var);
        }
        ViewGroup viewGroup = e73Var.x0;
        e73Var.n0.t(1);
        e73Var.U = 1;
        e73Var.w0 = false;
        e73Var.t();
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onDestroyView()");
            return;
        }
        iu7 iu7VarH = e73Var.h();
        iu7VarH.getClass();
        as1 as1Var = as1.b;
        as1Var.getClass();
        gh5 gh5Var = new gh5(iu7VarH, ue4.c, as1Var);
        pb1 pb1VarA = m26.a(ue4.class);
        String strC = pb1VarA.c();
        if (strC == null) {
            ev2.o("Local and anonymous classes can not be ViewModels");
            return;
        }
        hy6 hy6Var = ((ue4) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC))).b;
        if (hy6Var.e() > 0) {
            hy6Var.f(0).getClass();
            e83.s();
            return;
        }
        e73Var.j0 = false;
        this.a.K(false);
        e73Var.x0 = null;
        e73Var.G0.f(null);
        e73Var.h0 = false;
    }

    public final void h() throws Exception {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + e73Var);
        }
        e73Var.U = -1;
        e73Var.w0 = false;
        e73Var.u();
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onDetach()");
            return;
        }
        r73 r73Var = e73Var.n0;
        if (!r73Var.G) {
            r73Var.k();
            e73Var.n0 = new r73();
        }
        this.a.C(false);
        e73Var.U = -1;
        e73Var.m0 = null;
        e73Var.o0 = null;
        e73Var.l0 = null;
        if (!e73Var.f0 || e73Var.o()) {
            t73 t73Var = (t73) this.b.Y;
            if (!((t73Var.b.containsKey(e73Var.Y) && t73Var.e) ? t73Var.f : true)) {
                return;
            }
        }
        if (r73.F(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + e73Var);
        }
        e73Var.m();
    }

    public final void i() {
        e73 e73Var = this.c;
        if (e73Var.g0 && e73Var.h0 && !e73Var.j0) {
            if (r73.F(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + e73Var);
            }
            e73Var.z(e73Var.v(e73Var.V), null, e73Var.V);
        }
    }

    public final void j() {
        gh5 gh5Var = this.b;
        boolean z = this.d;
        e73 e73Var = this.c;
        if (z) {
            if (r73.F(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + e73Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iC = c();
                int i = e73Var.U;
                if (iC == i) {
                    if (!z2 && i == -1 && e73Var.f0 && !e73Var.o()) {
                        if (r73.F(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + e73Var);
                        }
                        ((t73) gh5Var.Y).e(e73Var);
                        gh5Var.D(this);
                        if (r73.F(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + e73Var);
                        }
                        e73Var.m();
                    }
                    if (e73Var.B0) {
                        r73 r73Var = e73Var.l0;
                        if (r73Var != null && e73Var.e0 && r73.G(e73Var)) {
                            r73Var.D = true;
                        }
                        e73Var.B0 = false;
                        e73Var.n0.n();
                    }
                    return;
                }
                if (iC <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            e73Var.U = 1;
                            break;
                        case 2:
                            e73Var.h0 = false;
                            e73Var.U = 2;
                            break;
                        case 3:
                            if (r73.F(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + e73Var);
                            }
                            e73Var.U = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            e73Var.U = 5;
                            break;
                        case 6:
                            k();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            e73Var.U = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            e73Var.U = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom RESUMED: " + e73Var);
        }
        e73Var.n0.t(5);
        e73Var.F0.d(rb4.ON_PAUSE);
        e73Var.U = 6;
        e73Var.w0 = true;
        this.a.D(false);
    }

    public final void l(ClassLoader classLoader) {
        e73 e73Var = this.c;
        Bundle bundle = e73Var.V;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        e73Var.W = e73Var.V.getSparseParcelableArray("android:view_state");
        e73Var.X = e73Var.V.getBundle("android:view_registry_state");
        String string = e73Var.V.getString("android:target_state");
        e73Var.b0 = string;
        if (string != null) {
            e73Var.c0 = e73Var.V.getInt("android:target_req_state", 0);
        }
        boolean z = e73Var.V.getBoolean("android:user_visible_hint", true);
        e73Var.z0 = z;
        if (z) {
            return;
        }
        e73Var.y0 = true;
    }

    public final void m() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto RESUMED: " + e73Var);
        }
        d73 d73Var = e73Var.A0;
        View view = d73Var == null ? null : d73Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        e73Var.d().i = null;
        e73Var.n0.L();
        e73Var.n0.y(true);
        e73Var.U = 7;
        e73Var.w0 = false;
        e73Var.w0 = true;
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onResume()");
            return;
        }
        e73Var.F0.d(rb4.ON_RESUME);
        r73 r73Var = e73Var.n0;
        r73Var.E = false;
        r73Var.F = false;
        r73Var.L.g = false;
        r73Var.t(7);
        this.a.G(false);
        e73Var.V = null;
        e73Var.W = null;
        e73Var.X = null;
    }

    public final void n() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto STARTED: " + e73Var);
        }
        e73Var.n0.L();
        e73Var.n0.y(true);
        e73Var.U = 5;
        e73Var.w0 = false;
        e73Var.x();
        if (!e73Var.w0) {
            ev2.h(e73Var, " did not call through to super.onStart()");
            return;
        }
        e73Var.F0.d(rb4.ON_START);
        r73 r73Var = e73Var.n0;
        r73Var.E = false;
        r73Var.F = false;
        r73Var.L.g = false;
        r73Var.t(5);
        this.a.I(false);
    }

    public final void o() {
        boolean zF = r73.F(3);
        e73 e73Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom STARTED: " + e73Var);
        }
        r73 r73Var = e73Var.n0;
        r73Var.F = true;
        r73Var.L.g = true;
        r73Var.t(4);
        e73Var.F0.d(rb4.ON_STOP);
        e73Var.U = 4;
        e73Var.w0 = false;
        e73Var.y();
        if (e73Var.w0) {
            this.a.J(false);
        } else {
            ev2.h(e73Var, " did not call through to super.onStop()");
        }
    }

    public x73(ds1 ds1Var, gh5 gh5Var, e73 e73Var) {
        this.a = ds1Var;
        this.b = gh5Var;
        this.c = e73Var;
    }

    public x73(ds1 ds1Var, gh5 gh5Var, e73 e73Var, w73 w73Var) {
        this.a = ds1Var;
        this.b = gh5Var;
        this.c = e73Var;
        e73Var.W = null;
        e73Var.X = null;
        e73Var.k0 = 0;
        e73Var.h0 = false;
        e73Var.e0 = false;
        e73 e73Var2 = e73Var.a0;
        e73Var.b0 = e73Var2 != null ? e73Var2.Y : null;
        e73Var.a0 = null;
        Bundle bundle = w73Var.g0;
        if (bundle != null) {
            e73Var.V = bundle;
        } else {
            e73Var.V = new Bundle();
        }
    }
}
