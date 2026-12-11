package com.itxinfei.utils.common;

import java.util.Base64;

/**
 * Base64 工具：sun.misc.BASE64Decoder/Encoder 在 JDK 9+ 已移除，改用 java.util.Base64。
 * decode 保留原行为：MIME 模式下容忍换行/空白，并将 8bit 字节修正为正字节。
 */
public class Base64Utils {

    /**
     * 解码
     * @param base64
     * @return
     */
    public static byte[] decode(String base64){
        try {
            // Base64解码（MIME 解码器容忍换行与空白字符）
            byte[] b = Base64.getMimeDecoder().decode(base64);
            for (int i = 0; i < b.length; ++i) {
                if (b[i] < 0) {// 调整异常数据（保留原 sun.misc 行为）
                    b[i] += 256;
                }
            }
            return b;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }


    /**
     * 编码
     * @param data
     * @return
     */
    public static String encode(byte[] data) {
        return Base64.getEncoder().encodeToString(data);
    }
}
