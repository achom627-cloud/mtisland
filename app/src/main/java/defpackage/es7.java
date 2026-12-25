package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface es7 {
    boolean a();

    long b(hm hmVar, hm hmVar2, hm hmVar3);

    hm l(long j, hm hmVar, hm hmVar2, hm hmVar3);

    hm p(long j, hm hmVar, hm hmVar2, hm hmVar3);

    default hm q(hm hmVar, hm hmVar2, hm hmVar3) {
        return l(b(hmVar, hmVar2, hmVar3), hmVar, hmVar2, hmVar3);
    }
}
