package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wc5 extends ld5 {
    public static final wc5 c = new wc5(1, 0, 2);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        int[] iArr;
        ma3 ma3Var;
        int iC;
        int iE = vzVar.e(0);
        if (mv6Var.n != 0) {
            al1.a("Cannot move a group while inserting");
        }
        if (iE < 0) {
            al1.a("Parameter offset is out of bounds");
        }
        if (iE == 0) {
            return;
        }
        int i = mv6Var.t;
        int i2 = mv6Var.v;
        int i3 = mv6Var.u;
        int i4 = i;
        while (true) {
            iArr = mv6Var.b;
            if (iE <= 0) {
                break;
            }
            i4 += iArr[(mv6Var.r(i4) * 5) + 3];
            if (i4 > i3) {
                al1.a("Parameter offset is out of bounds");
            }
            iE--;
        }
        int i5 = iArr[(mv6Var.r(i4) * 5) + 3];
        int iG = mv6Var.g(mv6Var.b, mv6Var.r(mv6Var.t));
        int iG2 = mv6Var.g(mv6Var.b, mv6Var.r(i4));
        int i6 = i4 + i5;
        int iG3 = mv6Var.g(mv6Var.b, mv6Var.r(i6));
        int i7 = iG3 - iG2;
        mv6Var.x(i7, Math.max(mv6Var.t - 1, 0));
        mv6Var.w(i5);
        int[] iArr2 = mv6Var.b;
        int iR = mv6Var.r(i6) * 5;
        bt.j(mv6Var.r(i) * 5, iR, (i5 * 5) + iR, iArr2, iArr2);
        if (i7 > 0) {
            Object[] objArr = mv6Var.c;
            int iH = mv6Var.h(iG2 + i7);
            System.arraycopy(objArr, iH, objArr, iG, mv6Var.h(iG3 + i7) - iH);
        }
        int i8 = iG2 + i7;
        int i9 = i8 - iG;
        int i10 = mv6Var.k;
        int i11 = mv6Var.l;
        int length = mv6Var.c.length;
        int i12 = mv6Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iR2 = mv6Var.r(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(iR2 * 5) + 4] = mv6.i(mv6.i(mv6Var.g(iArr2, iR2) - i15, i12 < iR2 ? 0 : i10, i11, length), mv6Var.k, mv6Var.l, mv6Var.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int iP = mv6Var.p();
        int iA = lv6.a(mv6Var.d, i6, iP);
        ArrayList arrayList = new ArrayList();
        if (iA >= 0) {
            while (iA < mv6Var.d.size() && (iC = mv6Var.c((ma3Var = (ma3) mv6Var.d.get(iA)))) >= i6 && iC < i16) {
                arrayList.add(ma3Var);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            ma3 ma3Var2 = (ma3) arrayList.get(i18);
            int iC2 = mv6Var.c(ma3Var2) + i17;
            if (iC2 >= mv6Var.g) {
                ma3Var2.a = -(iP - iC2);
            } else {
                ma3Var2.a = iC2;
            }
            mv6Var.d.add(lv6.a(mv6Var.d, iC2, iP), ma3Var2);
        }
        if (mv6Var.I(i6, i5)) {
            al1.a("Unexpectedly removed anchors");
        }
        mv6Var.m(i2, mv6Var.u, i);
        if (i7 > 0) {
            mv6Var.J(i8, i7, i6 - 1);
        }
    }
}
