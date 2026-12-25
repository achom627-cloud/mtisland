package defpackage;

import android.content.res.Configuration;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j89 {
    public static v66 a;

    public static final wn4 a(n84 n84Var, int i, long j, jg5 jg5Var, long j2, vd5 vd5Var, z20 z20Var, a30 a30Var, d64 d64Var, int i2, lx4 lx4Var) {
        List list;
        Object objB = jg5Var.b(i);
        List list2 = (List) lx4Var.b(i);
        if (list2 != null) {
            list = list2;
        } else {
            List listA = n84Var.a(i);
            int size = listA.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((nn4) listA.get(i3)).e(j));
            }
            lx4Var.i(i, arrayList);
            list = arrayList;
        }
        return new wn4(i, i2, list, j2, objB, vd5Var, z20Var, a30Var, d64Var);
    }

    public static final lu4 b(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new p40(z83Var));
    }

    public static lu4 c(lu4 lu4Var, float f, float f2, float f3, float f4, float f5, float f6, mo6 mo6Var, boolean z, y40 y40Var, int i) {
        float f7 = (i & 1) != 0 ? 1.0f : f;
        float f8 = (i & 2) != 0 ? 1.0f : f2;
        float f9 = (i & 4) != 0 ? 1.0f : f3;
        float f10 = (i & 8) != 0 ? 0.0f : f4;
        float f11 = (i & 32) != 0 ? 0.0f : f5;
        float f12 = (i & 256) != 0 ? 0.0f : f6;
        long j = qh7.b;
        mo6 mo6Var2 = (i & 2048) != 0 ? ej9.a : mo6Var;
        boolean z2 = (i & 4096) != 0 ? false : z;
        y40 y40Var2 = (i & 8192) != 0 ? null : y40Var;
        long j2 = wg3.a;
        return lu4Var.c(new ug3(f7, f8, f9, f10, f11, f12, j, mo6Var2, z2, y40Var2, j2, j2, (i & ShadeBlockUserService.DISABLE_EXPAND) == 0 ? 1 : 0, x54.a));
    }

    public static final boolean d(ra3 ra3Var) {
        return (((Configuration) ra3Var.j(id.a)).uiMode & 48) == 32;
    }

    public static int e(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
