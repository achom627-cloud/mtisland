package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yy1 extends e67 implements z83 {
    public Object Y;
    public Serializable Z;
    public Object a0;
    public Object b0;
    public Iterator c0;
    public int d0;
    public int e0;
    public final /* synthetic */ nz1 f0;
    public final /* synthetic */ gh5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy1(nz1 nz1Var, gh5 gh5Var, rp1 rp1Var) {
        super(1, rp1Var);
        this.f0 = nz1Var;
        this.g0 = gh5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((yy1) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new yy1(this.f0, this.g0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x009f->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        cz4 ez4Var;
        f26 f26Var;
        j26 j26Var;
        j26 j26Var2;
        cz4 cz4Var;
        Iterator it;
        cz4 cz4Var2;
        f26 f26Var2;
        j26 j26Var3;
        xy1 xy1Var;
        j26 j26Var4;
        f26 f26Var3;
        n93 n93Var;
        Object obj2;
        int iHashCode;
        Integer numA;
        Object obj3;
        int i = this.e0;
        gh5 gh5Var = this.g0;
        nz1 nz1Var = this.f0;
        hr1 hr1Var = hr1.U;
        if (i == 0) {
            fy9.e(obj);
            ez4Var = new ez4();
            f26Var = new f26();
            j26Var = new j26();
            this.Y = ez4Var;
            this.Z = f26Var;
            this.a0 = j26Var;
            this.b0 = j26Var;
            this.e0 = 1;
            obj = nz1.f(nz1Var, true, this);
            if (obj != hr1Var) {
                j26Var2 = j26Var;
            }
            return hr1Var;
        }
        if (i == 1) {
            j26Var = (j26) this.b0;
            j26Var2 = (j26) this.a0;
            f26Var = (f26) this.Z;
            ez4Var = (cz4) this.Y;
            fy9.e(obj);
        } else {
            if (i == 2) {
                it = this.c0;
                xy1Var = (xy1) this.b0;
                j26Var3 = (j26) this.a0;
                f26Var2 = (f26) this.Z;
                cz4Var2 = (cz4) this.Y;
                fy9.e(obj);
                while (it.hasNext()) {
                    n93Var = (n93) it.next();
                    this.Y = cz4Var2;
                    this.Z = f26Var2;
                    this.a0 = j26Var3;
                    this.b0 = xy1Var;
                    this.c0 = it;
                    this.e0 = 2;
                    if (n93Var.k(xy1Var, this) == hr1Var) {
                        return hr1Var;
                    }
                }
                j26Var2 = j26Var3;
                f26Var = f26Var2;
                cz4Var = cz4Var2;
                gh5Var.V = null;
                this.Y = f26Var;
                this.Z = j26Var2;
                this.a0 = cz4Var;
                this.b0 = null;
                this.c0 = null;
                this.e0 = 3;
                if (cz4Var.h(this) != hr1Var) {
                    j26Var4 = j26Var2;
                    f26Var3 = f26Var;
                    f26Var3.U = true;
                    cz4Var.g(null);
                    obj2 = j26Var4.U;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    ys6 ys6VarG = nz1Var.g();
                    this.Y = obj2;
                    this.Z = null;
                    this.a0 = null;
                    this.d0 = iHashCode;
                    this.e0 = 4;
                    numA = ys6VarG.a();
                    if (numA != hr1Var) {
                        obj = numA;
                        obj3 = obj2;
                    }
                }
                return hr1Var;
            }
            if (i == 3) {
                cz4Var = (cz4) this.a0;
                j26Var4 = (j26) this.Z;
                f26Var3 = (f26) this.Y;
                fy9.e(obj);
                try {
                    f26Var3.U = true;
                    cz4Var.g(null);
                    obj2 = j26Var4.U;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    ys6 ys6VarG2 = nz1Var.g();
                    this.Y = obj2;
                    this.Z = null;
                    this.a0 = null;
                    this.d0 = iHashCode;
                    this.e0 = 4;
                    numA = ys6VarG2.a();
                    if (numA != hr1Var) {
                        obj = numA;
                        obj3 = obj2;
                    }
                    return hr1Var;
                } catch (Throwable th) {
                    cz4Var.g(null);
                    throw th;
                }
            }
            if (i != 4) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iHashCode = this.d0;
            obj3 = this.Y;
            fy9.e(obj);
        }
        return new iv1(obj3, iHashCode, ((Number) obj).intValue());
        j26Var.U = ((iv1) obj).b;
        xy1 xy1Var2 = new xy1(ez4Var, f26Var, j26Var2, nz1Var);
        List list = (List) gh5Var.V;
        if (list != null) {
            it = list.iterator();
            cz4Var2 = ez4Var;
            f26Var2 = f26Var;
            j26Var3 = j26Var2;
            xy1Var = xy1Var2;
            while (it.hasNext()) {
                n93Var = (n93) it.next();
                this.Y = cz4Var2;
                this.Z = f26Var2;
                this.a0 = j26Var3;
                this.b0 = xy1Var;
                this.c0 = it;
                this.e0 = 2;
                if (n93Var.k(xy1Var, this) == hr1Var) {
                    return hr1Var;
                }
            }
            j26Var2 = j26Var3;
            f26Var = f26Var2;
            cz4Var = cz4Var2;
        } else {
            cz4Var = ez4Var;
        }
        gh5Var.V = null;
        this.Y = f26Var;
        this.Z = j26Var2;
        this.a0 = cz4Var;
        this.b0 = null;
        this.c0 = null;
        this.e0 = 3;
        if (cz4Var.h(this) != hr1Var) {
            j26Var4 = j26Var2;
            f26Var3 = f26Var;
            f26Var3.U = true;
            cz4Var.g(null);
            obj2 = j26Var4.U;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            ys6 ys6VarG3 = nz1Var.g();
            this.Y = obj2;
            this.Z = null;
            this.a0 = null;
            this.d0 = iHashCode;
            this.e0 = 4;
            numA = ys6VarG3.a();
            if (numA != hr1Var) {
                obj = numA;
                obj3 = obj2;
                return new iv1(obj3, iHashCode, ((Number) obj).intValue());
            }
        }
        return hr1Var;
    }
}
