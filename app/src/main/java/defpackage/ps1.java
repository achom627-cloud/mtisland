package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps1 {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;
    public Bitmap f;
    public Bitmap g;
    public Integer h;
    public ef1 i;
    public ef1 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public x83 q;
    public x83 r;
    public x83 s;
    public x83 t;
    public z83 u;
    public mz4 v;
    public an5 w;
    public an5 x;

    public ps1(String str, String str2, String str3, String str4, int i, Bitmap bitmap, Bitmap bitmap2, Integer num, ef1 ef1Var, ef1 ef1Var2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str5, x83 x83Var, x83 x83Var2, x83 x83Var3, x83 x83Var4, z83 z83Var, mz4 mz4Var, an5 an5Var, an5 an5Var2) {
        mz4Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = bitmap;
        this.g = bitmap2;
        this.h = num;
        this.i = ef1Var;
        this.j = ef1Var2;
        this.k = z;
        this.l = z2;
        this.m = z3;
        this.n = z4;
        this.o = z5;
        this.p = str5;
        this.q = x83Var;
        this.r = x83Var2;
        this.s = x83Var3;
        this.t = x83Var4;
        this.u = z83Var;
        this.v = mz4Var;
        this.w = an5Var;
        this.x = an5Var2;
    }

    public static ps1 a(ps1 ps1Var, boolean z, boolean z2, boolean z3, mz4 mz4Var) {
        String str = ps1Var.a;
        String str2 = ps1Var.b;
        String str3 = ps1Var.c;
        String str4 = ps1Var.d;
        int i = ps1Var.e;
        Bitmap bitmap = ps1Var.f;
        Bitmap bitmap2 = ps1Var.g;
        Integer num = ps1Var.h;
        ef1 ef1Var = ps1Var.i;
        ef1 ef1Var2 = ps1Var.j;
        boolean z4 = ps1Var.k;
        boolean z5 = ps1Var.m;
        String str5 = ps1Var.p;
        x83 x83Var = ps1Var.q;
        x83 x83Var2 = ps1Var.r;
        x83 x83Var3 = ps1Var.s;
        x83 x83Var4 = ps1Var.t;
        z83 z83Var = ps1Var.u;
        an5 an5Var = ps1Var.w;
        an5 an5Var2 = ps1Var.x;
        ps1Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        return new ps1(str, str2, str3, str4, i, bitmap, bitmap2, num, ef1Var, ef1Var2, z4, z, z5, z2, z3, str5, x83Var, x83Var2, x83Var3, x83Var4, z83Var, mz4Var, an5Var, an5Var2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[PHI: r1
      0x005b: PHI (r1v16 java.lang.Integer) = (r1v8 java.lang.Integer), (r1v12 java.lang.Integer) binds: [B:18:0x0059, B:24:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(Bitmap bitmap, int i) {
        int iIntValue;
        Object obj;
        if (bitmap == null) {
            this.f = null;
            this.g = null;
            this.j = null;
            this.i = null;
            return;
        }
        if (this.f == null) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i, true);
            bitmapCreateScaledBitmap.getClass();
            this.f = bitmapCreateScaledBitmap;
            int i2 = i * 4;
            Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, i2, i2, true);
            bitmapCreateScaledBitmap2.getClass();
            this.g = bitmapCreateScaledBitmap2;
            vq2 vq2Var = new vq2(bitmap);
            vq2Var.a = 48;
            gh5 gh5VarA = vq2Var.a();
            i07 i07Var = xq7.a;
            k87 k87Var = k87.e;
            fh5 fh5VarA = gh5VarA.A(k87Var);
            if (fh5VarA == null && (fh5VarA = gh5VarA.A(k87.d)) == null) {
                fh5 fh5VarA2 = gh5VarA.A(k87.h);
                Integer numValueOf = fh5VarA2 != null ? Integer.valueOf(fh5VarA2.d) : null;
                if (numValueOf == null) {
                    fh5 fh5Var = (fh5) gh5VarA.Y;
                    numValueOf = fh5Var != null ? Integer.valueOf(fh5Var.d) : null;
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = -1;
                    }
                } else {
                    iIntValue = numValueOf.intValue();
                }
            } else {
                iIntValue = fh5VarA.d;
            }
            List listW = bt.w(new fh5[]{gh5VarA.A(k87.g), gh5VarA.A(k87.d), gh5VarA.A(k87.h), gh5VarA.A(k87Var), (fh5) gh5VarA.Y, gh5VarA.A(k87.f), gh5VarA.A(k87.i)});
            ArrayList arrayList = new ArrayList(ye1.r(listW, 10));
            ArrayList arrayList2 = (ArrayList) listW;
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                arrayList.add(Integer.valueOf(((fh5) obj2).d));
            }
            int size2 = arrayList.size();
            do {
                if (i3 >= size2) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i3);
                    i3++;
                }
            } while (ng1.d(((Number) obj).intValue()) < 0.22d);
            Integer num = (Integer) obj;
            int iIntValue2 = num != null ? num.intValue() : -1;
            this.i = iIntValue != -1 ? new ef1(hw4.b(iIntValue)) : null;
            this.j = iIntValue2 != -1 ? new ef1(hw4.b(iIntValue2)) : null;
        }
    }

    public final zn5 c(boolean z, zn5 zn5Var) {
        zn5Var.getClass();
        if (z && this.f != null) {
            ef1 ef1Var = this.i;
            ef1 ef1Var2 = this.j;
            if (ef1Var != null && ef1Var2 != null) {
                return new zn5(ef1Var.a, ef1Var2.a, ef1.b);
            }
        }
        return zn5Var;
    }

    public final ao5 d(ao5 ao5Var) {
        Bitmap bitmap;
        Integer numValueOf = (ao5Var == null || (bitmap = ao5Var.b) == null) ? null : Integer.valueOf(xq7.u(bitmap));
        Bitmap bitmap2 = this.f;
        if (oz3.d(numValueOf, bitmap2 != null ? Integer.valueOf(xq7.u(bitmap2)) : null)) {
            return ao5Var;
        }
        boolean z = this.k;
        Bitmap bitmap3 = this.f;
        Bitmap bitmap4 = this.g;
        String str = this.d;
        if (str == null) {
            str = this.a + "|" + this.b + "|" + this.c;
        }
        return new ao5(z, bitmap3, bitmap4, str, do4.c && SystemClock.elapsedRealtime() - do4.d <= 4000);
    }

    public final yp5 e() {
        mz4 mz4Var = this.v;
        return new yp5(mz4Var == null ? mz4.V : mz4Var, this.a, this.d, mz4Var == mz4.U || mz4Var == mz4.W, this.p, this.e, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        int iF = kq5.f(kq5.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iX = hi0.x(this.e, (iF + (str == null ? 0 : str.hashCode())) * 31, 31);
        Bitmap bitmap = this.f;
        int iHashCode = (iX + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.g;
        int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ef1 ef1Var = this.i;
        int iHashCode4 = (iHashCode3 + (ef1Var == null ? 0 : Long.hashCode(ef1Var.a))) * 31;
        ef1 ef1Var2 = this.j;
        int iF2 = kq5.f(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g((iHashCode4 + (ef1Var2 == null ? 0 : Long.hashCode(ef1Var2.a))) * 31, 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p);
        x83 x83Var = this.q;
        int iHashCode5 = (iF2 + (x83Var == null ? 0 : x83Var.hashCode())) * 31;
        x83 x83Var2 = this.r;
        int iHashCode6 = (iHashCode5 + (x83Var2 == null ? 0 : x83Var2.hashCode())) * 31;
        x83 x83Var3 = this.s;
        int iHashCode7 = (iHashCode6 + (x83Var3 == null ? 0 : x83Var3.hashCode())) * 31;
        x83 x83Var4 = this.t;
        int iHashCode8 = (iHashCode7 + (x83Var4 == null ? 0 : x83Var4.hashCode())) * 31;
        z83 z83Var = this.u;
        int iHashCode9 = (this.v.hashCode() + ((iHashCode8 + (z83Var == null ? 0 : z83Var.hashCode())) * 31)) * 31;
        an5 an5Var = this.w;
        int iHashCode10 = (iHashCode9 + (an5Var == null ? 0 : an5Var.hashCode())) * 31;
        an5 an5Var2 = this.x;
        return iHashCode10 + (an5Var2 != null ? an5Var2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        int i = this.e;
        Bitmap bitmap = this.f;
        Bitmap bitmap2 = this.g;
        Integer num = this.h;
        ef1 ef1Var = this.i;
        ef1 ef1Var2 = this.j;
        boolean z = this.k;
        boolean z2 = this.l;
        boolean z3 = this.m;
        boolean z4 = this.n;
        boolean z5 = this.o;
        String str5 = this.p;
        x83 x83Var = this.q;
        x83 x83Var2 = this.r;
        x83 x83Var3 = this.s;
        x83 x83Var4 = this.t;
        z83 z83Var = this.u;
        mz4 mz4Var = this.v;
        an5 an5Var = this.w;
        an5 an5Var2 = this.x;
        StringBuilder sbO = uq1.o("CurrentMediaInformation(packageName=", str, ", songName=", str2, ", albumName=");
        hi0.w(sbO, str3, ", mediaId=", str4, ", appMiniIcon=");
        sbO.append(i);
        sbO.append(", coverBitmap=");
        sbO.append(bitmap);
        sbO.append(", backgroundCoverBitmap=");
        sbO.append(bitmap2);
        sbO.append(", coverFullBitmapHash=");
        sbO.append(num);
        sbO.append(", colorOne=");
        sbO.append(ef1Var);
        sbO.append(", colorTwo=");
        sbO.append(ef1Var2);
        sbO.append(", zoomImage=");
        sbO.append(z);
        sbO.append(", isSeekable=");
        sbO.append(z2);
        sbO.append(", isPodcast=");
        sbO.append(z3);
        sbO.append(", isNextTrackAvailable=");
        sbO.append(z4);
        sbO.append(", isPreviousTrackAvailable=");
        sbO.append(z5);
        sbO.append(", appName=");
        sbO.append(str5);
        sbO.append(", onPlayPause=");
        sbO.append(x83Var);
        sbO.append(", onNext=");
        sbO.append(x83Var2);
        sbO.append(", onPrevious=");
        sbO.append(x83Var3);
        sbO.append(", onOpenPlayer=");
        sbO.append(x83Var4);
        sbO.append(", seekToPosition=");
        sbO.append(z83Var);
        sbO.append(", currentMediaStatus=");
        sbO.append(mz4Var);
        sbO.append(", buttonOne=");
        sbO.append(an5Var);
        sbO.append(", buttonTwo=");
        sbO.append(an5Var2);
        sbO.append(")");
        return sbO.toString();
    }
}
