package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zw7 implements g36, tb5, n49, jb5, gb5, r09, sd8, g00 {
    public final /* synthetic */ int U;
    public Object V;

    public zw7(int i) {
        this.U = i;
        switch (i) {
            case 11:
                this.V = new w5a();
                break;
            case 17:
                break;
            default:
                this.V = new CountDownLatch(1);
                break;
        }
    }

    @Override // defpackage.r09
    public /* synthetic */ void a(Object obj) {
        ((yd8) this.V).a((ae8) obj);
    }

    @Override // defpackage.g36
    public void accept(Object obj, Object obj2) {
        p87 p87Var = (p87) obj2;
        r38 r38Var = (r38) ((w38) obj).p();
        w87 w87Var = (w87) this.V;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(r38Var.f);
        a38.c(parcelObtain, w87Var);
        try {
            r38Var.e.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            p87Var.a.h(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.gb5
    public void b() {
        ((CountDownLatch) this.V).countDown();
    }

    @Override // defpackage.r09
    public void c(Throwable th) {
        zd8 zd8Var = new zd8();
        zd8Var.a = se8.a(pe8.b(th));
        ((yd8) this.V).a(zd8Var.a());
    }

    @Override // defpackage.sd8
    public void d(dd8 dd8Var, List list, List list2) {
        super.d(dd8Var, list, list2);
        jw8 jw8VarS = ((jx8) this.V).listIterator(0);
        if (jw8VarS.hasNext()) {
            jw8VarS.next().getClass();
            e83.s();
        }
    }

    @Override // defpackage.tb5
    public void e(Object obj) {
        switch (this.U) {
            case 5:
                ((p87) ((zw7) this.V).V).a.i();
                break;
            default:
                ((CountDownLatch) this.V).countDown();
                break;
        }
    }

    @Override // defpackage.g00
    public Rect f() {
        y1a y1aVar = (y1a) this.V;
        if (y1aVar.Y == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = y1aVar.Y;
            if (i >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i++;
        }
    }

    @Override // defpackage.g00
    public String g() {
        return ((y1a) this.V).V;
    }

    @Override // defpackage.g00
    public int getFormat() {
        return ((y1a) this.V).U;
    }

    @Override // defpackage.g00
    public int h() {
        return ((y1a) this.V).X;
    }

    @Override // defpackage.g00
    public Point[] i() {
        return ((y1a) this.V).Y;
    }

    public w5a j(Object obj) {
        ((s39) this.V).getClass();
        w5a w5aVar = new w5a();
        w5aVar.h((List) obj);
        return w5aVar;
    }

    @Override // defpackage.sd8
    public void k(dd8 dd8Var, long j, List list, List list2) {
        super.k(dd8Var, j, list, list2);
        jw8 jw8VarS = ((jx8) this.V).listIterator(0);
        if (jw8VarS.hasNext()) {
            jw8VarS.next().getClass();
            e83.s();
        }
    }

    public void l(int i, Object obj, e79 e79Var) {
        vp vpVar = (vp) this.V;
        hy8 hy8Var = (hy8) obj;
        vpVar.K(i, 2);
        vpVar.N(hy8Var.c(e79Var));
        e79Var.c(hy8Var, this);
    }

    @Override // defpackage.jb5
    public void o(Exception exc) {
        ((CountDownLatch) this.V).countDown();
    }

    @Override // defpackage.n49, defpackage.hl8
    public Object zza() {
        return ((uu4) this.V).P("FIREBASE_ML_SDK", new as2("json"), fa6.j0);
    }

    public /* synthetic */ zw7(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj2;
    }

    public /* synthetic */ zw7(s39 s39Var, int i, int i2) {
        this.U = 12;
        this.V = s39Var;
    }

    public zw7(vp vpVar) {
        this.U = 13;
        this.V = vpVar;
        vpVar.d = this;
    }

    public zw7(ArrayList arrayList, rd8 rd8Var) {
        this.U = 10;
        int i = nw8.Z;
        Object[] array = arrayList.toArray();
        int length = array.length;
        m89.j(length, array);
        this.V = nw8.r(length, array);
    }

    public /* synthetic */ zw7(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    public zw7(ha6 ha6Var) {
        this.U = 0;
        this.V = new WeakReference(ha6Var);
    }
}
