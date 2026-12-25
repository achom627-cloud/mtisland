package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.d1;
import defpackage.lz9;
import defpackage.ni9;
import defpackage.u28;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends d1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new u28(21);
    public final int U;
    public final String V;

    public Scope(String str, int i) {
        ni9.d(str, "scopeUri must not be null or empty");
        this.U = i;
        this.V = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.V.equals(((Scope) obj).V);
    }

    public final int hashCode() {
        return this.V.hashCode();
    }

    public final String toString() {
        return this.V;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.h(parcel, 2, this.V);
        lz9.n(parcel, iM);
    }
}
