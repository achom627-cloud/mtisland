package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r1a {
    public static kt3 a;
    public static final /* synthetic */ int b = 0;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Alarm", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(12.5f, 8.0f);
        bj5Var.h(11.0f, 8.0f);
        bj5Var.o(6.0f);
        bj5Var.i(4.75f, 2.85f);
        j33.t(bj5Var, 0.75f, -1.23f, -4.0f, -2.37f);
        bj5Var.j(17.337f, 1.81f);
        bj5Var.i(4.607f, 3.845f);
        j33.t(bj5Var, -1.28f, 1.535f, -4.61f, -3.843f);
        bj5Var.j(6.663f, 1.81f);
        bj5Var.i(1.282f, 1.536f);
        bj5Var.h(3.337f, 7.19f);
        bj5Var.i(-1.28f, -1.536f);
        bj5Var.c();
        bj5Var.j(12.0f, 4.0f);
        bj5Var.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5Var.m(4.03f, 9.0f, 9.0f, 9.0f);
        bj5Var.m(9.0f, -4.03f, 9.0f, -9.0f);
        bj5Var.m(-4.03f, -9.0f, -9.0f, -9.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 20.0f);
        bj5Var.e(-3.86f, 0.0f, -7.0f, -3.14f, -7.0f, -7.0f);
        bj5Var.m(3.14f, -7.0f, 7.0f, -7.0f);
        bj5Var.m(7.0f, 3.14f, 7.0f, 7.0f);
        bj5Var.m(-3.14f, 7.0f, -7.0f, 7.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final sc7 b(nk6 nk6Var) {
        z83 z83Var;
        ArrayList arrayList = new ArrayList();
        Object objG = nk6Var.U.g(mk6.a);
        if (objG == null) {
            objG = null;
        }
        l1 l1Var = (l1) objG;
        if (l1Var == null || (z83Var = (z83) l1Var.b) == null || !((Boolean) z83Var.n(arrayList)).booleanValue()) {
            return null;
        }
        return (sc7) arrayList.get(0);
    }

    public static final ri c(wi wiVar, int i) {
        Object next;
        Iterator<T> it = wiVar.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((u64) ((Map.Entry) next).getKey()).V != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (ri) entry.getValue();
        }
        return null;
    }

    public static final String d(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
