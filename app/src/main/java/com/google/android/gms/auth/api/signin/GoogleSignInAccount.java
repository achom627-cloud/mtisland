package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.d1;
import defpackage.lz9;
import defpackage.ni9;
import defpackage.u28;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends d1 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new u28(0);
    public final int U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final Uri Z;
    public String a0;
    public final long b0;
    public final String c0;
    public final List d0;
    public final String e0;
    public final String f0;
    public final HashSet g0 = new HashSet();

    public GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.U = i;
        this.V = str;
        this.W = str2;
        this.X = str3;
        this.Y = str4;
        this.Z = uri;
        this.a0 = str5;
        this.b0 = j;
        this.c0 = str6;
        this.d0 = arrayList;
        this.e0 = str7;
        this.f0 = str8;
    }

    public static GoogleSignInAccount a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i), 1));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        ni9.c(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.a0 = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.c0.equals(this.c0)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.d0);
        hashSet.addAll(googleSignInAccount.g0);
        HashSet hashSet2 = new HashSet(this.d0);
        hashSet2.addAll(this.g0);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.c0.hashCode() + 527;
        HashSet hashSet = new HashSet(this.d0);
        hashSet.addAll(this.g0);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.h(parcel, 2, this.V);
        lz9.h(parcel, 3, this.W);
        lz9.h(parcel, 4, this.X);
        lz9.h(parcel, 5, this.Y);
        lz9.g(parcel, 6, this.Z, i);
        lz9.h(parcel, 7, this.a0);
        lz9.l(parcel, 8, 8);
        parcel.writeLong(this.b0);
        lz9.h(parcel, 9, this.c0);
        lz9.k(parcel, 10, this.d0);
        lz9.h(parcel, 11, this.e0);
        lz9.h(parcel, 12, this.f0);
        lz9.n(parcel, iM);
    }
}
