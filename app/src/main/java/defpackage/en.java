package defpackage;

import com.pryshedko.mtisland.App;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class en extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public boolean a0;
    public Object b0;
    public final /* synthetic */ Object c0;
    public Object d0;
    public /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(t13 t13Var, lj ljVar, boolean z, oy4 oy4Var, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = t13Var;
        this.c0 = ljVar;
        this.a0 = z;
        this.d0 = oy4Var;
        this.e0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((en) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                en enVar = new en((App) obj2, rp1Var);
                enVar.e0 = obj;
                return enVar;
            case 1:
                return new en((t13) this.b0, (lj) obj2, this.a0, (oy4) this.d0, (oy4) this.e0, rp1Var);
            default:
                return new en(this.a0, (q05) this.b0, (String) obj2, (oy4) this.d0, (lj) this.e0, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:0: B:76:0x016f->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0131 A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x014b A[Catch: all -> 0x01ba, PHI: r0 r3
      0x014b: PHI (r0v7 java.lang.Object) = (r0v6 java.lang.Object), (r0v14 java.lang.Object) binds: [B:69:0x0148, B:53:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r3v2 com.pryshedko.mtisland.App) = (r3v1 com.pryshedko.mtisland.App), (r3v5 com.pryshedko.mtisland.App) binds: [B:69:0x0148, B:53:0x00ff] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0153 A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0157 A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0175 A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:80:0x017f A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:87:0x019c A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ae A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b2 A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b6 A[Catch: all -> 0x01ba, TryCatch #0 {all -> 0x01ba, blocks: (B:45:0x00dd, B:49:0x00f2, B:76:0x016f, B:78:0x0175, B:80:0x017f, B:83:0x0192, B:84:0x0197, B:85:0x0198, B:87:0x019c, B:90:0x01ae, B:91:0x01b1, B:52:0x00fc, B:71:0x014b, B:73:0x0153, B:75:0x0157, B:92:0x01b2, B:93:0x01b5, B:66:0x012d, B:68:0x0131, B:94:0x01b6, B:95:0x01b9), top: B:102:0x00cb }] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (defpackage.op8.b(r1).a(r4, r15) == r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (defpackage.lj.c(r0, r1, r3, null, null, r15, 12) == r8) goto L25;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(App app, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = app;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(boolean z, q05 q05Var, String str, oy4 oy4Var, lj ljVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = z;
        this.b0 = q05Var;
        this.c0 = str;
        this.d0 = oy4Var;
        this.e0 = ljVar;
    }
}
