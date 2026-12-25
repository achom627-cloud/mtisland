package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sy implements Parcelable {
    public static final Parcelable.Creator<sy> CREATOR = new y3(2);
    public final int[] U;
    public final ArrayList V;
    public final int[] W;
    public final int[] X;
    public final int Y;
    public final String Z;
    public final int a0;
    public final int b0;
    public final CharSequence c0;
    public final int d0;
    public final CharSequence e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public final boolean h0;

    public sy(ry ryVar) {
        int size = ryVar.a.size();
        this.U = new int[size * 6];
        if (!ryVar.g) {
            ev2.r("Not on back stack");
            throw null;
        }
        this.V = new ArrayList(size);
        this.W = new int[size];
        this.X = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            a83 a83Var = (a83) ryVar.a.get(i2);
            int i3 = i + 1;
            this.U[i] = a83Var.a;
            ArrayList arrayList = this.V;
            e73 e73Var = a83Var.b;
            arrayList.add(e73Var != null ? e73Var.Y : null);
            int[] iArr = this.U;
            iArr[i3] = a83Var.c ? 1 : 0;
            iArr[i + 2] = a83Var.d;
            iArr[i + 3] = a83Var.e;
            int i4 = i + 5;
            iArr[i + 4] = a83Var.f;
            i += 6;
            iArr[i4] = a83Var.g;
            this.W[i2] = a83Var.h.ordinal();
            this.X[i2] = a83Var.i.ordinal();
        }
        this.Y = ryVar.f;
        this.Z = ryVar.h;
        this.a0 = ryVar.r;
        this.b0 = ryVar.i;
        this.c0 = ryVar.j;
        this.d0 = ryVar.k;
        this.e0 = ryVar.l;
        this.f0 = ryVar.m;
        this.g0 = ryVar.n;
        this.h0 = ryVar.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.U);
        parcel.writeStringList(this.V);
        parcel.writeIntArray(this.W);
        parcel.writeIntArray(this.X);
        parcel.writeInt(this.Y);
        parcel.writeString(this.Z);
        parcel.writeInt(this.a0);
        parcel.writeInt(this.b0);
        TextUtils.writeToParcel(this.c0, parcel, 0);
        parcel.writeInt(this.d0);
        TextUtils.writeToParcel(this.e0, parcel, 0);
        parcel.writeStringList(this.f0);
        parcel.writeStringList(this.g0);
        parcel.writeInt(this.h0 ? 1 : 0);
    }

    public sy(Parcel parcel) {
        this.U = parcel.createIntArray();
        this.V = parcel.createStringArrayList();
        this.W = parcel.createIntArray();
        this.X = parcel.createIntArray();
        this.Y = parcel.readInt();
        this.Z = parcel.readString();
        this.a0 = parcel.readInt();
        this.b0 = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.c0 = (CharSequence) creator.createFromParcel(parcel);
        this.d0 = parcel.readInt();
        this.e0 = (CharSequence) creator.createFromParcel(parcel);
        this.f0 = parcel.createStringArrayList();
        this.g0 = parcel.createStringArrayList();
        this.h0 = parcel.readInt() != 0;
    }
}
