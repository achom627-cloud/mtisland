package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pj3 {
    public final ir6 a;
    public final d12 b;
    public final gr1 c;
    public final ez4 d;
    public dz6 e;

    public pj3(ir6 ir6Var, d12 d12Var, gr1 gr1Var) {
        ir6Var.getClass();
        d12Var.getClass();
        gr1Var.getClass();
        this.a = ir6Var;
        this.b = d12Var;
        this.c = gr1Var;
        this.d = new ez4();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a5 A[Catch: all -> 0x0037, PHI: r9 r10
      0x01a5: PHI (r9v32 cz4) = (r9v48 cz4), (r9v35 cz4) binds: [B:95:0x018a, B:101:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r10v32 boolean) = (r10v28 boolean), (r10v37 boolean) binds: [B:95:0x018a, B:101:0x01a2] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0068 A[PHI: r9 r10 r11
      0x0068: PHI (r9v22 boolean) = (r9v9 boolean), (r9v24 boolean) binds: [B:76:0x0140, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r10v22 cz4) = (r10v42 cz4), (r10v43 cz4) binds: [B:76:0x0140, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r11v17 java.lang.Object) = (r11v9 java.lang.Object), (r11v1 java.lang.Object) binds: [B:76:0x0140, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 A[PHI: r9 r10 r11
      0x0074: PHI (r9v19 boolean) = (r9v9 boolean), (r9v21 boolean) binds: [B:69:0x011e, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0074: PHI (r10v17 cz4) = (r10v44 cz4), (r10v45 cz4) binds: [B:69:0x011e, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0074: PHI (r11v16 java.lang.Object) = (r11v11 java.lang.Object), (r11v1 java.lang.Object) binds: [B:69:0x011e, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x008c A[PHI: r9 r10
      0x008c: PHI (r9v13 boolean) = (r9v9 boolean), (r9v15 boolean) binds: [B:59:0x00eb, B:38:0x0089] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r10v9 cz4) = (r10v46 cz4), (r10v47 cz4) binds: [B:59:0x00eb, B:38:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:18:0x003e, B:23:0x004d, B:26:0x0059, B:29:0x0065, B:32:0x0071, B:35:0x007d, B:38:0x0089, B:41:0x0094, B:51:0x00c6, B:54:0x00cc, B:58:0x00de, B:68:0x010f, B:75:0x0134), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db A[PHI: r10
      0x00db: PHI (r10v35 cz4) = (r10v7 cz4), (r10v36 cz4) binds: [B:55:0x00d7, B:100:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00de A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:18:0x003e, B:23:0x004d, B:26:0x0059, B:29:0x0065, B:32:0x0071, B:35:0x007d, B:38:0x0089, B:41:0x0094, B:51:0x00c6, B:54:0x00cc, B:58:0x00de, B:68:0x010f, B:75:0x0134), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe A[Catch: all -> 0x0037, PHI: r9 r10
      0x00fe: PHI (r9v16 cz4) = (r9v51 cz4), (r9v18 cz4) binds: [B:62:0x00fa, B:36:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r10v12 boolean) = (r10v10 boolean), (r10v16 boolean) binds: [B:62:0x00fa, B:36:0x0080] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x010f A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:18:0x003e, B:23:0x004d, B:26:0x0059, B:29:0x0065, B:32:0x0071, B:35:0x007d, B:38:0x0089, B:41:0x0094, B:51:0x00c6, B:54:0x00cc, B:58:0x00de, B:68:0x010f, B:75:0x0134), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0124 A[Catch: all -> 0x0037, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0134 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:18:0x003e, B:23:0x004d, B:26:0x0059, B:29:0x0065, B:32:0x0071, B:35:0x007d, B:38:0x0089, B:41:0x0094, B:51:0x00c6, B:54:0x00cc, B:58:0x00de, B:68:0x010f, B:75:0x0134), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x014c A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x015a  */
    /* JADX WARN: Code duplicated, block: B:83:0x015b A[Catch: all -> 0x0037, PHI: r9 r10 r11
      0x015b: PHI (r9v25 cz4) = (r9v50 cz4), (r9v27 cz4) binds: [B:81:0x0158, B:27:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r10v25 boolean) = (r10v23 boolean), (r10v27 boolean) binds: [B:81:0x0158, B:27:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r11v22 java.lang.Object) = (r11v21 java.lang.Object), (r11v1 java.lang.Object) binds: [B:81:0x0158, B:27:0x005c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX WARN: Code duplicated, block: B:86:0x0164 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0174  */
    /* JADX WARN: Code duplicated, block: B:89:0x0175 A[Catch: all -> 0x0037, PHI: r9 r10 r11
      0x0175: PHI (r9v28 cz4) = (r9v49 cz4), (r9v31 cz4) binds: [B:87:0x0172, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r10v28 boolean) = (r10v25 boolean), (r10v31 boolean) binds: [B:87:0x0172, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r11v27 java.lang.Object) = (r11v26 java.lang.Object), (r11v1 java.lang.Object) binds: [B:87:0x0172, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0179 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0183  */
    /* JADX WARN: Code duplicated, block: B:94:0x0184 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x018c A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:105:0x01b4, B:102:0x01a5, B:89:0x0175, B:91:0x0179, B:94:0x0184, B:96:0x018c, B:83:0x015b, B:86:0x0164, B:78:0x0144, B:80:0x014c, B:72:0x0124, B:64:0x00fe, B:61:0x00ef, B:47:0x00b4), top: B:110:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x019c  */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b1, code lost:
    
        if (r5.e(r1) == r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0109, code lost:
    
        if (r4.b("settings put global heads_up_notifications_enabled 0", r1) == r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0130, code lost:
    
        if (r5.d(null, r1) == r7) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r9v0, types: [pj3] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [cz4] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v37, types: [cz4] */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r10, defpackage.sp1 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj3.a(boolean, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(sp1 sp1Var) throws Throwable {
        oj3 oj3Var;
        if (sp1Var instanceof oj3) {
            oj3Var = (oj3) sp1Var;
            int i = oj3Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oj3Var.Z = i - Integer.MIN_VALUE;
            } else {
                oj3Var = new oj3(this, sp1Var);
            }
        } else {
            oj3Var = new oj3(this, sp1Var);
        }
        Object objB = oj3Var.X;
        int i2 = oj3Var.Z;
        Object obj = hr1.U;
        if (i2 == 0) {
            fy9.e(objB);
            oj3Var.Z = 1;
            objB = this.b.b(oj3Var);
            if (objB != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(objB);
                return objB;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(objB);
        if (objB == null) {
            return mm7.a;
        }
        oj3Var.Z = 2;
        Object objA = a(false, oj3Var);
        return objA == obj ? obj : objA;
    }
}
