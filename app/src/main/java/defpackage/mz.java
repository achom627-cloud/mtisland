package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mz implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ Context W;

    public /* synthetic */ mz(oy4 oy4Var, Context context, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:33:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x0126 A[LOOP:3: B:37:0x0124->B:38:0x0126, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[SYNTHETIC] */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object next;
        pq pqVar;
        PackageManager packageManager;
        ArrayList arrayList;
        int size;
        pq pqVar2;
        int componentEnabledSetting;
        int i = this.U;
        int i2 = 0;
        Context context = this.W;
        oy4 oy4Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i3 = (int) (((tx3) obj).a & 4294967295L);
                int i4 = st6.a;
                oy4Var.setValue(new ch2(xq7.N(((i3 - i4) / 2.0f) + i4, context)));
                break;
            case 1:
                oy4Var.setValue(new ch2(xq7.O(context, (int) (((tx3) obj).a & 4294967295L))));
                break;
            case 2:
                oy4Var.setValue(new ch2(xq7.O(context, (int) (((tx3) obj).a & 4294967295L))));
                break;
            case 3:
                int i5 = (int) (((tx3) obj).a & 4294967295L);
                int i6 = st6.a;
                oy4Var.setValue(new ch2(xq7.N(((i5 - i6) / 2.0f) + i6, context)));
                break;
            case 4:
                pq pqVar3 = (pq) obj;
                pqVar3.getClass();
                context.getClass();
                PackageManager packageManager2 = context.getPackageManager();
                ft2 ft2Var = pq.a0;
                Iterator it = ft2Var.iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        pqVar2 = (pq) next;
                        packageManager2.getClass();
                        componentEnabledSetting = packageManager2.getComponentEnabledSetting(new ComponentName(context, pqVar2.U));
                    } else {
                        next = null;
                    }
                    pqVar = (pq) next;
                    if (pqVar == null) {
                        pqVar = pq.W;
                    }
                    if (pqVar != pqVar3) {
                        packageManager = context.getPackageManager();
                        packageManager.setComponentEnabledSetting(new ComponentName(context, pqVar3.U), 1, 1);
                        arrayList = new ArrayList();
                        for (Object obj2 : ft2Var) {
                            if (((pq) obj2) != pqVar3) {
                                arrayList.add(obj2);
                            }
                        }
                        size = arrayList.size();
                        while (i2 < size) {
                            Object obj3 = arrayList.get(i2);
                            i2++;
                            packageManager.setComponentEnabledSetting(new ComponentName(context, ((pq) obj3).U), 2, 1);
                        }
                    }
                    oy4Var.setValue(pqVar3);
                    break;
                } while (!(componentEnabledSetting != 0 ? componentEnabledSetting == 1 : pqVar2.V));
                pqVar = (pq) next;
                if (pqVar == null) {
                    pqVar = pq.W;
                }
                if (pqVar != pqVar3) {
                    packageManager = context.getPackageManager();
                    packageManager.setComponentEnabledSetting(new ComponentName(context, pqVar3.U), 1, 1);
                    arrayList = new ArrayList();
                    while (r5.hasNext()) {
                        if (((pq) obj2) != pqVar3) {
                            arrayList.add(obj2);
                        }
                    }
                    size = arrayList.size();
                    while (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        packageManager.setComponentEnabledSetting(new ComponentName(context, ((pq) obj4).U), 2, 1);
                    }
                }
                oy4Var.setValue(pqVar3);
                break;
            case 5:
                int i7 = (int) (((tx3) obj).a & 4294967295L);
                int i8 = st6.a;
                oy4Var.setValue(new ch2(xq7.N(((i7 - i8) / 2.0f) + i8, context)));
                break;
            case 6:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                for (wd7 wd7Var : vd7.a) {
                    j94.g(j94Var, Integer.valueOf(wd7Var.a), new ij1(78072021, true, new lq6(3, wd7Var)), 2);
                    List list = wd7Var.b;
                    j94Var.h(list.size(), new ei6(5, new db7(3, (byte) 0), list), new j5(25, list), new ij1(2039820996, true, new vx0(list, wd7Var, this.W, this.V, 4)));
                }
                break;
            default:
                int i9 = (int) (((tx3) obj).a & 4294967295L);
                int i10 = st6.a;
                oy4Var.setValue(new ch2(xq7.N(((i9 - i10) / 2.0f) + i10, context)));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ mz(Context context, oy4 oy4Var, int i) {
        this.U = i;
        this.W = context;
        this.V = oy4Var;
    }
}
