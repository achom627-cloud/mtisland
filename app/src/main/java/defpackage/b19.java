package defpackage;

import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b19 {
    public static final ij1 a = new ij1(892649672, false, new mj1(17));
    public static final ij1 b = new ij1(1583425654, false, new mj1(18));
    public static final ij1 c = new ij1(-1491142028, false, new mj1(19));
    public static final /* synthetic */ int d = 0;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final fc4 b(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            fc4 fc4Var = tag instanceof fc4 ? (fc4) tag : null;
            if (fc4Var != null) {
                return fc4Var;
            }
            Object objB = s09.b(view);
            view = objB instanceof View ? (View) objB : null;
        }
        return null;
    }

    public static String c(long j) {
        if (a(j, 12884901888L)) {
            return "Rgb";
        }
        if (a(j, 12884901889L)) {
            return "Xyz";
        }
        if (a(j, 12884901890L)) {
            return "Lab";
        }
        return a(j, 17179869187L) ? "Cmyk" : "Unknown";
    }
}
