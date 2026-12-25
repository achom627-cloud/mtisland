package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hv6 extends f66 implements n93 {
    public Object W;
    public Iterator X;
    public int Y;
    public int Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ Iterator e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv6(int i, int i2, Iterator it, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = i;
        this.d0 = i2;
        this.e0 = it;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((hv6) v((rp1) obj2, (ml6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        hv6 hv6Var = new hv6(this.c0, this.d0, this.e0, rp1Var);
        hv6Var.b0 = obj;
        return hv6Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0082 A[SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        f76 f76Var;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        Object next;
        int i6;
        Object[] objArr;
        int i7;
        f76 f76Var2;
        Object next2;
        boolean z;
        int i8;
        Object[] array;
        ml6 ml6Var = (ml6) this.b0;
        int i9 = this.a0;
        int i10 = this.d0;
        boolean z2 = true;
        int i11 = this.c0;
        hr1 hr1Var = hr1.U;
        if (i9 == 0) {
            fy9.e(obj);
            int i12 = i11 <= 1024 ? i11 : 1024;
            i = i10 - i11;
            Iterator it3 = this.e0;
            if (i >= 0) {
                arrayList = new ArrayList(i12);
                i4 = i12;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i5 > 0) {
                        i5--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i11) {
                            this.b0 = ml6Var;
                            this.W = arrayList;
                            this.X = it2;
                            this.Y = i4;
                            this.Z = i;
                            this.a0 = 1;
                            ml6Var.c(this, arrayList);
                            return hr1Var;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.b0 = null;
                    this.W = null;
                    this.X = null;
                    this.Y = i4;
                    this.Z = i;
                    this.a0 = 2;
                    ml6Var.c(this, arrayList);
                    return hr1Var;
                }
            } else {
                f76 f76Var3 = new f76(0, new Object[i12]);
                i2 = i12;
                i3 = i;
                it = it3;
                f76Var = f76Var3;
                while (true) {
                    i6 = f76Var.V;
                    objArr = f76Var.U;
                    if (it.hasNext()) {
                        i7 = i2;
                        f76Var2 = f76Var;
                        break;
                    }
                    next2 = it.next();
                    z = z2;
                    if (f76Var.b() != i6) {
                        ev2.r("ring buffer is full");
                        return null;
                    }
                    int i13 = f76Var.W;
                    int i14 = f76Var.X;
                    objArr[(i13 + i14) % i6] = next2;
                    f76Var.X = i14 + 1;
                    if (f76Var.b() != i6) {
                        if (f76Var.X < i11) {
                            ArrayList arrayList2 = new ArrayList(f76Var);
                            this.b0 = ml6Var;
                            this.W = f76Var;
                            this.X = it;
                            this.Y = i2;
                            this.Z = i3;
                            this.a0 = 3;
                            ml6Var.c(this, arrayList2);
                            return hr1Var;
                        }
                        i8 = i6 + (i6 >> 1) + 1;
                        if (i8 > i11) {
                            i8 = i11;
                        }
                        if (f76Var.W == 0) {
                            array = Arrays.copyOf(objArr, i8);
                        } else {
                            array = f76Var.toArray(new Object[i8]);
                        }
                        f76Var = new f76(f76Var.X, array);
                    }
                    z2 = z;
                }
                if (f76Var2.X > i10) {
                    ArrayList arrayList3 = new ArrayList(f76Var2);
                    this.b0 = ml6Var;
                    this.W = f76Var2;
                    this.X = null;
                    this.Y = i7;
                    this.Z = i3;
                    this.a0 = 4;
                    ml6Var.c(this, arrayList3);
                    return hr1Var;
                }
                if (!f76Var2.isEmpty()) {
                    this.b0 = null;
                    this.W = null;
                    this.X = null;
                    this.Y = i7;
                    this.Z = i3;
                    this.a0 = 5;
                    ml6Var.c(this, f76Var2);
                    return hr1Var;
                }
            }
        } else if (i9 != 1) {
            if (i9 != 2) {
                if (i9 == 3) {
                    i3 = this.Z;
                    i2 = this.Y;
                    it = this.X;
                    f76Var = (f76) this.W;
                    fy9.e(obj);
                    f76Var.c(i10);
                    while (true) {
                        i6 = f76Var.V;
                        objArr = f76Var.U;
                        if (it.hasNext()) {
                            i7 = i2;
                            f76Var2 = f76Var;
                            break;
                        }
                        next2 = it.next();
                        z = z2;
                        if (f76Var.b() != i6) {
                            ev2.r("ring buffer is full");
                            return null;
                        }
                        int i15 = f76Var.W;
                        int i16 = f76Var.X;
                        objArr[(i15 + i16) % i6] = next2;
                        f76Var.X = i16 + 1;
                        if (f76Var.b() != i6) {
                            if (f76Var.X < i11) {
                                ArrayList arrayList4 = new ArrayList(f76Var);
                                this.b0 = ml6Var;
                                this.W = f76Var;
                                this.X = it;
                                this.Y = i2;
                                this.Z = i3;
                                this.a0 = 3;
                                ml6Var.c(this, arrayList4);
                                return hr1Var;
                            }
                            i8 = i6 + (i6 >> 1) + 1;
                            if (i8 > i11) {
                                i8 = i11;
                            }
                            if (f76Var.W == 0) {
                                array = Arrays.copyOf(objArr, i8);
                            } else {
                                array = f76Var.toArray(new Object[i8]);
                            }
                            f76Var = new f76(f76Var.X, array);
                        }
                        z2 = z;
                    }
                } else if (i9 == 4) {
                    i3 = this.Z;
                    i7 = this.Y;
                    f76Var2 = (f76) this.W;
                    fy9.e(obj);
                    f76Var2.c(i10);
                } else {
                    if (i9 != 5) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                if (f76Var2.X > i10) {
                    ArrayList arrayList5 = new ArrayList(f76Var2);
                    this.b0 = ml6Var;
                    this.W = f76Var2;
                    this.X = null;
                    this.Y = i7;
                    this.Z = i3;
                    this.a0 = 4;
                    ml6Var.c(this, arrayList5);
                    return hr1Var;
                }
                if (!f76Var2.isEmpty()) {
                    this.b0 = null;
                    this.W = null;
                    this.X = null;
                    this.Y = i7;
                    this.Z = i3;
                    this.a0 = 5;
                    ml6Var.c(this, f76Var2);
                    return hr1Var;
                }
            }
            fy9.e(obj);
        } else {
            i5 = this.Z;
            i4 = this.Y;
            it2 = this.X;
            fy9.e(obj);
            arrayList = new ArrayList(i11);
            i = i5;
            while (it2.hasNext()) {
                next = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i11) {
                        this.b0 = ml6Var;
                        this.W = arrayList;
                        this.X = it2;
                        this.Y = i4;
                        this.Z = i;
                        this.a0 = 1;
                        ml6Var.c(this, arrayList);
                        return hr1Var;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.b0 = null;
                this.W = null;
                this.X = null;
                this.Y = i4;
                this.Z = i;
                this.a0 = 2;
                ml6Var.c(this, arrayList);
                return hr1Var;
            }
        }
        return mm7.a;
    }
}
