package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rq4 implements dj5, yg3 {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final qq4 e;

    public rq4(qq4 qq4Var) {
        this.e = qq4Var;
    }

    public final void b(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            dj5 dj5Var = (dj5) arrayList.get(size);
            if (dj5Var instanceof fo1) {
                fo1 fo1Var = (fo1) dj5Var;
                ArrayList arrayList2 = (ArrayList) fo1Var.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathE = ((dj5) arrayList2.get(size2)).e();
                    Matrix matrixE = fo1Var.d;
                    ph7 ph7Var = fo1Var.l;
                    if (ph7Var != null) {
                        matrixE = ph7Var.e();
                    } else {
                        matrixE.reset();
                    }
                    pathE.transform(matrixE);
                    path.addPath(pathE);
                }
            } else {
                path.addPath(dj5Var.e());
            }
        }
        int i = 0;
        dj5 dj5Var2 = (dj5) arrayList.get(0);
        if (dj5Var2 instanceof fo1) {
            fo1 fo1Var2 = (fo1) dj5Var2;
            List listD = fo1Var2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path pathE2 = ((dj5) arrayList3.get(i)).e();
                Matrix matrixE2 = fo1Var2.d;
                ph7 ph7Var2 = fo1Var2.l;
                if (ph7Var2 != null) {
                    matrixE2 = ph7Var2.e();
                } else {
                    matrixE2.reset();
                }
                pathE2.transform(matrixE2);
                path2.addPath(pathE2);
                i++;
            }
        } else {
            path2.set(dj5Var2.e());
        }
        this.c.op(path2, path, op);
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((dj5) arrayList.get(i)).c(list, list2);
            i++;
        }
    }

    @Override // defpackage.yg3
    public final void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            wn1 wn1Var = (wn1) listIterator.previous();
            if (wn1Var instanceof dj5) {
                this.d.add((dj5) wn1Var);
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.dj5
    public final Path e() {
        Path path = this.c;
        path.reset();
        qq4 qq4Var = this.e;
        if (!qq4Var.b) {
            int iD = uq1.D(qq4Var.a);
            if (iD == 0) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((dj5) arrayList.get(i)).e());
                    i++;
                }
            } else {
                if (iD == 1) {
                    b(Path.Op.UNION);
                    return path;
                }
                if (iD == 2) {
                    b(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iD == 3) {
                    b(Path.Op.INTERSECT);
                    return path;
                }
                if (iD == 4) {
                    b(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
