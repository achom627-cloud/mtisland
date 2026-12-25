package defpackage;

import android.content.Context;
import android.util.SparseArray;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qm8 {
    public static final SparseArray a;
    public static final SparseArray b;
    public static final AtomicReference c;
    public static final HashMap d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, uw9.V);
        sparseArray.put(1, uw9.W);
        sparseArray.put(2, uw9.X);
        sparseArray.put(4, uw9.Y);
        sparseArray.put(8, uw9.Z);
        sparseArray.put(16, uw9.a0);
        sparseArray.put(32, uw9.b0);
        sparseArray.put(64, uw9.c0);
        sparseArray.put(128, uw9.d0);
        sparseArray.put(256, uw9.e0);
        sparseArray.put(512, uw9.f0);
        sparseArray.put(1024, uw9.g0);
        sparseArray.put(2048, uw9.h0);
        sparseArray.put(4096, uw9.i0);
        sparseArray2.put(0, ww9.V);
        sparseArray2.put(1, ww9.W);
        sparseArray2.put(2, ww9.X);
        sparseArray2.put(3, ww9.Y);
        sparseArray2.put(4, ww9.Z);
        sparseArray2.put(5, ww9.a0);
        sparseArray2.put(6, ww9.b0);
        sparseArray2.put(7, ww9.c0);
        sparseArray2.put(8, ww9.d0);
        sparseArray2.put(9, ww9.e0);
        sparseArray2.put(10, ww9.f0);
        sparseArray2.put(11, ww9.g0);
        sparseArray2.put(12, ww9.h0);
        HashMap map = new HashMap();
        d = map;
        map.put(1, p5a.V);
        map.put(2, p5a.W);
        map.put(4, p5a.X);
        map.put(8, p5a.Y);
        map.put(16, p5a.Z);
        map.put(32, p5a.a0);
        map.put(64, p5a.b0);
        map.put(128, p5a.c0);
        map.put(256, p5a.d0);
        map.put(512, p5a.e0);
        map.put(1024, p5a.f0);
        map.put(2048, p5a.g0);
        map.put(4096, p5a.h0);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:13:0x003f A[LOOP:0: B:11:0x0039->B:13:0x003f, LOOP_END] */
    public static t5a a(e00 e00Var) {
        Iterator it;
        int i = e00Var.a;
        boolean z = false;
        js8 js8Var = new js8(0);
        HashMap map = d;
        if (i == 0) {
            Collection collectionValues = map.values();
            if (collectionValues instanceof Collection) {
                Collection collection = collectionValues;
                js8Var.d(collection.size() + js8Var.b);
                if (collection instanceof ds8) {
                    js8Var.b = ((ds8) collection).b(js8Var.b, js8Var.a);
                } else {
                    it = collectionValues.iterator();
                    while (it.hasNext()) {
                        js8Var.b(it.next());
                    }
                }
            } else {
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    js8Var.b(it.next());
                }
            }
        } else {
            for (Map.Entry entry : map.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & i) != 0) {
                    js8Var.b((p5a) entry.getValue());
                }
            }
        }
        th7 th7Var = new th7(16, z);
        th7Var.V = js8Var.e();
        return new t5a(th7Var);
    }

    public static void b(v6a v6aVar, aw9 aw9Var) {
        e48 e48Var = new e48();
        e48Var.a = aw9Var;
        v6aVar.b(e48Var, cw9.h0);
    }

    public static boolean c() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context contextB = ht4.c().b();
        vu8 vu8Var = jp9.h;
        boolean z = gm2.a(contextB, "com.google.mlkit.dynamite.barcode") > 0;
        atomicReference.set(Boolean.valueOf(z));
        return z;
    }
}
