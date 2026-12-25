package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum td7 {
    X("OFL", "SIL Open Font License 1.1", "licenses/OFL-1.1.txt"),
    Y("APACHE", "Apache License 2.0", "licenses/Apache-2.0.txt"),
    Z("MIT", "MIT License", "licenses/MIT.txt"),
    a0("BSD_PROTOBUF", "BSD 3-Clause License", "licenses/BSD-3-Clause-Protobuf.txt"),
    b0("ANDROID_SDK", "Android Software Development Kit License", null);

    public final String U;
    public final String V;
    public final String W;

    td7(String str, String str2, String str3) {
        str3 = (i & 2) != 0 ? null : str3;
        String str4 = (i & 4) == 0 ? "https://developer.android.com/studio/terms" : null;
        this.U = str2;
        this.V = str3;
        this.W = str4;
    }
}
