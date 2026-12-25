package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bb6 implements gu7 {
    public final Application a;
    public final fu7 b;
    public final Bundle c;
    public final ic4 d;
    public final e26 e;

    public bb6(Application application, ab6 ab6Var, Bundle bundle) {
        fu7 fu7Var;
        this.e = ab6Var.c();
        this.d = ab6Var.i();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (fu7.c == null) {
                fu7.c = new fu7(application);
            }
            fu7Var = fu7.c;
            fu7Var.getClass();
        } else {
            fu7Var = new fu7(null);
        }
        this.b = fu7Var;
    }

    @Override // defpackage.gu7
    public final cu7 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        ev2.o("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.gu7
    public final cu7 b(Class cls, gx4 gx4Var) {
        LinkedHashMap linkedHashMap = gx4Var.a;
        String str = (String) linkedHashMap.get(nv9.a);
        if (str == null) {
            ev2.r("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(oj9.a) == null || linkedHashMap.get(oj9.b) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            ev2.r("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(fu7.d);
        boolean zIsAssignableFrom = ti.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? cb6.a(cls, cb6.b) : cb6.a(cls, cb6.a);
        if (constructorA == null) {
            return this.b.b(cls, gx4Var);
        }
        return (!zIsAssignableFrom || application == null) ? cb6.b(cls, constructorA, oj9.c(gx4Var)) : cb6.b(cls, constructorA, application, oj9.c(gx4Var));
    }

    @Override // defpackage.gu7
    public final cu7 c(pb1 pb1Var, gx4 gx4Var) {
        return b(a7a.b(pb1Var), gx4Var);
    }

    public final cu7 d(Class cls, String str) {
        ra6 ra6Var;
        ic4 ic4Var = this.d;
        if (ic4Var == null) {
            b66.o("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = ti.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? cb6.a(cls, cb6.b) : cb6.a(cls, cb6.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            if (hu7.a == null) {
                hu7.a = new hu7();
            }
            hu7.a.getClass();
            return b7a.b(cls);
        }
        e26 e26Var = this.e;
        e26Var.getClass();
        Bundle bundleJ = e26Var.j(str);
        if (bundleJ == null) {
            bundleJ = this.c;
        }
        if (bundleJ == null) {
            ra6Var = new ra6();
        } else {
            ClassLoader classLoader = ra6.class.getClassLoader();
            classLoader.getClass();
            bundleJ.setClassLoader(classLoader);
            jl4 jl4Var = new jl4(bundleJ.size());
            for (String str2 : bundleJ.keySet()) {
                str2.getClass();
                jl4Var.put(str2, bundleJ.get(str2));
            }
            ra6Var = new ra6(jl4Var.b());
        }
        sa6 sa6Var = new sa6(str, ra6Var);
        sa6Var.g(ic4Var, e26Var);
        sb4 sb4Var = ic4Var.h;
        if (sb4Var == sb4.V || sb4Var.compareTo(sb4.X) >= 0) {
            e26Var.t();
        } else {
            ic4Var.a(new t92(ic4Var, e26Var));
        }
        cu7 cu7VarB = (!zIsAssignableFrom || application == null) ? cb6.b(cls, constructorA, ra6Var) : cb6.b(cls, constructorA, application, ra6Var);
        cu7VarB.a("androidx.lifecycle.savedstate.vm.tag", sa6Var);
        return cu7VarB;
    }

    public bb6() {
        this.b = new fu7(null);
    }
}
