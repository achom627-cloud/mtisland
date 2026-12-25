package defpackage;

import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g19 {
    public static final ij1 a = new ij1(2124700915, false, new mj1(21));
    public static final ij1 b = new ij1(1574537269, false, new mj1(22));
    public static final /* synthetic */ int c = 0;
    public static kt3 d;

    public static final ju7 a(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            ju7 ju7Var = tag instanceof ju7 ? (ju7) tag : null;
            if (ju7Var != null) {
                return ju7Var;
            }
            Object objB = s09.b(view);
            view = objB instanceof View ? (View) objB : null;
        }
        return null;
    }

    public static final kt3 b() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(12.0f, 3.0f, 0.01f, 10.55f);
        bj5VarW.e(-0.59f, -0.34f, -1.27f, -0.55f, -2.0f, -0.55f);
        bj5VarW.d(7.79f, 13.0f, 6.0f, 14.79f, 6.0f, 17.0f);
        bj5VarW.m(1.79f, 4.0f, 4.01f, 4.0f);
        bj5VarW.l(14.0f, 19.21f, 14.0f, 17.0f);
        bj5VarW.h(14.0f, 7.0f);
        bj5VarW.g(4.0f);
        bj5VarW.h(18.0f, 3.0f);
        bj5VarW.g(-6.0f);
        bj5VarW.c();
        bj5VarW.j(10.01f, 19.0f);
        bj5VarW.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarW.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarW.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarW.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
