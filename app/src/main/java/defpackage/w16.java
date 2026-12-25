package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w16 implements cc4 {
    public final /* synthetic */ int U;
    public final Object V;

    public /* synthetic */ w16(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ab6 ab6Var = (ab6) obj;
                if (rb4Var != rb4.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                fc4Var.i().f(this);
                Bundle bundleJ = ab6Var.c().j("androidx.savedstate.Restarter");
                if (bundleJ == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleJ.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    ev2.r("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    String str = stringArrayList.get(i2);
                    i2++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, w16.class.getClassLoader()).asSubclass(xa6.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(ab6Var instanceof ju7)) {
                                    e83.t(ab6Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                iu7 iu7VarH = ((ju7) ab6Var).h();
                                e26 e26VarC = ab6Var.c();
                                LinkedHashMap linkedHashMap = iu7VarH.a;
                                LinkedHashMap linkedHashMap2 = iu7VarH.a;
                                Iterator it = df1.r0(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    cu7 cu7Var = (cu7) linkedHashMap2.get(it.next());
                                    if (cu7Var != null) {
                                        x9a.a(cu7Var, e26VarC, ab6Var.i());
                                    }
                                }
                                if (!df1.r0(linkedHashMap2.keySet()).isEmpty()) {
                                    e26VarC.t();
                                }
                            } catch (Exception e) {
                                e83.p(hi0.k("Failed to instantiate ", str2), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        e83.p(kq5.o("Class ", str2, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                ui1 ui1Var = (ui1) obj;
                if (ui1Var.Y == null) {
                    ri1 ri1Var = (ri1) ui1Var.getLastNonConfigurationInstance();
                    if (ri1Var != null) {
                        ui1Var.Y = ri1Var.a;
                    }
                    if (ui1Var.Y == null) {
                        ui1Var.Y = new iu7();
                    }
                }
                ui1Var.U.f(this);
                return;
            case 2:
                new HashMap();
                ya3[] ya3VarArr = (ya3[]) obj;
                if (ya3VarArr.length > 0) {
                    ya3 ya3Var = ya3VarArr[0];
                    throw null;
                }
                if (ya3VarArr.length <= 0) {
                    return;
                }
                ya3 ya3Var2 = ya3VarArr[0];
                throw null;
            case 3:
                if (rb4Var == rb4.ON_STOP) {
                    ((e73) obj).getClass();
                    return;
                }
                return;
            default:
                if (rb4Var != rb4.ON_CREATE) {
                    e83.t(rb4Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    fc4Var.i().f(this);
                    ((va6) obj).b();
                    return;
                }
        }
    }
}
