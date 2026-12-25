package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s09 {
    public static final ij1 a = new ij1(1322308627, false, new mj1(16));
    public static kt3 b;
    public static final /* synthetic */ int c = 0;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ColorLens", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 22.0f);
        bj5VarI.d(6.49f, 22.0f, 2.0f, 17.51f, 2.0f, 12.0f);
        bj5VarI.l(6.49f, 2.0f, 12.0f, 2.0f);
        bj5VarI.m(10.0f, 4.04f, 10.0f, 9.0f);
        bj5VarI.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        bj5VarI.g(-1.77f);
        bj5VarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        bj5VarI.e(0.0f, 0.12f, 0.05f, 0.23f, 0.13f, 0.33f);
        bj5VarI.e(0.41f, 0.47f, 0.64f, 1.06f, 0.64f, 1.67f);
        bj5VarI.e(0.0f, 1.38f, -1.12f, 2.5f, -2.5f, 2.5f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 4.0f);
        bj5VarI.e(-4.41f, 0.0f, -8.0f, 3.59f, -8.0f, 8.0f);
        bj5VarI.m(3.59f, 8.0f, 8.0f, 8.0f);
        bj5VarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        bj5VarI.e(0.0f, -0.16f, -0.08f, -0.28f, -0.14f, -0.35f);
        bj5VarI.e(-0.41f, -0.46f, -0.63f, -1.05f, -0.63f, -1.65f);
        bj5VarI.e(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        bj5VarI.h(16.0f, 15.0f);
        bj5VarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.e(0.0f, -3.86f, -3.59f, -7.0f, -8.0f, -7.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(6.5f, 11.5f));
        arrayList.add(new tj5(-1.5f, 0.0f));
        arrayList.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(9.5f, 7.5f));
        arrayList2.add(new tj5(-1.5f, 0.0f));
        arrayList2.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList2.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList2, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(14.5f, 7.5f));
        arrayList3.add(new tj5(-1.5f, 0.0f));
        arrayList3.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList3.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList3, 0, ex6Var4);
        ex6 ex6Var5 = new ex6(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new lj5(17.5f, 11.5f));
        arrayList4.add(new tj5(-1.5f, 0.0f));
        arrayList4.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList4.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList4, 0, ex6Var5);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final ViewParent b(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }
}
