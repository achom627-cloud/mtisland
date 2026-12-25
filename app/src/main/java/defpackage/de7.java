package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class de7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(de7.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public jv2[] a;

    public final void a(jv2 jv2Var) {
        jv2Var.d((kv2) this);
        jv2[] jv2VarArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (jv2VarArr == null) {
            jv2VarArr = new jv2[4];
            this.a = jv2VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= jv2VarArr.length) {
            jv2VarArr = (jv2[]) Arrays.copyOf(jv2VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.a = jv2VarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        jv2VarArr[i] = jv2Var;
        jv2Var.V = i;
        c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final jv2 b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                jv2 jv2Var = objArr2[i];
                jv2Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (jv2Var.compareTo(obj2) < 0) {
                    d(i, i5);
                    c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i, i4);
                    i = i4;
                }
            }
        }
        jv2 jv2Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        jv2Var2.getClass();
        jv2Var2.d(null);
        jv2Var2.V = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return jv2Var2;
    }

    public final void c(int i) {
        while (i > 0) {
            jv2[] jv2VarArr = this.a;
            jv2VarArr.getClass();
            int i2 = (i - 1) / 2;
            jv2 jv2Var = jv2VarArr[i2];
            jv2Var.getClass();
            jv2 jv2Var2 = jv2VarArr[i];
            jv2Var2.getClass();
            if (jv2Var.compareTo(jv2Var2) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        jv2[] jv2VarArr = this.a;
        jv2VarArr.getClass();
        jv2 jv2Var = jv2VarArr[i2];
        jv2Var.getClass();
        jv2 jv2Var2 = jv2VarArr[i];
        jv2Var2.getClass();
        jv2VarArr[i] = jv2Var;
        jv2VarArr[i2] = jv2Var2;
        jv2Var.V = i;
        jv2Var2.V = i2;
    }
}
