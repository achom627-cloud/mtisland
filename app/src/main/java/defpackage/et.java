package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class et {
    public final char a;
    public final ArrayList b;

    /* JADX WARN: Multi-variable type inference failed */
    public et(char c, List list, ArrayList arrayList) {
        this.a = c;
        this.b = arrayList;
        et[] etVarArr = new et[256];
        for (int i = 0; i < 256; i++) {
            ArrayList arrayList2 = this.b;
            int size = arrayList2.size();
            Object obj = null;
            boolean z = false;
            int i2 = 0;
            Object obj2 = null;
            while (true) {
                if (i2 >= size) {
                    if (!z) {
                        break;
                    }
                    obj = obj2;
                    break;
                } else {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    if (((et) obj3).a == i) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = obj3;
                    }
                }
            }
            etVarArr[i] = obj;
        }
    }
}
