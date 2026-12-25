package defpackage;

import android.os.Parcel;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xf8 {
    public final qf8 a;
    public final fa8 b;
    public final int c;
    public og8 d;
    public vn8 e;
    public ph8 f;
    public uf8 g;
    public int h;
    public int i;
    public ArrayList j;
    public boolean k;
    public int l;
    public int m;
    public yf8 n = yf8.U;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public final boolean s;
    public pe8 t;
    public od8 u;

    public xf8(qf8 qf8Var, fa8 fa8Var, int i, boolean z) {
        this.a = qf8Var;
        this.b = fa8Var;
        this.c = i;
        this.s = z;
    }

    public final void a(Parcel parcel) throws qe8 {
        od8 od8VarB = q69.b(parcel, this.b);
        vn8 vn8Var = this.e;
        int i = 0;
        while (true) {
            ue8[] ue8VarArr = vn8Var.a;
            if (i >= ue8VarArr.length) {
                this.f.p(od8VarB);
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(yf8 yf8Var) {
        yf8 yf8Var2 = this.n;
        int iOrdinal = yf8Var.ordinal();
        yf8 yf8Var3 = yf8.U;
        if (iOrdinal == 1) {
            c89.m(yf8Var2 == yf8Var3, yf8Var2, yf8Var);
        } else if (iOrdinal == 2) {
            c89.m(yf8Var2 == yf8.V || yf8Var2 == yf8Var3, yf8Var2, yf8Var);
        } else if (iOrdinal == 3) {
            c89.m(yf8Var2 == yf8.W, yf8Var2, yf8Var);
        } else if (iOrdinal == 4) {
            c89.m(yf8Var2 == yf8.X, yf8Var2, yf8Var);
        } else if (iOrdinal != 5) {
            throw new AssertionError();
        }
        this.n = yf8Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0051  */
    /* JADX WARN: Code duplicated, block: B:41:0x0059  */
    /* JADX WARN: Code duplicated, block: B:52:0x0077 A[LOOP:1: B:50:0x0072->B:52:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x009a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x007e A[EDGE_INSN: B:79:0x007e->B:53:0x007e BREAK  A[LOOP:1: B:50:0x0072->B:52:0x0077], SYNTHETIC] */
    public final void c() {
        int iOrdinal;
        vn8 vn8Var;
        ue8[] ue8VarArr;
        if (this.q) {
            return;
        }
        this.q = true;
        while (true) {
            int iOrdinal2 = this.n.ordinal();
            int i = 0;
            if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3 || this.f == null || !this.k) {
                    break;
                }
                iOrdinal = this.n.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new AssertionError();
                    }
                } else if (!this.r) {
                    if (this.g == null || this.i > 0) {
                        this.r = true;
                        this.f.i(this);
                    } else if (this.k) {
                        b(yf8.X);
                    }
                }
                if (this.k) {
                    b(yf8.Y);
                    vn8Var = this.e;
                    while (true) {
                        ue8VarArr = vn8Var.a;
                        if (i >= ue8VarArr.length) {
                            break;
                        }
                        i++;
                    }
                    this.e.a();
                    b(yf8.Z);
                    this.f.m(this.t, oh8.U, this.u);
                    this.a.o(this);
                }
            } else {
                if (this.f == null || this.r) {
                    break;
                }
                if (this.g != null || this.i > 0) {
                    if (this.p == 0) {
                        break;
                    }
                    iOrdinal = this.n.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new AssertionError();
                        }
                    } else if (!this.r) {
                        if (this.g == null) {
                        }
                        this.r = true;
                        this.f.i(this);
                    }
                    if (this.k) {
                        b(yf8.Y);
                        vn8Var = this.e;
                        while (true) {
                            ue8VarArr = vn8Var.a;
                            if (i >= ue8VarArr.length) {
                                break;
                                break;
                            } else {
                                i++;
                            }
                        }
                        this.e.a();
                        b(yf8.Z);
                        this.f.m(this.t, oh8.U, this.u);
                        this.a.o(this);
                    }
                } else {
                    if (!this.k || this.h < this.l) {
                        break;
                    }
                    iOrdinal = this.n.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new AssertionError();
                        }
                    } else if (!this.r) {
                        if (this.g == null) {
                        }
                        this.r = true;
                        this.f.i(this);
                    }
                    if (this.k) {
                        b(yf8.Y);
                        vn8Var = this.e;
                        while (true) {
                            ue8VarArr = vn8Var.a;
                            if (i >= ue8VarArr.length) {
                                break;
                                break;
                            } else {
                                i++;
                            }
                        }
                        this.e.a();
                        b(yf8.Z);
                        this.f.m(this.t, oh8.U, this.u);
                        this.a.o(this);
                    }
                }
            }
        }
        this.q = false;
    }

    public final void d() {
        ph8 ph8Var;
        og8 og8Var;
        synchronized (this) {
            try {
                ph8Var = !(this.n == yf8.Z) ? this.f : null;
                og8Var = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ph8Var != null) {
            ph8Var.c();
        }
        if (og8Var != null) {
            try {
                synchronized (og8Var) {
                    og8Var.d();
                }
            } catch (qe8 e) {
                synchronized (this) {
                    pe8 pe8Var = e.U;
                    g(pe8Var, pe8Var, false);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c3 A[Catch: all -> 0x0036, qe8 -> 0x0039, TRY_ENTER, TryCatch #0 {qe8 -> 0x0039, blocks: (B:11:0x0010, B:16:0x001d, B:18:0x0029, B:19:0x0031, B:26:0x003c, B:30:0x0047, B:34:0x004e, B:39:0x0057, B:41:0x0061, B:43:0x0069, B:45:0x0073, B:47:0x0079, B:48:0x007c, B:52:0x0083, B:54:0x0087, B:57:0x008d, B:59:0x0091, B:63:0x0098, B:64:0x00a7, B:65:0x00b0, B:68:0x00c3, B:69:0x00ca, B:71:0x00d0, B:73:0x00de, B:74:0x00e4, B:75:0x00ed, B:76:0x0124, B:77:0x0125, B:78:0x013e, B:80:0x0141, B:82:0x014d, B:83:0x0155, B:84:0x0163, B:86:0x0167, B:88:0x016b, B:91:0x0173, B:92:0x017e, B:96:0x018e, B:98:0x0193, B:99:0x0198, B:100:0x019b, B:102:0x01a0, B:103:0x01a5, B:104:0x01a7), top: B:112:0x0010, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca A[Catch: all -> 0x0036, qe8 -> 0x0039, TryCatch #0 {qe8 -> 0x0039, blocks: (B:11:0x0010, B:16:0x001d, B:18:0x0029, B:19:0x0031, B:26:0x003c, B:30:0x0047, B:34:0x004e, B:39:0x0057, B:41:0x0061, B:43:0x0069, B:45:0x0073, B:47:0x0079, B:48:0x007c, B:52:0x0083, B:54:0x0087, B:57:0x008d, B:59:0x0091, B:63:0x0098, B:64:0x00a7, B:65:0x00b0, B:68:0x00c3, B:69:0x00ca, B:71:0x00d0, B:73:0x00de, B:74:0x00e4, B:75:0x00ed, B:76:0x0124, B:77:0x0125, B:78:0x013e, B:80:0x0141, B:82:0x014d, B:83:0x0155, B:84:0x0163, B:86:0x0167, B:88:0x016b, B:91:0x0173, B:92:0x017e, B:96:0x018e, B:98:0x0193, B:99:0x0198, B:100:0x019b, B:102:0x01a0, B:103:0x01a5, B:104:0x01a7), top: B:112:0x0010, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0 A[Catch: all -> 0x0036, qe8 -> 0x0039, LOOP:0: B:71:0x00d0->B:115:?, LOOP_START, TryCatch #0 {qe8 -> 0x0039, blocks: (B:11:0x0010, B:16:0x001d, B:18:0x0029, B:19:0x0031, B:26:0x003c, B:30:0x0047, B:34:0x004e, B:39:0x0057, B:41:0x0061, B:43:0x0069, B:45:0x0073, B:47:0x0079, B:48:0x007c, B:52:0x0083, B:54:0x0087, B:57:0x008d, B:59:0x0091, B:63:0x0098, B:64:0x00a7, B:65:0x00b0, B:68:0x00c3, B:69:0x00ca, B:71:0x00d0, B:73:0x00de, B:74:0x00e4, B:75:0x00ed, B:76:0x0124, B:77:0x0125, B:78:0x013e, B:80:0x0141, B:82:0x014d, B:83:0x0155, B:84:0x0163, B:86:0x0167, B:88:0x016b, B:91:0x0173, B:92:0x017e, B:96:0x018e, B:98:0x0193, B:99:0x0198, B:100:0x019b, B:102:0x01a0, B:103:0x01a5, B:104:0x01a7), top: B:112:0x0010, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4 A[Catch: all -> 0x0036, qe8 -> 0x0039, TryCatch #0 {qe8 -> 0x0039, blocks: (B:11:0x0010, B:16:0x001d, B:18:0x0029, B:19:0x0031, B:26:0x003c, B:30:0x0047, B:34:0x004e, B:39:0x0057, B:41:0x0061, B:43:0x0069, B:45:0x0073, B:47:0x0079, B:48:0x007c, B:52:0x0083, B:54:0x0087, B:57:0x008d, B:59:0x0091, B:63:0x0098, B:64:0x00a7, B:65:0x00b0, B:68:0x00c3, B:69:0x00ca, B:71:0x00d0, B:73:0x00de, B:74:0x00e4, B:75:0x00ed, B:76:0x0124, B:77:0x0125, B:78:0x013e, B:80:0x0141, B:82:0x014d, B:83:0x0155, B:84:0x0163, B:86:0x0167, B:88:0x016b, B:91:0x0173, B:92:0x017e, B:96:0x018e, B:98:0x0193, B:99:0x0198, B:100:0x019b, B:102:0x01a0, B:103:0x01a5, B:104:0x01a7), top: B:112:0x0010, outer: #1 }] */
    public final synchronized void e(Parcel parcel) {
        zf8 zf8Var;
        int i;
        int size;
        ArrayList arrayList;
        if (this.n == yf8.Z) {
            return;
        }
        try {
            int i2 = parcel.readInt();
            if ((i2 & 8) != 0) {
                int i3 = i2 >> 16;
                int i4 = i2 & 32;
                pe8 pe8VarA = pe8.a(i3 & 255);
                if (i4 != 0) {
                    pe8VarA = pe8VarA.e(parcel.readString());
                }
                g(pe8VarA, pe8VarA, true);
                return;
            }
            int i5 = parcel.readInt();
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            boolean z3 = (i2 & 4) != 0;
            if (z) {
                a(parcel);
                b(yf8.W);
            }
            if (z2) {
                if ((i2 & 64) != 0) {
                    throw new qe8(pe8.i.e("Parcelable messages not allowed"));
                }
                int i6 = parcel.readInt();
                if (i6 > parcel.dataAvail()) {
                    pe8 pe8Var = pe8.m;
                    int iDataAvail = parcel.dataAvail();
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 54 + String.valueOf(iDataAvail).length());
                    sb.append("Message size is larger than remaining parcel size: ");
                    sb.append(i6);
                    sb.append(" > ");
                    sb.append(iDataAvail);
                    throw new qe8(pe8Var.e(sb.toString()));
                }
                byte[] bArrA = vf8.a(i6);
                if (i6 > 0) {
                    parcel.readByteArray(bArrA);
                }
                int i7 = i2 & 128;
                boolean z4 = i7 == 0;
                if (this.j != null) {
                    zf8Var = new zf8(i6, z4, bArrA);
                    i = i5 - this.h;
                    size = this.j.size();
                    arrayList = this.j;
                    if (i < size) {
                        arrayList.set(i, zf8Var);
                        h();
                    } else if (i > arrayList.size()) {
                        do {
                            this.j.add(null);
                        } while (i > this.j.size());
                        this.j.add(zf8Var);
                    } else {
                        this.j.add(zf8Var);
                        h();
                    }
                } else if (this.o == 0 && i7 == 0 && i5 == this.h) {
                    c89.j(this.g == null);
                    this.g = new uf8(bArrA);
                    i();
                } else {
                    this.j = new ArrayList(16);
                    zf8Var = new zf8(i6, z4, bArrA);
                    i = i5 - this.h;
                    size = this.j.size();
                    arrayList = this.j;
                    if (i < size) {
                        arrayList.set(i, zf8Var);
                        h();
                    } else if (i > arrayList.size()) {
                        do {
                            this.j.add(null);
                        } while (i > this.j.size());
                        this.j.add(zf8Var);
                    } else {
                        this.j.add(zf8Var);
                        h();
                    }
                }
            }
            if (z3) {
                int i8 = i2 >> 16;
                int i9 = i2 & 32;
                pe8 pe8VarA2 = pe8.a(i8 & 255);
                if (i9 != 0) {
                    pe8VarA2 = pe8VarA2.e(parcel.readString());
                }
                this.t = pe8VarA2;
                this.u = q69.b(parcel, this.b);
                this.l = i5;
                this.k = true;
            }
            int i10 = this.h;
            if (i5 == i10) {
                ArrayList arrayList2 = this.j;
                if (arrayList2 == null) {
                    this.h = i10 + 1;
                } else if (!z2 && !z3) {
                    arrayList2.remove(0);
                    this.h++;
                    h();
                }
            }
            int iDataSize = this.m + parcel.dataSize();
            this.m = iDataSize;
            vn8 vn8Var = this.e;
            if (vn8Var != null && iDataSize != 0) {
                int i11 = 0;
                while (true) {
                    ue8[] ue8VarArr = vn8Var.a;
                    if (i11 >= ue8VarArr.length) {
                        break;
                    }
                    ue8 ue8Var = ue8VarArr[i11];
                    i11++;
                }
                vn8 vn8Var2 = this.e;
                int i12 = 0;
                while (true) {
                    ue8[] ue8VarArr2 = vn8Var2.a;
                    if (i12 >= ue8VarArr2.length) {
                        break;
                    }
                    ue8 ue8Var2 = ue8VarArr2[i12];
                    i12++;
                }
                this.m = 0;
            }
            c();
        } catch (qe8 e) {
            pe8 pe8Var2 = e.U;
            g(pe8Var2, pe8Var2, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    public final synchronized InputStream f() {
        uf8 uf8Var;
        try {
            uf8 uf8Var2 = this.g;
            boolean z = true;
            if (uf8Var2 != null) {
                this.g = null;
            } else if (this.p <= 0) {
                uf8Var2 = null;
            } else if (uf8Var2 != null || this.i > 0) {
                int i = this.i;
                this.i = 0;
                if (i == 1) {
                    zf8 zf8Var = (zf8) this.j.remove(0);
                    int i2 = zf8Var.b;
                    uf8Var = new uf8(zf8Var.a);
                } else {
                    byte[][] bArr = new byte[i][];
                    int length = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        byte[] bArr2 = ((zf8) this.j.remove(0)).a;
                        bArr[i3] = bArr2;
                        length += bArr2.length;
                    }
                    uf8Var = new uf8();
                    uf8Var.U = bArr;
                    uf8Var.Y = length;
                    uf8Var.W = -1;
                    uf8Var.g();
                }
                this.h += i;
                h();
                uf8Var2 = uf8Var;
            } else {
                uf8Var2 = null;
            }
            if (uf8Var2 != null) {
                this.p--;
            } else {
                this.r = false;
                if (this.k && this.h >= this.l) {
                    if (this.n != yf8.Z) {
                        z = false;
                    }
                    if (!z) {
                        b(yf8.X);
                        c();
                        return null;
                    }
                }
            }
            return uf8Var2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(pe8 pe8Var, pe8 pe8Var2, boolean z) {
        yf8 yf8Var = this.n;
        yf8 yf8Var2 = yf8.Z;
        if (yf8Var == yf8Var2) {
            return;
        }
        boolean z2 = yf8Var == yf8.U;
        b(yf8Var2);
        if (!z2) {
            this.e.a();
        }
        qf8 qf8Var = this.a;
        if (!z) {
            int i = this.c;
            try {
                pg8 pg8VarG = pg8.g();
                try {
                    pg8VarG.h().writeInt(0);
                    Parcel parcelH = pg8VarG.h();
                    int i2 = pe8Var.a.U << 16;
                    String strSubstring = pe8Var.b;
                    if (strSubstring != null && strSubstring.length() > 1000) {
                        strSubstring = strSubstring.substring(0, 1000);
                    }
                    if (strSubstring != null) {
                        i2 |= 32;
                        parcelH.writeString(strSubstring);
                    }
                    Parcel parcelH2 = pg8VarG.h();
                    int i3 = i2 | 8;
                    int iDataPosition = parcelH2.dataPosition();
                    parcelH2.setDataPosition(0);
                    parcelH2.writeInt(i3);
                    parcelH2.setDataPosition(iDataPosition);
                    qf8Var.g(i, pg8VarG);
                    pg8VarG.close();
                } catch (Throwable th) {
                    try {
                        pg8VarG.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (qe8 e) {
                tf8.o.logp(Level.FINER, "io.grpc.binder.internal.BinderTransport", "sendOutOfBandClose", "Failed sending oob close transaction", (Throwable) e);
            }
        }
        if (!z2) {
            this.f.m(pe8Var2, oh8.U, new od8());
        }
        qf8Var.o(this);
    }

    public final void h() {
        zf8 zf8Var;
        if (this.i == 0) {
            int i = 0;
            while (i < this.j.size() && (zf8Var = (zf8) this.j.get(i)) != null) {
                i++;
                if (zf8Var.c) {
                    this.i = i;
                    i();
                    return;
                }
            }
        }
    }

    public final void i() {
        vn8 vn8Var = this.e;
        vn8Var.getClass();
        int i = 0;
        int i2 = 0;
        while (true) {
            ue8[] ue8VarArr = vn8Var.a;
            if (i2 >= ue8VarArr.length) {
                break;
            }
            ue8 ue8Var = ue8VarArr[i2];
            i2++;
        }
        vn8 vn8Var2 = this.e;
        while (true) {
            ue8[] ue8VarArr2 = vn8Var2.a;
            if (i >= ue8VarArr2.length) {
                this.o++;
                return;
            } else {
                ue8 ue8Var2 = ue8VarArr2[i];
                i++;
            }
        }
    }

    public final synchronized String toString() {
        StringBuilder sb;
        String simpleName = xf8.class.getSimpleName();
        boolean z = this.k;
        String strValueOf = String.valueOf(this.n);
        boolean z2 = this.g != null || this.i > 0;
        ph8 ph8Var = this.f;
        int length = simpleName.length();
        int length2 = String.valueOf(z).length();
        int length3 = strValueOf.length();
        int length4 = String.valueOf(z2).length();
        boolean z3 = ph8Var != null;
        sb = new StringBuilder(length + 6 + length2 + 4 + length3 + 5 + length4 + 5 + String.valueOf(z3).length() + 1);
        sb.append(simpleName);
        sb.append("[SfxA=");
        sb.append(z);
        sb.append("/De=");
        sb.append(strValueOf);
        sb.append("/Msg=");
        sb.append(z2);
        sb.append("/Lis=");
        sb.append(z3);
        sb.append(']');
        return sb.toString();
    }
}
