/**
 * @program server
 * @description: 七牛云返回实例
 * @author: zhoubiao
 * @create: 2019/09/03 18:43
 */

package cn.com.scitc.wlt.vo;

public final class QiNiuPutRet {
    public String key;
    public String hash;
    public String bucket;
    public int width;
    public int height;

    @Override
    public String toString() {
        return "QiNiuPutRet{" +
                "key='" + key + '\'' +
                ", hash='" + hash + '\'' +
                ", bucket='" + bucket + '\'' +
                ", width=" + width +
                ", height=" + height +
                '}';
    }
}
