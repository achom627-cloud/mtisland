package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ae implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ArrayList V;

    public /* synthetic */ ae(int i, ArrayList arrayList) {
        this.U = i;
        this.V = arrayList;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 0;
        ArrayList arrayList = this.V;
        switch (i) {
            case 0:
                sl5 sl5Var = (sl5) obj;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sl5.l(sl5Var, (tl5) arrayList.get(i3), 0, 0);
                }
                break;
            case 1:
                sl5 sl5Var2 = (sl5) obj;
                int size2 = arrayList.size();
                int i4 = 0;
                while (i4 < size2) {
                    wn4 wn4Var = (wn4) arrayList.get(i4);
                    List list = wn4Var.b;
                    boolean z = wn4Var.h;
                    if (wn4Var.l == Integer.MIN_VALUE) {
                        yv3.a("position() should be called first");
                    }
                    int size3 = list.size();
                    int i5 = i2;
                    while (i5 < size3) {
                        tl5 tl5Var = (tl5) list.get(i5);
                        int[] iArr = wn4Var.j;
                        int i6 = i5 * 2;
                        int i7 = size2;
                        long jD = lx3.d((((long) iArr[i6 + 1]) & 4294967295L) | (((long) iArr[i6]) << 32), wn4Var.c);
                        if (z) {
                            sl5.t(sl5Var2, tl5Var, jD);
                        } else {
                            sl5.p(sl5Var2, tl5Var, jD);
                        }
                        i5++;
                        size2 = i7;
                    }
                    i4++;
                    i2 = 0;
                }
                break;
            case 2:
                sl5 sl5Var3 = (sl5) obj;
                int size4 = arrayList.size();
                while (i2 < size4) {
                    sl5.m(sl5Var3, (tl5) arrayList.get(i2), 0, 0, null, 12);
                    i2++;
                }
                break;
            default:
                sl5 sl5Var4 = (sl5) obj;
                int size5 = arrayList.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    sl5Var4.i((tl5) arrayList.get(i8), 0, 0, 0.0f);
                }
                break;
        }
        return mm7Var;
    }
}
