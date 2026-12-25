package defpackage;

import android.os.Build;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c27 {
    public static final fw a;
    public static final jl4 b;
    public static final jl4 c;

    static {
        Class cls = Long.TYPE;
        cls.getClass();
        a = new fw("camera2.streamSpec.streamUseCase", cls, null);
        jl4 jl4Var = new jl4();
        int i = Build.VERSION.SDK_INT;
        sp7 sp7Var = sp7.X;
        sp7 sp7Var2 = sp7.U;
        sp7 sp7Var3 = sp7.V;
        if (i >= 33) {
            sp7 sp7Var4 = sp7.Z;
            sp7 sp7Var5 = sp7.W;
            jl4Var.put(4L, bt.K(new sp7[]{sp7Var3, sp7Var4, sp7Var5}));
            jl4Var.put(1L, bt.K(new sp7[]{sp7Var3, sp7Var4, sp7Var5}));
            jl4Var.put(2L, wm6.g(sp7Var2));
            jl4Var.put(3L, wm6.g(sp7Var));
        }
        b = jl4Var.b();
        jl4 jl4Var2 = new jl4();
        if (i >= 33) {
            jl4Var2.put(4L, bt.K(new sp7[]{sp7Var3, sp7Var2, sp7Var}));
            jl4Var2.put(3L, bt.K(new sp7[]{sp7Var3, sp7Var}));
        }
        c = jl4Var2.b();
    }

    public static bg0 a(zl1 zl1Var, Long l) {
        fw fwVar = a;
        if (zl1Var.a(fwVar) && oz3.d(zl1Var.h(fwVar), l)) {
            return null;
        }
        zx4 zx4VarG = zx4.g(zl1Var);
        zx4VarG.r(fwVar, l);
        return new bg0(zx4VarG);
    }

    public static boolean b(sp7 sp7Var, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (sp7Var != sp7.Y) {
            Long lValueOf = Long.valueOf(j);
            jl4 jl4Var = b;
            if (!jl4Var.containsKey(lValueOf)) {
                return false;
            }
            Object obj = jl4Var.get(Long.valueOf(j));
            obj.getClass();
            return ((Set) obj).contains(sp7Var);
        }
        Long lValueOf2 = Long.valueOf(j);
        jl4 jl4Var2 = c;
        if (!jl4Var2.containsKey(lValueOf2)) {
            return false;
        }
        Object obj2 = jl4Var2.get(Long.valueOf(j));
        obj2.getClass();
        Set set = (Set) obj2;
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((sp7) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(zl1 zl1Var, sp7 sp7Var) {
        Object objC = zl1Var.c(qp7.L, Boolean.FALSE);
        objC.getClass();
        if (((Boolean) objC).booleanValue()) {
            return false;
        }
        fw fwVar = fs3.V;
        if (!zl1Var.a(fwVar)) {
            return false;
        }
        Object objH = zl1Var.h(fwVar);
        objH.getClass();
        return sp7Var.ordinal() == 0 && ((Number) objH).intValue() == 2;
    }
}
