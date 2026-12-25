package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class og8 {
    public final qf8 a;
    public final int b;
    public final vn8 c;
    public boolean d;
    public InputStream e;
    public ConcurrentLinkedQueue f;
    public boolean g;
    public int h;
    public int i;
    public int j = 1;
    public final ng5 k;
    public final od8 l;
    public final vn8 m;

    public og8(qf8 qf8Var, int i, ng5 ng5Var, od8 od8Var, vn8 vn8Var) {
        this.a = qf8Var;
        this.b = i;
        this.c = vn8Var;
        this.k = ng5Var;
        this.l = od8Var;
        this.m = vn8Var;
    }

    public final int a(Parcel parcel) {
        int length;
        int i;
        ng5 ng5Var = this.k;
        parcel.writeString((String) ng5Var.X);
        int i2 = jc8.a;
        od8 od8Var = this.l;
        int i3 = od8Var.b;
        if (i3 == 0) {
            parcel.writeInt(0);
        } else {
            Object[] objArr = new Object[i3 + i3];
            for (int i4 = 0; i4 < od8Var.b; i4++) {
                Object[] objArr2 = od8Var.a;
                int i5 = i4 + i4;
                objArr[i5] = (byte[]) objArr2[i5];
                int i6 = i5 + 1;
                Object qg8Var = objArr2[i6];
                if (!(qg8Var instanceof byte[])) {
                    ld8 ld8Var = (ld8) qg8Var;
                    qg8Var = new qg8(ld8Var.a.a, (Parcelable) ld8Var.b);
                }
                objArr[i6] = qg8Var;
            }
            parcel.writeInt(i3);
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = i7 + i7;
                byte[] bArr = (byte[]) objArr[i8];
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(bArr);
                Object obj = objArr[i8 + 1];
                if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(bArr2);
                } else if (obj instanceof qg8) {
                    parcel.writeInt(-1);
                    Parcelable parcelable = ((qg8) obj).U;
                    parcel.dataPosition();
                    parcel.writeParcelable(parcelable, parcelable.describeContents());
                    parcel.dataPosition();
                } else {
                    byte[] bArrA = vf8.a(vf8.a);
                    try {
                        InputStream inputStream = (InputStream) obj;
                        int i9 = 0;
                        while (true) {
                            length = bArrA.length;
                            if (i9 >= length || (i = inputStream.read(bArrA, i9, length - i9)) == -1) {
                                break;
                                break;
                            }
                            i9 += i;
                        }
                        if (i9 == length) {
                            throw new qe8(pe8.j.e("Metadata value too large"));
                        }
                        parcel.writeInt(i9);
                        if (i9 > 0) {
                            parcel.writeByteArray(bArrA, 0, i9);
                        }
                        vf8.b(bArrA);
                    } catch (Throwable th) {
                        vf8.b(bArrA);
                        throw th;
                    }
                }
            }
        }
        int i10 = 0;
        while (true) {
            ue8[] ue8VarArr = this.m.a;
            if (i10 >= ue8VarArr.length) {
                break;
            }
            i10++;
        }
        qd8 qd8Var = (qd8) ng5Var.W;
        return (qd8Var == qd8.U || qd8Var == qd8.V) ? 16 : 0;
    }

    public final void b(int i) {
        int i2 = this.j;
        int i3 = i - 1;
        if (i3 == 1) {
            c89.j(i2 == 1);
        } else if (i3 == 2) {
            c89.j(i2 == 2);
        } else if (i3 == 3) {
            c89.j(i2 == 3);
        }
        this.j = i;
    }

    public final boolean c() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f;
        if (concurrentLinkedQueue != null) {
            return !concurrentLinkedQueue.isEmpty();
        }
        return this.e != null && this.i == 0;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0144 A[Catch: all -> 0x0061, LOOP:1: B:87:0x0141->B:89:0x0144, LOOP_END, TryCatch #0 {all -> 0x0061, blocks: (B:23:0x0037, B:85:0x0119, B:86:0x0121, B:87:0x0141, B:89:0x0144, B:90:0x014c, B:92:0x014f, B:29:0x005b, B:30:0x0060, B:39:0x007e, B:41:0x0082, B:47:0x0093, B:49:0x009d, B:62:0x00d8, B:64:0x00e3, B:66:0x00e7, B:67:0x00eb, B:69:0x00ed, B:71:0x00f0, B:73:0x00f6, B:75:0x00f9, B:76:0x00fe, B:80:0x010b, B:82:0x010f, B:84:0x0115, B:50:0x00b4, B:60:0x00d3, B:77:0x0102, B:78:0x0105, B:79:0x0106, B:42:0x0085, B:44:0x0089, B:34:0x0066, B:36:0x0078, B:100:0x015d, B:51:0x00ba, B:53:0x00c0, B:57:0x00c8), top: B:112:0x0037, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x014f A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:23:0x0037, B:85:0x0119, B:86:0x0121, B:87:0x0141, B:89:0x0144, B:90:0x014c, B:92:0x014f, B:29:0x005b, B:30:0x0060, B:39:0x007e, B:41:0x0082, B:47:0x0093, B:49:0x009d, B:62:0x00d8, B:64:0x00e3, B:66:0x00e7, B:67:0x00eb, B:69:0x00ed, B:71:0x00f0, B:73:0x00f6, B:75:0x00f9, B:76:0x00fe, B:80:0x010b, B:82:0x010f, B:84:0x0115, B:50:0x00b4, B:60:0x00d3, B:77:0x0102, B:78:0x0105, B:79:0x0106, B:42:0x0085, B:44:0x0089, B:34:0x0066, B:36:0x0078, B:100:0x015d, B:51:0x00ba, B:53:0x00c0, B:57:0x00c8), top: B:112:0x0037, inners: #3 }] */
    public final void d() throws qe8 {
        int iA;
        InputStream inputStream;
        int i;
        long j;
        int i2;
        ue8[] ue8VarArr = this.c.a;
        while (true) {
            int i3 = this.j;
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            boolean z = true;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2 || !this.g) {
                        return;
                    }
                } else if (!c() && !this.g) {
                    return;
                }
            } else if (!this.d) {
                return;
            }
            qf8 qf8Var = this.a;
            if (!qf8Var.l()) {
                return;
            }
            try {
                try {
                    pg8 pg8VarG = pg8.g();
                    try {
                        pg8VarG.h().writeInt(0);
                        Parcel parcelH = pg8VarG.h();
                        int i5 = this.h;
                        this.h = i5 + 1;
                        parcelH.writeInt(i5);
                        int i6 = this.j;
                        int i7 = i6 - 1;
                        if (i6 == 0) {
                            throw null;
                        }
                        if (i7 != 0) {
                            if (i7 == 1) {
                                iA = 0;
                            } else {
                                if (i7 != 2) {
                                    throw new AssertionError();
                                }
                                iA = 0;
                            }
                            pg8VarG.h();
                            iA |= 4;
                            b(4);
                            Parcel parcelH2 = pg8VarG.h();
                            int iDataPosition = parcelH2.dataPosition();
                            parcelH2.setDataPosition(0);
                            parcelH2.writeInt(iA);
                            parcelH2.setDataPosition(iDataPosition);
                            int iDataSize = pg8VarG.h().dataSize();
                            qf8Var.g(this.b, pg8VarG);
                            j = iDataSize;
                            for (ue8 ue8Var : ue8VarArr) {
                                ue8Var.a(j);
                            }
                            for (ue8 ue8Var2 : ue8VarArr) {
                            }
                            pg8VarG.close();
                        } else {
                            iA = a(pg8VarG.h()) | 1;
                            b(2);
                            if (c() || this.g) {
                            }
                            Parcel parcelH3 = pg8VarG.h();
                            int iDataPosition2 = parcelH3.dataPosition();
                            parcelH3.setDataPosition(0);
                            parcelH3.writeInt(iA);
                            parcelH3.setDataPosition(iDataPosition2);
                            int iDataSize2 = pg8VarG.h().dataSize();
                            qf8Var.g(this.b, pg8VarG);
                            j = iDataSize2;
                            while (i2 < ue8VarArr.length) {
                                ue8Var.a(j);
                            }
                            while (i < ue8VarArr.length) {
                            }
                            pg8VarG.close();
                        }
                        if (this.i == 0) {
                            inputStream = this.e;
                        } else {
                            ConcurrentLinkedQueue concurrentLinkedQueue = this.f;
                            inputStream = concurrentLinkedQueue != null ? (InputStream) concurrentLinkedQueue.peek() : null;
                        }
                        if (inputStream != null) {
                            int i8 = iA | 2;
                            Parcel parcelH4 = pg8VarG.h();
                            if (inputStream instanceof qg8) {
                                Parcelable parcelable = ((qg8) inputStream).U;
                                parcelH4.dataPosition();
                                parcelH4.writeParcelable(parcelable, parcelable.describeContents());
                                parcelH4.dataPosition();
                                i = 64;
                                z = false;
                            } else {
                                byte[] bArrA = vf8.a(vf8.a);
                                try {
                                    int i9 = inputStream.read(bArrA);
                                    if (i9 <= 0) {
                                        parcelH4.writeInt(0);
                                    } else {
                                        parcelH4.writeInt(i9);
                                        parcelH4.writeByteArray(bArrA, 0, i9);
                                        i = i9 == bArrA.length ? 128 : 0;
                                        vf8.b(bArrA);
                                    }
                                    z = false;
                                    vf8.b(bArrA);
                                } catch (Throwable th) {
                                    vf8.b(bArrA);
                                    throw th;
                                }
                            }
                            if (!z) {
                                inputStream.close();
                                int i10 = this.i;
                                this.i = i10 + 1;
                                if (i10 > 0) {
                                    ConcurrentLinkedQueue concurrentLinkedQueue2 = this.f;
                                    if (concurrentLinkedQueue2 == null) {
                                        throw null;
                                    }
                                    concurrentLinkedQueue2.poll();
                                }
                                for (ue8 ue8Var3 : ue8VarArr) {
                                }
                                for (ue8 ue8Var4 : ue8VarArr) {
                                }
                            }
                            iA = i8 | i;
                        } else {
                            c89.j(this.g);
                        }
                        if (this.g && !c()) {
                            b(3);
                            pg8VarG.h();
                            iA |= 4;
                            b(4);
                        }
                        Parcel parcelH5 = pg8VarG.h();
                        int iDataPosition3 = parcelH5.dataPosition();
                        parcelH5.setDataPosition(0);
                        parcelH5.writeInt(iA);
                        parcelH5.setDataPosition(iDataPosition3);
                        int iDataSize3 = pg8VarG.h().dataSize();
                        qf8Var.g(this.b, pg8VarG);
                        j = iDataSize3;
                        while (i2 < ue8VarArr.length) {
                            ue8Var.a(j);
                        }
                        while (i < ue8VarArr.length) {
                        }
                        pg8VarG.close();
                    } catch (Throwable th2) {
                        try {
                            pg8VarG.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (qe8 e) {
                    b(5);
                    throw e;
                }
            } catch (IOException e2) {
                throw new qe8(pe8.m.d(e2));
            }
        }
    }

    public final synchronized String toString() {
        String str;
        StringBuilder sb;
        try {
            String simpleName = og8.class.getSimpleName();
            int i = this.j;
            if (i == 1) {
                str = "INITIAL";
            } else if (i == 2) {
                str = "PREFIX_SENT";
            } else if (i == 3) {
                str = "ALL_MESSAGES_SENT";
            } else if (i != 4) {
                str = i != 5 ? "null" : "CLOSED";
            } else {
                str = "SUFFIX_SENT";
            }
            int i2 = this.i;
            sb = new StringBuilder(simpleName.length() + 3 + str.length() + 5 + String.valueOf(i2).length() + 1);
            sb.append(simpleName);
            sb.append("[S=");
            sb.append(str);
            sb.append("/NDM=");
            sb.append(i2);
            sb.append(']');
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }
}
