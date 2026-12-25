package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ie5 implements AutoCloseable {
    public final le5 U;
    public final Object V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public long a0;
    public long b0;
    public final ArrayList c0;
    public final LinkedHashMap d0;

    public ie5(le5 le5Var) {
        le5Var.getClass();
        this.U = le5Var;
        this.V = new Object();
        this.X = 1L;
        this.Y = Long.MIN_VALUE;
        this.Z = Long.MIN_VALUE;
        this.a0 = Long.MIN_VALUE;
        this.b0 = Long.MIN_VALUE;
        this.c0 = new ArrayList();
        this.d0 = new LinkedHashMap();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.V) {
            if (this.W) {
                return;
            }
            this.W = true;
            ArrayList arrayListO0 = df1.o0(this.d0.values());
            this.d0.clear();
            ArrayList arrayListO1 = df1.o0(this.c0);
            this.c0.clear();
            int size = arrayListO0.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListO0.get(i2);
                i2++;
                Object obj2 = ((me5) obj).a;
            }
            int size2 = arrayListO1.size();
            while (i < size2) {
                Object obj3 = arrayListO1.get(i);
                i++;
                he5 he5Var = (he5) obj3;
                he5Var.getClass();
                he5Var.a(-1L, new oe5(11));
            }
        }
    }

    public final void g(long j) {
        synchronized (this.V) {
            try {
                if (this.W) {
                    return;
                }
                this.a0 = j;
                ArrayList arrayList = this.c0;
                int size = arrayList.size();
                he5 he5Var = null;
                boolean z = false;
                int i = 0;
                Object obj = null;
                while (true) {
                    if (i >= size) {
                        if (z) {
                            break;
                        }
                    } else {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (((he5) obj2).b == j) {
                            if (!z) {
                                obj = obj2;
                                z = true;
                            }
                        }
                    }
                    obj = null;
                    break;
                }
                he5 he5Var2 = (he5) obj;
                if (he5Var2 != null) {
                    this.b0 = he5Var2.e;
                    this.c0.remove(he5Var2);
                    he5Var = he5Var2;
                }
                if (he5Var != null) {
                    he5Var.a(-1L, new oe5(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(long j, Object obj) {
        int i;
        Object me5Var;
        ArrayList arrayListR;
        Object obj2;
        synchronized (this.V) {
            try {
                i = 0;
                if (this.W || this.U.a(this.b0, j)) {
                    me5Var = new me5(obj);
                } else {
                    ArrayList arrayList = this.c0;
                    int size = arrayList.size();
                    int i2 = 0;
                    do {
                        if (i2 >= size) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = arrayList.get(i2);
                            i2++;
                        }
                    } while (!this.U.a(((he5) obj2).e, j));
                    he5 he5Var = (he5) obj2;
                    if (he5Var != null) {
                        arrayListR = r(he5Var.d, he5Var.e, he5Var.a);
                        he5Var.a(j, obj);
                        this.c0.remove(he5Var);
                        me5Var = null;
                    } else {
                        this.d0.put(Long.valueOf(j), new me5(obj));
                        if (this.d0.size() > 3) {
                            me5Var = this.d0.remove(Long.valueOf(((Number) df1.E(this.d0.keySet())).longValue()));
                        } else {
                            me5Var = null;
                            arrayListR = null;
                        }
                    }
                }
                arrayListR = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        me5 me5Var2 = (me5) me5Var;
        if (me5Var2 != null) {
            Object obj3 = me5Var2.a;
            if ((obj3 instanceof oe5) || obj3 != null) {
            }
        }
        if (arrayListR != null) {
            int size2 = arrayListR.size();
            while (i < size2) {
                Object obj4 = arrayListR.get(i);
                i++;
                he5 he5Var2 = (he5) obj4;
                he5Var2.getClass();
                he5Var2.a(-1L, new oe5(12));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157 A[LOOP:2: B:77:0x0155->B:78:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:86:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0180  */
    /* JADX WARN: Code duplicated, block: B:89:0x018a  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191  */
    public final void m(long j, long j2, long j3, ge5 ge5Var) throws Throwable {
        Object obj;
        Object obj2;
        Object next;
        me5 me5Var;
        ArrayList arrayListR;
        boolean z;
        Object objRemove;
        me5 me5Var2;
        Object oe5Var;
        Object obj3;
        int size;
        int i;
        Object next2;
        ge5Var.getClass();
        Object obj4 = this.V;
        synchronized (obj4) {
            try {
                ArrayList arrayList = this.c0;
                int size2 = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size2) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = arrayList.get(i2);
                        i2++;
                    }
                } while (!(((he5) obj2).b == j));
                he5 he5Var = (he5) obj2;
                if (he5Var == null) {
                    boolean z2 = this.W;
                    long j4 = this.X;
                    obj = obj4;
                    try {
                        this.X = j4 + 1;
                        if (!z2 && this.a0 != j && this.b0 != j3) {
                            boolean z3 = j < this.Z;
                            if (!z3) {
                                this.Z = j;
                            }
                            boolean z4 = j3 < this.Y;
                            if (!z4) {
                                this.Y = j3;
                            }
                            boolean z5 = z3 || z4;
                            Iterator it = this.d0.keySet().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                            } while (!this.U.a(j3, ((Number) next2).longValue()));
                            Long l = (Long) next2;
                            if (l != null) {
                                objRemove = this.d0.remove(l);
                                arrayListR = r(j4, j3, z5);
                                me5Var = null;
                                z = true;
                            } else {
                                this.c0.add(new he5(z5, j, j2, j4, j3, ge5Var));
                                arrayListR = null;
                                me5Var = null;
                                z = false;
                            }
                            if (arrayListR != null) {
                                size = arrayListR.size();
                                i = 0;
                                while (i < size) {
                                    Object obj5 = arrayListR.get(i);
                                    i++;
                                    he5 he5Var2 = (he5) obj5;
                                    he5Var2.getClass();
                                    he5Var2.a(-1L, new oe5(12));
                                }
                            }
                            if (me5Var != null) {
                                obj3 = me5Var.a;
                                if (!(obj3 instanceof oe5) || obj3 != null) {
                                }
                            }
                            if (z) {
                                if (z2) {
                                    oe5Var = new oe5(11);
                                } else {
                                    me5Var2 = (me5) objRemove;
                                    if (me5Var2 != null) {
                                        oe5Var = me5Var2.a;
                                    } else {
                                        oe5Var = new oe5(10);
                                    }
                                }
                                ge5Var.a(oe5Var);
                                return;
                            }
                            return;
                        }
                        Iterator it2 = this.d0.keySet().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!this.U.a(j3, ((Number) next).longValue()));
                        Long l2 = (Long) next;
                        me5Var = l2 != null ? (me5) this.d0.remove(l2) : null;
                        arrayListR = null;
                        z = true;
                        objRemove = null;
                        if (arrayListR != null) {
                            size = arrayListR.size();
                            i = 0;
                            while (i < size) {
                                Object obj6 = arrayListR.get(i);
                                i++;
                                he5 he5Var3 = (he5) obj6;
                                he5Var3.getClass();
                                he5Var3.a(-1L, new oe5(12));
                            }
                        }
                        if (me5Var != null) {
                            obj3 = me5Var.a;
                            if (!(obj3 instanceof oe5)) {
                            }
                        }
                        if (z) {
                            if (z2) {
                                oe5Var = new oe5(11);
                            } else {
                                me5Var2 = (me5) objRemove;
                                if (me5Var2 != null) {
                                    oe5Var = me5Var2.a;
                                } else {
                                    oe5Var = new oe5(10);
                                }
                            }
                            ge5Var.a(oe5Var);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                Log.w("CXCP", "onOutputStarted was invoked multiple times with a previously started output!onOutputStarted with " + ((Object) h83.a(j)) + ", " + ((Object) ("CameraTimestamp(value=" + j2 + ')')) + ", " + j3 + ". Previously started output: " + he5Var + ". Ignoring.");
            } catch (Throwable th2) {
                th = th2;
                obj = obj4;
            }
        }
    }

    public final ArrayList r(long j, long j2, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.c0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            he5 he5Var = (he5) obj;
            if (he5Var.a == z && he5Var.d < j && he5Var.e < j2) {
                arrayList.add(obj);
            }
        }
        arrayList2.removeAll(arrayList);
        return arrayList;
    }
}
