package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yn4 extends l0 {
    public final sv4 U;
    public final ArrayList V;
    public final List W;

    public yn4(sv4 sv4Var, pd4 pd4Var, ArrayList arrayList, ix4 ix4Var) {
        if (ix4Var.b != arrayList.size() + 1) {
            ev2.o("Outline progress size is expected to be the cubics size + 1");
            throw null;
        }
        int i = ix4Var.b;
        if (i == 0) {
            b66.l("FloatList is empty.");
            throw null;
        }
        float[] fArr = ix4Var.a;
        int i2 = 0;
        float fB = 0.0f;
        if (fArr[0] != 0.0f) {
            ev2.o("First outline progress value is expected to be zero");
            throw null;
        }
        if (i == 0) {
            b66.l("FloatList is empty.");
            throw null;
        }
        if (fArr[i - 1] != 1.0f) {
            ev2.o("Last outline progress value is expected to be one");
            throw null;
        }
        this.U = sv4Var;
        this.W = pd4Var;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            int i3 = i2 + 1;
            if (ix4Var.b(i3) - ix4Var.b(i2) > 1.0E-4f) {
                arrayList2.add(new xn4(this, (ms1) arrayList.get(i2), fB, ix4Var.b(i3)));
                fB = ix4Var.b(i3);
            }
            i2 = i3;
        }
        xn4 xn4Var = (xn4) arrayList2.get(arrayList2.size() - 1);
        float f = xn4Var.c;
        if (1.0f < f) {
            ev2.o("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            throw null;
        }
        xn4Var.c = f;
        xn4Var.d = 1.0f;
        this.V = arrayList2;
    }

    @Override // defpackage.y
    public final int b() {
        return this.V.size();
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof xn4) {
            return super.contains((xn4) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (xn4) this.V.get(i);
    }

    @Override // defpackage.l0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof xn4) {
            return super.indexOf((xn4) obj);
        }
        return -1;
    }

    @Override // defpackage.l0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof xn4) {
            return super.lastIndexOf((xn4) obj);
        }
        return -1;
    }
}
