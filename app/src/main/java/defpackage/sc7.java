package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sc7 {
    public final rc7 a;
    public final vv4 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public sc7(rc7 rc7Var, vv4 vv4Var, long j) {
        this.a = rc7Var;
        this.b = vv4Var;
        this.c = j;
        ArrayList arrayList = vv4Var.h;
        float fD = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((uh5) arrayList.get(0)).a.d.d(0) + 0.0f;
        if (!arrayList.isEmpty()) {
            uh5 uh5Var = (uh5) df1.P(arrayList);
            qc7 qc7Var = uh5Var.a.d;
            fD = qc7Var.d(qc7Var.g - 1) + 0.0f + uh5Var.f;
        }
        this.e = fD;
        this.f = vv4Var.g;
    }

    public final k56 a(int i) {
        vv4 vv4Var = this.b;
        vv4Var.m(i);
        int length = ((nm) vv4Var.a.V).V.length();
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(i == length ? qz8.i(arrayList) : n09.a(i, arrayList));
        return uh5Var.a.d.f.isRtlCharAt(uh5Var.d(i)) ? k56.V : k56.U;
    }

    public final x16 b(int i) {
        float fK;
        float fK2;
        float fJ;
        float fJ2;
        vv4 vv4Var = this.b;
        vv4Var.l(i);
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.a(i, arrayList));
        uf ufVar = uh5Var.a;
        int iD = uh5Var.d(i);
        CharSequence charSequence = ufVar.e;
        if (iD < 0 || iD >= charSequence.length()) {
            wv3.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + ")");
        }
        qc7 qc7Var = ufVar.d;
        int iG = qc7Var.g(iD);
        float fI = qc7Var.i(iG);
        float fE = qc7Var.e(iG);
        Layout layout = qc7Var.f;
        boolean z = layout.getParagraphDirection(iG) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fJ = qc7Var.k(iD, false);
                fJ2 = qc7Var.k(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fJ = qc7Var.j(iD, false);
                fJ2 = qc7Var.j(iD + 1, true);
            } else {
                fK = qc7Var.k(iD, false);
                fK2 = qc7Var.k(iD + 1, true);
            }
            float f = fJ;
            fK = fJ2;
            fK2 = f;
        } else {
            fK = qc7Var.j(iD, false);
            fK2 = qc7Var.j(iD + 1, true);
        }
        RectF rectF = new RectF(fK, fI, fK2, fE);
        return uh5Var.a(new x16(rectF.left, rectF.top + 0.0f, rectF.right, rectF.bottom + 0.0f));
    }

    public final x16 c(int i) {
        vv4 vv4Var = this.b;
        vv4Var.m(i);
        int length = ((nm) vv4Var.a.V).V.length();
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(i == length ? qz8.i(arrayList) : n09.a(i, arrayList));
        uf ufVar = uh5Var.a;
        int iD = uh5Var.d(i);
        CharSequence charSequence = ufVar.e;
        qc7 qc7Var = ufVar.d;
        if (iD < 0 || iD > charSequence.length()) {
            wv3.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + "]");
        }
        float fJ = qc7Var.j(iD, false);
        int iG = qc7Var.g(iD);
        return uh5Var.a(new x16(fJ, qc7Var.i(iG) + 0.0f, fJ, qc7Var.e(iG) + 0.0f));
    }

    public final boolean d() {
        long j = this.c;
        float f = (int) (j >> 32);
        vv4 vv4Var = this.b;
        return f < vv4Var.d || vv4Var.c || ((float) ((int) (j & 4294967295L))) < vv4Var.e;
    }

    public final float e(int i) {
        vv4 vv4Var = this.b;
        vv4Var.n(i);
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        int i2 = i - uh5Var.d;
        qc7 qc7Var = ufVar.d;
        return qc7Var.f.getLineLeft(i2) + (i2 == qc7Var.g + (-1) ? qc7Var.j : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sc7) {
            sc7 sc7Var = (sc7) obj;
            if (oz3.d(this.a, sc7Var.a) && this.b == sc7Var.b && tx3.a(this.c, sc7Var.c) && this.d == sc7Var.d && this.e == sc7Var.e && oz3.d(this.f, sc7Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i) {
        vv4 vv4Var = this.b;
        vv4Var.n(i);
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        int i2 = i - uh5Var.d;
        qc7 qc7Var = ufVar.d;
        return qc7Var.f.getLineRight(i2) + (i2 == qc7Var.g + (-1) ? qc7Var.k : 0.0f);
    }

    public final int g(int i) {
        vv4 vv4Var = this.b;
        vv4Var.n(i);
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        return ufVar.d.f.getLineStart(i - uh5Var.d) + uh5Var.b;
    }

    public final k56 h(int i) {
        vv4 vv4Var = this.b;
        vv4Var.m(i);
        int length = ((nm) vv4Var.a.V).V.length();
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(i == length ? qz8.i(arrayList) : n09.a(i, arrayList));
        uf ufVar = uh5Var.a;
        int iD = uh5Var.d(i);
        qc7 qc7Var = ufVar.d;
        return qc7Var.f.getParagraphDirection(qc7Var.g(iD)) == 1 ? k56.U : k56.V;
    }

    public final int hashCode() {
        return this.f.hashCode() + kq5.d(this.e, kq5.d(this.d, uq1.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final zf i(int i, int i2) {
        vv4 vv4Var = this.b;
        nm nmVar = (nm) vv4Var.a.V;
        if (i < 0 || i > i2 || i2 > nmVar.V.length()) {
            int length = nmVar.V.length();
            StringBuilder sbN = hi0.n(i, i2, "Start(", ") or End(", ") is out of range [0..");
            sbN.append(length);
            sbN.append("), or start > end!");
            wv3.a(sbN.toString());
        }
        if (i == i2) {
            return bg.a();
        }
        zf zfVarA = bg.a();
        n09.d(vv4Var.h, faa.a(i, i2), new yz(zfVarA, i, i2));
        return zfVarA;
    }

    public final long j(int i) {
        int iN;
        int iK;
        int iK2;
        vv4 vv4Var = this.b;
        vv4Var.m(i);
        int length = ((nm) vv4Var.a.V).V.length();
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(i == length ? qz8.i(arrayList) : n09.a(i, arrayList));
        uf ufVar = uh5Var.a;
        int iD = uh5Var.d(i);
        vp vpVarL = ufVar.d.l();
        if (vpVarL.i(vpVarL.n(iD))) {
            vpVarL.b(iD);
            iN = iD;
            while (iN != -1 && (!vpVarL.i(iN) || vpVarL.e(iN))) {
                iN = vpVarL.n(iN);
            }
        } else {
            vpVarL.b(iD);
            if (vpVarL.h(iD)) {
                iN = (!vpVarL.f(iD) || vpVarL.d(iD)) ? vpVarL.n(iD) : iD;
            } else {
                iN = vpVarL.d(iD) ? vpVarL.n(iD) : -1;
            }
        }
        if (iN == -1) {
            iN = iD;
        }
        if (vpVarL.e(vpVarL.k(iD))) {
            vpVarL.b(iD);
            iK = iD;
            while (iK != -1 && (vpVarL.i(iK) || !vpVarL.e(iK))) {
                iK = vpVarL.k(iK);
            }
        } else {
            vpVarL.b(iD);
            if (vpVarL.d(iD)) {
                if (!vpVarL.f(iD) || vpVarL.h(iD)) {
                    iK2 = vpVarL.k(iD);
                    iK = iK2;
                } else {
                    iK = iD;
                }
            } else if (vpVarL.h(iD)) {
                iK2 = vpVarL.k(iD);
                iK = iK2;
            } else {
                iK = -1;
            }
        }
        if (iK != -1) {
            iD = iK;
        }
        return uh5Var.b(faa.a(iN, iD), false);
    }

    public final boolean k(int i) {
        vv4 vv4Var = this.b;
        vv4Var.n(i);
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        int i2 = i - uh5Var.d;
        Layout layout = ufVar.d.f;
        ThreadLocal threadLocal = uc7.a;
        return layout.getEllipsisCount(i2) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + tx3.b(this.c) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ")";
    }
}
