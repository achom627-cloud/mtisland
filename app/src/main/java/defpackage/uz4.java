package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uz4 implements fc4, ju7, yi3, ab6 {
    public final xr U;
    public j05 V;
    public final Bundle W;
    public sb4 X;
    public final c05 Y;
    public final String Z;
    public final Bundle a0;
    public final wz4 b0 = new wz4(this);
    public final g77 c0 = new g77(new nz2(24, this));

    public uz4(xr xrVar, j05 j05Var, Bundle bundle, sb4 sb4Var, c05 c05Var, String str, Bundle bundle2) {
        this.U = xrVar;
        this.V = j05Var;
        this.W = bundle;
        this.X = sb4Var;
        this.Y = c05Var;
        this.Z = str;
        this.a0 = bundle2;
    }

    public final ra6 a() {
        return (ra6) this.c0.getValue();
    }

    @Override // defpackage.ab6
    public final e26 c() {
        return (e26) this.b0.h.W;
    }

    public final void d(sb4 sb4Var) {
        wz4 wz4Var = this.b0;
        wz4Var.getClass();
        wz4Var.k = sb4Var;
        wz4Var.b();
    }

    @Override // defpackage.yi3
    public final gu7 e() {
        return this.b0.l;
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof uz4)) {
            uz4 uz4Var = (uz4) obj;
            Bundle bundle = uz4Var.W;
            if (oz3.d(this.Z, uz4Var.Z) && oz3.d(this.V, uz4Var.V) && oz3.d(this.b0.j, uz4Var.b0.j) && oz3.d(c(), uz4Var.c())) {
                Bundle bundle2 = this.W;
                if (oz3.d(bundle2, bundle)) {
                    return true;
                }
                if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!oz3.d(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    @Override // defpackage.yi3
    public final gx4 f() {
        Application application;
        wz4 wz4Var = this.b0;
        wz4Var.getClass();
        gx4 gx4Var = new gx4(0);
        uz4 uz4Var = wz4Var.a;
        LinkedHashMap linkedHashMap = gx4Var.a;
        linkedHashMap.put(oj9.a, uz4Var);
        linkedHashMap.put(oj9.b, uz4Var);
        Bundle bundleA = wz4Var.a();
        if (bundleA != null) {
            linkedHashMap.put(oj9.c, bundleA);
        }
        xr xrVar = this.U;
        if (xrVar == null) {
            application = null;
        } else {
            Context context = xrVar.U;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            linkedHashMap.put(fu7.d, application2);
        }
        return gx4Var;
    }

    @Override // defpackage.ju7
    public final iu7 h() {
        wz4 wz4Var = this.b0;
        if (!wz4Var.i) {
            ev2.r("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (wz4Var.j.h == sb4.U) {
            ev2.r("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        c05 c05Var = wz4Var.e;
        if (c05Var == null) {
            ev2.r("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
            return null;
        }
        String str = wz4Var.f;
        str.getClass();
        LinkedHashMap linkedHashMap = c05Var.b;
        iu7 iu7Var = (iu7) linkedHashMap.get(str);
        if (iu7Var != null) {
            return iu7Var;
        }
        iu7 iu7Var2 = new iu7();
        linkedHashMap.put(str, iu7Var2);
        return iu7Var2;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.V.hashCode() + (this.Z.hashCode() * 31);
        Bundle bundle = this.W;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return c().hashCode() + ((this.b0.j.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // defpackage.fc4
    public final ic4 i() {
        return this.b0.j;
    }

    public final String toString() {
        return this.b0.toString();
    }
}
