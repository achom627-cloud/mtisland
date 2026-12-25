package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class og implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ArrayList V;

    public /* synthetic */ og(int i, ArrayList arrayList) {
        this.U = i;
        this.V = arrayList;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        ArrayList arrayList = this.V;
        switch (i) {
            case 0:
                sl5 sl5Var = (sl5) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i2 = 0;
                    while (true) {
                        sl5.l(sl5Var, (tl5) arrayList.get(i2), 0, 0);
                        if (i2 != size) {
                            i2++;
                        }
                    }
                }
                return mm7.a;
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
