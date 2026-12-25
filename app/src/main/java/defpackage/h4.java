package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h4 extends nz9 {
    public final /* synthetic */ int b;
    public final /* synthetic */ ti1 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ lz9 e;

    public /* synthetic */ h4(ti1 ti1Var, String str, lz9 lz9Var, int i) {
        this.b = i;
        this.c = ti1Var;
        this.d = str;
        this.e = lz9Var;
    }

    public final void d(Object obj, i36 i36Var) throws Exception {
        int i = this.b;
        lz9 lz9Var = this.e;
        String str = this.d;
        ti1 ti1Var = this.c;
        switch (i) {
            case 0:
                LinkedHashMap linkedHashMap = ti1Var.b;
                ArrayList arrayList = ti1Var.d;
                Object obj2 = linkedHashMap.get(str);
                b4 b4Var = (b4) lz9Var;
                if (obj2 == null) {
                    e83.o("Attempting to launch an unregistered ActivityResultLauncher with contract ", b4Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    ti1Var.b(iIntValue, b4Var, obj, i36Var);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = ti1Var.d;
                Object obj3 = ti1Var.b.get(str);
                if (obj3 == null) {
                    e83.o("Attempting to launch an unregistered ActivityResultLauncher with contract ", lz9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    ti1Var.b(iIntValue2, lz9Var, obj, i36Var);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    public void e() {
        this.c.e(this.d);
    }
}
