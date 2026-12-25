package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e73 implements ComponentCallbacks, View.OnCreateContextMenuListener, fc4, ju7, yi3, ab6 {
    public static final Object L0 = new Object();
    public d73 A0;
    public boolean B0;
    public boolean C0;
    public String D0;
    public ic4 F0;
    public bb6 H0;
    public e26 I0;
    public final ArrayList J0;
    public final c73 K0;
    public Bundle V;
    public SparseArray W;
    public Bundle X;
    public Bundle Z;
    public e73 a0;
    public int c0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public r73 l0;
    public g73 m0;
    public e73 o0;
    public int p0;
    public int q0;
    public String r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean w0;
    public ViewGroup x0;
    public boolean y0;
    public int U = -1;
    public String Y = UUID.randomUUID().toString();
    public String b0 = null;
    public Boolean d0 = null;
    public r73 n0 = new r73();
    public final boolean v0 = true;
    public boolean z0 = true;
    public sb4 E0 = sb4.Y;
    public final ox4 G0 = new ox4();

    public e73() {
        new AtomicInteger();
        this.J0 = new ArrayList();
        this.K0 = new c73(this);
        l();
    }

    public final Context A() {
        g73 g73Var = this.m0;
        vn vnVar = g73Var == null ? null : g73Var.W;
        if (vnVar != null) {
            return vnVar;
        }
        ev2.s("Fragment ", this, " not attached to a context.");
        return null;
    }

    public final void B(int i, int i2, int i3, int i4) {
        if (this.A0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        d().b = i;
        d().c = i2;
        d().d = i3;
        d().e = i4;
    }

    public abstract d1a a();

    @Override // defpackage.ab6
    public final e26 c() {
        return (e26) this.I0.W;
    }

    public final d73 d() {
        if (this.A0 == null) {
            d73 d73Var = new d73();
            Object obj = L0;
            d73Var.f = obj;
            d73Var.g = obj;
            d73Var.h = obj;
            d73Var.i = null;
            this.A0 = d73Var;
        }
        return this.A0;
    }

    @Override // defpackage.yi3
    public final gu7 e() {
        Application application = null;
        if (this.l0 == null) {
            ev2.r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (this.H0 == null) {
            for (Context applicationContext = A().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
            }
            if (application == null && r73.F(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + A().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.H0 = new bb6(application, this, this.Z);
        }
        return this.H0;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.yi3
    public final gx4 f() {
        Application application;
        Context applicationContext = A().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && r73.F(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + A().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        gx4 gx4Var = new gx4(0);
        LinkedHashMap linkedHashMap = gx4Var.a;
        if (application != null) {
            linkedHashMap.put(fu7.d, application);
        }
        linkedHashMap.put(oj9.a, this);
        linkedHashMap.put(oj9.b, this);
        Bundle bundle = this.Z;
        if (bundle != null) {
            linkedHashMap.put(oj9.c, bundle);
        }
        return gx4Var;
    }

    public final r73 g() {
        if (this.m0 != null) {
            return this.n0;
        }
        ev2.s("Fragment ", this, " has not been attached yet.");
        return null;
    }

    @Override // defpackage.ju7
    public final iu7 h() {
        if (this.l0 == null) {
            ev2.r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (j() == 1) {
            ev2.r("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.l0.L.d;
        iu7 iu7Var = (iu7) map.get(this.Y);
        if (iu7Var != null) {
            return iu7Var;
        }
        iu7 iu7Var2 = new iu7();
        map.put(this.Y, iu7Var2);
        return iu7Var2;
    }

    @Override // defpackage.fc4
    public final ic4 i() {
        return this.F0;
    }

    public final int j() {
        sb4 sb4Var = this.E0;
        return (sb4Var == sb4.V || this.o0 == null) ? sb4Var.ordinal() : Math.min(sb4Var.ordinal(), this.o0.j());
    }

    public final r73 k() {
        r73 r73Var = this.l0;
        if (r73Var != null) {
            return r73Var;
        }
        ev2.s("Fragment ", this, " not associated with a fragment manager.");
        return null;
    }

    public final void l() {
        this.F0 = new ic4(this, true);
        this.I0 = new e26(new za6(this, new fa5(13, this)), 3);
        this.H0 = null;
        ArrayList arrayList = this.J0;
        c73 c73Var = this.K0;
        if (arrayList.contains(c73Var)) {
            return;
        }
        if (this.U < 0) {
            arrayList.add(c73Var);
            return;
        }
        e73 e73Var = c73Var.a;
        e73Var.I0.n();
        oj9.d(e73Var);
    }

    public final void m() {
        l();
        this.D0 = this.Y;
        this.Y = UUID.randomUUID().toString();
        this.e0 = false;
        this.f0 = false;
        this.g0 = false;
        this.h0 = false;
        this.i0 = false;
        this.k0 = 0;
        this.l0 = null;
        this.n0 = new r73();
        this.m0 = null;
        this.p0 = 0;
        this.q0 = 0;
        this.r0 = null;
        this.s0 = false;
        this.t0 = false;
    }

    public final boolean n() {
        if (this.s0) {
            return true;
        }
        r73 r73Var = this.l0;
        if (r73Var != null) {
            e73 e73Var = this.o0;
            r73Var.getClass();
            if (e73Var == null ? false : e73Var.n()) {
                return true;
            }
        }
        return false;
    }

    public final boolean o() {
        return this.k0 > 0;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.w0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g73 g73Var = this.m0;
        vn vnVar = g73Var == null ? null : g73Var.V;
        if (vnVar != null) {
            vnVar.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ev2.s("Fragment ", this, " not attached to an activity.");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.w0 = true;
    }

    public abstract void p();

    public void q(int i, int i2, Intent intent) {
        if (r73.F(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void r(Context context) {
        this.w0 = true;
        g73 g73Var = this.m0;
        if ((g73Var == null ? null : g73Var.V) != null) {
            this.w0 = true;
        }
    }

    public abstract void s(Bundle bundle);

    public abstract void t();

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.Y);
        if (this.p0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.p0));
        }
        if (this.r0 != null) {
            sb.append(" tag=");
            sb.append(this.r0);
        }
        sb.append(")");
        return sb.toString();
    }

    public abstract void u();

    public LayoutInflater v(Bundle bundle) {
        g73 g73Var = this.m0;
        if (g73Var == null) {
            ev2.r("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        vn vnVar = g73Var.Z;
        LayoutInflater layoutInflaterCloneInContext = vnVar.getLayoutInflater().cloneInContext(vnVar);
        layoutInflaterCloneInContext.setFactory2(this.n0.f);
        return layoutInflaterCloneInContext;
    }

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y();

    public void z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.n0.L();
        this.j0 = true;
        h();
    }
}
